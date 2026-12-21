package com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.Overview;
import com.go.disney.disneycruise.onboard.model.folio.OverviewAccessibility;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.CurrencyFormat;
import com.go.disney.disneycruise.util.LinkAccessibilityHelper;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FolioSummaryView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\"B)\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "totalChargesAmountTextView", "Landroid/widget/TextView;", "totalPaymentsAmountTextView", "downloadFolioTextView", "summaryDisclaimerTextView", "mListener", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "bind", "", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "folioContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "isDownloadFolioToggleEnabled", "", "setOnHyperlinkClickListener", "getValueDescription", "", "value", "DownloadFolioButtonClickListener", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioSummaryView.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
public final class FolioSummaryView extends LinearLayout {
    private AccessibilityManager accessibilityManager;
    private final TextView downloadFolioTextView;
    private DownloadFolioButtonClickListener mListener;
    private OnHyperlinkClickListener onHyperlinkClickListener;
    private final TextView summaryDisclaimerTextView;
    private final TextView totalChargesAmountTextView;
    private final TextView totalPaymentsAmountTextView;

    /* JADX INFO: compiled from: FolioSummaryView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;", "", "onDownLoadFolioButtonClick", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DownloadFolioButtonClickListener {
        void onDownLoadFolioButtonClick();
    }

    @JvmOverloads
    public FolioSummaryView(Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public FolioSummaryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FolioSummaryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @JvmOverloads
    public FolioSummaryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R.layout.folio_view_summary, this);
        this.totalChargesAmountTextView = (TextView) findViewById(R.id.summary_total_charges_amount_textView);
        this.totalPaymentsAmountTextView = (TextView) findViewById(R.id.summary_total_payments_amount_textView);
        TextView textView = (TextView) findViewById(R.id.summary_save_pdf_textView);
        this.downloadFolioTextView = textView;
        this.summaryDisclaimerTextView = (TextView) findViewById(R.id.summary_disclaimer_textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioSummaryView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FolioSummaryView._init_$lambda$3(this.f$0, view);
            }
        });
        textView.setContentDescription(context != null ? context.getString(R$string.accessibility_description_button, textView.getText()) : null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    public final void bind(Folio folio, FolioContent folioContent, DownloadFolioButtonClickListener listener, boolean isDownloadFolioToggleEnabled) {
        String description;
        String action;
        String label;
        String description2;
        ContentCTA link;
        String alt;
        ContentCTA link2;
        ContentCTA link3;
        Intrinsics.checkNotNullParameter(folio, AnalyticsConstants.FOLIO_PRESENCE);
        Intrinsics.checkNotNullParameter(folioContent, "folioContent");
        Double totalCharges = folio.getTotalCharges();
        double dDoubleValue = FolioConstants.AMOUNT_ZERO;
        if (totalCharges != null) {
            Double totalCharges2 = folio.getTotalCharges();
            Intrinsics.checkNotNull(totalCharges2);
            this.totalChargesAmountTextView.setText(CurrencyFormat.format(BigDecimal.valueOf(totalCharges2.doubleValue())));
            TextView textView = this.totalChargesAmountTextView;
            AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
            Double totalCharges3 = folio.getTotalCharges();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(totalCharges3 != null ? totalCharges3.doubleValue() : 0.0d);
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
            textView.setContentDescription(accessibilityUtils.getAccessibilityCompatibleCurrencyText(bigDecimalValueOf));
        }
        if (folio.getTotalPayments() != null) {
            Double totalPayments = folio.getTotalPayments();
            Intrinsics.checkNotNull(totalPayments);
            this.totalPaymentsAmountTextView.setText(CurrencyFormat.format(BigDecimal.valueOf(totalPayments.doubleValue())));
            TextView textView2 = this.totalPaymentsAmountTextView;
            AccessibilityUtils accessibilityUtils2 = AccessibilityUtils.INSTANCE;
            Double totalPayments2 = folio.getTotalPayments();
            if (totalPayments2 != null) {
                dDoubleValue = totalPayments2.doubleValue();
            }
            BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(dDoubleValue);
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "valueOf(...)");
            textView2.setContentDescription(accessibilityUtils2.getAccessibilityCompatibleCurrencyText(bigDecimalValueOf2));
        }
        Overview overview = folioContent.getOverview();
        if (overview == null || (description = overview.getDescription()) == null) {
            this.summaryDisclaimerTextView.setVisibility(8);
        } else {
            if (description.length() == 0) {
                description = null;
            }
            String str = description;
            if (str != null) {
                Context context = getContext();
                int i = R.string.cruise_folio_overview_description_url_format;
                Overview overview2 = folioContent.getOverview();
                String str2 = "";
                if (overview2 == null || (link3 = overview2.getLink()) == null || (action = link3.getAction()) == null) {
                    action = "";
                }
                Overview overview3 = folioContent.getOverview();
                if (overview3 == null || (link2 = overview3.getLink()) == null || (label = link2.getLabel()) == null) {
                    label = "";
                }
                String string = context.getString(i, action, label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getContext().getString(R.string.cruise_folio_overview_description_url_replace_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String strReplace$default = StringsKt.replace$default(str, string2, string, false, 4, (Object) null);
                this.summaryDisclaimerTextView.setText(StringUtils.parseMarkups(strReplace$default, this.onHyperlinkClickListener));
                TextView textView3 = this.summaryDisclaimerTextView;
                OverviewAccessibility overviewAccessibility = folioContent.getOverviewAccessibility();
                if (overviewAccessibility != null && (description2 = overviewAccessibility.getDescription()) != null) {
                    Overview overview4 = folioContent.getOverview();
                    String strReplace$default2 = StringsKt.replace$default(description2, string2, (overview4 == null || (link = overview4.getLink()) == null || (alt = link.getAlt()) == null) ? "" : alt, false, 4, (Object) null);
                    if (strReplace$default2 != null) {
                        str2 = strReplace$default2;
                    }
                }
                textView3.setContentDescription(str2);
                this.summaryDisclaimerTextView.setVisibility(0);
                if (StringUtils.hasHyperlink(strReplace$default)) {
                    SpannableString markups = StringUtils.parseMarkups(strReplace$default, this.onHyperlinkClickListener);
                    if (!AccessibilityUtil.getInstance(getContext()).isScreenReaderEnabled()) {
                        this.summaryDisclaimerTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    this.summaryDisclaimerTextView.setText(markups);
                    TextView textView4 = this.summaryDisclaimerTextView;
                    TextView textView5 = this.summaryDisclaimerTextView;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ViewCompat.setAccessibilityDelegate(textView4, new LinkAccessibilityHelper(textView5, context2, null, 4, null));
                }
                Object systemService = getContext().getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                this.accessibilityManager = (AccessibilityManager) systemService;
            } else {
                this.summaryDisclaimerTextView.setVisibility(8);
            }
        }
        this.mListener = listener;
        if (isDownloadFolioToggleEnabled) {
            this.downloadFolioTextView.setVisibility(0);
        } else {
            this.downloadFolioTextView.setVisibility(8);
        }
    }

    public final void setOnHyperlinkClickListener(OnHyperlinkClickListener onHyperlinkClickListener) {
        this.onHyperlinkClickListener = onHyperlinkClickListener;
    }

    private final String getValueDescription(String value) {
        return StringsKt.replace$default(value, "-", "", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(FolioSummaryView folioSummaryView, View view) {
        DownloadFolioButtonClickListener downloadFolioButtonClickListener = folioSummaryView.mListener;
        Intrinsics.checkNotNull(downloadFolioButtonClickListener);
        downloadFolioButtonClickListener.onDownLoadFolioButtonClick();
    }
}
