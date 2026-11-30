package com.disney.wdpro.mstemplate.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.MeicamVideoTrack;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TimelineFrameSelectView extends RelativeLayout {
    private static final float COVER_MARGIN = 0.5f;
    private int mCoverMargin;
    private MultiThumbnailSequenceView mNvsMultiThumbnailSequenceView;
    private OnScrollListener mOnScrollListener;

    public interface OnScrollListener {
        void onScrollChanged(int i, int i2);
    }

    public static /* synthetic */ void $r8$lambda$bwX1USyBZ6XE3ku16d6a6uxMHsM(TimelineFrameSelectView timelineFrameSelectView, MultiThumbnailSequenceView multiThumbnailSequenceView, int i, int i2) {
        OnScrollListener onScrollListener = timelineFrameSelectView.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollChanged(i, i2);
        }
    }

    public TimelineFrameSelectView(Context context) {
        super(context);
        init(context);
    }

    public TimelineFrameSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public TimelineFrameSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public static int durationToLength(long j, double d) {
        return (int) Math.floor((j * d) + 0.5d);
    }

    private double getPixelPerMicrosecond() {
        MultiThumbnailSequenceView multiThumbnailSequenceView = this.mNvsMultiThumbnailSequenceView;
        return multiThumbnailSequenceView == null ? TangramUtils.DEFAULT_ZERO_MARGIN : multiThumbnailSequenceView.getPixelPerMicrosecond();
    }

    private void init(Context context) {
        this.mCoverMargin = (int) (ExtendedKt.screenWidth(context) * 0.5f);
        MultiThumbnailSequenceView multiThumbnailSequenceView = (MultiThumbnailSequenceView) LayoutInflater.from(context).inflate(R.layout.timeline_frame_select_view, this).findViewById(R.id.tailor_view_sequence);
        this.mNvsMultiThumbnailSequenceView = multiThumbnailSequenceView;
        multiThumbnailSequenceView.setStartPadding(this.mCoverMargin);
        this.mNvsMultiThumbnailSequenceView.setEndPadding(this.mCoverMargin);
        this.mNvsMultiThumbnailSequenceView.setOnScrollChangeListenser(new MultiThumbnailSequenceView.OnScrollChangeListener() { // from class: com.disney.wdpro.mstemplate.view.TimelineFrameSelectView$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView.OnScrollChangeListener
            public final void onScrollChanged(MultiThumbnailSequenceView multiThumbnailSequenceView2, int i, int i2) {
                TimelineFrameSelectView.$r8$lambda$bwX1USyBZ6XE3ku16d6a6uxMHsM(this.f$0, multiThumbnailSequenceView2, i, i2);
            }
        });
    }

    private long lengthToDuration(int i, double d) {
        return (long) Math.floor((((double) i) / d) + 0.5d);
    }

    private void refreshVideoView(MeicamTimeline meicamTimeline) {
        if (meicamTimeline == null || meicamTimeline.videoTrackCount() == 0) {
            return;
        }
        if (meicamTimeline.getVideoTrack(0) == null) {
            return;
        }
        this.mNvsMultiThumbnailSequenceView.setThumbnailImageFillMode(1);
        if (this.mNvsMultiThumbnailSequenceView != null) {
            ArrayList<MultiThumbnailSequenceView.ThumbnailSequenceDesc> arrayList = new ArrayList<>();
            MeicamVideoTrack videoTrack = meicamTimeline.getVideoTrack(0);
            int clipCount = videoTrack.getClipCount();
            for (int i = 0; i < clipCount; i++) {
                MeicamVideoClip videoClip = videoTrack.getVideoClip(i);
                if (videoClip != null) {
                    MultiThumbnailSequenceView.ThumbnailSequenceDesc thumbnailSequenceDesc = new MultiThumbnailSequenceView.ThumbnailSequenceDesc();
                    thumbnailSequenceDesc.mediaFilePath = videoClip.getFilePath();
                    thumbnailSequenceDesc.trimIn = videoClip.getTrimIn();
                    thumbnailSequenceDesc.trimOut = videoClip.getTrimOut();
                    thumbnailSequenceDesc.inPoint = videoClip.getInPoint();
                    thumbnailSequenceDesc.outPoint = videoClip.getOutPoint();
                    arrayList.add(thumbnailSequenceDesc);
                }
            }
            if (!arrayList.isEmpty()) {
                MultiThumbnailSequenceView.ThumbnailSequenceDesc thumbnailSequenceDesc2 = arrayList.get(arrayList.size() - 1);
                if (thumbnailSequenceDesc2.outPoint != meicamTimeline.getDuration()) {
                    MultiThumbnailSequenceView.ThumbnailSequenceDesc thumbnailSequenceDesc3 = new MultiThumbnailSequenceView.ThumbnailSequenceDesc();
                    thumbnailSequenceDesc3.mediaFilePath = "assets:/9d388abb-ab09-4b9f-953e-daba77e9037a.png";
                    thumbnailSequenceDesc3.trimIn = 0L;
                    long duration = meicamTimeline.getDuration();
                    long j = thumbnailSequenceDesc2.outPoint;
                    thumbnailSequenceDesc3.trimOut = duration - j;
                    thumbnailSequenceDesc3.inPoint = j;
                    thumbnailSequenceDesc3.outPoint = meicamTimeline.getDuration();
                    arrayList.add(thumbnailSequenceDesc3);
                }
            }
            this.mNvsMultiThumbnailSequenceView.setThumbnailSequenceDescArray(arrayList);
        }
    }

    public long getScrollTimeInTimeline(int i) {
        return lengthToDuration(i, getPixelPerMicrosecond());
    }

    public void setEnableShowStroke(boolean z) {
        MultiThumbnailSequenceView multiThumbnailSequenceView = this.mNvsMultiThumbnailSequenceView;
        if (multiThumbnailSequenceView != null) {
            multiThumbnailSequenceView.setShowStroke(z);
        }
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    public void setTrackData(MeicamTimeline meicamTimeline) {
        refreshVideoView(meicamTimeline);
    }

    public void smoothScrollTo(long j) {
        MultiThumbnailSequenceView multiThumbnailSequenceView = this.mNvsMultiThumbnailSequenceView;
        multiThumbnailSequenceView.smoothScrollTo(durationToLength(j, multiThumbnailSequenceView.getPixelPerMicrosecond()), 0);
    }
}
