package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonMickeyLoaderView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\rJ\u0010\u0010\u0016\u001a\u00020\r2\b\b\u0001\u0010\u0017\u001a\u00020\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CommonMickeyLoaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "commonLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "setFailureListener", "", "setLottieFile", "path", "", "setContentDescription", "contentDescription", "setLottieUrl", "url", "playAnimation", "setTintColor", "color", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonMickeyLoaderView extends ConstraintLayout {
    private final LottieAnimationView commonLottie;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonMickeyLoaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CommonMickeyLoaderView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CommonMickeyLoaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_common_mickey_loader, (ViewGroup) this, true);
        this.commonLottie = findViewById(R$id.mickey_loader_lottie_view);
        setFailureListener();
        setLottieFile("mickeyloader_white.json");
    }

    private final void setFailureListener() {
        LottieAnimationView lottieAnimationView = this.commonLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.common.view.CommonMickeyLoaderView$$ExternalSyntheticLambda0
                public final void onResult(Object obj) {
                    CommonMickeyLoaderView.setFailureListener$lambda$0((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFailureListener$lambda$0(Throwable th) {
        DLog.d(th.getLocalizedMessage(), new Object[0]);
    }

    public final void setLottieFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LottieAnimationView lottieAnimationView = this.commonLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(path);
        }
    }

    public final void setContentDescription(String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        LottieAnimationView lottieAnimationView = this.commonLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.setContentDescription(contentDescription);
        }
    }

    public final void setLottieUrl(String url) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!URLUtil.isValidUrl(url) || (lottieAnimationView = this.commonLottie) == null) {
            return;
        }
        lottieAnimationView.setAnimationFromUrl(url);
    }

    public final void playAnimation() {
        LottieAnimationView lottieAnimationView = this.commonLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    public final void setTintColor(final int color) {
        LottieAnimationView lottieAnimationView = this.commonLottie;
        if (lottieAnimationView != null) {
            lottieAnimationView.addValueCallback(new KeyPath(new String[]{"**"}), LottieProperty.COLOR_FILTER, new SimpleLottieValueCallback() { // from class: com.go.disney.disneycruise.common.view.CommonMickeyLoaderView$$ExternalSyntheticLambda1
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    return CommonMickeyLoaderView.setTintColor$lambda$1(color, lottieFrameInfo);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorFilter setTintColor$lambda$1(int i, LottieFrameInfo lottieFrameInfo) {
        return new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
    }
}
