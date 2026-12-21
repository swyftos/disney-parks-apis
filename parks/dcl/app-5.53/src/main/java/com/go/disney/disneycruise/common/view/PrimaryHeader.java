package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.MediaData;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.squareup.picasso.Picasso;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrimaryHeader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010\"J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0011\u0010'\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b)\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b*\u0010(J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0018\u00107\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/common/view/PrimaryHeader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "init", "(Landroid/util/AttributeSet;I)V", "handleLottieFailure", "()V", "setAccessibilityMessage", "Lcom/airbnb/lottie/LottieAnimationView;", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/MediaData;", "mediaData", "getResourceForHeader", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/go/disney/disneycruise/common/model/MediaData;)V", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/go/disney/disneycruise/common/model/sdui/Media;)V", "setImageHeader", "(Lcom/go/disney/disneycruise/common/model/MediaData;)V", "(Lcom/go/disney/disneycruise/common/model/sdui/Media;)V", "imageResource", "setPlaceholder", "(I)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "subtitle", "setSubtitle", "show", "setGreettingMessageVisibility", "startLottieAnimation", "()Lkotlin/Unit;", "pauseLottieAnimation", "cancelLottieAnimation", "", "progress", "setLottieAnimationProgress", "(F)V", "getLottieAnimationProgress", "()Ljava/lang/Float;", "headerAnimationLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "subtitleTextView", "header_container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/LinearLayout;", "guestInfoContainer", "Landroid/widget/LinearLayout;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class PrimaryHeader extends ConstraintLayout {
    private LinearLayout guestInfoContainer;
    private LottieAnimationView headerAnimationLottie;
    private ConstraintLayout header_container;
    private TextView subtitleTextView;
    private TextView titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        init(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init(AttributeSet attrs, int defStyle) {
        LayoutInflater.from(getContext()).inflate(R$layout.view_common_primary_header, (ViewGroup) this, true);
        this.headerAnimationLottie = findViewById(R$id.headerAnimationLottie);
        this.titleTextView = (TextView) findViewById(R$id.titleTextView);
        this.subtitleTextView = (TextView) findViewById(R$id.subtitleTextView);
        this.header_container = findViewById(R$id.header_container);
        this.guestInfoContainer = (LinearLayout) findViewById(R$id.guestInfoContainer);
        setAccessibilityMessage();
        handleLottieFailure();
    }

    private final void handleLottieFailure() {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.common.view.PrimaryHeader$$ExternalSyntheticLambda0
                public final void onResult(Object obj) {
                    PrimaryHeader.handleLottieFailure$lambda$0((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLottieFailure$lambda$0(Throwable th) {
        DLog.e(th, "Invalid Lottie Image", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setAccessibilityMessage() {
        TextView textView = this.titleTextView;
        if (textView == null || this.subtitleTextView == null) {
            return;
        }
        Intrinsics.checkNotNull(textView);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() != 0) {
            TextView textView2 = this.subtitleTextView;
            Intrinsics.checkNotNull(textView2);
            CharSequence text2 = textView2.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            if (text2.length() != 0) {
                ConstraintLayout constraintLayout = this.header_container;
                if (constraintLayout != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(getResources().getString(R$string.more_header));
                    sb.append(", ");
                    TextView textView3 = this.subtitleTextView;
                    sb.append((Object) (textView3 != null ? textView3.getText() : null));
                    sb.append(' ');
                    TextView textView4 = this.titleTextView;
                    sb.append((Object) (textView4 != null ? textView4.getText() : null));
                    constraintLayout.setContentDescription(sb.toString());
                    return;
                }
                return;
            }
        }
        ConstraintLayout constraintLayout2 = this.header_container;
        if (constraintLayout2 != null) {
            constraintLayout2.setContentDescription(getResources().getString(R$string.more_header));
        }
    }

    @Deprecated(message = "Prefer using SDUI approach.")
    public void setImageHeader(MediaData mediaData) {
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            getResourceForHeader(lottieAnimationView, mediaData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Prefer using SDUI approach.")
    private final void getResourceForHeader(LottieAnimationView header, MediaData mediaData) {
        header.setRepeatCount(0);
        if (mediaData.getMediaType() == MediaData.MediaType.STATIC) {
            header.setImageDrawable(getResources().getDrawable(mediaData.getMediaAsset()));
        } else {
            String mediaPath = mediaData.getMediaPath();
            if (mediaPath != null) {
                header.setAnimation(mediaPath);
            }
        }
    }

    public void setImageHeader(Media mediaData) {
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            getResourceForHeader(lottieAnimationView, mediaData);
        }
    }

    private final void getResourceForHeader(LottieAnimationView header, Media media) {
        header.setRepeatCount(0);
        String mediaPath = media.getMediaPath();
        if (mediaPath != null) {
            if (Intrinsics.areEqual(media.getMediaType(), "image")) {
                Picasso.get().load(mediaPath).into(header);
            } else {
                header.setAnimationFromUrl(mediaPath);
            }
        }
    }

    public final void setPlaceholder(int imageResource) {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageResource(imageResource);
        }
    }

    public void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setText(title);
        }
        setAccessibilityMessage();
    }

    public void setSubtitle(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        TextView textView = this.subtitleTextView;
        if (textView != null) {
            textView.setText(subtitle);
        }
        setAccessibilityMessage();
    }

    public void setGreettingMessageVisibility(int show) {
        LinearLayout linearLayout = this.guestInfoContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(show);
        }
    }

    public Unit startLottieAnimation() {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView == null) {
            return null;
        }
        lottieAnimationView.playAnimation();
        return Unit.INSTANCE;
    }

    public Unit pauseLottieAnimation() {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView == null) {
            return null;
        }
        lottieAnimationView.pauseAnimation();
        return Unit.INSTANCE;
    }

    public Unit cancelLottieAnimation() {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView == null) {
            return null;
        }
        lottieAnimationView.cancelAnimation();
        return Unit.INSTANCE;
    }

    public void setLottieAnimationProgress(float progress) {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setProgress(progress);
        }
    }

    public Float getLottieAnimationProgress() {
        LottieAnimationView lottieAnimationView = this.headerAnimationLottie;
        if (lottieAnimationView != null) {
            return Float.valueOf(lottieAnimationView.getProgress());
        }
        return null;
    }
}
