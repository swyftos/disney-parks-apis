package com.disney.wdpro.sag.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.common.custom.DisneyUnevenPriceView;
import com.disney.wdpro.sag.common.custom.PaymentBreakdownItemView;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.confirmation.model.PaymentSummaryModel;
import com.disney.wdpro.sag.loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH&J\b\u0010\u001c\u001a\u00020\u001dH\u0002J8\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010$\u001a\u00020%2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\"H\u0004J\u0018\u0010(\u001a\u00020\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002J \u0010)\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\"H\u0002J\u0018\u0010*\u001a\u00020\u001d2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\"H\u0002J\u0018\u0010+\u001a\u00020\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\u001a\u0010.\u001a\u0004\u0018\u00010\u000e2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/sag/base/CheckoutConfirmationFragment;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseFragment;", "<init>", "()V", "fullScreenLoader", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "getRootView", "Landroid/view/View;", "titlePaymentSummary", "Landroid/widget/TextView;", "itemCount", "breakdownSubtotal", "Lcom/disney/wdpro/sag/common/custom/PaymentBreakdownItemView;", "breakdownTaxes", "breakdownOriginalPrice", "totalDue", "Lcom/disney/wdpro/sag/common/custom/DisneyUnevenPriceView;", "totalPaymentDue", "Landroidx/constraintlayout/widget/ConstraintLayout;", "labelTotalPaymentDue", "flowBreakdownPayment", "Landroidx/constraintlayout/helper/widget/Flow;", "feesLabel", "flowMiscFees", "breakdownContainer", "lblPrices", "initViews", "", "setOrderTotal", "orderTotal", "Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "discounts", "", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "paymentSummaryModel", "Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "miscFees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "hideOrDisplayDiscountSummary", "hideOrDisplayMiscFees", "showMiscFeesSummary", "showDiscountSummary", "removeBreakdownDiscountsViews", "removeMiscFeesViews", "createPaymentBreakdownView", "labelItem", "", "valueItem", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckoutConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutConfirmationFragment.kt\ncom/disney/wdpro/sag/base/CheckoutConfirmationFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,177:1\n1563#2:178\n1634#2,3:179\n1563#2:182\n1634#2,3:183\n13826#3,2:186\n13826#3,2:188\n*S KotlinDebug\n*F\n+ 1 CheckoutConfirmationFragment.kt\ncom/disney/wdpro/sag/base/CheckoutConfirmationFragment\n*L\n127#1:178\n127#1:179,3\n142#1:182\n142#1:183,3\n156#1:186,2\n161#1:188,2\n*E\n"})
public abstract class CheckoutConfirmationFragment extends ScanAndGoBaseFragment {
    public static final int $stable = 8;
    private ConstraintLayout breakdownContainer;
    private PaymentBreakdownItemView breakdownOriginalPrice;
    private PaymentBreakdownItemView breakdownSubtotal;
    private PaymentBreakdownItemView breakdownTaxes;
    private TextView feesLabel;
    private Flow flowBreakdownPayment;
    private Flow flowMiscFees;

    @Nullable
    private final FullScreenLoaderDialogFragment fullScreenLoader;
    private TextView itemCount;
    private TextView labelTotalPaymentDue;
    private TextView lblPrices;
    private TextView titlePaymentSummary;
    private DisneyUnevenPriceView totalDue;
    private ConstraintLayout totalPaymentDue;

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, androidx.constraintlayout.widget.ConstraintLayout, com.disney.wdpro.sag.common.custom.PaymentBreakdownItemView] */
    private final PaymentBreakdownItemView createPaymentBreakdownView(String labelItem, String valueItem) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        ?? paymentBreakdownItemView = new PaymentBreakdownItemView(context, null, 0, 6, null);
        paymentBreakdownItemView.setLabel(labelItem);
        paymentBreakdownItemView.setValue(valueItem);
        paymentBreakdownItemView.setContentDescription();
        paymentBreakdownItemView.setLayoutParams(new ConstraintLayout.b(-1, -2));
        paymentBreakdownItemView.setId(View.generateViewId());
        return paymentBreakdownItemView;
    }

    private final void hideOrDisplayDiscountSummary(List<Discount> discounts) {
        List<Discount> list = discounts;
        View view = null;
        if (list == null || list.isEmpty()) {
            ConstraintLayout constraintLayout = this.breakdownOriginalPrice;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("breakdownOriginalPrice");
                constraintLayout = null;
            }
            ViewExtensionsKt.makeGone(constraintLayout);
            View view2 = this.flowBreakdownPayment;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowBreakdownPayment");
            } else {
                view = view2;
            }
            ViewExtensionsKt.makeGone(view);
            return;
        }
        ConstraintLayout constraintLayout2 = this.breakdownOriginalPrice;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("breakdownOriginalPrice");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.makeVisible(constraintLayout2);
        View view3 = this.flowBreakdownPayment;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowBreakdownPayment");
        } else {
            view = view3;
        }
        ViewExtensionsKt.makeVisible(view);
        showDiscountSummary(discounts);
    }

    private final void hideOrDisplayMiscFees(PaymentSummaryModel paymentSummaryModel, List<Fee> miscFees) {
        List<Fee> list = miscFees;
        View view = null;
        if (list == null || list.isEmpty()) {
            TextView textView = this.feesLabel;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feesLabel");
                textView = null;
            }
            ViewExtensionsKt.makeGone(textView);
            View view2 = this.flowMiscFees;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowMiscFees");
            } else {
                view = view2;
            }
            ViewExtensionsKt.makeGone(view);
            return;
        }
        if (miscFees != null && miscFees.size() > 1) {
            TextView textView2 = this.feesLabel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feesLabel");
                textView2 = null;
            }
            com.disney.wdpro.support.extensions.a.g(textView2, paymentSummaryModel.getLabelFeesSectionTitle(), 0, 2, (Object) null);
        }
        View view3 = this.flowMiscFees;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowMiscFees");
        } else {
            view = view3;
        }
        ViewExtensionsKt.makeVisible(view);
        showMiscFeesSummary(miscFees);
    }

    private final void initViews() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R.id.textTitlePaymentSummary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titlePaymentSummary = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.itemCount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.itemCount = (TextView) viewFindViewById2;
        Object objFindViewById = rootView.findViewById(R.id.breakdownSubtotal);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.breakdownSubtotal = (PaymentBreakdownItemView) objFindViewById;
        Object objFindViewById2 = rootView.findViewById(R.id.breakdownTaxes);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        this.breakdownTaxes = (PaymentBreakdownItemView) objFindViewById2;
        Object objFindViewById3 = rootView.findViewById(R.id.breakdownOriginalPrice);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        this.breakdownOriginalPrice = (PaymentBreakdownItemView) objFindViewById3;
        Object objFindViewById4 = rootView.findViewById(R.id.totalDue);
        Intrinsics.checkNotNullExpressionValue(objFindViewById4, "findViewById(...)");
        this.totalDue = (DisneyUnevenPriceView) objFindViewById4;
        ConstraintLayout constraintLayoutFindViewById = rootView.findViewById(R.id.totalPaymentDue);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.totalPaymentDue = constraintLayoutFindViewById;
        View viewFindViewById3 = rootView.findViewById(R.id.labelTotalPaymentDue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.labelTotalPaymentDue = (TextView) viewFindViewById3;
        Flow flowFindViewById = rootView.findViewById(R.id.flowBreakdownPayment);
        Intrinsics.checkNotNullExpressionValue(flowFindViewById, "findViewById(...)");
        this.flowBreakdownPayment = flowFindViewById;
        View viewFindViewById4 = rootView.findViewById(R.id.feesLabel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.feesLabel = (TextView) viewFindViewById4;
        Flow flowFindViewById2 = rootView.findViewById(R.id.flowMiscFees);
        Intrinsics.checkNotNullExpressionValue(flowFindViewById2, "findViewById(...)");
        this.flowMiscFees = flowFindViewById2;
        ConstraintLayout constraintLayoutFindViewById2 = rootView.findViewById(R.id.breakdownContainer);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.breakdownContainer = constraintLayoutFindViewById2;
        View viewFindViewById5 = rootView.findViewById(R.id.labelPrices);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.lblPrices = (TextView) viewFindViewById5;
    }

    private final void removeBreakdownDiscountsViews() {
        ConstraintHelper constraintHelper = this.flowBreakdownPayment;
        if (constraintHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowBreakdownPayment");
            constraintHelper = null;
        }
        int[] referencedIds = constraintHelper.getReferencedIds();
        if (referencedIds != null) {
            for (int i : referencedIds) {
                ViewGroup viewGroup = this.breakdownContainer;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                    viewGroup = null;
                }
                ConstraintLayout constraintLayout = this.breakdownContainer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                    constraintLayout = null;
                }
                viewGroup.removeView(constraintLayout.getViewById(i));
            }
        }
    }

    private final void removeMiscFeesViews() {
        ConstraintHelper constraintHelper = this.flowMiscFees;
        if (constraintHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowMiscFees");
            constraintHelper = null;
        }
        int[] referencedIds = constraintHelper.getReferencedIds();
        if (referencedIds != null) {
            for (int i : referencedIds) {
                ViewGroup viewGroup = this.breakdownContainer;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                    viewGroup = null;
                }
                ConstraintLayout constraintLayout = this.breakdownContainer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                    constraintLayout = null;
                }
                viewGroup.removeView(constraintLayout.getViewById(i));
            }
        }
    }

    private final void showDiscountSummary(List<Discount> discounts) {
        ArrayList arrayList;
        removeBreakdownDiscountsViews();
        if (getContext() != null) {
            if (discounts != null) {
                List<Discount> list = discounts;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Discount discount : list) {
                    String description = discount.getDescription();
                    String string = getString(R.string.scanngo_negative_price_format, new Object[]{Float.valueOf(discount.getAmount())});
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ConstraintLayout constraintLayoutCreatePaymentBreakdownView = createPaymentBreakdownView(description, string);
                    ConstraintLayout constraintLayout = this.breakdownContainer;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                        constraintLayout = null;
                    }
                    constraintLayout.addView(constraintLayoutCreatePaymentBreakdownView);
                    arrayList.add(Integer.valueOf(constraintLayoutCreatePaymentBreakdownView != null ? constraintLayoutCreatePaymentBreakdownView.getId() : 0));
                }
            } else {
                arrayList = null;
            }
            ConstraintHelper constraintHelper = this.flowBreakdownPayment;
            if (constraintHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowBreakdownPayment");
                constraintHelper = null;
            }
            constraintHelper.setReferencedIds(arrayList != null ? CollectionsKt.toIntArray(arrayList) : null);
        }
    }

    private final void showMiscFeesSummary(List<Fee> miscFees) {
        ArrayList arrayList;
        removeMiscFeesViews();
        if (getContext() != null) {
            if (miscFees != null) {
                List<Fee> list = miscFees;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Fee fee : list) {
                    String name = fee.getName();
                    String string = getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(fee.getAmount())});
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ConstraintLayout constraintLayoutCreatePaymentBreakdownView = createPaymentBreakdownView(name, string);
                    ConstraintLayout constraintLayout = this.breakdownContainer;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("breakdownContainer");
                        constraintLayout = null;
                    }
                    constraintLayout.addView(constraintLayoutCreatePaymentBreakdownView);
                    arrayList.add(Integer.valueOf(constraintLayoutCreatePaymentBreakdownView != null ? constraintLayoutCreatePaymentBreakdownView.getId() : 0));
                }
            } else {
                arrayList = null;
            }
            ConstraintHelper constraintHelper = this.flowMiscFees;
            if (constraintHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowMiscFees");
                constraintHelper = null;
            }
            constraintHelper.setReferencedIds(arrayList != null ? CollectionsKt.toIntArray(arrayList) : null);
        }
    }

    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseFragment
    @Nullable
    public FullScreenLoaderDialogFragment getFullScreenLoader() {
        return this.fullScreenLoader;
    }

    @NotNull
    public abstract View getRootView();

    protected final void setOrderTotal(@NotNull OrderTotal orderTotal, @Nullable List<Discount> discounts, @NotNull PaymentSummaryModel paymentSummaryModel, @Nullable List<Fee> miscFees) {
        Intrinsics.checkNotNullParameter(orderTotal, "orderTotal");
        Intrinsics.checkNotNullParameter(paymentSummaryModel, "paymentSummaryModel");
        initViews();
        hideOrDisplayDiscountSummary(discounts);
        hideOrDisplayMiscFees(paymentSummaryModel, miscFees);
        TextView textView = this.titlePaymentSummary;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titlePaymentSummary");
            textView = null;
        }
        textView.setText(paymentSummaryModel.getLblPaymentTitle());
        TextView textView3 = this.itemCount;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemCount");
            textView3 = null;
        }
        textView3.setText(paymentSummaryModel.getLblItemCount());
        PaymentBreakdownItemView paymentBreakdownItemView = this.breakdownSubtotal;
        if (paymentBreakdownItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("breakdownSubtotal");
            paymentBreakdownItemView = null;
        }
        paymentBreakdownItemView.setLabel(paymentSummaryModel.getLblSubTotal());
        paymentBreakdownItemView.setValue(getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(orderTotal.getSubtotal())}));
        paymentBreakdownItemView.setContentDescription();
        PaymentBreakdownItemView paymentBreakdownItemView2 = this.breakdownTaxes;
        if (paymentBreakdownItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("breakdownTaxes");
            paymentBreakdownItemView2 = null;
        }
        paymentBreakdownItemView2.setLabel(paymentSummaryModel.getLblTax());
        paymentBreakdownItemView2.setValue(getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(orderTotal.getTax())}));
        paymentBreakdownItemView2.setContentDescription();
        PaymentBreakdownItemView paymentBreakdownItemView3 = this.breakdownOriginalPrice;
        if (paymentBreakdownItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("breakdownOriginalPrice");
            paymentBreakdownItemView3 = null;
        }
        paymentBreakdownItemView3.setLabel(paymentSummaryModel.getLblOriginalPrice());
        paymentBreakdownItemView3.setValue(getString(R.string.scanngo_price_format, new Object[]{Float.valueOf(orderTotal.getOriginalPrice())}));
        paymentBreakdownItemView3.setContentDescription();
        DisneyUnevenPriceView disneyUnevenPriceView = this.totalDue;
        if (disneyUnevenPriceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalDue");
            disneyUnevenPriceView = null;
        }
        disneyUnevenPriceView.setPrice(orderTotal.getTotal());
        TextView textView4 = this.labelTotalPaymentDue;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTotalPaymentDue");
            textView4 = null;
        }
        textView4.setText(paymentSummaryModel.getLblTotalPaymentDue());
        View view = this.totalPaymentDue;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalPaymentDue");
            view = null;
        }
        int i = R.string.scanngo_accessibility_prices_are_in_us_dollar;
        TextView textView5 = this.labelTotalPaymentDue;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTotalPaymentDue");
            textView5 = null;
        }
        CharSequence text = textView5.getText();
        DisneyUnevenPriceView disneyUnevenPriceView2 = this.totalDue;
        if (disneyUnevenPriceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("totalDue");
            disneyUnevenPriceView2 = null;
        }
        view.setContentDescription(getString(i, new Object[]{text, disneyUnevenPriceView2.getText()}));
        TextView textView6 = this.lblPrices;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lblPrices");
        } else {
            textView2 = textView6;
        }
        textView2.setText(paymentSummaryModel.getLblPrices());
    }
}
