package com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioTransactionViewState;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioTransactionView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0010\u00103\u001a\u0002002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u00104\u001a\u0002002\b\u0010+\u001a\u0004\u0018\u00010\u0018J\u0010\u00105\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010\u0018R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001d\u0010\u001bR\"\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001f\u0010\u001bR\"\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b!\u0010\u001bR\"\u0010\"\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b#\u0010\u001bR(\u0010$\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u001bR(\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010&\"\u0004\b*\u0010\u001bR\"\u0010+\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b,\u0010\u001bR\"\u0010-\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b.\u0010\u001b¨\u00067"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "interactionListener", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "titleTextView", "Landroid/widget/TextView;", "tvTransactionTime", "amountTextView", "tvTransactionDate", "transactionType", "addTipCta", "viewDetailsCta", "transactionTitleAmountLayout", "transactionDivider", "Landroid/view/View;", "value", "", "titleText", "setTitleText", "(Ljava/lang/String;)V", "transactionDate", "setTransactionDate", "transactionTime", "setTransactionTime", "amountText", "setAmountText", "transactionTypeText", "setTransactionTypeText", "addTipCtaText", "getAddTipCtaText", "()Ljava/lang/String;", "setAddTipCtaText", "viewDetailsCtaText", "getViewDetailsCtaText", "setViewDetailsCtaText", "addTipCtaContentDescriptionText", "setAddTipCtaContentDescriptionText", "viewDetailsCtaContentDescriptionText", "setViewDetailsCtaContentDescriptionText", "bind", "", "transactionViewState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "setInteractionListener", "setAddTipCtaContentDescription", "setViewDetailsCtaContentDescription", "OnInteractionListener", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioTransactionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioTransactionView.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
public final class FolioTransactionView extends ConstraintLayout {
    private final TextView addTipCta;
    private String addTipCtaContentDescriptionText;
    private String addTipCtaText;
    private String amountText;
    private final TextView amountTextView;
    private OnInteractionListener interactionListener;
    private String titleText;
    private final TextView titleTextView;
    private String transactionDate;
    private final View transactionDivider;
    private String transactionTime;
    private final ConstraintLayout transactionTitleAmountLayout;
    private final TextView transactionType;
    private String transactionTypeText;
    private final TextView tvTransactionDate;
    private final TextView tvTransactionTime;
    private final TextView viewDetailsCta;
    private String viewDetailsCtaContentDescriptionText;
    private String viewDetailsCtaText;

    /* JADX INFO: compiled from: FolioTransactionView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "", "onAddTipButtonClick", "", "actionData", "onViewDetailsClick", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface OnInteractionListener {
        void onAddTipButtonClick(Object actionData);

        void onViewDetailsClick(Object actionData);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FolioTransactionView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FolioTransactionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FolioTransactionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.folio_view_transaction, this);
        this.titleTextView = (TextView) findViewById(R.id.transaction_title_textView);
        this.tvTransactionTime = (TextView) findViewById(R.id.transaction_description_textView);
        this.amountTextView = (TextView) findViewById(R.id.transaction_amount_textView);
        this.tvTransactionDate = (TextView) findViewById(R.id.transaction_date_textView);
        this.transactionType = (TextView) findViewById(R.id.transaction_payment_debit);
        this.addTipCta = (TextView) findViewById(R.id.action_add_tip);
        this.viewDetailsCta = (TextView) findViewById(R.id.action_view_details);
        this.transactionTitleAmountLayout = findViewById(R.id.transaction_title_amount_constraint_layout);
        this.transactionDivider = findViewById(R.id.viewHorizontalLine);
    }

    public /* synthetic */ FolioTransactionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setTitleText(String str) {
        int i;
        this.titleText = str;
        TextView textView = this.titleTextView;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setTransactionDate(String str) {
        int i;
        this.transactionDate = str;
        TextView textView = this.tvTransactionDate;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setTransactionTime(String str) {
        int i;
        this.transactionTime = str;
        TextView textView = this.tvTransactionTime;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setAmountText(String str) {
        int i;
        this.amountText = str;
        TextView textView = this.amountTextView;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setTransactionTypeText(String str) {
        int i;
        this.transactionTypeText = str;
        TextView textView = this.transactionType;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getAddTipCtaText() {
        return this.addTipCtaText;
    }

    public final void setAddTipCtaText(String str) {
        int i;
        this.addTipCtaText = str;
        TextView textView = this.addTipCta;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public final String getViewDetailsCtaText() {
        return this.viewDetailsCtaText;
    }

    public final void setViewDetailsCtaText(String str) {
        int i;
        this.viewDetailsCtaText = str;
        TextView textView = this.viewDetailsCta;
        if (textView != null) {
            if (str != null) {
                if (textView != null) {
                    textView.setText(str);
                }
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private final void setAddTipCtaContentDescriptionText(String str) {
        this.addTipCtaContentDescriptionText = str;
        TextView textView = this.addTipCta;
        if (textView == null || textView.getVisibility() != 0 || str == null) {
            return;
        }
        this.addTipCta.setContentDescription(str);
    }

    private final void setViewDetailsCtaContentDescriptionText(String str) {
        this.viewDetailsCtaContentDescriptionText = str;
        TextView textView = this.viewDetailsCta;
        if (textView == null || textView.getVisibility() != 0 || str == null) {
            return;
        }
        this.viewDetailsCta.setContentDescription(str);
    }

    public final void bind(final FolioTransactionViewState transactionViewState) {
        TextView textView;
        Intrinsics.checkNotNullParameter(transactionViewState, "transactionViewState");
        String titleText = transactionViewState.getTitleText();
        if (titleText != null) {
            setTitleText(titleText);
        }
        Date transactionDate = transactionViewState.getTransactionDate();
        if (transactionDate != null) {
            setTransactionDate(DateUtils.formatDate(transactionDate, FolioConstants.PATTERN_DISPLAY_DATE));
        }
        Date transactionTime = transactionViewState.getTransactionTime();
        if (transactionTime != null) {
            setTransactionTime(DateUtils.formatDate(transactionTime, FolioConstants.PATTERN_DISPLAY_TIME));
        }
        String amountText = transactionViewState.getAmountText();
        if (amountText != null) {
            setAmountText(amountText);
        }
        String amountTextContentDescription = transactionViewState.getAmountTextContentDescription();
        if (amountTextContentDescription != null && (textView = this.amountTextView) != null) {
            textView.setContentDescription(amountTextContentDescription);
        }
        String transactionType = transactionViewState.getTransactionType();
        if (transactionType != null) {
            setTransactionTypeText(transactionType);
        }
        String addTipCtaText = transactionViewState.getAddTipCtaText();
        if (addTipCtaText != null) {
            setAddTipCtaText(addTipCtaText);
        }
        String addTipCtaContentDescription = transactionViewState.getAddTipCtaContentDescription();
        if (addTipCtaContentDescription != null) {
            setAddTipCtaContentDescription(addTipCtaContentDescription);
        }
        String viewDetailsCtaContentDescription = transactionViewState.getViewDetailsCtaContentDescription();
        if (viewDetailsCtaContentDescription != null) {
            setViewDetailsCtaContentDescription(viewDetailsCtaContentDescription);
        }
        TextView textView2 = this.addTipCta;
        if (textView2 != null) {
            textView2.setVisibility(transactionViewState.isAddTipCtaVisible() ? 0 : 4);
        }
        TextView textView3 = this.viewDetailsCta;
        if (textView3 != null) {
            textView3.setVisibility(transactionViewState.isViewDetailsCtaVisible() ? 0 : 4);
        }
        View view = this.transactionDivider;
        if (view != null) {
            view.setVisibility(transactionViewState.isTransactionDividerVisible() ? 0 : 4);
        }
        TextView textView4 = this.addTipCta;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FolioTransactionView.bind$lambda$18(this.f$0, transactionViewState, view2);
                }
            });
        }
        TextView textView5 = this.viewDetailsCta;
        if (textView5 != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FolioTransactionView.bind$lambda$19(this.f$0, transactionViewState, view2);
                }
            });
        }
        TextView textView6 = this.viewDetailsCta;
        if (textView6 == null || textView6.getVisibility() != 0) {
            return;
        }
        setViewDetailsCtaText(this.viewDetailsCta.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$18(FolioTransactionView folioTransactionView, FolioTransactionViewState folioTransactionViewState, View view) {
        OnInteractionListener onInteractionListener = folioTransactionView.interactionListener;
        if (onInteractionListener != null) {
            onInteractionListener.onAddTipButtonClick(folioTransactionViewState.getAddTipCtaActionData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$19(FolioTransactionView folioTransactionView, FolioTransactionViewState folioTransactionViewState, View view) {
        OnInteractionListener onInteractionListener = folioTransactionView.interactionListener;
        if (onInteractionListener != null) {
            onInteractionListener.onViewDetailsClick(folioTransactionViewState.getViewDetailsCtaActionData());
        }
    }

    public final void setInteractionListener(OnInteractionListener interactionListener) {
        this.interactionListener = interactionListener;
    }

    public final void setAddTipCtaContentDescription(String addTipCtaContentDescriptionText) {
        setAddTipCtaContentDescriptionText(addTipCtaContentDescriptionText);
    }

    public final void setViewDetailsCtaContentDescription(String viewDetailsCtaContentDescriptionText) {
        setViewDetailsCtaContentDescriptionText(viewDetailsCtaContentDescriptionText);
    }
}
