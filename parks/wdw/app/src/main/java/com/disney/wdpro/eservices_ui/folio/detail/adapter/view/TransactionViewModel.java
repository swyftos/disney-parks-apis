package com.disney.wdpro.eservices_ui.folio.detail.adapter.view;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.eservices_ui.folio.data.dto.Transaction;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.FolioAdapter;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAccessibilityUtils;
import com.disney.wdpro.eservices_ui.folio.utils.StringUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\u0018\u0000 /2\u00020\u0001:\u0001/BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R$\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010!R$\u0010%\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010!R$\u0010(\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0011\u0010,\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b+\u0010\u0013R\u0011\u0010-\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/TransactionViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "transaction", "", "amountContentDescription", "", "indexInSection", "totalItemsInSection", "sectionIndex", "", "hasMultipleRooms", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;Ljava/lang/String;IIIZ)V", "getDescription", "()Ljava/lang/String;", "getContentDescription", "getViewType", "()I", "Landroid/content/Context;", "I", "description", "Ljava/lang/String;", "accountingCenterName", "amount", "getAmount", "time", "getTime", "setTime", "(Ljava/lang/String;)V", "type", "getType", "setType", "by", "getBy", "setBy", KeyNewRelicUtils.DK_ROOM_NUMBER_KEY, "getRoomNumber", "setRoomNumber", "getTransactionContentDescription", "transactionContentDescription", "isLastItemOnSection", "()Z", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransactionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionViewModel.kt\ncom/disney/wdpro/eservices_ui/folio/detail/adapter/view/TransactionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
public final class TransactionViewModel implements g {

    @NotNull
    private static final String MASKED_CARD_PATTERN = "(.+)(\\s)(\\*+)(\\d{4})";
    private static final int MATCHER_GROUP = 4;

    @Nullable
    private final String accountingCenterName;

    @NotNull
    private final String amount;

    @NotNull
    private final String amountContentDescription;

    @Nullable
    private String by;

    @NotNull
    private final Context context;

    @Nullable
    private final String description;
    private final int indexInSection;

    @Nullable
    private String roomNumber;
    private final int sectionIndex;

    @Nullable
    private String time;
    private final int totalItemsInSection;

    @Nullable
    private String type;

    public TransactionViewModel(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils, @NotNull Transaction transaction, @NotNull String str, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(str, "amountContentDescription");
        this.context = context;
        this.description = transaction.getDescription();
        Double amount = transaction.getAmount();
        this.amount = StringUtils.currencyFormat(amount != null ? amount.doubleValue() : 0.0d);
        this.amountContentDescription = str;
        Date fulfillmentDate = transaction.getFulfillmentDate();
        if (fulfillmentDate != null) {
            this.time = dateTimeUtils.getTransactionFormattedDate(fulfillmentDate);
        }
        this.indexInSection = i;
        this.sectionIndex = i3;
        this.totalItemsInSection = i2;
        this.accountingCenterName = transaction.getAccountingCenterName();
        if (!transaction.isChargeTransaction()) {
            this.type = GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.folio_transaction_payment));
            return;
        }
        if (transaction.getTransactionBy() == null || TextUtils.isEmpty(transaction.getTransactionBy())) {
            this.type = GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.folio_transaction_charge));
        } else {
            this.by = transaction.getTransactionBy();
            this.type = GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.folio_transaction_charged_by));
        }
        if (!z || TextUtils.isEmpty(transaction.getRoomNumber())) {
            return;
        }
        this.roomNumber = GlueTextUtilKt.asEServicesGlueTextFormatted(context.getString(R.string.room_number), new Object[]{transaction.getRoomNumber()});
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getBy() {
        return this.by;
    }

    @NotNull
    public final String getContentDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_transaction_accessibility), new Object[]{Integer.valueOf(this.indexInSection + 1), Integer.valueOf(this.totalItemsInSection)}));
        sb.append(". ");
        String str = this.accountingCenterName;
        if (str != null && str.length() != 0) {
            sb.append(this.accountingCenterName);
            sb.append(". ");
        }
        String str2 = this.description;
        if (Intrinsics.areEqual(this.type, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.folio_transaction_payment)))) {
            Matcher matcher = Pattern.compile(MASKED_CARD_PATTERN).matcher(this.description);
            if (matcher.find()) {
                String strAsEServicesGlueTextFormatted = GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_transaction_payment_asterisks_replacing_accessibility), new Object[]{FolioAccessibilityUtils.INSTANCE.getReadableNumber(matcher.group(4))});
                str2 = matcher.group(1) + strAsEServicesGlueTextFormatted;
            }
        }
        sb.append(str2);
        sb.append(", ");
        sb.append(this.amountContentDescription);
        String str3 = this.type;
        Intrinsics.checkNotNull(str3);
        sb.append(StringsKt.replace$default(str3, "| ", ". ", false, 4, (Object) null));
        if (Intrinsics.areEqual(this.type, GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.folio_transaction_charged_by)))) {
            sb.append(" ");
            sb.append(this.by);
        }
        sb.append(", ");
        sb.append(this.time);
        String str4 = this.roomNumber;
        if (str4 != null && str4.length() != 0) {
            sb.append(". ");
            sb.append(this.roomNumber);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public final String getDescription() {
        if (!TextUtils.isEmpty(this.description) && !TextUtils.isEmpty(this.accountingCenterName)) {
            return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.full_description), new Object[]{this.accountingCenterName, this.description});
        }
        String str = this.description;
        return (str == null || str.length() == 0) ? this.accountingCenterName : this.description;
    }

    @Nullable
    public final String getRoomNumber() {
        return this.roomNumber;
    }

    @Nullable
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final String getTransactionContentDescription() {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.folio_transaction_content_accessibility), new Object[]{Integer.valueOf(this.sectionIndex), Integer.valueOf(this.indexInSection)});
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int getViewType() {
        return FolioAdapter.TRANSACTION_VIEW_TYPE;
    }

    public final boolean isLastItemOnSection() {
        return this.totalItemsInSection == this.indexInSection + 1;
    }

    public final void setBy(@Nullable String str) {
        this.by = str;
    }

    public final void setRoomNumber(@Nullable String str) {
        this.roomNumber = str;
    }

    public final void setTime(@Nullable String str) {
        this.time = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }
}
