package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressStatusView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ProgressStatusView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animatedProgressWheel", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "errorMessage", "Lcom/go/disney/disneycruise/common/view/MessageWithIconView;", "startLoading", "", "showError", "finishLoading", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ProgressStatusView extends ConstraintLayout {
    private ProgressWheel animatedProgressWheel;
    private MessageWithIconView errorMessage;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProgressStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProgressStatusView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ProgressStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_common_progress_status, (ViewGroup) this, true);
        this.animatedProgressWheel = findViewById(R$id.animatedProgressWheel);
        this.errorMessage = (MessageWithIconView) findViewById(R$id.errorMessage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    public final void startLoading() {
        View view = this.animatedProgressWheel;
        ?? r1 = 0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animatedProgressWheel");
            view = null;
        }
        view.setVisibility(0);
        MessageWithIconView messageWithIconView = this.errorMessage;
        if (messageWithIconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        } else {
            r1 = messageWithIconView;
        }
        r1.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    public final void showError() {
        View view = this.animatedProgressWheel;
        ?? r1 = 0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animatedProgressWheel");
            view = null;
        }
        view.setVisibility(8);
        MessageWithIconView messageWithIconView = this.errorMessage;
        if (messageWithIconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        } else {
            r1 = messageWithIconView;
        }
        r1.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    public final void finishLoading() {
        View view = this.animatedProgressWheel;
        ?? r1 = 0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animatedProgressWheel");
            view = null;
        }
        view.setVisibility(8);
        MessageWithIconView messageWithIconView = this.errorMessage;
        if (messageWithIconView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorMessage");
        } else {
            r1 = messageWithIconView;
        }
        r1.setVisibility(8);
    }
}
