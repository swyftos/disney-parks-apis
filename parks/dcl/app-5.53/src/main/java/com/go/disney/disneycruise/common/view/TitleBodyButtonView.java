package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleBodyButtonView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000eR#\u0010\u0014\u001a\n \f*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/view/TitleBodyButtonView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "title", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getTitle", "()Landroid/widget/TextView;", "title$delegate", "Lkotlin/Lazy;", "body", "getBody", "body$delegate", "button", "Lcom/go/disney/disneycruise/common/view/RoundedButton;", "getButton", "()Lcom/go/disney/disneycruise/common/view/RoundedButton;", "button$delegate", "render", "", "model", "Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonModel;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TitleBodyButtonView extends ConstraintLayout {

    /* JADX INFO: renamed from: body$delegate, reason: from kotlin metadata */
    private final Lazy body;

    /* JADX INFO: renamed from: button$delegate, reason: from kotlin metadata */
    private final Lazy button;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final Lazy title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TitleBodyButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TitleBodyButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TitleBodyButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.common.view.TitleBodyButtonView$$ExternalSyntheticLambda0
            public final Object invoke() {
                return TitleBodyButtonView.title_delegate$lambda$0(this.f$0);
            }
        });
        this.body = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.common.view.TitleBodyButtonView$$ExternalSyntheticLambda1
            public final Object invoke() {
                return TitleBodyButtonView.body_delegate$lambda$1(this.f$0);
            }
        });
        this.button = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.common.view.TitleBodyButtonView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return TitleBodyButtonView.button_delegate$lambda$2(this.f$0);
            }
        });
        LayoutInflater.from(context).inflate(R$layout.view_title_body_button, (ViewGroup) this, true);
    }

    private final TextView getTitle() {
        return (TextView) this.title.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final TextView title_delegate$lambda$0(TitleBodyButtonView titleBodyButtonView) {
        return (TextView) titleBodyButtonView.findViewById(R$id.title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final TextView body_delegate$lambda$1(TitleBodyButtonView titleBodyButtonView) {
        return (TextView) titleBodyButtonView.findViewById(R$id.body);
    }

    private final TextView getBody() {
        return (TextView) this.body.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final RoundedButton button_delegate$lambda$2(TitleBodyButtonView titleBodyButtonView) {
        return (RoundedButton) titleBodyButtonView.findViewById(R$id.button);
    }

    private final RoundedButton getButton() {
        return (RoundedButton) this.button.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(TitleBodyButtonModel model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        getTitle().setText(model.getTitle());
        getTitle().setContentDescription(model.getAccessibilityTitle());
        getBody().setText(model.getBody());
        getBody().setContentDescription(model.getAccessibilityBody());
        RoundedButton button = getButton();
        if (button != null) {
            button.render(model.getCta());
        }
        getButton().setContentDescription(model.getCta().getContentDescription());
    }
}
