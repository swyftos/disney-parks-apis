package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionSectionOptionView;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import gq.k;
import gq.m;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import op.d;
import op.e;
import op.g;
import pq.l;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002\u0015$B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$b;", "model", "", "d", "(Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$b;)V", "e", "()V", "", "sectionId", "Lpq/l;", "listener", "b", "(Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$b;Ljava/lang/String;Lpq/l;)V", "Landroid/view/View;", "root", "Landroid/view/View;", "backgroundFrameLayout", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "descriptionTextView", "Landroid/widget/TextView;", "iconTextView", "checkedOptionFormat", "Ljava/lang/String;", "uncheckedOptionFormat", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultipleSelectionSectionOptionView extends FrameLayout {
    private final FrameLayout backgroundFrameLayout;
    private final String checkedOptionFormat;
    private final TextView descriptionTextView;
    private final TextView iconTextView;
    private final View root;
    private final String uncheckedOptionFormat;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionSectionOptionView$b;", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "data", "", "index", "total", "<init>", "(Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;II)V", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "a", "()Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "I", "c", "()I", "d", "Landroid/text/Spanned;", "b", "()Landroid/text/Spanned;", "iconHtml", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        private final SelectableOptionWrapper data;
        private final int index;
        private final int total;

        public b(SelectableOptionWrapper selectableOptionWrapper, int i, int i2) {
            Intrinsics.checkNotNullParameter(selectableOptionWrapper, "data");
            this.data = selectableOptionWrapper;
            this.index = i;
            this.total = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SelectableOptionWrapper getData() {
            return this.data;
        }

        public final Spanned b() {
            try {
                String code = this.data.getOption().getCode();
                String strRemovePrefix = code != null ? StringsKt.removePrefix(code, "0x") : null;
                if (strRemovePrefix == null) {
                    return k.e("&#57668;");
                }
                return k.e("&#" + Long.parseLong(strRemovePrefix, 16) + ";");
            } catch (Exception unused) {
                return k.e("&#57668;");
            }
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTotal() {
            return this.total;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultipleSelectionSectionOptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        View viewI = m.i(this, e.dine_check_in_multiple_selection_section, true);
        this.root = viewI;
        View viewFindViewById = viewI.findViewById(d.backgroundFrameLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.backgroundFrameLayout = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewI.findViewById(d.descriptionTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.descriptionTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewI.findViewById(d.iconTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.iconTextView = (TextView) viewFindViewById3;
        String string = context.getString(g.dine_check_in_celebration_accessibility_description_checked);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.checkedOptionFormat = string;
        String string2 = context.getString(g.dine_check_in_celebration_accessibility_description_unchecked);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.uncheckedOptionFormat = string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(MultipleSelectionSectionOptionView multipleSelectionSectionOptionView, b bVar, l lVar, String str, View view) {
        multipleSelectionSectionOptionView.e();
        bVar.getData().c(multipleSelectionSectionOptionView.iconTextView.isSelected());
        lVar.B(str);
        multipleSelectionSectionOptionView.d(bVar);
    }

    private final void d(b model) {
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

    private final void e() {
        boolean z = !this.iconTextView.isSelected();
        this.iconTextView.setSelected(z);
        this.backgroundFrameLayout.setSelected(z);
    }

    public final void b(final b model, final String sectionId, final l listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.root;
        view.setOnClickListener(new View.OnClickListener() { // from class: tp.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MultipleSelectionSectionOptionView.c(this.a, model, listener, sectionId, view2);
            }
        });
        this.backgroundFrameLayout.setSelected(model.getData().getIsSelected());
        TextView textView = this.iconTextView;
        textView.setText(model.b());
        textView.setSelected(model.getData().getIsSelected());
        this.descriptionTextView.setText(model.getData().getOption().getText());
        d(model);
        m.o(view, true, new Pair(16, view.getContext().getString(g.dine_accessibility_toggle)));
    }

    public /* synthetic */ MultipleSelectionSectionOptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
