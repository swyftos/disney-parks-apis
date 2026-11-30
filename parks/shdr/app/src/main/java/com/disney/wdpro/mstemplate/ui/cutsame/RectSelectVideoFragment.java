package com.disney.wdpro.mstemplate.ui.cutsame;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.mstemplate.base.BaseFragment;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.TransformData;
import com.disney.wdpro.mstemplate.databinding.CutSameRectSelectFragmentBinding;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.interf.VideoFragmentListenerWithClick;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.view.RectSelectView;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class RectSelectVideoFragment extends BaseFragment<CutSameRectSelectFragmentBinding> {
    private static final float MAX_SCALE_FACTOR = 5.0f;
    private boolean isPlaying;
    private EngineCallbackObserver mCallbackObserver;
    private boolean mIsShowRectSelectView;
    private float mMinLiveWindowScale;
    private float mRectRatio;
    private float mRotation;
    private TransformData mTransFormData;
    private float mTransX;
    private float mTransY;
    private VideoFragmentListenerWithClick mVideoFragmentListener;
    private float mScale = 1.0f;
    private final PointF mLiveWindowCenterPoint = new PointF();
    private final PointF mOriginalLiveWindowCenterPoint = new PointF();
    private final List<PointF> mSelectRectPointList = new ArrayList();
    private final List<PointF> mOriginalLiveWindowPointList = new ArrayList();

    /* JADX INFO: renamed from: $r8$lambda$B1E9AFkJURrti3-8OchlbKSOmpY, reason: not valid java name */
    public static /* synthetic */ void m2416$r8$lambda$B1E9AFkJURrti38OchlbKSOmpY(RectSelectVideoFragment rectSelectVideoFragment, View view) {
        rectSelectVideoFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        VideoFragmentListenerWithClick videoFragmentListenerWithClick = rectSelectVideoFragment.mVideoFragmentListener;
        if (videoFragmentListenerWithClick == null || !videoFragmentListenerWithClick.clickLiveWindowByOthers()) {
            EditorController editorController = EditorController.INSTANCE;
            if (editorController.isPlaying()) {
                editorController.stop(4);
            } else {
                editorController.playNow();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$NKloe5PD3FQJJbefRReOcAsGaLA(RectSelectVideoFragment rectSelectVideoFragment) {
        float[] rectSize = rectSelectVideoFragment.getMBinding().rectSelector.getRectSize();
        rectSelectVideoFragment.initLiveWindowAndRectPointData();
        rectSelectVideoFragment.mMinLiveWindowScale = rectSelectVideoFragment.getSuitLiveWindowScale(rectSize);
        rectSelectVideoFragment.getTransFromDataInView();
        rectSelectVideoFragment.transLiveWindow();
    }

    public static /* synthetic */ void $r8$lambda$TTuWTwo70yRfgpqf_soROZrn3cg(RectSelectVideoFragment rectSelectVideoFragment, NvsVideoResolution nvsVideoResolution) {
        rectSelectVideoFragment.setLiveWindowRatio(nvsVideoResolution);
        EditorController.INSTANCE.seekTimeline();
        rectSelectVideoFragment.onLiveWindowSizeChanged();
    }

    public static double angle(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        float f = pointF.x - pointF2.x;
        float f2 = pointF.y - pointF2.y;
        float f3 = pointF3.x - pointF4.x;
        float f4 = pointF3.y - pointF4.y;
        return Math.toDegrees(Math.acos(Math.abs(((double) ((f * f3) + (f2 * f4))) / (Math.sqrt((f * f) + (f2 * f2)) * Math.sqrt((f3 * f3) + (f4 * f4))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canTrans(float f, float f2, float f3, float f4) {
        if (this.mOriginalLiveWindowPointList.isEmpty()) {
            return false;
        }
        float f5 = this.mScale * f3;
        float f6 = this.mTransX + f;
        float f7 = this.mTransY + f2;
        float f8 = this.mRotation + f4;
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(0)), this.mLiveWindowCenterPoint, f5, f6, f7, f8);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData2 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(1)), this.mLiveWindowCenterPoint, f5, f6, f7, f8);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData3 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(2)), this.mLiveWindowCenterPoint, f5, f6, f7, f8);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData4 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(3)), this.mLiveWindowCenterPoint, f5, f6, f7, f8);
        Iterator<PointF> it = this.mSelectRectPointList.iterator();
        while (it.hasNext()) {
            PointF pointF = pointFTransformData;
            PointF pointF2 = pointFTransformData2;
            PointF pointF3 = pointFTransformData3;
            if (!isInRect(pointF, pointFTransformData4, pointF3, pointF2, it.next())) {
                return false;
            }
            pointFTransformData = pointF;
            pointFTransformData3 = pointF3;
            pointFTransformData2 = pointF2;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0101  */
    /* JADX WARN: Code duplicated, block: B:12:0x0143  */
    /* JADX WARN: Code duplicated, block: B:13:0x0146  */
    /* JADX WARN: Code duplicated, block: B:14:0x0148  */
    /* JADX WARN: Code duplicated, block: B:17:0x0162  */
    /* JADX WARN: Code duplicated, block: B:19:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:20:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:23:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:25:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:26:0x0202  */
    public double computeScale(float f, float f2) {
        double d;
        double dMax;
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        double dMax2;
        PointF pointF4;
        PointF pointF5;
        PointF pointF6;
        PointF pointF7;
        PointF pointF8;
        PointF pointF9;
        PointF pointF10;
        double dMax3;
        double dMax4;
        float f3 = f * this.mScale;
        float f4 = f2 + this.mRotation;
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(0)), this.mLiveWindowCenterPoint, f3, this.mTransX, this.mTransY, f4);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData2 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(1)), this.mLiveWindowCenterPoint, f3, this.mTransX, this.mTransY, f4);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData3 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(2)), this.mLiveWindowCenterPoint, f3, this.mTransX, this.mTransY, f4);
        RectSelectVideoFragment$$ExternalSyntheticApiModelOutline1.m();
        PointF pointFTransformData4 = transformData(RectSelectVideoFragment$$ExternalSyntheticApiModelOutline0.m(this.mOriginalLiveWindowPointList.get(3)), this.mLiveWindowCenterPoint, f3, this.mTransX, this.mTransY, f4);
        float width = getMBinding().fragmentBaseLiveWindow.getWidth() / 2.0f;
        float height = getMBinding().fragmentBaseLiveWindow.getHeight() / 2.0f;
        PointF pointF11 = this.mSelectRectPointList.get(0);
        if (!isInRect(pointFTransformData, pointFTransformData4, pointFTransformData3, pointFTransformData2, pointF11)) {
            double dCos = Math.cos(Math.toRadians(90.0d - angle(this.mLiveWindowCenterPoint, pointF11, pointFTransformData, pointFTransformData4)));
            PointF pointF12 = this.mLiveWindowCenterPoint;
            d = 90.0d;
            double dLineSpace = lineSpace(pointF12.x, pointF12.y, pointF11.x, pointF11.y);
            dMax = Math.max((dLineSpace * Math.cos(Math.toRadians(90.0d - angle(this.mLiveWindowCenterPoint, pointF11, pointFTransformData, pointFTransformData2)))) / ((double) width), (dCos * dLineSpace) / ((double) height));
            if (Double.isNaN(dMax)) {
            }
            pointF = this.mSelectRectPointList.get(3);
            if (isInRect(pointFTransformData, pointFTransformData4, pointFTransformData3, pointFTransformData2, pointF)) {
                pointF2 = pointFTransformData;
                pointF3 = pointFTransformData4;
                dMax2 = dMax;
            } else {
                double dCos2 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF, pointFTransformData4, pointFTransformData3)));
                PointF pointF13 = this.mLiveWindowCenterPoint;
                double dLineSpace2 = lineSpace(pointF13.x, pointF13.y, pointF.x, pointF.y);
                double d2 = dCos2 * dLineSpace2;
                double dCos3 = dLineSpace2 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF, pointFTransformData4, pointFTransformData)));
                pointF2 = pointFTransformData;
                pointF3 = pointFTransformData4;
                dMax4 = Math.max(dCos3 / ((double) height), d2 / ((double) width));
                if (Double.isNaN(dMax4)) {
                    dMax2 = 1.0d;
                } else {
                    dMax2 = dMax4;
                }
            }
            double dMax5 = Math.max(dMax, dMax2);
            pointF4 = this.mSelectRectPointList.get(2);
            pointF5 = pointF2;
            pointF6 = pointF3;
            if (isInRect(pointF5, pointF6, pointFTransformData3, pointFTransformData2, pointF4)) {
                pointF7 = pointF5;
                pointF8 = pointF6;
            } else {
                double dCos4 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF4, pointFTransformData3, pointFTransformData2)));
                PointF pointF14 = this.mLiveWindowCenterPoint;
                double dLineSpace3 = lineSpace(pointF14.x, pointF14.y, pointF4.x, pointF4.y);
                pointF7 = pointF5;
                pointF8 = pointF6;
                dMax2 = Math.max((dCos4 * dLineSpace3) / ((double) height), (dLineSpace3 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF4, pointFTransformData3, pointF6)))) / ((double) width));
                if (Double.isNaN(dMax2)) {
                    dMax2 = 1.0d;
                }
            }
            double dMax6 = Math.max(dMax5, dMax2);
            pointF9 = this.mSelectRectPointList.get(1);
            pointF10 = pointF7;
            if (isInRect(pointF10, pointF8, pointFTransformData3, pointFTransformData2, pointF9)) {
                dMax3 = dMax2;
            } else {
                double dCos5 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF9, pointFTransformData2, pointFTransformData3)));
                PointF pointF15 = this.mLiveWindowCenterPoint;
                double dLineSpace4 = lineSpace(pointF15.x, pointF15.y, pointF9.x, pointF9.y);
                dMax3 = Math.max((dCos5 * dLineSpace4) / ((double) height), (dLineSpace4 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF9, pointF10, pointFTransformData2)))) / ((double) width));
                if (Double.isNaN(dMax3)) {
                    dMax3 = 1.0d;
                }
            }
            return Math.max(dMax6, dMax3);
        }
        d = 90.0d;
        dMax = 1.0d;
        pointF = this.mSelectRectPointList.get(3);
        if (isInRect(pointFTransformData, pointFTransformData4, pointFTransformData3, pointFTransformData2, pointF)) {
            double dCos6 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF, pointFTransformData4, pointFTransformData3)));
            PointF pointF16 = this.mLiveWindowCenterPoint;
            double dLineSpace5 = lineSpace(pointF16.x, pointF16.y, pointF.x, pointF.y);
            double d3 = dCos6 * dLineSpace5;
            double dCos7 = dLineSpace5 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF, pointFTransformData4, pointFTransformData)));
            pointF2 = pointFTransformData;
            pointF3 = pointFTransformData4;
            dMax4 = Math.max(dCos7 / ((double) height), d3 / ((double) width));
            if (Double.isNaN(dMax4)) {
                dMax2 = 1.0d;
            } else {
                dMax2 = dMax4;
            }
        } else {
            pointF2 = pointFTransformData;
            pointF3 = pointFTransformData4;
            dMax2 = dMax;
        }
        double dMax7 = Math.max(dMax, dMax2);
        pointF4 = this.mSelectRectPointList.get(2);
        pointF5 = pointF2;
        pointF6 = pointF3;
        if (isInRect(pointF5, pointF6, pointFTransformData3, pointFTransformData2, pointF4)) {
            double dCos8 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF4, pointFTransformData3, pointFTransformData2)));
            PointF pointF17 = this.mLiveWindowCenterPoint;
            double dLineSpace6 = lineSpace(pointF17.x, pointF17.y, pointF4.x, pointF4.y);
            pointF7 = pointF5;
            pointF8 = pointF6;
            dMax2 = Math.max((dCos8 * dLineSpace6) / ((double) height), (dLineSpace6 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF4, pointFTransformData3, pointF6)))) / ((double) width));
            if (Double.isNaN(dMax2)) {
                dMax2 = 1.0d;
            }
        } else {
            pointF7 = pointF5;
            pointF8 = pointF6;
        }
        double dMax8 = Math.max(dMax7, dMax2);
        pointF9 = this.mSelectRectPointList.get(1);
        pointF10 = pointF7;
        if (isInRect(pointF10, pointF8, pointFTransformData3, pointFTransformData2, pointF9)) {
            double dCos9 = Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF9, pointFTransformData2, pointFTransformData3)));
            PointF pointF18 = this.mLiveWindowCenterPoint;
            double dLineSpace7 = lineSpace(pointF18.x, pointF18.y, pointF9.x, pointF9.y);
            dMax3 = Math.max((dCos9 * dLineSpace7) / ((double) height), (dLineSpace7 * Math.cos(Math.toRadians(d - angle(this.mLiveWindowCenterPoint, pointF9, pointF10, pointFTransformData2)))) / ((double) width));
            if (Double.isNaN(dMax3)) {
                dMax3 = 1.0d;
            }
        } else {
            dMax3 = dMax2;
        }
        return Math.max(dMax8, dMax3);
    }

    private void convertDataInView(TransformData transformData) {
        if (this.mTransFormData != null) {
            EditorController editorController = EditorController.INSTANCE;
            Point timelineWidthAndHeight = editorController.getTimelineWidthAndHeight();
            MeicamVideoClip videoClipByIndex = editorController.getVideoClipByIndex(0, 0);
            if (videoClipByIndex != null) {
                convertTransFromViewToNormalized(timelineWidthAndHeight.x, timelineWidthAndHeight.y, videoClipByIndex.getFilePath(), getMBinding().rectSelector.getRectSize(), transformData);
            }
        }
    }

    private void convertTransFromViewToNormalized(int i, int i2, String str, float[] fArr, TransformData transformData) {
        int i3;
        int i4;
        float f;
        float f2;
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(str);
        if (aVFileInfo == null) {
            return;
        }
        float transX = transformData.getTransX();
        float transY = transformData.getTransY();
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        if (videoStreamRotation % 2 == 0) {
            i3 = videoStreamDimension.width;
            i4 = videoStreamDimension.height;
        } else {
            i3 = videoStreamDimension.height;
            i4 = videoStreamDimension.width;
        }
        float f3 = (i3 * 1.0f) / i4;
        float f4 = i;
        float f5 = i2;
        if (f3 > (1.0f * f4) / f5) {
            f5 = f4 / f3;
        } else {
            f4 = f5 * f3;
        }
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = f6 / f7;
        if (f8 > f3) {
            f2 = f4 / f8;
            f = f4;
        } else {
            f = f8 * f5;
            f2 = f5;
        }
        transformData.setTransX((float) (((double) ((transX * f) / f6)) / (((double) f4) * 0.5d)));
        transformData.setTransY((float) (((double) (-((transY * f2) / f7))) / (((double) f5) * 0.5d)));
    }

    private RectF getRectEx(float f, float f2, int i, int i2) {
        float f3 = this.mMinLiveWindowScale;
        int i3 = (int) (i * f3);
        int i4 = (int) (i2 * f3);
        RectF rectF = new RectF();
        float f4 = i3;
        float f5 = i4;
        if (f / f2 > (1.0f * f4) / f5) {
            float f6 = f / f4;
            rectF.right = f6;
            rectF.left = -f6;
            float f7 = f2 / (f5 * f6);
            rectF.top = f7;
            rectF.bottom = -f7;
            return rectF;
        }
        float f8 = f2 / f5;
        rectF.top = f8;
        rectF.bottom = -f8;
        float f9 = f / (f4 * f8);
        rectF.right = f9;
        rectF.left = -f9;
        return rectF;
    }

    private float getSuitLiveWindowScale(float[] fArr) {
        int width = getMBinding().fragmentBaseLiveWindow.getWidth();
        int height = getMBinding().fragmentBaseLiveWindow.getHeight();
        float f = fArr[0] / width;
        float f2 = fArr[1] / height;
        return f < f2 ? f2 : f;
    }

    private void getTransFromDataInView() {
        if (this.mTransFormData != null) {
            EditorController editorController = EditorController.INSTANCE;
            Point timelineWidthAndHeight = editorController.getTimelineWidthAndHeight();
            MeicamVideoClip videoClipByIndex = editorController.getVideoClipByIndex(0, 0);
            if (videoClipByIndex != null) {
                parseTransToView(timelineWidthAndHeight.x, timelineWidthAndHeight.y, videoClipByIndex.getFilePath(), getMBinding().rectSelector.getRectSize(), this.mTransFormData);
                TransformData transformData = this.mTransFormData;
                transformData.setScale(transformData.getScale() * this.mMinLiveWindowScale);
            }
        }
    }

    private void initLiveWindowAndRectPointData() {
        int[] iArr = new int[2];
        getMBinding().fragmentBaseLiveWindow.getLocationOnScreen(iArr);
        int width = getMBinding().fragmentBaseLiveWindow.getWidth();
        int height = getMBinding().fragmentBaseLiveWindow.getHeight();
        PointF pointF = this.mLiveWindowCenterPoint;
        int i = iArr[0];
        float f = width / 2.0f;
        pointF.x = i + f;
        int i2 = iArr[1];
        float f2 = height / 2.0f;
        pointF.y = i2 + f2;
        PointF pointF2 = this.mOriginalLiveWindowCenterPoint;
        pointF2.x = i + f;
        pointF2.y = i2 + f2;
        this.mOriginalLiveWindowPointList.add(new PointF(iArr[0], iArr[1]));
        this.mOriginalLiveWindowPointList.add(new PointF(iArr[0], iArr[1] + height));
        this.mOriginalLiveWindowPointList.add(new PointF(iArr[0] + width, iArr[1] + height));
        this.mOriginalLiveWindowPointList.add(new PointF(iArr[0] + width, iArr[1]));
        RectF rect = getMBinding().rectSelector.getRect();
        getMBinding().fragmentBaseParent.getLocationOnScreen(iArr);
        this.mSelectRectPointList.add(new PointF(iArr[0] + rect.left, iArr[1] + rect.top));
        this.mSelectRectPointList.add(new PointF(iArr[0] + rect.left, iArr[1] + rect.bottom));
        this.mSelectRectPointList.add(new PointF(iArr[0] + rect.right, iArr[1] + rect.bottom));
        this.mSelectRectPointList.add(new PointF(iArr[0] + rect.right, iArr[1] + rect.top));
    }

    private void initRectSelectState() {
        getMBinding().rectSelector.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.RectSelectVideoFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                RectSelectVideoFragment.$r8$lambda$NKloe5PD3FQJJbefRReOcAsGaLA(this.f$0);
            }
        });
    }

    public static RectSelectVideoFragment newInstance() {
        RectSelectVideoFragment rectSelectVideoFragment = new RectSelectVideoFragment();
        rectSelectVideoFragment.setArguments(new Bundle());
        return rectSelectVideoFragment;
    }

    private PointF parseTransToView(int i, int i2, String str, float[] fArr, TransformData transformData) {
        int i3;
        int i4;
        float f;
        float f2;
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(str);
        if (aVFileInfo == null) {
            return null;
        }
        float transX = transformData.getTransX();
        float transY = transformData.getTransY();
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        if (videoStreamRotation % 2 == 0) {
            i3 = videoStreamDimension.width;
            i4 = videoStreamDimension.height;
        } else {
            i3 = videoStreamDimension.height;
            i4 = videoStreamDimension.width;
        }
        float f3 = (i3 * 1.0f) / i4;
        float f4 = i;
        float f5 = i2;
        if (f3 > (1.0f * f4) / f5) {
            f5 = f4 / f3;
        } else {
            f4 = f5 * f3;
        }
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = f6 / f7;
        if (f8 > f3) {
            f2 = f4 / f8;
            f = f4;
        } else {
            f = f8 * f5;
            f2 = f5;
        }
        transformData.setTransX((((transX / f) * f6) * f4) / 2.0f);
        transformData.setTransY(((-((transY / f2) * f7)) * f5) / 2.0f);
        return new PointF(f4, f5);
    }

    private void rotateLiveWindow(float f) {
        this.mRotation = f;
        getMBinding().fragmentBaseLiveWindow.setRotation(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scaleLiveWindow(float f) {
        this.mScale = f;
        getMBinding().fragmentBaseLiveWindow.setScaleX(f);
        getMBinding().fragmentBaseLiveWindow.setScaleY(f);
    }

    private void setLiveWindowRatio() {
        final NvsVideoResolution videoResolution;
        EditorController editorController = EditorController.INSTANCE;
        MeicamTimeline nvsTimeline = editorController.getNvsTimeline();
        if (nvsTimeline == null || (videoResolution = nvsTimeline.getVideoResolution()) == null) {
            return;
        }
        if (getMBinding().fragmentBaseParent.getWidth() == 0 && getMBinding().fragmentBaseParent.getHeight() == 0) {
            getMBinding().fragmentBaseParent.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.RectSelectVideoFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    RectSelectVideoFragment.$r8$lambda$TTuWTwo70yRfgpqf_soROZrn3cg(this.f$0, videoResolution);
                }
            });
            return;
        }
        setLiveWindowRatio(videoResolution);
        editorController.seekTimeline();
        onLiveWindowSizeChanged();
    }

    private void transLiveWindow() {
        this.mTransX = this.mTransFormData.getTransX();
        this.mTransY = this.mTransFormData.getTransY();
        this.mRotation = this.mTransFormData.getRotation();
        PointF pointF = this.mLiveWindowCenterPoint;
        float f = pointF.x;
        float f2 = this.mTransX;
        pointF.x = f + f2;
        float f3 = pointF.y;
        float f4 = this.mTransY;
        pointF.y = f3 + f4;
        transLiveWindow(f2, f4);
        getMBinding().fragmentBaseLiveWindow.setTranslationX(this.mTransX);
        getMBinding().fragmentBaseLiveWindow.setTranslationY(this.mTransY);
        scaleLiveWindow(this.mTransFormData.getScale());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transLiveWindow(float f, float f2) {
        getMBinding().fragmentBaseLiveWindow.setTranslationX(f);
        getMBinding().fragmentBaseLiveWindow.setTranslationY(f2);
    }

    private PointF transformData(PointF pointF, float f, float f2) {
        PointF pointF2 = new PointF();
        float[] fArr = {pointF.x, pointF.y};
        Matrix matrix = new Matrix();
        matrix.setTranslate(f, f2);
        matrix.mapPoints(fArr);
        pointF2.x = fArr[0];
        pointF2.y = fArr[1];
        return pointF2;
    }

    private PointF transformData(PointF pointF, PointF pointF2, float f, float f2) {
        float[] fArr = {pointF.x, pointF.y};
        Matrix matrix = new Matrix();
        matrix.setRotate(f2, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        matrix.setScale(f, f, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        pointF.x = Math.round(fArr[0]);
        pointF.y = Math.round(fArr[1]);
        return pointF;
    }

    private PointF transformData(PointF pointF, PointF pointF2, float f, float f2, float f3) {
        PointF pointFTransformData = transformData(pointF, f2, f3);
        float[] fArr = {pointFTransformData.x, pointFTransformData.y};
        Matrix matrix = new Matrix();
        matrix.setScale(f, f, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        pointFTransformData.x = fArr[0];
        pointFTransformData.y = fArr[1];
        return pointFTransformData;
    }

    private PointF transformData(PointF pointF, PointF pointF2, float f, float f2, float f3, float f4) {
        PointF pointFTransformData = transformData(pointF, f2, f3);
        float[] fArr = {pointFTransformData.x, pointFTransformData.y};
        Matrix matrix = new Matrix();
        matrix.setRotate(f4, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        matrix.setScale(f, f, pointF2.x, pointF2.y);
        matrix.mapPoints(fArr);
        pointFTransformData.x = fArr[0];
        pointFTransformData.y = fArr[1];
        return pointFTransformData;
    }

    private RectF updateRegionData() {
        float[] rectSize = getMBinding().rectSelector.getRectSize();
        return getRectEx(rectSize[0], rectSize[1], getMBinding().fragmentBaseLiveWindow.getWidth(), getMBinding().fragmentBaseLiveWindow.getHeight());
    }

    public float getCross(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF2.x;
        float f2 = pointF.x;
        float f3 = pointF3.y;
        float f4 = pointF.y;
        return ((f - f2) * (f3 - f4)) - ((pointF3.x - f2) * (pointF2.y - f4));
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public TransformData getTransFromDataInFile() {
        TransformData transformData = this.mTransFormData;
        if (transformData == null) {
            return null;
        }
        transformData.setTransX(this.mTransX);
        this.mTransFormData.setTransY(this.mTransY);
        this.mTransFormData.setRegion(updateRegionData());
        this.mTransFormData.setScale(this.mScale / this.mMinLiveWindowScale);
        this.mTransFormData.setRectSize(getMBinding().rectSelector.getRectSize());
        this.mTransFormData.setRotation(-this.mRotation);
        convertDataInView(this.mTransFormData);
        return this.mTransFormData;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment
    public void initData() {
        super.initData();
        VideoFragmentListenerWithClick videoFragmentListenerWithClick = this.mVideoFragmentListener;
        if (videoFragmentListenerWithClick != null) {
            videoFragmentListenerWithClick.connectTimelineWithLiveWindow();
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment
    public void initView(Bundle bundle) {
        getMBinding().fragmentBaseLiveWindow.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.RectSelectVideoFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RectSelectVideoFragment.m2416$r8$lambda$B1E9AFkJURrti38OchlbKSOmpY(this.f$0, view);
            }
        });
        EditorController.INSTANCE.connectTimelineWithLiveWindow(getMBinding().fragmentBaseLiveWindow);
        setLiveWindowRatio();
        if (this.mIsShowRectSelectView) {
            getMBinding().rectSelector.setVisibility(0);
            getMBinding().rectSelector.setRatio(this.mRectRatio);
            getMBinding().rectSelector.setEventListener(new RectSelectView.EventListener() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.RectSelectVideoFragment.2
                @Override // com.disney.wdpro.mstemplate.view.RectSelectView.EventListener
                public void onActionDown() {
                    RectSelectVideoFragment rectSelectVideoFragment = RectSelectVideoFragment.this;
                    EditorController editorController = EditorController.INSTANCE;
                    rectSelectVideoFragment.isPlaying = editorController.isPlaying();
                    editorController.stop(4);
                }

                @Override // com.disney.wdpro.mstemplate.view.RectSelectView.EventListener
                public void onActionMove(float f, float f2) {
                    if (RectSelectVideoFragment.this.canTrans(f, 0.0f, 1.0f, 0.0f)) {
                        RectSelectVideoFragment.this.mTransX += f;
                        RectSelectVideoFragment.this.mLiveWindowCenterPoint.x += f;
                    }
                    if (RectSelectVideoFragment.this.canTrans(0.0f, f2, 1.0f, 0.0f)) {
                        RectSelectVideoFragment.this.mTransY += f2;
                        RectSelectVideoFragment.this.mLiveWindowCenterPoint.y += f2;
                    }
                    RectSelectVideoFragment rectSelectVideoFragment = RectSelectVideoFragment.this;
                    rectSelectVideoFragment.transLiveWindow(rectSelectVideoFragment.mTransX, RectSelectVideoFragment.this.mTransY);
                }

                @Override // com.disney.wdpro.mstemplate.view.RectSelectView.EventListener
                public void onActionUp() {
                }

                @Override // com.disney.wdpro.mstemplate.view.RectSelectView.EventListener
                public void onClick() {
                    if (RectSelectVideoFragment.this.isPlaying) {
                        EditorController.INSTANCE.stop(4);
                    }
                }

                @Override // com.disney.wdpro.mstemplate.view.RectSelectView.EventListener
                public void onScaleAndRotate(float f, float f2) {
                    if (f >= 1.0f || RectSelectVideoFragment.this.canTrans(0.0f, 0.0f, 1.0f, -0.0f)) {
                        float unused = RectSelectVideoFragment.this.mRotation;
                        double dComputeScale = RectSelectVideoFragment.this.computeScale(f, -0.0f);
                        float f3 = RectSelectVideoFragment.this.mScale * f;
                        if (f3 < dComputeScale && dComputeScale > 1.0d) {
                            f3 = (float) dComputeScale;
                        }
                        if (dComputeScale == 1.0d || f >= 1.0f) {
                            if (f3 < RectSelectVideoFragment.this.mMinLiveWindowScale) {
                                f3 = RectSelectVideoFragment.this.mMinLiveWindowScale;
                            }
                            float f4 = RectSelectVideoFragment.this.mMinLiveWindowScale * RectSelectVideoFragment.MAX_SCALE_FACTOR;
                            if (f3 > f4) {
                                f3 = f4;
                            }
                            RectSelectVideoFragment.this.scaleLiveWindow(f3);
                        }
                    }
                }
            });
        }
    }

    public boolean isInRect(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        return getCross(pointF, pointF2, pointF5) * getCross(pointF3, pointF4, pointF5) >= 0.0f && getCross(pointF2, pointF3, pointF5) * getCross(pointF4, pointF, pointF5) >= 0.0f;
    }

    public float lineSpace(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EngineCallbackManager engineCallbackManager = EngineCallbackManager.INSTANCE;
        EngineCallbackObserver engineCallbackObserver = new EngineCallbackObserver() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.RectSelectVideoFragment.1
            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public boolean isActive() {
                return RectSelectVideoFragment.this.isVisible() && RectSelectVideoFragment.this.getActivity() != null && RectSelectVideoFragment.this.getActivity().equals(VideoTemplateManager.INSTANCE.currentActivity());
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackEOF(NvsTimeline nvsTimeline) {
                if (RectSelectVideoFragment.this.mVideoFragmentListener != null) {
                    RectSelectVideoFragment.this.mVideoFragmentListener.playBackEOF(nvsTimeline);
                }
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackStopped(NvsTimeline nvsTimeline) {
                if (RectSelectVideoFragment.this.mVideoFragmentListener != null) {
                    RectSelectVideoFragment.this.mVideoFragmentListener.playStopped(nvsTimeline);
                }
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
                if (RectSelectVideoFragment.this.mVideoFragmentListener != null) {
                    RectSelectVideoFragment.this.mVideoFragmentListener.playbackTimelinePosition(nvsTimeline, j);
                }
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
                if (RectSelectVideoFragment.this.mVideoFragmentListener != null) {
                    RectSelectVideoFragment.this.mVideoFragmentListener.onSeekingTimelinePosition(nvsTimeline, j);
                }
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onStreamingEngineStateChanged(int i) {
                EditorController.INSTANCE.isPlaying();
                if (RectSelectVideoFragment.this.mVideoFragmentListener != null) {
                    RectSelectVideoFragment.this.mVideoFragmentListener.streamingEngineStateChanged(i);
                }
            }
        };
        this.mCallbackObserver = engineCallbackObserver;
        engineCallbackManager.registerCallbackObserver(engineCallbackObserver);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EngineCallbackObserver engineCallbackObserver = this.mCallbackObserver;
        if (engineCallbackObserver != null) {
            EngineCallbackManager.INSTANCE.unregisterCallbackObserver(engineCallbackObserver);
            this.mCallbackObserver = null;
        }
        super.onDestroy();
    }

    protected void onLiveWindowSizeChanged() {
        if (this.mIsShowRectSelectView) {
            initRectSelectState();
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        EditorController.INSTANCE.stop(4);
    }

    public void setLiveWindowRatio(NvsVideoResolution nvsVideoResolution) {
        ViewGroup.LayoutParams layoutParams = getMBinding().fragmentBaseLiveWindow.getLayoutParams();
        float width = getMBinding().fragmentBaseParent.getWidth();
        float height = getMBinding().fragmentBaseParent.getHeight();
        float f = (width * 1.0f) / height;
        float f2 = (nvsVideoResolution.imageWidth * 1.0f) / nvsVideoResolution.imageHeight;
        if (f2 > f) {
            layoutParams.height = (int) (width / f2);
        } else {
            layoutParams.width = (int) (height * f2);
        }
        getMBinding().fragmentBaseLiveWindow.setLayoutParams(layoutParams);
    }

    public void setVideoFragmentListener(VideoFragmentListenerWithClick videoFragmentListenerWithClick) {
        this.mVideoFragmentListener = videoFragmentListenerWithClick;
    }

    public void showRectSelectView(float f, TransformData transformData) {
        this.mIsShowRectSelectView = true;
        this.mRectRatio = f;
        this.mTransFormData = transformData;
    }
}
