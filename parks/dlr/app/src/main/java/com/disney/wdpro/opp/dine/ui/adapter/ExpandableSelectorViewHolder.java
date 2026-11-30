package com.disney.wdpro.opp.dine.ui.adapter;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ExpandableSelectorItem;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.SelectorItemModel;
import com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001:\u00013B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0013¨\u00064"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", "listener", OppStringUtils.EMPTY_STRING, "customItemLayout", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;I)V", "Lcom/disney/wdpro/opp/dine/ui/model/ExpandableSelectorItem;", "model", OppStringUtils.EMPTY_STRING, "bindOptions", "(Lcom/disney/wdpro/opp/dine/ui/model/ExpandableSelectorItem;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", "I", "section", "Landroid/view/View;", "getSection", "()Landroid/view/View;", "setSection", "(Landroid/view/View;)V", "container", "getContainer", "setContainer", "Landroid/widget/TextView;", "textTitle", "Landroid/widget/TextView;", "getTextTitle", "()Landroid/widget/TextView;", "setTextTitle", "(Landroid/widget/TextView;)V", "currentSelection", "getCurrentSelection", "setCurrentSelection", "Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;", "expandableSelector", "Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;", "getExpandableSelector", "()Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;", "setExpandableSelector", "(Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;)V", "Landroid/graphics/Typeface;", "avenirHeavyTypeFace", "Landroid/graphics/Typeface;", "avenirRomanTypeFace", "singleSelectionTextColor", "ActionListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpandableSelectorViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandableSelectorViewHolder.kt\ncom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1878#2,3:93\n*S KotlinDebug\n*F\n+ 1 ExpandableSelectorViewHolder.kt\ncom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder\n*L\n70#1:93,3\n*E\n"})
public abstract class ExpandableSelectorViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private Typeface avenirHeavyTypeFace;

    @NotNull
    private final Typeface avenirRomanTypeFace;

    @NotNull
    private View container;

    @NotNull
    private TextView currentSelection;
    private final int customItemLayout;

    @NotNull
    private ExpandableFlowLayout expandableSelector;

    @Nullable
    private final ActionListener listener;

    @NotNull
    private View section;
    private final int singleSelectionTextColor;

    @NotNull
    private TextView textTitle;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", OppStringUtils.EMPTY_STRING, "onExpandableSelectorClicked", OppStringUtils.EMPTY_STRING, "onExpandableSelectorButton", "buttonId", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onExpandableSelectorButton(@NotNull String buttonId);

        void onExpandableSelectorClicked();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableSelectorViewHolder(@NotNull View view, @Nullable ActionListener actionListener, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.listener = actionListener;
        this.customItemLayout = i;
        View viewFindViewById = view.findViewById(R.id.section);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.section = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.container = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.titleText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.textTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.currentSelectionText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.currentSelection = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.expandableSelector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.expandableSelector = (ExpandableFlowLayout) viewFindViewById5;
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(view.getContext());
        Intrinsics.checkNotNullExpressionValue(typefaceD, "getTWDCFontHeavyTypeface(...)");
        this.avenirHeavyTypeFace = typefaceD;
        Typeface typefaceD2 = com.disney.wdpro.support.font.a.d(view.getContext());
        Intrinsics.checkNotNullExpressionValue(typefaceD2, "getTWDCFontHeavyTypeface(...)");
        this.avenirRomanTypeFace = typefaceD2;
        this.singleSelectionTextColor = androidx.core.content.a.getColor(view.getContext(), R.color.opp_dine_gating_copy_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(ExpandableSelectorViewHolder expandableSelectorViewHolder, View view) {
        ActionListener actionListener = expandableSelectorViewHolder.listener;
        if (actionListener != null) {
            actionListener.onExpandableSelectorClicked();
        }
    }

    private final void bindOptions(ExpandableSelectorItem model) {
        this.expandableSelector.removeAllViews();
        this.expandableSelector.resetView();
        boolean isExpanded = model.getIsExpanded();
        this.expandableSelector.setExpanded(isExpanded);
        this.expandableSelector.setVisibility(isExpanded ? 0 : 8);
        this.currentSelection.setVisibility(isExpanded ? 8 : 0);
        List<SelectorItemModel> listItems = model.items();
        List<SelectorItemModel> list = listItems;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (listItems.size() == 1) {
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExpandableSelectorViewHolder.bindOptions$lambda$0(view);
                }
            });
            this.expandableSelector.setExpanded(false);
            this.expandableSelector.setVisibility(8);
            this.currentSelection.setText(listItems.get(0).getDisplayText());
            this.currentSelection.setTextColor(this.singleSelectionTextColor);
            return;
        }
        int i = 0;
        for (Object obj : listItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SelectorItemModel selectorItemModel = (SelectorItemModel) obj;
            View viewInflate = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext()).inflate(this.customItemLayout, (ViewGroup) this.expandableSelector, false);
            View viewFindViewById = viewInflate.findViewById(R.id.selectorButton);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            boolean isSelected = selectorItemModel.getIsSelected();
            textView.setText(selectorItemModel.getDisplayText());
            textView.setSelected(isSelected);
            textView.setTypeface(isSelected ? this.avenirHeavyTypeFace : this.avenirRomanTypeFace);
            viewInflate.setSelected(isSelected);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ExpandableSelectorViewHolder.bindOptions$lambda$1$0(this.a, selectorItemModel, view);
                }
            });
            this.expandableSelector.addView(viewInflate);
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindOptions$lambda$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindOptions$lambda$1$0(ExpandableSelectorViewHolder expandableSelectorViewHolder, SelectorItemModel selectorItemModel, View view) {
        ActionListener actionListener = expandableSelectorViewHolder.listener;
        if (actionListener != null) {
            actionListener.onExpandableSelectorButton(selectorItemModel.getId());
        }
    }

    public final void bind(@NotNull PackagingOptionsRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.textTitle.setText(model.title);
        this.currentSelection.setText(model.currentSelection);
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableSelectorViewHolder.bind$lambda$0(this.a, view);
            }
        });
        bindOptions(model);
    }

    @NotNull
    public final View getContainer() {
        return this.container;
    }

    @NotNull
    public final TextView getCurrentSelection() {
        return this.currentSelection;
    }

    @NotNull
    public final ExpandableFlowLayout getExpandableSelector() {
        return this.expandableSelector;
    }

    @NotNull
    public final View getSection() {
        return this.section;
    }

    @NotNull
    public final TextView getTextTitle() {
        return this.textTitle;
    }

    public final void setContainer(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.container = view;
    }

    public final void setCurrentSelection(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.currentSelection = textView;
    }

    public final void setExpandableSelector(@NotNull ExpandableFlowLayout expandableFlowLayout) {
        Intrinsics.checkNotNullParameter(expandableFlowLayout, "<set-?>");
        this.expandableSelector = expandableFlowLayout;
    }

    public final void setSection(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.section = view;
    }

    public final void setTextTitle(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textTitle = textView;
    }

    public /* synthetic */ ExpandableSelectorViewHolder(View view, ActionListener actionListener, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i2 & 2) != 0 ? null : actionListener, (i2 & 4) != 0 ? R.layout.opp_dine_expandable_selector_button : i);
    }
}
