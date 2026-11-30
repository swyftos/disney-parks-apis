package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.MaxPassConfirmationExitCTAPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015R\u001a\u0010\u0005\u001a\u00020\u0002X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/MaxPassConfirmationCTAModuleView;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/ConfirmationBaseView;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter;", "<init>", "()V", "presenter", "getPresenter", "()Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter;", "setPresenter", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/MaxPassConfirmationExitCTAPresenter;)V", "maxPassButton", "Landroid/widget/Button;", "inflate", "", "parentView", "Landroid/view/ViewGroup;", "init", "checkoutResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "setButtonText", "resourceId", "", "setAccessibilityDescription", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaxPassConfirmationCTAModuleView implements ConfirmationBaseView<MaxPassConfirmationExitCTAPresenter> {

    @Nullable
    private Button maxPassButton;
    public MaxPassConfirmationExitCTAPresenter presenter;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflate$lambda$0$0(MaxPassConfirmationCTAModuleView maxPassConfirmationCTAModuleView, View view) {
        maxPassConfirmationCTAModuleView.getPresenter().maxPassCTAClicked();
    }

    @NotNull
    public final MaxPassConfirmationExitCTAPresenter getPresenter() {
        MaxPassConfirmationExitCTAPresenter maxPassConfirmationExitCTAPresenter = this.presenter;
        if (maxPassConfirmationExitCTAPresenter != null) {
            return maxPassConfirmationExitCTAPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(@Nullable ViewGroup parentView) {
        View viewInflate = LayoutInflater.from(parentView != null ? parentView.getContext() : null).inflate(R.layout.module_view_max_pass_cta, parentView, true);
        Button button = viewInflate != null ? (Button) viewInflate.findViewById(R.id.button_max_pass_cta) : null;
        this.maxPassButton = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MaxPassConfirmationCTAModuleView.inflate$lambda$0$0(this.a, view);
                }
            });
        }
        getPresenter().onViewInflated();
    }

    public final void setAccessibilityDescription(int resourceId) {
        Context context;
        Button button = this.maxPassButton;
        if (button != null) {
            button.setContentDescription((button == null || (context = button.getContext()) == null) ? null : context.getString(resourceId));
        }
    }

    public final void setButtonText(int resourceId) {
        Context context;
        Button button = this.maxPassButton;
        if (button != null) {
            button.setText((button == null || (context = button.getContext()) == null) ? null : context.getString(resourceId));
        }
    }

    public final void setPresenter(@NotNull MaxPassConfirmationExitCTAPresenter maxPassConfirmationExitCTAPresenter) {
        Intrinsics.checkNotNullParameter(maxPassConfirmationExitCTAPresenter, "<set-?>");
        this.presenter = maxPassConfirmationExitCTAPresenter;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(@NotNull MaxPassConfirmationExitCTAPresenter presenter, @NotNull CheckoutResourceManager checkoutResourceManager) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(checkoutResourceManager, "checkoutResourceManager");
        setPresenter(presenter);
    }
}
