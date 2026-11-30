package com.disney.wdpro.dine.mvvm.assistance.resources;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\tH\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/assistance/resources/CallForAssistanceResourceWrapper;", "context", "Landroid/content/Context;", "dineConfiguration", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "getUnableToModifyTitle", "", "getUnableToModifyCallText", "getUnableToModifyDescription", "getUnableToModifyCallNumber", "phoneNumber", "getUnableToModifyPolicy", "getUnableToCancelTitle", "getUnableToCancelCallText", "getUnableToCancelDescription", "getUnableToCancelCallNumber", "getUnderageTitle", "getUnderageCallText", "getUnderageCallNumber", "getConnectivityTitle", "getConnectivityCallText", "getConnectivityDescription", "getConnectivityCallNumber", "getDlrOgasCantinaFacilityId", "getDlrOgasCantinaPhoneNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallForAssistanceResourceWrapperImpl implements CallForAssistanceResourceWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @Inject
    public CallForAssistanceResourceWrapperImpl(@NotNull Context context, @NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.context = context;
        this.dineConfiguration = dineConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getConnectivityCallNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        String string = this.context.getString(R.string.dine_reservation_msg_call_unable_modify, phoneNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getConnectivityCallText() {
        String string = this.context.getString(R.string.dine_reservation_please_call_modify);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getConnectivityDescription() {
        String string = this.context.getString(R.string.dine_reservation_message_unable_modify_dlr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getConnectivityTitle() {
        String string = this.context.getString(R.string.cancellation_cancel_reservation);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.OgasCantinaResourceWrapper
    @NotNull
    public String getDlrOgasCantinaFacilityId() {
        String string = this.context.getString(R.string.dine_dlr_ogas_cantina_facility_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.OgasCantinaResourceWrapper
    @NotNull
    public String getDlrOgasCantinaPhoneNumber() {
        String string = this.context.getString(R.string.dine_dlr_ogas_cantina_phone_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToCancelCallNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        String string = this.context.getString(R.string.dine_reservation_msg_call_cancel, phoneNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToCancelCallText() {
        String string = this.context.getString(R.string.dine_reservation_please_call_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToCancelDescription() {
        if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
            String string = this.context.getString(R.string.dine_reservation_message_unable_cancel_wdw);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_reservation_message_unable_cancel_dlr);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToCancelTitle() {
        String string = this.context.getString(R.string.cancellation_cancel_reservation);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToModifyCallNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        String string = this.context.getString(R.string.dine_reservation_msg_call_unable_modify, phoneNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToModifyCallText() {
        String string = this.context.getString(R.string.dine_reservation_please_call_modify);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToModifyDescription() {
        if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
            String string = this.context.getString(R.string.dine_reservation_message_unable_modify_wdw);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_reservation_message_unable_modify_dlr);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToModifyPolicy() {
        String string = this.context.getString(R.string.dine_reservation_policy_unable_modify);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnableToModifyTitle() {
        String string = this.context.getString(R.string.dine_reservation_unable_modify_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnderageCallNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
            String string = this.context.getString(R.string.dine_reservation_msg_call_under_age_wdw, phoneNumber);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_reservation_msg_call_under_age_dlr, phoneNumber);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnderageCallText() {
        String string = this.context.getString(R.string.dine_reservation_please_call_under_age);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper
    @NotNull
    public String getUnderageTitle() {
        String string = this.context.getString(R.string.dine_reservation_unable_under_age_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
