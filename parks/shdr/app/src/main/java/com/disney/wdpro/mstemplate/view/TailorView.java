package com.disney.wdpro.mstemplate.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mstemplate.bean.TailorClip;
import com.disney.wdpro.mstemplate.databinding.TailorViewBinding;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.mobile.auth.gatewayauth.Constant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0001.B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0007J\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0007J\u0010\u0010&\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u0010R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/TailorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mTailorClip", "Lcom/disney/wdpro/mstemplate/bean/TailorClip;", "mCoverWidth", "mCoverMargin", "mState", "mOnScrollListener", "Lcom/disney/wdpro/mstemplate/view/MultiThumbnailSequenceView2$OnScrollListener;", "mBinding", "Lcom/disney/wdpro/mstemplate/databinding/TailorViewBinding;", "mIsScrolling", "", "mPendingScrollerPosition", "", "mPendingScrollerStartTime", "mLastValidScrollerMargin", "initView", "", "resetScrollerToLeftBoundary", "constrainScrollerPosition", "leftMargin", "refreshVideoView", "seekToPosition", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "state", Constant.START_TIME, "seekNvsMultiThumbnailSequenceView", SessionDescription.ATTR_LENGTH, "setState", "setTailorClip", "tailorClip", "setOnScrollListener", "onScrollListener", "pixelPerMicrosecond", "", "getPixelPerMicrosecond", "()D", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TailorView extends ConstraintLayout {
    private static final float COVER_MARGIN = 0.15f;
    private static final float COVER_WIDTH = 0.7f;
    public static final int FROM_USER = 1;
    public static final int FROM_VIDEO = 0;
    private TailorViewBinding mBinding;
    private int mCoverMargin;
    private int mCoverWidth;
    private boolean mIsScrolling;
    private int mLastValidScrollerMargin;
    private MultiThumbnailSequenceView2.OnScrollListener mOnScrollListener;
    private long mPendingScrollerPosition;
    private long mPendingScrollerStartTime;
    private int mState;
    private TailorClip mTailorClip;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TailorView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TailorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TailorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mState = -1;
        initView();
    }

    public /* synthetic */ TailorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int constrainScrollerPosition(int leftMargin) {
        return RangesKt.coerceIn(leftMargin, this.mCoverMargin, (this.mCoverMargin + this.mCoverWidth) - ExtendedKt.dpToPx(3));
    }

    private final void initView() {
        this.mBinding = TailorViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mCoverWidth = (int) (ExtendedKt.screenWidth(context) * 0.7f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mCoverMargin = (int) (ExtendedKt.screenWidth(context2) * COVER_MARGIN);
        TailorViewBinding tailorViewBinding = this.mBinding;
        if (tailorViewBinding != null) {
            ViewGroup.LayoutParams layoutParams = tailorViewBinding.tailorViewCover.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            int i = this.mCoverMargin;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i;
            tailorViewBinding.tailorViewCover.setLayoutParams(layoutParams2);
            tailorViewBinding.tailorViewSequence.setStartPadding(this.mCoverMargin);
            tailorViewBinding.tailorViewSequence.setEndPadding(this.mCoverMargin);
            resetScrollerToLeftBoundary();
            tailorViewBinding.tailorViewSequence.setScrollListener(new MultiThumbnailSequenceView2.OnScrollListener() { // from class: com.disney.wdpro.mstemplate.view.TailorView$initView$1$1
                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onScrollChanged(int dx, int oldDx) {
                    MultiThumbnailSequenceView2.OnScrollListener onScrollListener = this.this$0.mOnScrollListener;
                    if (onScrollListener != null) {
                        onScrollListener.onScrollChanged(dx, oldDx);
                    }
                }

                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onScrollStopped() {
                    this.this$0.mIsScrolling = false;
                    if (this.this$0.mPendingScrollerPosition != 0) {
                        TailorView tailorView = this.this$0;
                        tailorView.seekToPosition(tailorView.mPendingScrollerPosition, 0, this.this$0.mPendingScrollerStartTime);
                        this.this$0.mPendingScrollerPosition = 0L;
                        this.this$0.mPendingScrollerStartTime = 0L;
                    } else {
                        this.this$0.resetScrollerToLeftBoundary();
                    }
                    MultiThumbnailSequenceView2.OnScrollListener onScrollListener = this.this$0.mOnScrollListener;
                    if (onScrollListener != null) {
                        onScrollListener.onScrollStopped();
                    }
                }

                @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.OnScrollListener
                public void onSeekingTimeline() {
                    this.this$0.mState = 1;
                    this.this$0.mIsScrolling = true;
                    MultiThumbnailSequenceView2.OnScrollListener onScrollListener = this.this$0.mOnScrollListener;
                    if (onScrollListener != null) {
                        onScrollListener.onSeekingTimeline();
                    }
                }
            });
        }
    }

    private final void refreshVideoView() {
        MultiThumbnailSequenceView2 multiThumbnailSequenceView2;
        MultiThumbnailSequenceView2 multiThumbnailSequenceView3;
        MultiThumbnailSequenceView2 multiThumbnailSequenceView4;
        TailorClip tailorClip = this.mTailorClip;
        if (tailorClip == null) {
            return;
        }
        double limitLength = (((double) this.mCoverWidth) * 1.0d) / (tailorClip != null ? tailorClip.getLimitLength() : 0L);
        TailorViewBinding tailorViewBinding = this.mBinding;
        if (tailorViewBinding != null && (multiThumbnailSequenceView4 = tailorViewBinding.tailorViewSequence) != null) {
            multiThumbnailSequenceView4.setPixelPerMicrosecond(limitLength);
        }
        TailorViewBinding tailorViewBinding2 = this.mBinding;
        if (tailorViewBinding2 != null && (multiThumbnailSequenceView3 = tailorViewBinding2.tailorViewSequence) != null) {
            multiThumbnailSequenceView3.setThumbnailImageFillMode(1);
        }
        ArrayList<MultiThumbnailSequenceView.ThumbnailSequenceDesc> arrayList = new ArrayList<>();
        MultiThumbnailSequenceView.ThumbnailSequenceDesc thumbnailSequenceDesc = new MultiThumbnailSequenceView.ThumbnailSequenceDesc();
        TailorClip tailorClip2 = this.mTailorClip;
        thumbnailSequenceDesc.mediaFilePath = tailorClip2 != null ? tailorClip2.getFilePath() : null;
        TailorClip tailorClip3 = this.mTailorClip;
        thumbnailSequenceDesc.trimIn = tailorClip3 != null ? tailorClip3.getTrimIn() : 0L;
        TailorClip tailorClip4 = this.mTailorClip;
        thumbnailSequenceDesc.trimOut = tailorClip4 != null ? tailorClip4.getTrimOut() : 0L;
        thumbnailSequenceDesc.inPoint = 0L;
        thumbnailSequenceDesc.stillImageHint = false;
        thumbnailSequenceDesc.onlyDecodeKeyFrame = true;
        TailorClip tailorClip5 = this.mTailorClip;
        long trimOut = tailorClip5 != null ? tailorClip5.getTrimOut() : 0L;
        TailorClip tailorClip6 = this.mTailorClip;
        thumbnailSequenceDesc.outPoint = trimOut - (tailorClip6 != null ? tailorClip6.getTrimIn() : 0L);
        arrayList.add(thumbnailSequenceDesc);
        TailorViewBinding tailorViewBinding3 = this.mBinding;
        if (tailorViewBinding3 == null || (multiThumbnailSequenceView2 = tailorViewBinding3.tailorViewSequence) == null) {
            return;
        }
        multiThumbnailSequenceView2.setThumbnailSequenceDescArray(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetScrollerToLeftBoundary() {
        TailorViewBinding tailorViewBinding = this.mBinding;
        if (tailorViewBinding != null) {
            ViewGroup.LayoutParams layoutParams = tailorViewBinding.tailorViewScroller.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = this.mCoverMargin;
            tailorViewBinding.tailorViewScroller.setLayoutParams(layoutParams2);
            this.mLastValidScrollerMargin = this.mCoverMargin;
        }
    }

    public final double getPixelPerMicrosecond() {
        MultiThumbnailSequenceView2 multiThumbnailSequenceView2;
        TailorViewBinding tailorViewBinding = this.mBinding;
        return (tailorViewBinding == null || (multiThumbnailSequenceView2 = tailorViewBinding.tailorViewSequence) == null) ? TangramUtils.DEFAULT_ZERO_MARGIN : multiThumbnailSequenceView2.getPixelPerMicrosecond();
    }

    public final void seekNvsMultiThumbnailSequenceView(int length) {
        MultiThumbnailSequenceView2 multiThumbnailSequenceView2;
        TailorViewBinding tailorViewBinding = this.mBinding;
        if (tailorViewBinding == null || (multiThumbnailSequenceView2 = tailorViewBinding.tailorViewSequence) == null) {
            return;
        }
        multiThumbnailSequenceView2.scrollBy(length, 0);
    }

    public final void seekToPosition(long position, int state, long startTime) {
        this.mState = state;
        if (this.mIsScrolling && state == 0) {
            this.mPendingScrollerPosition = position;
            this.mPendingScrollerStartTime = startTime;
            return;
        }
        this.mPendingScrollerPosition = 0L;
        this.mPendingScrollerStartTime = 0L;
        TailorViewBinding tailorViewBinding = this.mBinding;
        if (tailorViewBinding != null) {
            ViewGroup.LayoutParams layoutParams = tailorViewBinding.tailorViewScroller.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            int iConstrainScrollerPosition = constrainScrollerPosition(EditorController.INSTANCE.durationToLength(position - startTime, tailorViewBinding.tailorViewSequence.getPixelPerMicrosecond()) + this.mCoverMargin);
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iConstrainScrollerPosition;
            tailorViewBinding.tailorViewScroller.setLayoutParams(layoutParams2);
            this.mLastValidScrollerMargin = iConstrainScrollerPosition;
        }
    }

    public final void setOnScrollListener(MultiThumbnailSequenceView2.OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    public final void setState(int state) {
        this.mState = state;
    }

    public final void setTailorClip(TailorClip tailorClip) {
        this.mTailorClip = tailorClip;
        refreshVideoView();
    }
}
