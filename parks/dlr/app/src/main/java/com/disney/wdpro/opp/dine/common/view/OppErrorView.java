package com.disney.wdpro.opp.dine.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.opp.dine.databinding.OppDineErrorMessageViewBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineErrorMessageViewBinding;", "display", "", "builder", "Lcom/disney/wdpro/opp/dine/common/view/OppErrorViewBuilder;", "hide", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppErrorView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OppDineErrorMessageViewBinding binding;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OppErrorViewBuilder.AlertIcon.values().length];
            try {
                iArr[OppErrorViewBuilder.AlertIcon.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OppErrorViewBuilder.AlertIcon.DINNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OppErrorViewBuilder.AlertIcon.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppErrorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void display$lambda$0$2$0(OppErrorViewBuilder oppErrorViewBuilder, View view) {
        oppErrorViewBuilder.getRetryButtonAction().invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void display(@NotNull final OppErrorViewBuilder builder) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ViewExtKt.j(this.binding.getRoot());
        String header = builder.getHeader();
        if (header != null) {
            ViewExtKt.j(this.binding.oppErrorViewHeaderText);
            this.binding.oppErrorViewHeaderText.setText(header);
        }
        String message = builder.getMessage();
        if (message != null) {
            ViewExtKt.j(this.binding.oppErrorViewMessage);
            this.binding.oppErrorViewMessage.setText(message);
        }
        String retryButtonText = builder.getRetryButtonText();
        if (retryButtonText != null) {
            ViewExtKt.j(this.binding.oppErrorViewRetryButton);
            this.binding.oppErrorViewRetryButton.setText(retryButtonText);
            this.binding.oppErrorViewRetryButton.setOnClickListener(new View.OnClickListener() { // from class: u20.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OppErrorView.display$lambda$0$2$0(builder, view);
                }
            });
        }
        int i = WhenMappings.$EnumSwitchMapping$0[builder.getIcon().ordinal()];
        if (i == 1) {
            ViewExtKt.j(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.i(this.binding.oppErrorViewDinningIcon);
        } else if (i == 2) {
            ViewExtKt.i(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.j(this.binding.oppErrorViewDinningIcon);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ViewExtKt.i(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.i(this.binding.oppErrorViewDinningIcon);
        }
    }

    public final void hide() {
        OppDineErrorMessageViewBinding oppDineErrorMessageViewBinding = this.binding;
        ViewExtKt.i(oppDineErrorMessageViewBinding.oppErrorViewHeaderText);
        ViewExtKt.i(oppDineErrorMessageViewBinding.oppErrorViewMessage);
        ViewExtKt.i(oppDineErrorMessageViewBinding.oppErrorViewRetryButton);
        oppDineErrorMessageViewBinding.oppErrorViewRetryButton.setOnClickListener(null);
        ViewExtKt.i(oppDineErrorMessageViewBinding.oppErrorViewWarningIcon);
        ViewExtKt.i(oppDineErrorMessageViewBinding.oppErrorViewDinningIcon);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OppErrorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OppDineErrorMessageViewBinding oppDineErrorMessageViewBindingInflate = OppDineErrorMessageViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(oppDineErrorMessageViewBindingInflate, "inflate(...)");
        this.binding = oppDineErrorMessageViewBindingInflate;
    }

    public /* synthetic */ OppErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
