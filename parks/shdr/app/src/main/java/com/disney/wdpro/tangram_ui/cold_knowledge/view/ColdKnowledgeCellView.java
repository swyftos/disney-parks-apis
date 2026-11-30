package com.disney.wdpro.tangram_ui.cold_knowledge.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.bumptech.glide.Glide;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.cold_knowledge.ColdKnowledgeHelper;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.ColdKnowledgeViewDate;
import com.disney.wdpro.tangram_ui.databinding.ViewColdKnowledLayoutBinding;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/view/ColdKnowledgeCellView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewColdKnowledLayoutBinding;", "optionViewA", "getOptionViewA", "()Landroid/widget/FrameLayout;", "optionViewB", "getOptionViewB", "questionTextView", "Lcom/google/android/material/textview/MaterialTextView;", "getQuestionTextView", "()Lcom/google/android/material/textview/MaterialTextView;", "coldKnowledgeViewDate", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ColdKnowledgeViewDate;", "onClickOption", "", "view", "Landroid/view/View;", "bindViewData", "haveQuestion", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColdKnowledgeCellView extends FrameLayout {
    private ColdKnowledgeViewDate coldKnowledgeViewDate;
    private final FrameLayout optionViewA;
    private final FrameLayout optionViewB;
    private final MaterialTextView questionTextView;
    private final ViewColdKnowledLayoutBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColdKnowledgeCellView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColdKnowledgeCellView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColdKnowledgeCellView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewColdKnowledLayoutBinding viewColdKnowledLayoutBindingInflate = ViewColdKnowledLayoutBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewColdKnowledLayoutBindingInflate, "inflate(...)");
        this.viewBinding = viewColdKnowledLayoutBindingInflate;
        FrameLayout optionA = viewColdKnowledLayoutBindingInflate.optionA;
        Intrinsics.checkNotNullExpressionValue(optionA, "optionA");
        this.optionViewA = optionA;
        FrameLayout optionB = viewColdKnowledLayoutBindingInflate.optionB;
        Intrinsics.checkNotNullExpressionValue(optionB, "optionB");
        this.optionViewB = optionB;
        MaterialTextView question = viewColdKnowledLayoutBindingInflate.question;
        Intrinsics.checkNotNullExpressionValue(question, "question");
        this.questionTextView = question;
        addView(viewColdKnowledLayoutBindingInflate.getRoot());
    }

    public /* synthetic */ ColdKnowledgeCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    public final void bindViewData(ColdKnowledgeViewDate coldKnowledgeViewDate) {
        Intrinsics.checkNotNullParameter(coldKnowledgeViewDate, "coldKnowledgeViewDate");
        this.coldKnowledgeViewDate = coldKnowledgeViewDate;
        Glide.with(getContext()).load(coldKnowledgeViewDate.getUri()).into(this.viewBinding.backgroundImageView);
        this.viewBinding.question.setText(coldKnowledgeViewDate.getQuestion());
        ColdKnowledgeHelper.Companion companion = ColdKnowledgeHelper.INSTANCE;
        FrameLayout optionA = this.viewBinding.optionA;
        Intrinsics.checkNotNullExpressionValue(optionA, "optionA");
        companion.refreshItems(optionA, coldKnowledgeViewDate.getOptionList().get(0), companion.judgeShowType(coldKnowledgeViewDate.getSelectedIndex(), coldKnowledgeViewDate.getAnswerIndex(), 0));
        FrameLayout optionB = this.viewBinding.optionB;
        Intrinsics.checkNotNullExpressionValue(optionB, "optionB");
        companion.refreshItems(optionB, coldKnowledgeViewDate.getOptionList().get(1), companion.judgeShowType(coldKnowledgeViewDate.getSelectedIndex(), coldKnowledgeViewDate.getAnswerIndex(), 1));
    }

    public final FrameLayout getOptionViewA() {
        return this.optionViewA;
    }

    public final FrameLayout getOptionViewB() {
        return this.optionViewB;
    }

    public final MaterialTextView getQuestionTextView() {
        return this.questionTextView;
    }

    public final boolean haveQuestion() {
        ColdKnowledgeViewDate coldKnowledgeViewDate = this.coldKnowledgeViewDate;
        if (coldKnowledgeViewDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
            coldKnowledgeViewDate = null;
        }
        return coldKnowledgeViewDate.getResult() != null;
    }

    public final void onClickOption(View view) {
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        ColdKnowledgeViewDate coldKnowledgeViewDate = this.coldKnowledgeViewDate;
        if (coldKnowledgeViewDate == null) {
            return;
        }
        ColdKnowledgeViewDate coldKnowledgeViewDate2 = null;
        if (coldKnowledgeViewDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
            coldKnowledgeViewDate = null;
        }
        if (coldKnowledgeViewDate.getResult() != null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.option_a) {
            num = 0;
        } else {
            num = id == R.id.option_b ? 1 : null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            ColdKnowledgeViewDate coldKnowledgeViewDate3 = this.coldKnowledgeViewDate;
            if (coldKnowledgeViewDate3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
                coldKnowledgeViewDate3 = null;
            }
            coldKnowledgeViewDate3.setSelectedIndex(num);
            ColdKnowledgeHelper.Companion companion = ColdKnowledgeHelper.INSTANCE;
            FrameLayout optionA = this.viewBinding.optionA;
            Intrinsics.checkNotNullExpressionValue(optionA, "optionA");
            ColdKnowledgeViewDate coldKnowledgeViewDate4 = this.coldKnowledgeViewDate;
            if (coldKnowledgeViewDate4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
                coldKnowledgeViewDate4 = null;
            }
            Integer selectedIndex = coldKnowledgeViewDate4.getSelectedIndex();
            ColdKnowledgeViewDate coldKnowledgeViewDate5 = this.coldKnowledgeViewDate;
            if (coldKnowledgeViewDate5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
                coldKnowledgeViewDate5 = null;
            }
            companion.switchTypeWithTransition(optionA, companion.judgeShowType(selectedIndex, coldKnowledgeViewDate5.getAnswerIndex(), 0), companion.judgeAnimationType(iIntValue, 0));
            FrameLayout optionB = this.viewBinding.optionB;
            Intrinsics.checkNotNullExpressionValue(optionB, "optionB");
            ColdKnowledgeViewDate coldKnowledgeViewDate6 = this.coldKnowledgeViewDate;
            if (coldKnowledgeViewDate6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
                coldKnowledgeViewDate6 = null;
            }
            Integer selectedIndex2 = coldKnowledgeViewDate6.getSelectedIndex();
            ColdKnowledgeViewDate coldKnowledgeViewDate7 = this.coldKnowledgeViewDate;
            if (coldKnowledgeViewDate7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coldKnowledgeViewDate");
            } else {
                coldKnowledgeViewDate2 = coldKnowledgeViewDate7;
            }
            companion.switchTypeWithTransition(optionB, companion.judgeShowType(selectedIndex2, coldKnowledgeViewDate2.getAnswerIndex(), 1), companion.judgeAnimationType(iIntValue, 1));
        }
    }
}
