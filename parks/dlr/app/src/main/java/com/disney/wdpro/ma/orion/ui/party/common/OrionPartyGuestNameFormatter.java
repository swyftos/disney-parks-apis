package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001JO\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "", "formatFullName", "", GuestMetadata.FIRST_NAME, GuestMetadata.LAST_NAME, "isActiveAccountHolder", "", "mepSerialNumber", OrionDeepLinkConstants.ID_KEY, "usesAdmissionTypeIcons", "isDLR", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "formatDisplayName", "displayedText", "isAccountHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyGuestNameFormatter {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ String formatFullName$default(OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, String str, String str2, Boolean bool, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            return orionPartyGuestNameFormatter.formatFullName(str, str2, bool, str3, str4, z, (i & 64) != 0 ? false : z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatFullName");
    }

    @NotNull
    String formatDisplayName(@Nullable String displayedText, boolean isAccountHolder, boolean isDLR);

    @NotNull
    String formatFullName(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, @Nullable String mepSerialNumber, @NotNull String id, boolean usesAdmissionTypeIcons, boolean isDLR);
}
