package com.disney.wdpro.dine.mvvm.modify.party.resource;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/modify/party/resource/UpdatePartyResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getDiningPartyTitle", "", "partySize", "", "getFullPartySubtitle", "getAvailablePartySubtitle", "maxAvailableGuest", "getFamilyAndFriendsSectionTitle", "getMarginNormal", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyResourceWrapperImpl implements UpdatePartyResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public UpdatePartyResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper
    @NotNull
    public String getAvailablePartySubtitle(int maxAvailableGuest) {
        String quantityString = this.context.getResources().getQuantityString(R.plurals.dine_add_up_to_message, maxAvailableGuest, Integer.valueOf(maxAvailableGuest));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper
    @NotNull
    public String getDiningPartyTitle(int partySize) {
        String string = this.context.getString(R.string.dine_your_party_of_msg, Integer.valueOf(partySize));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper
    @NotNull
    public String getFamilyAndFriendsSectionTitle() {
        String string = this.context.getString(R.string.dine_who_else_is_dining);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper
    @NotNull
    public String getFullPartySubtitle() {
        String string = this.context.getString(R.string.dine_party_full_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.party.resource.UpdatePartyResourceWrapper
    public float getMarginNormal() {
        return this.context.getResources().getDimension(R.dimen.margin_normal);
    }
}
