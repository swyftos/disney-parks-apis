package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfilePluginProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getMagicBandsNavigationEntry", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroid/content/Intent;", "getLinkMainEntrancePassIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "getLinkAnnualPassIntent", "getShowQRIntent", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "getLinkMembershipItem", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "linkMembershipItem", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ProfilePluginProvider {
    Intent getLinkAnnualPassIntent(Context context);

    Intent getLinkMainEntrancePassIntent(Context context);

    default NavigationEntry<?> getMagicBandsNavigationEntry(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    default Intent getShowQRIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    default LinkMembershipItem getLinkMembershipItem() {
        return LinkMembershipItem.Builder.withLinkMainEntrancePass$default(new LinkMembershipItem.Builder(), false, 1, null).build();
    }
}
