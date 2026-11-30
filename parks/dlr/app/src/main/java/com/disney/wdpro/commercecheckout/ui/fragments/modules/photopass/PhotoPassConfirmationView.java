package com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassConfirmationView;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.PhotoPassConfirmationSummaryPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0002X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassConfirmationView;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/views/ConfirmationBaseView;", "Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter;", "Lcom/disney/wdpro/commercecheckout/ui/fragments/modules/photopass/PhotoPassSummaryModuleView;", "<init>", "()V", "view", "Landroid/view/View;", "dateView", "Landroid/widget/TextView;", "presenter", "getPresenter", "()Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter;", "setPresenter", "(Lcom/disney/wdpro/commercecheckout/ui/mvp/presenters/PhotoPassConfirmationSummaryPresenter;)V", "init", "", "checkoutResourceManager", "Lcom/disney/wdpro/commercecheckout/ui/managers/CheckoutResourceManager;", "inflate", "parentView", "Landroid/view/ViewGroup;", "getContainerView", "getDateView", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassConfirmationView implements ConfirmationBaseView<PhotoPassConfirmationSummaryPresenter>, PhotoPassSummaryModuleView {

    @Nullable
    private TextView dateView;
    public PhotoPassConfirmationSummaryPresenter presenter;

    @Nullable
    private View view;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflate$lambda$0$0(PhotoPassConfirmationView photoPassConfirmationView, View view) {
        photoPassConfirmationView.getPresenter().importantDetailsClick();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    @Nullable
    /* JADX INFO: renamed from: getContainerView, reason: from getter */
    public View getView() {
        return this.view;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    @Nullable
    public TextView getDateView() {
        return this.dateView;
    }

    @NotNull
    public final PhotoPassConfirmationSummaryPresenter getPresenter() {
        PhotoPassConfirmationSummaryPresenter photoPassConfirmationSummaryPresenter = this.presenter;
        if (photoPassConfirmationSummaryPresenter != null) {
            return photoPassConfirmationSummaryPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(@Nullable ViewGroup parentView) {
        View viewInflate = LayoutInflater.from(parentView != null ? parentView.getContext() : null).inflate(R.layout.photopass_summary_module_view, parentView, true);
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.photopass_summary_module_view_container) : null;
        this.view = viewFindViewById;
        this.dateView = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.summary_date) : null;
        View view = this.view;
        View viewFindViewById2 = view != null ? view.findViewById(R.id.btn_important_details) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: zl.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PhotoPassConfirmationView.inflate$lambda$0$0(this.a, view2);
                }
            });
        }
        getPresenter().onViewInflated();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void makeDateViewVisible(boolean z) {
        super.makeDateViewVisible(z);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setDate(@NotNull String str) {
        super.setDate(str);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setDescription(@Nullable String str, @NotNull View view) {
        super.setDescription(str, view);
    }

    public final void setPresenter(@NotNull PhotoPassConfirmationSummaryPresenter photoPassConfirmationSummaryPresenter) {
        Intrinsics.checkNotNullParameter(photoPassConfirmationSummaryPresenter, "<set-?>");
        this.presenter = photoPassConfirmationSummaryPresenter;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setSummaryInformation(@Nullable String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
        super.setSummaryInformation(str, str2, str3, str4, str5);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setTagline(@Nullable String str, @NotNull View view) {
        super.setTagline(str, view);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setTitle(@NotNull String str, @NotNull View view) {
        super.setTitle(str, view);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setTotalLabel(@NotNull String str, @NotNull View view) {
        super.setTotalLabel(str, view);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.photopass.PhotoPassSummaryModuleView
    public /* bridge */ void setTotalPrice(@NotNull String str, @NotNull View view) {
        super.setTotalPrice(str, view);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(@NotNull PhotoPassConfirmationSummaryPresenter presenter, @NotNull CheckoutResourceManager checkoutResourceManager) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(checkoutResourceManager, "checkoutResourceManager");
        setPresenter(presenter);
    }
}
