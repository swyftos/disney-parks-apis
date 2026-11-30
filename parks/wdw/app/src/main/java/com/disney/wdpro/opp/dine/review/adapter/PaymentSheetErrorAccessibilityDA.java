package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "<init>", "()V", "Landroid/content/Context;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getButtonText", "(Landroid/content/Context;)Ljava/lang/String;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentSheetErrorAccessibilityDA implements com.disney.wdpro.commons.adapter.a<PaymentSheetErrorMessageDA.PaymentSheetErrorMessageViewHolder, PaymentSheetErrorMessageDA.PaymentSheetErrorRecyclerModel> {
    public static final int $stable = 0;

    private final String getButtonText(Context context) {
        String string = context.getResources().getString(R.string.opp_dine_payment_sheet_error_message_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public void onBindViewHolderAccessibility(@Nullable PaymentSheetErrorMessageDA.PaymentSheetErrorMessageViewHolder holder, @Nullable PaymentSheetErrorMessageDA.PaymentSheetErrorRecyclerModel item) {
        View view;
        Context context = (holder == null || (view = ((RecyclerView.g0) holder).itemView) == null) ? null : view.getContext();
        if (context == null || item == null || !item.getRetry()) {
            return;
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(getButtonText(context)).m(context.getString(R.string.accessibility_button_suffix));
        holder.setContentDescriptionToButton(dVar.p());
    }
}
