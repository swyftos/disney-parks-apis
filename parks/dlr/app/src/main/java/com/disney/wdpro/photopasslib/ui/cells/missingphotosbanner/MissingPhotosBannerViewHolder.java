package com.disney.wdpro.photopasslib.ui.cells.missingphotosbanner;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.e;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.cells.missingphotosbanner.MissingPhotosBannerViewHolder;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/cells/missingphotosbanner/MissingPhotosBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "missingPhotosBannerCellClickListener", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;)V", "", "bindClickListeners", "()V", "setAccessibility", "Landroid/view/View;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "linkPhotosContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "visitSupportContainer", "Landroid/widget/TextView;", "linkPhotosButton", "Landroid/widget/TextView;", "visitSupportButton", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MissingPhotosBannerViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final TextView linkPhotosButton;

    @NotNull
    private final ConstraintLayout linkPhotosContainer;

    @Nullable
    private final e missingPhotosBannerCellClickListener;

    @NotNull
    private final View view;

    @NotNull
    private final TextView visitSupportButton;

    @NotNull
    private final ConstraintLayout visitSupportContainer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingPhotosBannerViewHolder(@NotNull View view, @Nullable e eVar) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.missingPhotosBannerCellClickListener = eVar;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.link_photos_row_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.linkPhotosContainer = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(R.id.visit_support_row_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.visitSupportContainer = constraintLayoutFindViewById2;
        View viewFindViewById = view.findViewById(R.id.link_photos_headline);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.linkPhotosButton = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.visit_support_headline);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.visitSupportButton = (TextView) viewFindViewById2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindClickListeners$lambda$0(MissingPhotosBannerViewHolder missingPhotosBannerViewHolder, View view) {
        e eVar = missingPhotosBannerViewHolder.missingPhotosBannerCellClickListener;
        if (eVar != null) {
            eVar.onCellRowClicked(PhotoPassExtensionsUtils.LINK_PHOTOS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindClickListeners$lambda$1(MissingPhotosBannerViewHolder missingPhotosBannerViewHolder, View view) {
        e eVar = missingPhotosBannerViewHolder.missingPhotosBannerCellClickListener;
        if (eVar != null) {
            eVar.onCellRowClicked(PhotoPassExtensionsUtils.VISIT_MISSING_PHOTOS_SUPPORT);
        }
    }

    public final void bindClickListeners() {
        this.linkPhotosContainer.setOnClickListener(new View.OnClickListener() { // from class: v40.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MissingPhotosBannerViewHolder.bindClickListeners$lambda$0(this.a, view);
            }
        });
        this.visitSupportContainer.setOnClickListener(new View.OnClickListener() { // from class: v40.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MissingPhotosBannerViewHolder.bindClickListeners$lambda$1(this.a, view);
            }
        });
    }

    public final void setAccessibility() {
        this.linkPhotosButton.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.view.getContext().getString(R.string.button_for_accessibility), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.view.getContext().getString(R.string.pp_gallery_missing_photos_banner_link_photos_headline))));
        this.visitSupportButton.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.view.getContext().getString(R.string.button_for_accessibility), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.view.getContext().getString(R.string.pp_gallery_missing_photos_banner_visit_support_headline))));
    }
}
