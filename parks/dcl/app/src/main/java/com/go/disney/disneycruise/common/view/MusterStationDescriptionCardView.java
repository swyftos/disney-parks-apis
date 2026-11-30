package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardRM;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterStationDescriptionCardView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/view/MusterStationDescriptionCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "render", "", MMEConstants.ML_MODEL, "Lcom/go/disney/disneycruise/common/adapter/MusterStationDescriptionCardRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterStationDescriptionCardView extends CardView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusterStationDescriptionCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.layout_muster_station_description_card, this);
    }

    public final void render(MusterStationDescriptionCardRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String title = model.getTitle();
        if (title != null) {
            ((TextView) findViewById(R$id.cardAssemblyStationTitle)).setText(title);
        }
        String description = model.getDescription();
        if (description != null) {
            ((TextView) findViewById(R$id.cardAssemblyStationDescription)).setText(description);
            String accessibilityDescription = model.getAccessibilityDescription();
            if (accessibilityDescription != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R$id.cardAssemblyStation);
                if (model.getAction() != null) {
                    accessibilityDescription = getContext().getString(R$string.accessibility_description_button, accessibilityDescription);
                }
                constraintLayout.setContentDescription(accessibilityDescription);
            }
        }
        if (model.getAction() == null) {
            findViewById(R$id.separatorSecondView).setVisibility(8);
            ((TextView) findViewById(R$id.cardAssemblyStationArrow)).setVisibility(8);
        }
        ((TextView) findViewById(R$id.cardAssemblyStationCode)).setText(model.getStationCode());
    }
}
