package com.disney.wdpro.eservices_ui.olci.ui.adapters.review;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewTermsConditionsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001a\u001bB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J)\u0010\u0013\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u0017\u001a\u0002H\u00152\u0006\u0010\u0018\u001a\u0002H\u0016H\u0016¢\u0006\u0002\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;", "getListener", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;", "setListener", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;)V", BuildConfig.FLAVOR, "", "getKey", "()I", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "TermsConditionsListener", "TermsConditionsViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewTermsAdapter implements ReviewDelegateAdapter<TermsConditionsViewHolder, ReviewViewModel> {
    public static final int $stable = 8;

    @Nullable
    private TermsConditionsListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;", "", "onTermsConditionsTap", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TermsConditionsListener {
        void onTermsConditionsTap();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewTermsConditionsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewTermsConditionsBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewTermsConditionsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewTermsConditionsBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TermsConditionsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewTermsConditionsBinding binding;
        final /* synthetic */ ReviewTermsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TermsConditionsViewHolder(@NotNull ReviewTermsAdapter reviewTermsAdapter, ReviewTermsConditionsBinding reviewTermsConditionsBinding) {
            super(reviewTermsConditionsBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewTermsConditionsBinding, "binding");
            this.this$0 = reviewTermsAdapter;
            this.binding = reviewTermsConditionsBinding;
        }

        @NotNull
        public final ReviewTermsConditionsBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public ReviewTermsAdapter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$0(com.disney.wdpro.support.util.b bVar, ReviewTermsAdapter reviewTermsAdapter, View view) {
        TermsConditionsListener termsConditionsListener;
        if (!bVar.w() || (termsConditionsListener = reviewTermsAdapter.listener) == null || termsConditionsListener == null) {
            return;
        }
        termsConditionsListener.onTermsConditionsTap();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public int getKey() {
        return 7;
    }

    @Nullable
    public final TermsConditionsListener getListener() {
        return this.listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    public <VH, T> void onBindViewHolder(final VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewTermsAdapter.TermsConditionsViewHolder");
        TermsConditionsViewHolder termsConditionsViewHolder = (TermsConditionsViewHolder) holder;
        Context context = ((RecyclerView.g0) termsConditionsViewHolder).itemView.getContext();
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel");
        TermsAndConditionsSection termsAndConditionsSection = ((ReviewViewModel) item).getTermsAndConditionsSection();
        String description = termsAndConditionsSection != null ? termsAndConditionsSection.getDescription() : null;
        String linkText = termsAndConditionsSection != null ? termsAndConditionsSection.getLinkText() : null;
        int length = description != null ? description.length() : 0;
        int length2 = linkText != null ? linkText.length() : 0;
        final com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(context);
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewTermsAdapter$onBindViewHolder$clickablePartText$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                ReviewTermsAdapter.TermsConditionsListener listener;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (this.this$0.getListener() == null || (listener = this.this$0.getListener()) == null) {
                    return;
                }
                listener.onTermsConditionsTap();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(androidx.core.content.a.getColor(((RecyclerView.g0) ((ReviewTermsAdapter.TermsConditionsViewHolder) holder)).itemView.getContext(), R.color.link));
            }
        };
        SpannableString spannableString = new SpannableString(description + " " + linkText);
        int i = length + 1;
        spannableString.setSpan(clickableSpan, i, length2 + i, 33);
        TextView textView = termsConditionsViewHolder.getBinding().txtReviewTermsConditions;
        textView.setText(spannableString);
        textView.setContentDescription("");
        if (bVarR != null) {
            if (!bVarR.w()) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.review.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewTermsAdapter.onBindViewHolder$lambda$1$0(bVarR, this, view);
                }
            });
        }
    }

    public final void setListener(@Nullable TermsConditionsListener termsConditionsListener) {
        this.listener = termsConditionsListener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewDelegateAdapter
    @NotNull
    public TermsConditionsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ReviewTermsConditionsBinding reviewTermsConditionsBindingInflate = ReviewTermsConditionsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(reviewTermsConditionsBindingInflate, "inflate(...)");
        return new TermsConditionsViewHolder(this, reviewTermsConditionsBindingInflate);
    }
}
