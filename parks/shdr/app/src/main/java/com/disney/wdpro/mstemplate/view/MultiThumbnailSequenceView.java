package com.disney.wdpro.mstemplate.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsIconGenerator;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MultiThumbnailSequenceView extends HorizontalScrollView implements NvsIconGenerator.IconCallback {
    public static final int THUMBNAIL_IMAGE_FILLMODE_ASPECTCROP = 1;
    public static final int THUMBNAIL_IMAGE_FILLMODE_STRETCH = 0;
    private static final int THUMBNAIL_SEQUENCE_FLAGS_CACHED_KEYFRAME_ONLY = 1;
    private static final int THUMBNAIL_SEQUENCE_FLAGS_CACHED_KEYFRAME_ONLY_VALID = 2;
    private boolean isShowStroke;
    private boolean mIsTriming;
    private int mSimulatedScrollX;
    private int mSimulatedWidth;
    protected ContentView m_contentView;
    private int m_contentWidth;
    private ArrayList<ThumbnailSequenceDesc> m_descArray;
    private int m_endPadding;
    private NvsIconGenerator m_iconGenerator;
    private int m_maxThumbnailWidth;
    private long m_maxTimelinePosToScroll;
    private double m_pixelPerMicrosecond;
    Bitmap m_placeholderBitmap;
    private OnScrollChangeListener m_scrollChangeListener;
    private boolean m_scrollEnabled;
    private int m_startPadding;
    private float m_thumbnailAspectRatio;
    private int m_thumbnailImageFillMode;
    private TreeMap<ThumbnailId, Thumbnail> m_thumbnailMap;
    private ArrayList<ThumbnailSequence> m_thumbnailSequenceArray;
    private TreeMap<Integer, ThumbnailSequence> m_thumbnailSequenceMap;
    private boolean m_updatingThumbnail;

    private static class ClipImageView extends AppCompatImageView {
        private int m_clipWidth;

        ClipImageView(Context context, int i) {
            super(context);
            this.m_clipWidth = i;
        }

        @Override // android.widget.ImageView, android.view.View
        protected void onDraw(Canvas canvas) {
            canvas.clipRect(new Rect(0, 0, this.m_clipWidth, getHeight()));
            super.onDraw(canvas);
        }
    }

    private class ContentView extends ViewGroup {
        private Paint borderPaint;

        public ContentView(Context context) {
            super(context);
            if (MultiThumbnailSequenceView.this.isShowStroke) {
                Paint paint = new Paint();
                this.borderPaint = paint;
                paint.setColor(getResources().getColor(R.color.color_E8E8EC, null));
                this.borderPaint.setStrokeWidth(ExtendedKt.dpToPx(1.5f));
                this.borderPaint.setStyle(Paint.Style.STROKE);
                this.borderPaint.setAntiAlias(true);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            super.dispatchDraw(canvas);
            if (this.borderPaint == null && MultiThumbnailSequenceView.this.isShowStroke) {
                Paint paint = new Paint();
                this.borderPaint = paint;
                paint.setColor(getResources().getColor(R.color.color_E8E8EC, null));
                this.borderPaint.setStrokeWidth(ExtendedKt.dpToPx(1.5f));
                this.borderPaint.setStyle(Paint.Style.STROKE);
                this.borderPaint.setAntiAlias(true);
            }
            if (MultiThumbnailSequenceView.this.m_thumbnailSequenceArray == null || MultiThumbnailSequenceView.this.m_thumbnailSequenceArray.isEmpty() || !MultiThumbnailSequenceView.this.isShowStroke) {
                return;
            }
            int iMax = Integer.MIN_VALUE;
            int iMin = Integer.MAX_VALUE;
            for (ThumbnailSequence thumbnailSequence : MultiThumbnailSequenceView.this.m_thumbnailSequenceArray) {
                iMin = Math.min(iMin, (MultiThumbnailSequenceView.this.m_contentWidth - thumbnailSequence.m_width) - thumbnailSequence.m_x);
                iMax = Math.max(iMax, thumbnailSequence.m_x + thumbnailSequence.m_width);
            }
            if (iMin == Integer.MAX_VALUE || iMax == Integer.MIN_VALUE) {
                return;
            }
            int height = getHeight();
            float strokeWidth = this.borderPaint.getStrokeWidth() / 2.0f;
            float f = iMin;
            float f2 = iMax;
            canvas.drawLine(f, strokeWidth, f2, strokeWidth, this.borderPaint);
            float f3 = height;
            float f4 = f3 - strokeWidth;
            canvas.drawLine(f, f4, f2, f4, this.borderPaint);
            float f5 = f + strokeWidth;
            canvas.drawLine(f5, 0.0f, f5, f3, this.borderPaint);
            float f6 = f2 - strokeWidth;
            canvas.drawLine(f6, 0.0f, f6, f3, this.borderPaint);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            MultiThumbnailSequenceView.this.updateThumbnails();
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            int i3 = MultiThumbnailSequenceView.this.m_contentWidth;
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
                size = MultiThumbnailSequenceView.this.getHeight();
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(i3, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(size, getSuggestedMinimumHeight()), i2, 0));
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            if (i2 != i4) {
                MultiThumbnailSequenceView.this.requestUpdateThumbnailSequenceGeometry();
            }
            super.onSizeChanged(i, i2, i3, i4);
        }

        @Override // android.view.ViewGroup
        public boolean shouldDelayChildPressedState() {
            return false;
        }
    }

    public interface OnScrollChangeListener {
        void onScrollChanged(MultiThumbnailSequenceView multiThumbnailSequenceView, int i, int i2);
    }

    public static class ThumbNailInfo {
        public String extension;
        public long interval;
        public boolean isImage;
        public String urlPrefix;

        public ThumbNailInfo(String str, long j, String str2, boolean z) {
            this.urlPrefix = str;
            this.interval = j;
            this.extension = str2;
            this.isImage = z;
        }
    }

    private static class Thumbnail {
        ImageView m_imageView;
        ThumbnailSequence m_owner;
        long m_timestamp = 0;
        long m_iconTaskId = 0;
        boolean m_imageViewUpToDate = false;
        boolean m_touched = false;
    }

    private static class ThumbnailId implements Comparable<ThumbnailId> {
        public int m_seqIndex;
        public long m_timestamp;

        public ThumbnailId(int i, long j) {
            this.m_seqIndex = i;
            this.m_timestamp = j;
        }

        @Override // java.lang.Comparable
        public int compareTo(ThumbnailId thumbnailId) {
            int i = this.m_seqIndex;
            int i2 = thumbnailId.m_seqIndex;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            long j = this.m_timestamp;
            long j2 = thumbnailId.m_timestamp;
            if (j < j2) {
                return -1;
            }
            return j > j2 ? 1 : 0;
        }
    }

    private static class ThumbnailSequence {
        String m_mediaFilePath;
        ThumbNailInfo m_thumbNailInfo;
        int m_index = 0;
        long m_inPoint = 0;
        long m_outPoint = 0;
        long m_trimIn = 0;
        long m_trimDuration = 1;
        boolean m_stillImageHint = false;
        boolean m_onlyDecodeKeyFrame = false;
        public float m_thumbnailAspectRatio = 0.0f;
        int m_flags = 0;
        int m_x = 0;
        int m_width = 0;
        int m_thumbnailWidth = 0;

        public long calcTimestampFromX(int i) {
            return this.m_trimIn + ((long) (((Math.floor(i - this.m_x) / ((double) this.m_width)) * this.m_trimDuration) + 0.5d));
        }

        public long calcTimestampFromX(int i, long j) {
            return ((long) ((this.m_trimIn + ((long) (((((double) (i - this.m_x)) / ((double) this.m_width)) * this.m_trimDuration) + 0.5d))) / j)) * j;
        }
    }

    public static class ThumbnailSequenceDesc {
        public String mediaFilePath;
        public ThumbNailInfo thumbNailInfo;
        public long inPoint = 0;
        public long outPoint = 4000000;
        public long trimIn = 0;
        public long trimOut = 4000000;
        public boolean stillImageHint = false;
        public boolean onlyDecodeKeyFrame = false;
        public float thumbnailAspectRatio = 0.0f;
    }

    public MultiThumbnailSequenceView(Context context) {
        super(context);
        this.m_iconGenerator = null;
        this.m_scrollEnabled = true;
        this.isShowStroke = false;
        this.mIsTriming = false;
        this.m_thumbnailAspectRatio = 1.0f;
        this.m_pixelPerMicrosecond = 7.2E-5d;
        this.m_startPadding = 0;
        this.m_endPadding = 0;
        this.m_thumbnailImageFillMode = 0;
        this.m_maxTimelinePosToScroll = 0L;
        this.m_thumbnailSequenceArray = new ArrayList<>();
        this.m_thumbnailSequenceMap = new TreeMap<>();
        this.m_contentWidth = 0;
        this.m_thumbnailMap = new TreeMap<>();
        this.m_maxThumbnailWidth = 0;
        this.m_updatingThumbnail = false;
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    public MultiThumbnailSequenceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_iconGenerator = null;
        this.m_scrollEnabled = true;
        this.isShowStroke = false;
        this.mIsTriming = false;
        this.m_thumbnailAspectRatio = 1.0f;
        this.m_pixelPerMicrosecond = 7.2E-5d;
        this.m_startPadding = 0;
        this.m_endPadding = 0;
        this.m_thumbnailImageFillMode = 0;
        this.m_maxTimelinePosToScroll = 0L;
        this.m_thumbnailSequenceArray = new ArrayList<>();
        this.m_thumbnailSequenceMap = new TreeMap<>();
        this.m_contentWidth = 0;
        this.m_thumbnailMap = new TreeMap<>();
        this.m_maxThumbnailWidth = 0;
        this.m_updatingThumbnail = false;
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    public MultiThumbnailSequenceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m_iconGenerator = null;
        this.m_scrollEnabled = true;
        this.isShowStroke = false;
        this.mIsTriming = false;
        this.m_thumbnailAspectRatio = 1.0f;
        this.m_pixelPerMicrosecond = 7.2E-5d;
        this.m_startPadding = 0;
        this.m_endPadding = 0;
        this.m_thumbnailImageFillMode = 0;
        this.m_maxTimelinePosToScroll = 0L;
        this.m_thumbnailSequenceArray = new ArrayList<>();
        this.m_thumbnailSequenceMap = new TreeMap<>();
        this.m_contentWidth = 0;
        this.m_thumbnailMap = new TreeMap<>();
        this.m_maxThumbnailWidth = 0;
        this.m_updatingThumbnail = false;
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    public MultiThumbnailSequenceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m_iconGenerator = null;
        this.m_scrollEnabled = true;
        this.isShowStroke = false;
        this.mIsTriming = false;
        this.m_thumbnailAspectRatio = 1.0f;
        this.m_pixelPerMicrosecond = 7.2E-5d;
        this.m_startPadding = 0;
        this.m_endPadding = 0;
        this.m_thumbnailImageFillMode = 0;
        this.m_maxTimelinePosToScroll = 0L;
        this.m_thumbnailSequenceArray = new ArrayList<>();
        this.m_thumbnailSequenceMap = new TreeMap<>();
        this.m_contentWidth = 0;
        this.m_thumbnailMap = new TreeMap<>();
        this.m_maxThumbnailWidth = 0;
        this.m_updatingThumbnail = false;
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    private void cancelIconTask() {
        NvsIconGenerator nvsIconGenerator = this.m_iconGenerator;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0L);
        }
    }

    private void clearThumbnailSequences() {
        cancelIconTask();
        clearThumbnails();
        this.m_thumbnailSequenceArray.clear();
        this.m_thumbnailSequenceMap.clear();
        this.m_contentWidth = 0;
    }

    private void clearThumbnails() {
        Iterator<Map.Entry<ThumbnailId, Thumbnail>> it = this.m_thumbnailMap.entrySet().iterator();
        while (it.hasNext()) {
            this.m_contentView.removeView(it.next().getValue().m_imageView);
        }
        this.m_thumbnailMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestUpdateThumbnailSequenceGeometry() {
        new Handler().post(new Runnable() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MultiThumbnailSequenceView.this.updateThumbnailSequenceGeometry();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private boolean setBitmapToThumbnail(Bitmap bitmap, Thumbnail thumbnail) {
        ImageView imageView;
        if (bitmap == null || (imageView = thumbnail.m_imageView) == null) {
            return false;
        }
        imageView.setImageBitmap(bitmap);
        return true;
    }

    private boolean shouldDecodecKeyFrameOnly(String str, long j) {
        NvsAVFileInfo aVFileInfo;
        NvsRational videoStreamFrameRate;
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        if (nvsStreamingContext == null || (aVFileInfo = nvsStreamingContext.getAVFileInfo(str)) == null || aVFileInfo.getVideoStreamCount() < 1 || (videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0)) == null || videoStreamFrameRate.den <= 0 || videoStreamFrameRate.num <= 0 || aVFileInfo.getVideoStreamDuration(0) < j) {
            return false;
        }
        int iDetectVideoFileKeyframeInterval = nvsStreamingContext.detectVideoFileKeyframeInterval(str);
        if (iDetectVideoFileKeyframeInterval == 0) {
            iDetectVideoFileKeyframeInterval = 30;
        } else if (iDetectVideoFileKeyframeInterval == 1) {
            return false;
        }
        int i = (int) (((double) iDetectVideoFileKeyframeInterval) * (((double) videoStreamFrameRate.den) / ((double) videoStreamFrameRate.num)) * 1000000.0d);
        if (iDetectVideoFileKeyframeInterval <= 30) {
            if (j > ((double) i) * 0.9d) {
                return true;
            }
        } else if (iDetectVideoFileKeyframeInterval <= 60) {
            if (j > ((double) i) * 0.8d) {
                return true;
            }
        } else if (iDetectVideoFileKeyframeInterval <= 100) {
            if (j > ((double) i) * 0.7d) {
                return true;
            }
        } else if (iDetectVideoFileKeyframeInterval <= 150) {
            if (j > ((double) i) * 0.5d) {
                return true;
            }
        } else if (iDetectVideoFileKeyframeInterval <= 250) {
            if (j > ((double) i) * 0.3d) {
                return true;
            }
        } else if (j > ((double) i) * 0.2d) {
            return true;
        }
        return false;
    }

    private void updateKeyframeOnlyModeForThumbnailSequence(ThumbnailSequence thumbnailSequence) {
        int i = thumbnailSequence.m_flags;
        if ((i & 2) != 0) {
            return;
        }
        if (thumbnailSequence.m_onlyDecodeKeyFrame) {
            thumbnailSequence.m_flags = i | 3;
            return;
        }
        if (shouldDecodecKeyFrameOnly(thumbnailSequence.m_mediaFilePath, Math.max((long) ((((double) thumbnailSequence.m_thumbnailWidth) / this.m_pixelPerMicrosecond) + 0.5d), 1L))) {
            thumbnailSequence.m_flags |= 1;
        } else {
            thumbnailSequence.m_flags &= -2;
        }
        thumbnailSequence.m_flags |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOne(Bitmap bitmap, long j) {
        Iterator<Map.Entry<ThumbnailId, Thumbnail>> it = this.m_thumbnailMap.entrySet().iterator();
        while (it.hasNext()) {
            Thumbnail value = it.next().getValue();
            if (value.m_iconTaskId == j) {
                setBitmapToThumbnail(bitmap, value);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateThumbnailSequenceGeometry() {
        int iMax;
        cancelIconTask();
        clearThumbnails();
        int height = getHeight();
        if (height == 0) {
            return;
        }
        this.m_thumbnailSequenceMap.clear();
        int i = this.m_startPadding;
        this.m_maxThumbnailWidth = 0;
        for (ThumbnailSequence thumbnailSequence : this.m_thumbnailSequenceArray) {
            thumbnailSequence.m_flags &= -3;
            int iFloor = ((int) Math.floor((thumbnailSequence.m_inPoint * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding;
            int iFloor2 = ((int) Math.floor((thumbnailSequence.m_outPoint * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding;
            if (iFloor2 > iFloor) {
                thumbnailSequence.m_x = iFloor;
                thumbnailSequence.m_width = iFloor2 - iFloor;
                float f = thumbnailSequence.m_thumbnailAspectRatio;
                if (f <= 0.0f) {
                    f = this.m_thumbnailAspectRatio;
                }
                int iFloor3 = (int) Math.floor(((double) (height * f)) + 0.5d);
                thumbnailSequence.m_thumbnailWidth = iFloor3;
                int iMax2 = Math.max(iFloor3, 1);
                thumbnailSequence.m_thumbnailWidth = iMax2;
                this.m_maxThumbnailWidth = Math.max(iMax2, this.m_maxThumbnailWidth);
                this.m_thumbnailSequenceMap.put(Integer.valueOf(iFloor), thumbnailSequence);
                i = iFloor2;
            }
        }
        long j = this.m_maxTimelinePosToScroll;
        if (j <= 0) {
            i += this.m_endPadding;
        } else {
            int iFloor4 = (int) Math.floor(((double) this.m_startPadding) + (j * this.m_pixelPerMicrosecond) + 0.5d);
            if (iFloor4 < i) {
                i = iFloor4;
            }
        }
        this.m_contentWidth = i;
        this.m_contentView.requestLayout();
        if (getWidth() + getScrollX() <= this.m_contentWidth || (iMax = Math.max(getScrollX() - ((getWidth() + getScrollX()) - this.m_contentWidth), 0)) == getScrollX()) {
            return;
        }
        scrollTo(iMax, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateThumbnails() {
        int scrollX;
        boolean z;
        long j;
        long j2;
        Drawable drawable;
        Bitmap bitmap;
        int i;
        long j3;
        ThumbnailSequence thumbnailSequence;
        boolean z2;
        if (this.m_iconGenerator == null) {
            return;
        }
        if (this.m_thumbnailSequenceMap.isEmpty()) {
            clearThumbnails();
            return;
        }
        int i2 = this.m_maxThumbnailWidth;
        int width = this.mSimulatedWidth;
        if (width > 0) {
            scrollX = this.mSimulatedScrollX;
        } else {
            width = getWidth();
            scrollX = getScrollX();
        }
        int iMax = Math.max(scrollX - i2, this.m_startPadding);
        int i3 = width + iMax + i2;
        if (i3 <= iMax) {
            clearThumbnails();
            return;
        }
        Integer numFloorKey = this.m_thumbnailSequenceMap.floorKey(Integer.valueOf(iMax));
        if (numFloorKey == null) {
            numFloorKey = this.m_thumbnailSequenceMap.firstKey();
        }
        Iterator<Map.Entry<Integer, ThumbnailSequence>> it = this.m_thumbnailSequenceMap.tailMap(numFloorKey).entrySet().iterator();
        loop0: while (true) {
            boolean z3 = true;
            if (it.hasNext()) {
                ThumbnailSequence value = it.next().getValue();
                int i4 = value.m_x;
                if (value.m_width + i4 >= iMax) {
                    if (i4 < i3) {
                        value.m_thumbnailWidth = Math.max(value.m_thumbnailWidth, 1);
                        int iMax2 = Math.max(value.m_width, 1);
                        value.m_width = iMax2;
                        int i5 = value.m_x;
                        if (i5 < iMax) {
                            int i6 = value.m_thumbnailWidth;
                            i = (((iMax - i5) / i6) * i6) + i5;
                        } else {
                            i = i5;
                        }
                        int i7 = i5 + iMax2;
                        double dMax = Math.max(divide(iMax2, value.m_trimDuration, 10), 1.0d);
                        int i8 = (int) (((double) value.m_thumbnailWidth) / dMax);
                        if (this.mIsTriming) {
                            long j4 = i8;
                            j = 0;
                            j3 = (long) ((j4 - (value.m_trimIn % j4)) * dMax);
                        } else {
                            j = 0;
                            j3 = 0;
                        }
                        while (i < i7) {
                            if (i >= i3) {
                                z = z3;
                                break loop0;
                            }
                            int i9 = value.m_thumbnailWidth;
                            long jCalcTimestampFromX = value.calcTimestampFromX(i);
                            if (j3 > j) {
                                thumbnailSequence = value;
                                long jCalcTimestampFromX2 = thumbnailSequence.calcTimestampFromX((int) (((long) i) - (((long) i9) - j3)));
                                jCalcTimestampFromX = jCalcTimestampFromX2 < j ? j : jCalcTimestampFromX2;
                                i9 = (int) j3;
                            } else {
                                thumbnailSequence = value;
                            }
                            long j5 = jCalcTimestampFromX;
                            double d = dMax;
                            long j6 = j3;
                            long j7 = i8;
                            int i10 = i8;
                            long j8 = thumbnailSequence.m_outPoint;
                            long j9 = thumbnailSequence.m_inPoint;
                            if (j7 > j8 - j9) {
                                i9 = (int) ((j8 - j9) * d);
                            }
                            if (i + i9 > i7) {
                                i9 = i7 - i;
                            }
                            ThumbnailId thumbnailId = new ThumbnailId(thumbnailSequence.m_index, j5);
                            Thumbnail thumbnail = this.m_thumbnailMap.get(thumbnailId);
                            if (thumbnail == null) {
                                Thumbnail thumbnail2 = new Thumbnail();
                                thumbnail2.m_owner = thumbnailSequence;
                                thumbnail2.m_timestamp = j5;
                                thumbnail2.m_imageViewUpToDate = false;
                                thumbnail2.m_touched = true;
                                this.m_thumbnailMap.put(thumbnailId, thumbnail2);
                                if (i9 == thumbnailSequence.m_thumbnailWidth) {
                                    thumbnail2.m_imageView = new ImageView(getContext());
                                } else {
                                    thumbnail2.m_imageView = new ClipImageView(getContext(), i9);
                                }
                                int i11 = this.m_thumbnailImageFillMode;
                                if (i11 == 0) {
                                    thumbnail2.m_imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                                } else if (i11 == 1) {
                                    thumbnail2.m_imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                }
                                this.m_contentView.addView(thumbnail2.m_imageView);
                                thumbnail2.m_imageView.layout(i, 0, thumbnailSequence.m_thumbnailWidth + i, this.m_contentView.getHeight());
                                z2 = true;
                            } else {
                                z2 = true;
                                thumbnail.m_touched = true;
                            }
                            j3 = j3 > j ? -1L : j6;
                            i += i9;
                            i8 = i10;
                            value = thumbnailSequence;
                            z3 = z2;
                            dMax = d;
                        }
                    }
                }
            }
            z = true;
            j = 0;
            break;
        }
        this.m_updatingThumbnail = z;
        TreeMap treeMap = new TreeMap();
        Iterator<Map.Entry<ThumbnailId, Thumbnail>> it2 = this.m_thumbnailMap.entrySet().iterator();
        boolean z4 = false;
        while (it2.hasNext()) {
            Map.Entry<ThumbnailId, Thumbnail> next = it2.next();
            Thumbnail value2 = next.getValue();
            ImageView imageView = value2.m_imageView;
            if (imageView != null && (drawable = imageView.getDrawable()) != null && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                this.m_placeholderBitmap = bitmap;
            }
            if (value2.m_touched) {
                value2.m_touched = false;
                if (value2.m_imageViewUpToDate) {
                    treeMap.put(next.getKey(), ((BitmapDrawable) value2.m_imageView.getDrawable()).getBitmap());
                    j2 = j;
                } else {
                    ThumbnailSequence thumbnailSequence2 = value2.m_owner;
                    long j10 = thumbnailSequence2.m_stillImageHint ? j : value2.m_timestamp;
                    updateKeyframeOnlyModeForThumbnailSequence(thumbnailSequence2);
                    ThumbnailSequence thumbnailSequence3 = value2.m_owner;
                    int i12 = (thumbnailSequence3.m_flags & 1) != 0 ? 1 : 0;
                    ThumbNailInfo thumbNailInfo = thumbnailSequence3.m_thumbNailInfo;
                    if (thumbNailInfo != null) {
                        long jMax = Math.max(thumbNailInfo.interval, 1L);
                        thumbNailInfo.interval = jMax;
                        Glide.with(getContext()).load(thumbNailInfo.urlPrefix + Constants.STRIP_LINE + String.format("%07d", Long.valueOf(thumbNailInfo.interval * ((long) (thumbNailInfo.isImage ? 0 : (int) ((j10 / jMax) / 1000))))) + "." + thumbNailInfo.extension).into(value2.m_imageView);
                        value2.m_imageViewUpToDate = true;
                    } else {
                        Bitmap iconFromCache = this.m_iconGenerator.getIconFromCache(thumbnailSequence3.m_mediaFilePath, j10, i12);
                        if (iconFromCache != null) {
                            treeMap.put(next.getKey(), iconFromCache);
                            if (setBitmapToThumbnail(iconFromCache, value2)) {
                                value2.m_imageViewUpToDate = true;
                                j2 = j;
                                value2.m_iconTaskId = j2;
                            }
                        } else {
                            j2 = j;
                            value2.m_iconTaskId = this.m_iconGenerator.getIcon(value2.m_owner.m_mediaFilePath, j10, i12);
                            z4 = true;
                        }
                    }
                    j2 = j;
                }
                j = j2;
            } else {
                long j11 = value2.m_iconTaskId;
                if (j11 != j) {
                    this.m_iconGenerator.cancelTask(j11);
                }
                this.m_contentView.removeView(value2.m_imageView);
                it2.remove();
            }
        }
        this.m_updatingThumbnail = false;
        if (z4) {
            if (treeMap.isEmpty()) {
                if (this.m_placeholderBitmap != null) {
                    Iterator<Map.Entry<ThumbnailId, Thumbnail>> it3 = this.m_thumbnailMap.entrySet().iterator();
                    while (it3.hasNext()) {
                        Thumbnail value3 = it3.next().getValue();
                        if (!value3.m_imageViewUpToDate) {
                            setBitmapToThumbnail(this.m_placeholderBitmap, value3);
                        }
                    }
                    return;
                }
                return;
            }
            for (Map.Entry<ThumbnailId, Thumbnail> entry : this.m_thumbnailMap.entrySet()) {
                Thumbnail value4 = entry.getValue();
                if (!value4.m_imageViewUpToDate) {
                    Map.Entry entryCeilingEntry = treeMap.ceilingEntry(entry.getKey());
                    if (entryCeilingEntry != null) {
                        setBitmapToThumbnail((Bitmap) entryCeilingEntry.getValue(), value4);
                    } else {
                        setBitmapToThumbnail((Bitmap) treeMap.lastEntry().getValue(), value4);
                    }
                }
            }
        }
    }

    protected ContentView createContentView(Context context) {
        return new ContentView(context);
    }

    public double divide(double d, double d2, int i) {
        if (i <= 0) {
            i = 1;
        }
        if (d2 <= TangramUtils.DEFAULT_ZERO_MARGIN) {
            d2 = 1.0d;
        }
        try {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 4).doubleValue();
        } catch (Exception e) {
            ExceptionHandler.normal(e);
            return d;
        }
    }

    public int getEndPadding() {
        return this.m_endPadding;
    }

    public long getMaxTimelinePosToScroll() {
        return this.m_maxTimelinePosToScroll;
    }

    public OnScrollChangeListener getOnScrollChangeListenser() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_scrollChangeListener;
    }

    public double getPixelPerMicrosecond() {
        return this.m_pixelPerMicrosecond;
    }

    public boolean getScrollEnabled() {
        return this.m_scrollEnabled;
    }

    public int getSimulatedScrollX() {
        return this.mSimulatedScrollX;
    }

    public int getStartPadding() {
        return this.m_startPadding;
    }

    public float getThumbnailAspectRatio() {
        return this.m_thumbnailAspectRatio;
    }

    public int getThumbnailImageFillMode() {
        return this.m_thumbnailImageFillMode;
    }

    public ArrayList<ThumbnailSequenceDesc> getThumbnailSequenceDescArray() {
        return this.m_descArray;
    }

    protected void init(Context context) {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        ContentView contentViewCreateContentView = createContentView(context);
        this.m_contentView = contentViewCreateContentView;
        addView(contentViewCreateContentView, new FrameLayout.LayoutParams(-2, -1));
    }

    public boolean isIsTriming() {
        return this.mIsTriming;
    }

    public boolean isShowStroke() {
        return this.isShowStroke;
    }

    public long mapTimelinePosFromX(int i) {
        NvsUtils.checkFunctionInMainThread();
        return (long) Math.floor((((double) ((i + getScrollX()) - this.m_startPadding)) / this.m_pixelPerMicrosecond) + 0.5d);
    }

    public int mapXFromTimelinePos(long j) {
        NvsUtils.checkFunctionInMainThread();
        return (((int) Math.floor((j * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding) - getScrollX();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
        this.m_iconGenerator = nvsIconGenerator;
        nvsIconGenerator.setIconCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        cancelIconTask();
        this.m_scrollChangeListener = null;
        NvsIconGenerator nvsIconGenerator = this.m_iconGenerator;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.setIconCallback(null);
            this.m_iconGenerator.release();
            this.m_iconGenerator = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
    public void onIconReady(final Bitmap bitmap, long j, final long j2) {
        post(new Runnable() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MultiThumbnailSequenceView.this.updateOne(bitmap, j2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.m_scrollEnabled) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.m_scrollChangeListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChanged(this, i, i3);
        }
        updateThumbnails();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_scrollEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void scaleWithAnchor(double d, int i) {
        NvsUtils.checkFunctionInMainThread();
        if (d <= TangramUtils.DEFAULT_ZERO_MARGIN) {
            return;
        }
        long jMapTimelinePosFromX = mapTimelinePosFromX(i);
        this.m_pixelPerMicrosecond *= d;
        updateThumbnailSequenceGeometry();
        scrollTo((getScrollX() + mapXFromTimelinePos(jMapTimelinePosFromX)) - i, 0);
    }

    public void setEndPadding(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i < 0 || i == this.m_endPadding) {
            return;
        }
        this.m_endPadding = i;
        updateThumbnailSequenceGeometry();
    }

    public void setIsTriming(boolean z) {
        this.mIsTriming = z;
    }

    public void setMaxTimelinePosToScroll(int i) {
        NvsUtils.checkFunctionInMainThread();
        long jMax = Math.max(i, 0);
        if (jMax == this.m_maxTimelinePosToScroll) {
            return;
        }
        this.m_maxTimelinePosToScroll = jMax;
        updateThumbnailSequenceGeometry();
    }

    public void setOnScrollChangeListenser(OnScrollChangeListener onScrollChangeListener) {
        NvsUtils.checkFunctionInMainThread();
        this.m_scrollChangeListener = onScrollChangeListener;
    }

    public void setPixelPerMicrosecond(double d) {
        NvsUtils.checkFunctionInMainThread();
        if (d <= TangramUtils.DEFAULT_ZERO_MARGIN || d == this.m_pixelPerMicrosecond) {
            return;
        }
        this.m_pixelPerMicrosecond = d;
        updateThumbnailSequenceGeometry();
    }

    public void setScrollEnabled(boolean z) {
        this.m_scrollEnabled = z;
    }

    public void setShowStroke(boolean z) {
        this.isShowStroke = z;
    }

    public void setSimulatedWidth(int i) {
        this.mSimulatedWidth = i;
    }

    public void setStartPadding(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i < 0 || i == this.m_startPadding) {
            return;
        }
        this.m_startPadding = i;
        updateThumbnailSequenceGeometry();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r0
  0x000a: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0008, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    public void setThumbnailAspectRatio(float f) {
        NvsUtils.checkFunctionInMainThread();
        float f2 = 0.1f;
        if (f < 0.1f) {
            f = f2;
        } else {
            f2 = 10.0f;
            if (f > 10.0f) {
                f = f2;
            }
        }
        if (Math.abs(this.m_thumbnailAspectRatio - f) < 0.001f) {
            return;
        }
        this.m_thumbnailAspectRatio = f;
        updateThumbnailSequenceGeometry();
    }

    public void setThumbnailImageFillMode(int i) {
        NvsUtils.checkFunctionInMainThread();
        int i2 = this.m_thumbnailImageFillMode;
        if (i2 != 1 && i2 != 0) {
            this.m_thumbnailImageFillMode = 0;
        }
        if (this.m_thumbnailImageFillMode == i) {
            return;
        }
        this.m_thumbnailImageFillMode = i;
        updateThumbnailSequenceGeometry();
    }

    public void setThumbnailSequenceDescArray(ArrayList<ThumbnailSequenceDesc> arrayList) {
        NvsUtils.checkFunctionInMainThread();
        if (arrayList == this.m_descArray) {
            return;
        }
        this.m_thumbnailSequenceArray.clear();
        this.m_placeholderBitmap = null;
        this.m_descArray = arrayList;
        if (arrayList != null) {
            int i = 0;
            long j = 0;
            for (ThumbnailSequenceDesc thumbnailSequenceDesc : arrayList) {
                if (thumbnailSequenceDesc.mediaFilePath != null) {
                    long j2 = thumbnailSequenceDesc.inPoint;
                    if (j2 >= j && thumbnailSequenceDesc.outPoint > j2) {
                        long j3 = thumbnailSequenceDesc.trimIn;
                        if (j3 >= 0 && thumbnailSequenceDesc.trimOut > j3) {
                            ThumbnailSequence thumbnailSequence = new ThumbnailSequence();
                            thumbnailSequence.m_index = i;
                            thumbnailSequence.m_mediaFilePath = thumbnailSequenceDesc.mediaFilePath;
                            thumbnailSequence.m_inPoint = thumbnailSequenceDesc.inPoint;
                            thumbnailSequence.m_outPoint = thumbnailSequenceDesc.outPoint;
                            long j4 = thumbnailSequenceDesc.trimIn;
                            thumbnailSequence.m_trimIn = j4;
                            thumbnailSequence.m_trimDuration = Math.max(thumbnailSequenceDesc.trimOut - j4, 1L);
                            thumbnailSequence.m_stillImageHint = thumbnailSequenceDesc.stillImageHint;
                            thumbnailSequence.m_onlyDecodeKeyFrame = thumbnailSequenceDesc.onlyDecodeKeyFrame;
                            thumbnailSequence.m_thumbnailAspectRatio = thumbnailSequenceDesc.thumbnailAspectRatio;
                            thumbnailSequence.m_thumbNailInfo = thumbnailSequenceDesc.thumbNailInfo;
                            this.m_thumbnailSequenceArray.add(thumbnailSequence);
                            i++;
                            j = thumbnailSequenceDesc.outPoint;
                        }
                    }
                }
            }
        }
        updateThumbnailSequenceGeometry();
    }

    public void smoothSimulatedScrollTo(int i) {
        this.mSimulatedScrollX = i;
        updateThumbnails();
    }
}
