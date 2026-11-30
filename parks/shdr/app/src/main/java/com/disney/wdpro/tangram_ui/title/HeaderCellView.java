package com.disney.wdpro.tangram_ui.title;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010(\u001a\u00020)H\u0002R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u0006*"}, d2 = {"Lcom/disney/wdpro/tangram_ui/title/HeaderCellView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "title", "Lcom/google/android/material/textview/MaterialTextView;", "getTitle", "()Lcom/google/android/material/textview/MaterialTextView;", "setTitle", "(Lcom/google/android/material/textview/MaterialTextView;)V", "dividerView", "Landroid/view/View;", "getDividerView", "()Landroid/view/View;", "setDividerView", "(Landroid/view/View;)V", "subTitle", "getSubTitle", "setSubTitle", "subTileImage", "Landroid/widget/ImageView;", "getSubTileImage", "()Landroid/widget/ImageView;", "setSubTileImage", "(Landroid/widget/ImageView;)V", "subTitleLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "getSubTitleLayout", "()Landroidx/appcompat/widget/LinearLayoutCompat;", "setSubTitleLayout", "(Landroidx/appcompat/widget/LinearLayoutCompat;)V", "cardTitleLayout", "getCardTitleLayout", "setCardTitleLayout", "init", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HeaderCellView extends FrameLayout {
    public LinearLayoutCompat cardTitleLayout;
    public View dividerView;
    public ImageView subTileImage;
    public MaterialTextView subTitle;
    public LinearLayoutCompat subTitleLayout;
    public MaterialTextView title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public /* synthetic */ HeaderCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void init() {
        View viewInflate = View.inflate(getContext(), R.layout.view_title_subtitle_cell, this);
        View viewFindViewById = viewInflate.findViewById(R.id.title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        setTitle((MaterialTextView) viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(R.id.dividerView);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
        setDividerView(viewFindViewById2);
        View viewFindViewById3 = viewInflate.findViewById(R.id.subTitle);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        setSubTitle((MaterialTextView) viewFindViewById3);
        View viewFindViewById4 = viewInflate.findViewById(R.id.subTileImage);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        setSubTileImage((ImageView) viewFindViewById4);
        View viewFindViewById5 = viewInflate.findViewById(R.id.subTitleLayout);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        setSubTitleLayout((LinearLayoutCompat) viewFindViewById5);
        View viewFindViewById6 = viewInflate.findViewById(R.id.cardTitleLayout);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        setCardTitleLayout((LinearLayoutCompat) viewFindViewById6);
    }

    public final LinearLayoutCompat getCardTitleLayout() {
        LinearLayoutCompat linearLayoutCompat = this.cardTitleLayout;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardTitleLayout");
        return null;
    }

    public final View getDividerView() {
        View view = this.dividerView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dividerView");
        return null;
    }

    public final ImageView getSubTileImage() {
        ImageView imageView = this.subTileImage;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subTileImage");
        return null;
    }

    public final MaterialTextView getSubTitle() {
        MaterialTextView materialTextView = this.subTitle;
        if (materialTextView != null) {
            return materialTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subTitle");
        return null;
    }

    public final LinearLayoutCompat getSubTitleLayout() {
        LinearLayoutCompat linearLayoutCompat = this.subTitleLayout;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subTitleLayout");
        return null;
    }

    public final MaterialTextView getTitle() {
        MaterialTextView materialTextView = this.title;
        if (materialTextView != null) {
            return materialTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("title");
        return null;
    }

    public final void setCardTitleLayout(LinearLayoutCompat linearLayoutCompat) {
        Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
        this.cardTitleLayout = linearLayoutCompat;
    }

    public final void setDividerView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.dividerView = view;
    }

    public final void setSubTileImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.subTileImage = imageView;
    }

    public final void setSubTitle(MaterialTextView materialTextView) {
        Intrinsics.checkNotNullParameter(materialTextView, "<set-?>");
        this.subTitle = materialTextView;
    }

    public final void setSubTitleLayout(LinearLayoutCompat linearLayoutCompat) {
        Intrinsics.checkNotNullParameter(linearLayoutCompat, "<set-?>");
        this.subTitleLayout = linearLayoutCompat;
    }

    public final void setTitle(MaterialTextView materialTextView) {
        Intrinsics.checkNotNullParameter(materialTextView, "<set-?>");
        this.title = materialTextView;
    }
}
