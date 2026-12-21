package com.go.disney.disneycruise.widget.adapter.delegate;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentTermsConditionsSectionItem;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DepositPaymentTermsConditionsDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentTermsConditionsSectionItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$DepositPaymentTermsConditionsListener;", "linkListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$DepositPaymentTermsConditionsListener;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "DepositPaymentTermsConditionsListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DepositPaymentTermsConditionsDelegate implements Delegate<ViewHolder, DepositPaymentTermsConditionsSectionItem> {
    private final OnHyperlinkClickListener linkListener;
    private final DepositPaymentTermsConditionsListener listener;

    /* JADX INFO: compiled from: DepositPaymentTermsConditionsDelegate.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$DepositPaymentTermsConditionsListener;", "", "onDepositPaymentTermsLinkClicked", "", "url", "", "onTermsCheckChanged", "checked", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DepositPaymentTermsConditionsListener {
        void onDepositPaymentTermsLinkClicked(String url);

        void onTermsCheckChanged(boolean checked);
    }

    public DepositPaymentTermsConditionsDelegate(DepositPaymentTermsConditionsListener depositPaymentTermsConditionsListener, OnHyperlinkClickListener onHyperlinkClickListener) {
        Intrinsics.checkNotNullParameter(depositPaymentTermsConditionsListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(onHyperlinkClickListener, "linkListener");
        this.listener = depositPaymentTermsConditionsListener;
        this.linkListener = onHyperlinkClickListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, DepositPaymentTermsConditionsSectionItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DepositPaymentTermsConditionsDelegate.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/widget/adapter/delegate/DepositPaymentTermsConditionsDelegate;Landroid/view/ViewGroup;)V", "checkbox", "Landroid/widget/CheckBox;", "label", "Landroid/widget/TextView;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "bind", "", "item", "Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentTermsConditionsSectionItem;", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private AccessibilityManager accessibilityManager;
        private final CheckBox checkbox;
        private final TextView label;
        final /* synthetic */ DepositPaymentTermsConditionsDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DepositPaymentTermsConditionsDelegate depositPaymentTermsConditionsDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_deposit_payment_terms_conditions, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = depositPaymentTermsConditionsDelegate;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_checkbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.checkbox = (CheckBox) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.deposit_payment_terms_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.label = (TextView) viewFindViewById2;
        }

        public final void bind$dcl_commons_release(DepositPaymentTermsConditionsSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.label.setText(StringUtils.splitIntoTextSections(item.getLabel()).get(0).getContent());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            String content = StringUtils.splitIntoTextSections(item.getLabel()).get(0).getContent();
            if (StringUtils.hasHyperlink(content)) {
                objectRef.element = StringUtils.getHyperlinkList(content).get(0).getLink();
                SpannableString markups = StringUtils.parseMarkups(content, this.this$0.linkListener);
                this.label.setMovementMethod(LinkMovementMethod.getInstance());
                this.label.setText(markups);
            } else {
                this.label.setText(content);
            }
            CheckBox checkBox = this.checkbox;
            final DepositPaymentTermsConditionsDelegate depositPaymentTermsConditionsDelegate = this.this$0;
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTermsConditionsDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    DepositPaymentTermsConditionsDelegate.ViewHolder.bind$lambda$0(depositPaymentTermsConditionsDelegate, compoundButton, z);
                }
            });
            this.label.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.deposit_payment_terms_conditions_link_accessibility) + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_future_cruise_button));
            this.checkbox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.deposit_payment_terms_conditions_label_accessibility));
            Object systemService = ((RecyclerView.ViewHolder) this).itemView.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            this.accessibilityManager = (AccessibilityManager) systemService;
            TextView textView = this.label;
            final DepositPaymentTermsConditionsDelegate depositPaymentTermsConditionsDelegate2 = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.DepositPaymentTermsConditionsDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DepositPaymentTermsConditionsDelegate.ViewHolder.bind$lambda$1(this.f$0, depositPaymentTermsConditionsDelegate2, objectRef, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(DepositPaymentTermsConditionsDelegate depositPaymentTermsConditionsDelegate, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            depositPaymentTermsConditionsDelegate.listener.onTermsCheckChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(ViewHolder viewHolder, DepositPaymentTermsConditionsDelegate depositPaymentTermsConditionsDelegate, Ref.ObjectRef objectRef, View view) {
            AccessibilityManager accessibilityManager = viewHolder.accessibilityManager;
            AccessibilityManager accessibilityManager2 = null;
            if (accessibilityManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
                accessibilityManager = null;
            }
            if (accessibilityManager.isEnabled()) {
                AccessibilityManager accessibilityManager3 = viewHolder.accessibilityManager;
                if (accessibilityManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
                } else {
                    accessibilityManager2 = accessibilityManager3;
                }
                if (accessibilityManager2.isTouchExplorationEnabled()) {
                    depositPaymentTermsConditionsDelegate.listener.onDepositPaymentTermsLinkClicked((String) objectRef.element);
                }
            }
        }
    }
}
