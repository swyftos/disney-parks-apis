package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherInfoItemCheckboxItemBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherCheckboxItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemCheckboxItemBinding;", "getBinding", "()Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemCheckboxItemBinding;", "setBinding", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemCheckboxItemBinding;)V", "value", C4Constants.LogDomain.DEFAULT, "isChecked", "()Z", "setChecked", "(Z)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VoucherCheckboxItemView extends LinearLayout {
    public static final int $stable = 8;
    private CommerceVoucherInfoItemCheckboxItemBinding binding;
    private boolean isChecked;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoucherCheckboxItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final CommerceVoucherInfoItemCheckboxItemBinding getBinding() {
        return this.binding;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setBinding(CommerceVoucherInfoItemCheckboxItemBinding commerceVoucherInfoItemCheckboxItemBinding) {
        Intrinsics.checkNotNullParameter(commerceVoucherInfoItemCheckboxItemBinding, "<set-?>");
        this.binding = commerceVoucherInfoItemCheckboxItemBinding;
    }

    public final void setChecked(boolean z) {
        this.binding.checkbox.setBackgroundResource(z ? R.drawable.icon_checkbox_selected : R.drawable.icon_checkbox_unselected);
        this.isChecked = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoucherCheckboxItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VoucherCheckboxItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        CommerceVoucherInfoItemCheckboxItemBinding commerceVoucherInfoItemCheckboxItemBindingInflate = CommerceVoucherInfoItemCheckboxItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(commerceVoucherInfoItemCheckboxItemBindingInflate, "inflate(...)");
        this.binding = commerceVoucherInfoItemCheckboxItemBindingInflate;
    }

    public /* synthetic */ VoucherCheckboxItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
