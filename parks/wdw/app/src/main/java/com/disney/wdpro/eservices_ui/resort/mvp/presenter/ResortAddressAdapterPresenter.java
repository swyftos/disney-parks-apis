package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortAddressView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortAddressAdapter;
import com.disney.wdpro.facility.model.Address;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001e\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ResortAddressAdapterPresenter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "view", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortAddressView;", "setView", "", "setViewAndModel", "holder", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter$FacilityResortAddressSectionViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortAddressAdapter;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getAddressAsString", "", "address", "Lcom/disney/wdpro/facility/model/Address;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortAddressAdapterPresenter {

    @NotNull
    private final Context context;

    @Nullable
    private ResortAddressView view;

    @Inject
    public ResortAddressAdapterPresenter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String getAddressAsString(Address address) {
        try {
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkNotNull(address);
            sb.append(address.getFirstLine());
            sb.append("\n");
            sb.append(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.resort_address_city), new Object[]{address.getCity()}));
            sb.append("\n");
            sb.append(GlueTextUtilKt.asEServicesGlueTextFormatted(this.context.getString(R.string.resort_state_postal_code), new Object[]{address.getState(), address.getPostalCode()}));
            return sb.toString();
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void setView(@Nullable ResortAddressView view) {
        this.view = view;
    }

    public final void setViewAndModel(@Nullable ResortAddressAdapter.FacilityResortAddressSectionViewHolder holder, @Nullable ResortReservationModel model) {
        ResortAddressView resortAddressView;
        setView(holder);
        String addressAsString = getAddressAsString(model != null ? model.getResortAddress() : null);
        if (addressAsString == null || addressAsString.length() == 0 || (resortAddressView = this.view) == null) {
            return;
        }
        resortAddressView.setResortAddress(addressAsString);
    }
}
