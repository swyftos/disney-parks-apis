package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "", "getResetPinIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "getMagicBandsNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getLinkMainEntrancePassIntent", "getLinkAnnualPassIntent", "getSignInCancelNavigationEntry", "linkMembershipItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "getLinkMembershipItem", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "getShowQRIntent", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfilePluginProvider {
    @Nullable
    Intent getLinkAnnualPassIntent(@NotNull Context context);

    @Nullable
    Intent getLinkMainEntrancePassIntent(@NotNull Context context);

    @NotNull
    default LinkMembershipItem getLinkMembershipItem() {
        return LinkMembershipItem.Builder.withLinkMainEntrancePass$default(new LinkMembershipItem.Builder(), false, 1, null).build();
    }

    @Nullable
    default NavigationEntry<?> getMagicBandsNavigationEntry(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    Intent getResetPinIntent(@NotNull Context context);

    @Nullable
    default Intent getShowQRIntent(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Nullable
    NavigationEntry<?> getSignInCancelNavigationEntry(@NotNull Context context);
}
