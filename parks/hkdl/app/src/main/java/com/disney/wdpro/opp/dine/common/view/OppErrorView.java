package com.disney.wdpro.opp.dine.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import iy.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/view/OppErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/opp/dine/common/view/a;", "builder", "", "f", "(Lcom/disney/wdpro/opp/dine/common/view/a;)V", "Liy/f;", "binding", "Liy/f;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class OppErrorView extends ConstraintLayout {
    private final f binding;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.opp.dine.common.view.a.EnumC0013a.values().length];
            try {
                iArr[com.disney.wdpro.opp.dine.common.view.a.EnumC0013a.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.opp.dine.common.view.a.EnumC0013a.DINNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.disney.wdpro.opp.dine.common.view.a.EnumC0013a.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OppErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(com.disney.wdpro.opp.dine.common.view.a aVar, View view) {
        aVar.d().invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void f(final com.disney.wdpro.opp.dine.common.view.a builder) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ViewExtKt.g(this.binding.getRoot());
        String header = builder.getHeader();
        if (header != null) {
            ViewExtKt.g(this.binding.oppErrorViewHeaderText);
            this.binding.oppErrorViewHeaderText.setText(header);
        }
        String message = builder.getMessage();
        if (message != null) {
            ViewExtKt.g(this.binding.oppErrorViewMessage);
            this.binding.oppErrorViewMessage.setText(message);
        }
        String retryButtonText = builder.getRetryButtonText();
        if (retryButtonText != null) {
            ViewExtKt.g(this.binding.oppErrorViewRetryButton);
            this.binding.oppErrorViewRetryButton.setText(retryButtonText);
            this.binding.oppErrorViewRetryButton.setOnClickListener(new View.OnClickListener() { // from class: zx.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OppErrorView.g(builder, view);
                }
            });
        }
        int i = a.$EnumSwitchMapping$0[builder.getIcon().ordinal()];
        if (i == 1) {
            ViewExtKt.g(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.f(this.binding.oppErrorViewDinningIcon);
        } else if (i == 2) {
            ViewExtKt.f(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.g(this.binding.oppErrorViewDinningIcon);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ViewExtKt.f(this.binding.oppErrorViewWarningIcon);
            ViewExtKt.f(this.binding.oppErrorViewDinningIcon);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OppErrorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        f fVarC = f.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        this.binding = fVarC;
    }

    public /* synthetic */ OppErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
