package com.disney.wdpro.family_and_friends_ui.flutter.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedLaunch;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.activity.FamilyAndFriendsEmbedFlutterActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/di/FnfEmbedIntentProviderImpl;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "launch", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedLaunch;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfEmbedIntentProviderImpl implements FnfEmbedIntentProvider {
    @Inject
    public FnfEmbedIntentProviderImpl() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider
    @NotNull
    public Intent createIntent(@NotNull Context context, @NotNull FnfEmbedLaunch launch) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launch, "launch");
        if (launch instanceof FnfEmbedLaunch.GuestConnection.Hub) {
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntent(context, ((FnfEmbedLaunch.GuestConnection.Hub) launch).getTripId());
        }
        if (launch instanceof FnfEmbedLaunch.GuestConnection.InviteById) {
            FnfEmbedLaunch.GuestConnection.InviteById inviteById = (FnfEmbedLaunch.GuestConnection.InviteById) launch;
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntentInviteById(context, inviteById.getGuid(), inviteById.getGuestIdType(), inviteById.getGuestIdValue(), inviteById.getTripId());
        }
        if (launch instanceof FnfEmbedLaunch.GuestConnection.QrScanResult) {
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntentQrScanResult(context, ((FnfEmbedLaunch.GuestConnection.QrScanResult) launch).getLinkId());
        }
        if (launch instanceof FnfEmbedLaunch.GuestConnection.ResendInvite) {
            FnfEmbedLaunch.GuestConnection.ResendInvite resendInvite = (FnfEmbedLaunch.GuestConnection.ResendInvite) launch;
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntentResendInvite(context, resendInvite.getGuid(), resendInvite.getTripId(), resendInvite.getGuestName());
        }
        if (launch instanceof FnfEmbedLaunch.Party.MyParty) {
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntentMyParty(context, ((FnfEmbedLaunch.Party.MyParty) launch).getTripId());
        }
        if (launch instanceof FnfEmbedLaunch.LinkResolution.Resolution) {
            return FamilyAndFriendsEmbedFlutterActivity.INSTANCE.createIntentResolution(context, ((FnfEmbedLaunch.LinkResolution.Resolution) launch).getLinkId());
        }
        throw new NoWhenBranchMatchedException();
    }
}
