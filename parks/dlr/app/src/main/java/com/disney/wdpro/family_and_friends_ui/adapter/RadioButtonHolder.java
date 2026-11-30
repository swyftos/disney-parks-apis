package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.RadioButtonViewType;
import com.disney.wdpro.family_and_friends_ui.ui.view.AccessibilityRadioButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "parent", "Landroid/view/ViewGroup;", TtmlNode.TAG_LAYOUT, "", "optionSelectedListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "<init>", "(Landroid/view/ViewGroup;ILcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;)V", "item", "getItem", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "setItem", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "optionsTitle", "Landroid/widget/TextView;", "getOptionsTitle", "()Landroid/widget/TextView;", "descriptionText", "getDescriptionText", "optionsGroup", "Landroid/widget/RadioGroup;", "getOptionsGroup", "()Landroid/widget/RadioGroup;", "radioButtonFirstOption", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton;", "getRadioButtonFirstOption", "()Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton;", "radioButtonSecondOption", "getRadioButtonSecondOption", "radioButtonThirdOption", "getRadioButtonThirdOption", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RadioButtonHolder<T extends RadioButtonAdapter.RadioButtonViewType> extends FadeViewHolder {

    @NotNull
    private final TextView descriptionText;

    @Nullable
    private T item;

    @NotNull
    private final RadioGroup optionsGroup;

    @NotNull
    private final TextView optionsTitle;

    @NotNull
    private final AccessibilityRadioButton radioButtonFirstOption;

    @NotNull
    private final AccessibilityRadioButton radioButtonSecondOption;

    @NotNull
    private final AccessibilityRadioButton radioButtonThirdOption;

    /* JADX WARN: Illegal instructions before constructor call */
    public RadioButtonHolder(@NotNull ViewGroup viewGroup, int i, @Nullable final RadioButtonAdapter.OptionSelectedListener<T> optionSelectedListener) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        super(viewInflate);
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.label_options);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.optionsTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.options_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.descriptionText = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.options_radio_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        RadioGroup radioGroup = (RadioGroup) viewFindViewById3;
        this.optionsGroup = radioGroup;
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.chk_box_first_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.radioButtonFirstOption = (AccessibilityRadioButton) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.chk_box_second_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.radioButtonSecondOption = (AccessibilityRadioButton) viewFindViewById5;
        View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.chk_box_third_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.radioButtonThirdOption = (AccessibilityRadioButton) viewFindViewById6;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.p
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i2) {
                RadioButtonHolder._init_$lambda$0(this.a, optionSelectedListener, radioGroup2, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(final RadioButtonHolder radioButtonHolder, final RadioButtonAdapter.OptionSelectedListener optionSelectedListener, RadioGroup radioGroup, final int i) {
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        ((RecyclerView.g0) radioButtonHolder).itemView.post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.q
            @Override // java.lang.Runnable
            public final void run() {
                RadioButtonHolder.d(optionSelectedListener, radioButtonHolder, i);
            }
        });
    }

    public static void d(RadioButtonAdapter.OptionSelectedListener optionSelectedListener, RadioButtonHolder radioButtonHolder, int i) {
        RadioButtonAdapter.OptionSelectedListener.SelectedOption selectedOption;
        if (optionSelectedListener != null) {
            T t = radioButtonHolder.item;
            Intrinsics.checkNotNull(t);
            if (i == R.id.chk_box_second_option) {
                selectedOption = RadioButtonAdapter.OptionSelectedListener.SelectedOption.SECOND_OPTION;
            } else {
                selectedOption = i == R.id.chk_box_third_option ? RadioButtonAdapter.OptionSelectedListener.SelectedOption.THIRD_OPTION : RadioButtonAdapter.OptionSelectedListener.SelectedOption.FIRST_OPTION;
            }
            optionSelectedListener.onCheckedOptionSelected(t, selectedOption);
        }
    }

    @NotNull
    public final TextView getDescriptionText() {
        return this.descriptionText;
    }

    @Nullable
    public final T getItem() {
        return this.item;
    }

    @NotNull
    public final RadioGroup getOptionsGroup() {
        return this.optionsGroup;
    }

    @NotNull
    public final TextView getOptionsTitle() {
        return this.optionsTitle;
    }

    @NotNull
    public final AccessibilityRadioButton getRadioButtonFirstOption() {
        return this.radioButtonFirstOption;
    }

    @NotNull
    public final AccessibilityRadioButton getRadioButtonSecondOption() {
        return this.radioButtonSecondOption;
    }

    @NotNull
    public final AccessibilityRadioButton getRadioButtonThirdOption() {
        return this.radioButtonThirdOption;
    }

    public final void setItem(@Nullable T t) {
        this.item = t;
    }
}
