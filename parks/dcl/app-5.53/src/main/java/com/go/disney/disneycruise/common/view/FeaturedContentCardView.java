package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.FeaturedContentCardRM;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.common.model.sdui.Media;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeaturedContentCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/view/FeaturedContentCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "render", "", "model", "Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM;", "setPreviewImage", "path", "", "type", "Lcom/go/disney/disneycruise/common/adapter/FeaturedContentCardRM$CardType;", "setAccessibilityDescription", "accessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FeaturedContentCardView extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeaturedContentCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FeaturedContentCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FeaturedContentCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_featured_content_card, (ViewGroup) this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(FeaturedContentCardRM model) {
        String accessibilityDescription;
        Intrinsics.checkNotNullParameter(model, "model");
        String title = model.getTitle();
        ((TextView) findViewById(R$id.articleTitle)).setText(title + "  ›");
        ((TextView) findViewById(R$id.categoryLabel)).setText(model.getCategoryLabel());
        Media media = model.getMedia();
        setPreviewImage(media != null ? media.getMediaPath() : null, model.getType());
        Media media2 = model.getMedia();
        if (media2 == null || (accessibilityDescription = media2.getAccessibilityDescription()) == null) {
            return;
        }
        setAccessibilityDescription(accessibilityDescription);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPreviewImage(String path, FeaturedContentCardRM.CardType type) {
        findViewById(R$id.cardContent).setScaleType(ImageView.ScaleType.FIT_CENTER);
        Glide.with(getContext()).load(path).placeholder(type == FeaturedContentCardRM.CardType.LARGE ? R$drawable.placeholder_2_3 : R$drawable.placeholder_1_1).into((ImageView) findViewById(R$id.cardContent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setAccessibilityDescription(String accessibilityDescription) {
        ((TextView) findViewById(R$id.categoryLabel)).setContentDescription(accessibilityDescription);
        View viewFindViewById = findViewById(R$id.categoryLabel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewUtils.setAccessibilityDelegate(viewFindViewById, R$string.button_action);
    }
}
