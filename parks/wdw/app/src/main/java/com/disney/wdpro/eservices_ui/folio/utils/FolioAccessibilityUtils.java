package com.disney.wdpro.eservices_ui.folio.utils;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.NumberToWordsUtils;
import com.disney.wdpro.eservices_ui.folio.R;
import java.text.DecimalFormat;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0017\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getBalanceContainerContentDescription", "", "balance", "", "(Ljava/lang/Double;)Ljava/lang/String;", "getTotalChargesContainerContentDescription", "totalChargeAmount", "getTotalPaymentsContainerContentDescription", "totalPaymentAmount", "getTransactionAmountContentDescription", "value", "convertNumberForAccessibility", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FolioAccessibilityUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String NO_CHARGES_ACCESSIBILITY = "0";

    @NotNull
    private static final String TWO_DECIMAL_PATTERN = "#.00";

    @NotNull
    private static final String WHITE_SPACE = " ";

    @NotNull
    private final Context context;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils$Companion;", "", "<init>", "()V", "WHITE_SPACE", "", "NO_CHARGES_ACCESSIBILITY", "TWO_DECIMAL_PATTERN", "getReadableNumber", "numberToConvert", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFolioAccessibilityUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils$Companion\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,63:1\n37#2,2:64\n*S KotlinDebug\n*F\n+ 1 FolioAccessibilityUtils.kt\ncom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils$Companion\n*L\n59#1:64,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String getReadableNumber(@Nullable String numberToConvert) {
            return (numberToConvert == null || !TextUtils.isDigitsOnly(numberToConvert)) ? numberToConvert : StringsKt.trim(ArraysKt.joinToString$default(new Regex("").split(numberToConvert, 0).toArray(new String[0]), FolioAccessibilityUtils.WHITE_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
        }

        private Companion() {
        }
    }

    @Inject
    public FolioAccessibilityUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private String convertNumberForAccessibility(double value) {
        return new NumberToWordsUtils.CurrencyProcessor().getName(new DecimalFormat(TWO_DECIMAL_PATTERN).format(value).toString());
    }

    @JvmStatic
    @Nullable
    public static final String getReadableNumber(@Nullable String str) {
        return INSTANCE.getReadableNumber(str);
    }

    @NotNull
    public String getBalanceContainerContentDescription(@Nullable Double balance) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_current_balance_accessibility), new Object[]{(balance == null || Intrinsics.areEqual(balance, 0.0d)) ? NO_CHARGES_ACCESSIBILITY : convertNumberForAccessibility(balance.doubleValue())});
    }

    @NotNull
    public String getTotalChargesContainerContentDescription(double totalChargeAmount) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_total_charges_accessibility), new Object[]{totalChargeAmount == 0.0d ? NO_CHARGES_ACCESSIBILITY : convertNumberForAccessibility(totalChargeAmount)});
    }

    @NotNull
    public String getTotalPaymentsContainerContentDescription(double totalPaymentAmount) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_total_payments_accessibility), new Object[]{totalPaymentAmount == 0.0d ? NO_CHARGES_ACCESSIBILITY : convertNumberForAccessibility(totalPaymentAmount)});
    }

    @NotNull
    public String getTransactionAmountContentDescription(@Nullable Double value) {
        return (value == null || Intrinsics.areEqual(value, 0.0d)) ? NO_CHARGES_ACCESSIBILITY : convertNumberForAccessibility(value.doubleValue());
    }
}
