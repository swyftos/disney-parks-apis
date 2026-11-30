package com.disney.wdpro.dine.mvvm.conflict;

import android.content.Context;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionResourceWrapper;", "context", "Landroid/content/Context;", "dineConfiguration", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "getConflictResolutionTitle", "", "getDoubleConflictMessage", "assistancePhoneNumber", "getDlrOgasCantinaFacilityId", "getDlrOgasCantinaPhoneNumber", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictResolutionResourceWrapperImpl implements ConflictResolutionResourceWrapper {

    @NotNull
    private final Context context;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @Inject
    public ConflictResolutionResourceWrapperImpl(@NotNull Context context, @NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.context = context;
        this.dineConfiguration = dineConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapper
    @NotNull
    public String getConflictResolutionTitle() {
        String string = this.context.getString(R.string.dine_conflict_just_a_moment);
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

    @Override // com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapper
    @NotNull
    public String getDoubleConflictMessage(@NotNull String assistancePhoneNumber) {
        Intrinsics.checkNotNullParameter(assistancePhoneNumber, "assistancePhoneNumber");
        if (this.dineConfiguration.getDestinationCode() == DestinationCode.WDW) {
            String string = this.context.getString(R.string.dine_double_conflict_keep_changes_message_wdw, assistancePhoneNumber);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.context.getString(R.string.dine_double_conflict_keep_changes_message_dlr, assistancePhoneNumber);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
