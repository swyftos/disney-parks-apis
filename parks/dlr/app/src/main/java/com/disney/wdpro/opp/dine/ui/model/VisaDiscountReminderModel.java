package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.review.adapter.visa_disclaimer.BaseVisaDisclaimerDA;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/VisaDiscountReminderModel;", "Lcom/disney/wdpro/opp/dine/review/adapter/visa_disclaimer/BaseVisaDisclaimerDA$DisclaimerModel;", "reminderMessage", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getViewType", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VisaDiscountReminderModel extends BaseVisaDisclaimerDA.DisclaimerModel {
    public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public VisaDiscountReminderModel() {
        String str = null;
        this(str, 1, str);
    }

    public int getViewType() {
        return OPPAdapterConstants.VISA_DISCOUNT_REMINDER_VIEW_TYPE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VisaDiscountReminderModel(@NotNull String str) {
        super(0, str, false, (BaseVisaDisclaimerDA.DisclaimerModel.IconSize) null, 0, false, 61, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(str, "reminderMessage");
    }

    public /* synthetic */ VisaDiscountReminderModel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? OppStringUtils.EMPTY_STRING : str);
    }
}
