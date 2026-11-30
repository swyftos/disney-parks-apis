package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.SectionUpdatesListener;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "root", "Landroid/view/View;", "backgroundFrameLayout", "descriptionTextView", "Landroid/widget/TextView;", "iconTextView", "checkedOptionFormat", "", "uncheckedOptionFormat", "initialize", "", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$Model;", "sectionId", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "updateContentDescription", "updateSelection", "Model", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultipleSelectionSectionOptionView extends FrameLayout {

    @NotNull
    public static final String DEFAULT_CELEBRATION_ICON = "&#57668;";

    @NotNull
    private final FrameLayout backgroundFrameLayout;

    @NotNull
    private final String checkedOptionFormat;

    @NotNull
    private final TextView descriptionTextView;

    @NotNull
    private final TextView iconTextView;

    @NotNull
    private final View root;

    @NotNull
    private final String uncheckedOptionFormat;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionSectionOptionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$0(MultipleSelectionSectionOptionView multipleSelectionSectionOptionView, Model model, SectionUpdatesListener sectionUpdatesListener, String str, View view) {
        multipleSelectionSectionOptionView.updateSelection();
        model.getData().setSelected(multipleSelectionSectionOptionView.iconTextView.isSelected());
        sectionUpdatesListener.onMultiSelectionOptionClicked(str);
        multipleSelectionSectionOptionView.updateContentDescription(model);
    }

    private final void updateContentDescription(Model model) {
        String str;
        View view = this.root;
        if (model.getData().getIsSelected()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(this.checkedOptionFormat, Arrays.copyOf(new Object[]{model.getData().getOption().getText(), Integer.valueOf(model.getIndex()), Integer.valueOf(model.getTotal())}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(this.uncheckedOptionFormat, Arrays.copyOf(new Object[]{model.getData().getOption().getText(), Integer.valueOf(model.getIndex()), Integer.valueOf(model.getTotal())}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        view.setContentDescription(str);
    }

    private final void updateSelection() {
        boolean z = !this.iconTextView.isSelected();
        this.iconTextView.setSelected(z);
        this.backgroundFrameLayout.setSelected(z);
    }

    public final void initialize(@NotNull final Model model, @NotNull final String sectionId, @NotNull final SectionUpdatesListener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.root;
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MultipleSelectionSectionOptionView.initialize$lambda$0$0(this.a, model, listener, sectionId, view2);
            }
        });
        this.backgroundFrameLayout.setSelected(model.getData().getIsSelected());
        TextView textView = this.iconTextView;
        textView.setText(model.getIconHtml());
        textView.setSelected(model.getData().getIsSelected());
        this.descriptionTextView.setText(model.getData().getOption().getText());
        updateContentDescription(model);
        ViewExtKt.setAccessibilityDelegateActions(view, true, new Pair(16, view.getContext().getString(R.string.dine_accessibility_toggle)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionSectionOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$Model;", "", "data", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "index", "", "total", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;II)V", "getData", "()Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "getIndex", "()I", "getTotal", "iconHtml", "Landroid/text/Spanned;", "getIconHtml", "()Landroid/text/Spanned;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model {
        public static final int $stable = 8;

        @NotNull
        private final SelectableOptionWrapper data;
        private final int index;
        private final int total;

        public Model(@NotNull SelectableOptionWrapper selectableOptionWrapper, int i, int i2) {
            Intrinsics.checkNotNullParameter(selectableOptionWrapper, "data");
            this.data = selectableOptionWrapper;
            this.index = i;
            this.total = i2;
        }

        @NotNull
        public final SelectableOptionWrapper getData() {
            return this.data;
        }

        @NotNull
        public final Spanned getIconHtml() {
            try {
                String code = this.data.getOption().getCode();
                String strRemovePrefix = code != null ? StringsKt.removePrefix(code, "0x") : null;
                if (strRemovePrefix == null) {
                    return StringExtKt.toHtml(MultipleSelectionSectionOptionView.DEFAULT_CELEBRATION_ICON);
                }
                return StringExtKt.toHtml("&#" + Long.parseLong(strRemovePrefix, 16) + EventConstantsKt.CHECK_IN_SEMICOLON_SYMBOL);
            } catch (Exception unused) {
                return StringExtKt.toHtml(MultipleSelectionSectionOptionView.DEFAULT_CELEBRATION_ICON);
            }
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getTotal() {
            return this.total;
        }

        public /* synthetic */ Model(SelectableOptionWrapper selectableOptionWrapper, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(selectableOptionWrapper, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionSectionOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = ViewExtKt.inflate(this, R.layout.dine_check_in_multiple_selection_section, true);
        this.root = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.backgroundFrameLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.backgroundFrameLayout = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.descriptionTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.descriptionTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.iconTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.iconTextView = (TextView) viewFindViewById3;
        String string = context.getString(R.string.dine_check_in_celebration_accessibility_description_checked);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.checkedOptionFormat = string;
        String string2 = context.getString(R.string.dine_check_in_celebration_accessibility_description_unchecked);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.uncheckedOptionFormat = string2;
    }

    public /* synthetic */ MultipleSelectionSectionOptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
