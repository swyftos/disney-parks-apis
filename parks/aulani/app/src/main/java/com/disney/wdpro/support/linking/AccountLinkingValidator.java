package com.disney.wdpro.support.linking;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkingHubTabType.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J@\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/linking/AccountLinkingValidator;", "", "navigateTo", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "navigateToConfirmation", "validateLink", "", TtmlNode.ATTR_ID, "", "extraData", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "tabType", "Lcom/disney/wdpro/support/linking/LinkingHubTabType;", "reservationLinkingCallBack", "Lcom/disney/wdpro/support/linking/ReservationLinkingListener;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AccountLinkingValidator {
    NavigationEntry<?> navigateTo(Context context);

    NavigationEntry<?> navigateToConfirmation(Context context);

    void validateLink(String id, Map<String, String> extraData, String name, LinkingHubTabType tabType, ReservationLinkingListener reservationLinkingCallBack);
}
