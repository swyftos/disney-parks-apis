package com.disney.wdpro.ma.orion.ui.pam.confirmation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.common.models.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.ui.databinding.OrionContactInfoSectionDetailsBinding;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamContactInfoDetailsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionContactInfoSectionDetailsBinding;", "setUpView", "", "email", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", GuestMetadata.PHONE, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamContactInfoDetailsView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OrionContactInfoSectionDetailsBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamContactInfoDetailsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setUpView(@NotNull OrionLabelWithValue email, @NotNull OrionLabelWithValue phone) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, GuestMetadata.PHONE);
        this.binding.emailTitleTextView.setText(email.getLabel().getText());
        this.binding.emailTextView.setText(email.getValue());
        this.binding.emailGroupAccessibilityView.setContentDescription(email.getLabel().getAccessibilityText());
        if (phone.getValue().length() > 0) {
            this.binding.phoneTitleTextView.setText(phone.getLabel().getText());
            this.binding.phoneTextView.setText(phone.getValue());
            this.binding.phoneGroupAccessibilityView.setContentDescription(phone.getLabel().getAccessibilityText());
        } else {
            this.binding.phoneTitleTextView.setVisibility(8);
            this.binding.phoneTextView.setVisibility(8);
            this.binding.phoneGroupAccessibilityView.setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamContactInfoDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionPamContactInfoDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionContactInfoSectionDetailsBinding orionContactInfoSectionDetailsBindingInflate = OrionContactInfoSectionDetailsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(orionContactInfoSectionDetailsBindingInflate, "inflate(...)");
        this.binding = orionContactInfoSectionDetailsBindingInflate;
    }

    public /* synthetic */ OrionPamContactInfoDetailsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
