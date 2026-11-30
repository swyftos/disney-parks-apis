package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.common.model.TextButtonWithTextAppearance;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: TextButtonDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0013\u0014B\u001d\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TextButtonDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/TextButtonRM;", "layoutId", "", "onButtonClickListener", "Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$TextButtonListener;", "<init>", "(ILcom/go/disney/disneycruise/common/adapter/TextButtonDA$TextButtonListener;)V", "getOnButtonClickListener", "()Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$TextButtonListener;", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "textButtonRM", "ViewHolder", "TextButtonListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextButtonDA implements DelegateAdapter<ViewHolder, TextButtonRM> {
    private final int layoutId;
    private final TextButtonListener onButtonClickListener;

    /* JADX INFO: compiled from: TextButtonDA.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$TextButtonListener;", "", "onButtonClicked", "", "url", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TextButtonListener {
        void onButtonClicked(String url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextButtonDA() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public TextButtonDA(int i, TextButtonListener textButtonListener) {
        this.layoutId = i;
        this.onButtonClickListener = textButtonListener;
    }

    public /* synthetic */ TextButtonDA(int i, TextButtonListener textButtonListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R$layout.layout_text_button_item : i, (i2 & 2) != 0 ? null : textButtonListener);
    }

    public final TextButtonListener getOnButtonClickListener() {
        return this.onButtonClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.layoutId, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, TextButtonRM textButtonRM) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(textButtonRM);
    }

    /* JADX INFO: compiled from: TextButtonDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/TextButtonDA;Landroid/view/View;)V", Bind.ELEMENT, "", "textButtonRM", "Lcom/go/disney/disneycruise/common/adapter/TextButtonRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextButtonDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextButtonDA.kt\ncom/go/disney/disneycruise/common/adapter/TextButtonDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ TextButtonDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TextButtonDA textButtonDA, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = textButtonDA;
        }

        public final void bind(final TextButtonRM textButtonRM) {
            if (textButtonRM != null) {
                final TextButtonDA textButtonDA = this.this$0;
                if (this.itemView instanceof TextView) {
                    if (!(textButtonRM.getTextButtonState() instanceof TextButtonWithTextAppearance)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.itemView.setId(((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getTextViewId());
                    View view = this.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) view).setText(textButtonRM.getText());
                    this.itemView.setContentDescription(textButtonRM.getContentDescription());
                    Integer textAppearance = ((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getTextAppearance();
                    if (textAppearance != null) {
                        int iIntValue = textAppearance.intValue();
                        View view2 = this.itemView;
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) view2).setTextAppearance(iIntValue);
                    }
                    View view3 = this.itemView;
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginStart(this.itemView.getContext().getResources().getDimensionPixelSize(((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getMarginStart()));
                    marginLayoutParams.setMarginEnd(this.itemView.getContext().getResources().getDimensionPixelSize(((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getMarginEnd()));
                    marginLayoutParams.topMargin = this.itemView.getContext().getResources().getDimensionPixelSize(((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getTopMargin());
                    marginLayoutParams.bottomMargin = this.itemView.getContext().getResources().getDimensionPixelSize(((TextButtonWithTextAppearance) textButtonRM.getTextButtonState()).getBottomMargin());
                    view3.setLayoutParams(marginLayoutParams);
                    this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.TextButtonDA$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view4) {
                            TextButtonDA.ViewHolder.bind$lambda$3$lambda$2(textButtonDA, textButtonRM, view4);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2(TextButtonDA textButtonDA, TextButtonRM textButtonRM, View view) {
            TextButtonListener onButtonClickListener = textButtonDA.getOnButtonClickListener();
            if (onButtonClickListener != null) {
                onButtonClickListener.onButtonClicked(textButtonRM.getActionUrl());
            }
        }
    }
}
