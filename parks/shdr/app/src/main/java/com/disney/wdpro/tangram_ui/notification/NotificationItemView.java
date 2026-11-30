package com.disney.wdpro.tangram_ui.notification;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.BaseItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\u0010R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/NotificationItemView;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dateTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "viewDetailTextView", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "initView", "", "getImageView", "Landroid/widget/ImageView;", "getTitleTextView", "Landroid/widget/TextView;", "getSubTitleTextView", "getDateTextView", "getLayoutRootView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationItemView extends BaseItemView {
    private AppCompatTextView dateTextView;
    private ConstraintLayout rootView;
    private AppCompatTextView viewDetailTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final AppCompatTextView getDateTextView() {
        AppCompatTextView appCompatTextView = this.dateTextView;
        if (appCompatTextView != null) {
            return appCompatTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTextView");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public ImageView getImageView() {
        View viewFindViewById = findViewById(R.id.notification_icon_imageview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final ConstraintLayout getLayoutRootView() {
        ConstraintLayout constraintLayout = this.rootView;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getSubTitleTextView() {
        View viewFindViewById = findViewById(R.id.notification_content_textview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (TextView) viewFindViewById;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public TextView getTitleTextView() {
        View viewFindViewById = findViewById(R.id.notification_title_textview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (TextView) viewFindViewById;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseItemView
    public void initView() {
        View.inflate(getContext(), R.layout.view_notification_item_view, this);
        this.dateTextView = (AppCompatTextView) findViewById(R.id.notification_date_textview);
        this.viewDetailTextView = (AppCompatTextView) findViewById(R.id.notification_view_detail_textview);
        this.rootView = (ConstraintLayout) findViewById(R.id.root_view_constraintLayout);
    }
}
