package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0015\u0016\u0017\u0014B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;", "getActions", "()Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;", "Companion", "PaymentSheetErrorActions", "PaymentSheetErrorMessageViewHolder", "PaymentSheetErrorRecyclerModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentSheetErrorMessageDA implements com.disney.wdpro.commons.adapter.c<PaymentSheetErrorMessageViewHolder, PaymentSheetErrorRecyclerModel> {
    public static final int VIEW_TYPE = 12000;

    @NotNull
    private final PaymentSheetErrorActions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PaymentSheetErrorActions {
        void onRetry(int errorType);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA;Landroid/view/View;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initViews", "(Z)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", "setActionButtonListener", "(ZI)V", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "item", "setViewsText", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;)V", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setContentDescriptionToButton", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "message", "actionButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PaymentSheetErrorMessageViewHolder extends RecyclerView.g0 {
        private TextView actionButton;
        private TextView header;
        private TextView message;
        final /* synthetic */ PaymentSheetErrorMessageDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentSheetErrorMessageViewHolder(@NotNull PaymentSheetErrorMessageDA paymentSheetErrorMessageDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = paymentSheetErrorMessageDA;
        }

        private final void initViews(boolean withRetry) {
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_payment_sheet_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.header = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_payment_sheet_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.message = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_payment_sheet_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById3;
            this.actionButton = textView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                textView = null;
            }
            textView.setVisibility(withRetry ? 0 : 8);
        }

        private final void setActionButtonListener(boolean withRetry, final int errorType) {
            if (withRetry) {
                TextView textView = this.actionButton;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                    textView = null;
                }
                final PaymentSheetErrorMessageDA paymentSheetErrorMessageDA = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.review.adapter.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaymentSheetErrorMessageDA.PaymentSheetErrorMessageViewHolder.setActionButtonListener$lambda$0(paymentSheetErrorMessageDA, errorType, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setActionButtonListener$lambda$0(PaymentSheetErrorMessageDA paymentSheetErrorMessageDA, int i, View view) {
            paymentSheetErrorMessageDA.getActions().onRetry(i);
        }

        private final void setViewsText(PaymentSheetErrorRecyclerModel item) {
            int errorType = item.getErrorType();
            if (errorType == 0 || errorType == 1 || errorType == 2) {
                TextView textView = this.header;
                TextView textView2 = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("header");
                    textView = null;
                }
                textView.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.opp_dine_payment_sheet_error_message_title));
                TextView textView3 = this.message;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("message");
                    textView3 = null;
                }
                textView3.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.opp_dine_payment_sheet_error_message_subtitle));
                TextView textView4 = this.actionButton;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                } else {
                    textView2 = textView4;
                }
                textView2.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getString(R.string.opp_dine_payment_sheet_error_message_button));
            }
        }

        public final void bind(@NotNull PaymentSheetErrorRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            initViews(item.getRetry());
            setActionButtonListener(item.getRetry(), item.getErrorType());
            setViewsText(item);
        }

        public final void setContentDescriptionToButton(@Nullable CharSequence contentDescription) {
            TextView textView = this.actionButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                textView = null;
            }
            textView.setContentDescription(contentDescription);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "retry", "<init>", "(IZ)V", "getErrorType", "()I", "withRetry", "()Z", "getViewType", "I", "Z", "Companion", "PaymentSheetErrorType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PaymentSheetErrorRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
        public static final int INITIALIZATION_ERROR_403 = 1;
        public static final int INITIALIZATION_ERROR_GENERIC = 0;
        public static final int INITIALIZATION_ERROR_HIGH_TRUST = 2;
        private int errorType;
        private boolean retry;
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel$PaymentSheetErrorType;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface PaymentSheetErrorType {
        }

        public PaymentSheetErrorRecyclerModel(int i, boolean z) {
            super(false, 1, (DefaultConstructorMarker) null);
            this.errorType = i;
            this.retry = z;
        }

        public final int getErrorType() {
            return this.errorType;
        }

        public int getViewType() {
            return PaymentSheetErrorMessageDA.VIEW_TYPE;
        }

        /* JADX INFO: renamed from: withRetry, reason: from getter */
        public final boolean getRetry() {
            return this.retry;
        }
    }

    public PaymentSheetErrorMessageDA(@NotNull PaymentSheetErrorActions paymentSheetErrorActions) {
        Intrinsics.checkNotNullParameter(paymentSheetErrorActions, "actions");
        this.actions = paymentSheetErrorActions;
    }

    @NotNull
    public final PaymentSheetErrorActions getActions() {
        return this.actions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PaymentSheetErrorMessageViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.opp_dine_payment_sheet_error_message, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new PaymentSheetErrorMessageViewHolder(this, viewInflate);
    }

    public void onBindViewHolder(@NotNull PaymentSheetErrorMessageViewHolder holder, @NotNull PaymentSheetErrorRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
