package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabPaymentMethodActivity;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabPaymentMethodFragment;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabResetPinFragment;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendAvatarSelectorActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendDetailActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendLandingActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AcceptInvitationInformationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarTaxonomySelectorFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendInviteFaqFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.InviteFriendFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestEditFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinGuestPickerFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinStackActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinSwipeActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.UnownedGuestFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'J\b\u0010\"\u001a\u00020#H'J\b\u0010$\u001a\u00020%H'J\b\u0010&\u001a\u00020'H'J\b\u0010(\u001a\u00020)H'J\b\u0010*\u001a\u00020+H'J\b\u0010,\u001a\u00020-H'J\b\u0010.\u001a\u00020/H'J\b\u00100\u001a\u000201H'J\b\u00102\u001a\u000203H'J\b\u00104\u001a\u000205H'J\b\u00106\u001a\u000207H'J\b\u00108\u001a\u000209H'J\b\u0010:\u001a\u00020;H'J\b\u0010<\u001a\u00020=H'J\b\u0010>\u001a\u00020?H'J\b\u0010@\u001a\u00020AH'J\b\u0010B\u001a\u00020CH'J\b\u0010D\u001a\u00020EH'¨\u0006F"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/FriendsUIInjectorModule;", "", "<init>", "()V", "contributeProfileTabPaymentMethodActivity", "Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodActivity;", "contributeProfileTabViewActivity", "Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabViewActivity;", "contributeAddGuestActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/AddGuestActivity;", "contributeFriendAvatarSelectorActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendAvatarSelectorActivity;", "contributeFriendDetailActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendDetailActivity;", "contributeFriendLandingActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/FriendLandingActivity;", "contributeQRFindMatchActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/QRFindMatchActivity;", "contributeResetPinStackActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinStackActivity;", "contributeResetPinSwipeActivity", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinSwipeActivity;", "contributeProfileTabPaymentMethodFragment", "Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabPaymentMethodFragment;", "contributeProfileTabResetPinFragment", "Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabResetPinFragment;", "contributeAcceptInvitationInformationFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AcceptInvitationInformationFragment;", "contributeAddFriendByQRCodeFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment;", "contributeAddGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment;", "contributeAssignTicketFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "contributeDuplicatedGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment;", "contributeFriendAvatarSelectorFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment;", "contributeFriendAvatarTaxonomySelectorFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarTaxonomySelectorFragment;", "contributeFriendInviteFaqFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendInviteFaqFragment;", "contributeFriendLandingFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", "contributeInviteFriendFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment;", "contributeOwnedGuestEditFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment;", "contributeOwnedGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment;", "contributePendingInvitationFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment;", "contributeQRAddGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment;", "contributeQRDuplicatedGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment;", "contributeQRFindMatchFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment;", "contributeQRGuestConfirmationFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment;", "contributeRegisteredGuestDetailFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment;", "contributeResetPinFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment;", "contributeResetPinGuestPickerFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment;", "contributeSendInvitationFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/SendInvitationFragment;", "contributeUnownedGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/UnownedGuestFragment;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FriendsUIInjectorModule {
    @NotNull
    public abstract AcceptInvitationInformationFragment contributeAcceptInvitationInformationFragment();

    @NotNull
    public abstract AddFriendByQRCodeFragment contributeAddFriendByQRCodeFragment();

    @NotNull
    public abstract AddGuestActivity contributeAddGuestActivity();

    @NotNull
    public abstract AddGuestFragment contributeAddGuestFragment();

    @NotNull
    public abstract AssignTicketFragment contributeAssignTicketFragment();

    @NotNull
    public abstract DuplicatedGuestFragment contributeDuplicatedGuestFragment();

    @NotNull
    public abstract FriendAvatarSelectorActivity contributeFriendAvatarSelectorActivity();

    @NotNull
    public abstract FriendAvatarSelectorFragment contributeFriendAvatarSelectorFragment();

    @NotNull
    public abstract FriendAvatarTaxonomySelectorFragment contributeFriendAvatarTaxonomySelectorFragment();

    @NotNull
    public abstract FriendDetailActivity contributeFriendDetailActivity();

    @NotNull
    public abstract FriendInviteFaqFragment contributeFriendInviteFaqFragment();

    @NotNull
    public abstract FriendLandingActivity contributeFriendLandingActivity();

    @NotNull
    public abstract FriendLandingFragment contributeFriendLandingFragment();

    @NotNull
    public abstract InviteFriendFragment contributeInviteFriendFragment();

    @NotNull
    public abstract OwnedGuestEditFragment contributeOwnedGuestEditFragment();

    @NotNull
    public abstract OwnedGuestFragment contributeOwnedGuestFragment();

    @NotNull
    public abstract PendingInvitationFragment contributePendingInvitationFragment();

    @NotNull
    public abstract ProfileTabPaymentMethodActivity contributeProfileTabPaymentMethodActivity();

    @NotNull
    public abstract ProfileTabPaymentMethodFragment contributeProfileTabPaymentMethodFragment();

    @NotNull
    public abstract ProfileTabResetPinFragment contributeProfileTabResetPinFragment();

    @NotNull
    public abstract ProfileTabViewActivity contributeProfileTabViewActivity();

    @NotNull
    public abstract QRAddGuestFragment contributeQRAddGuestFragment();

    @NotNull
    public abstract QRDuplicatedGuestFragment contributeQRDuplicatedGuestFragment();

    @NotNull
    public abstract QRFindMatchActivity contributeQRFindMatchActivity();

    @NotNull
    public abstract QRFindMatchFragment contributeQRFindMatchFragment();

    @NotNull
    public abstract QRGuestConfirmationFragment contributeQRGuestConfirmationFragment();

    @NotNull
    public abstract RegisteredGuestDetailFragment contributeRegisteredGuestDetailFragment();

    @NotNull
    public abstract ResetPinFragment contributeResetPinFragment();

    @NotNull
    public abstract ResetPinGuestPickerFragment contributeResetPinGuestPickerFragment();

    @NotNull
    public abstract ResetPinStackActivity contributeResetPinStackActivity();

    @NotNull
    public abstract ResetPinSwipeActivity contributeResetPinSwipeActivity();

    @NotNull
    public abstract SendInvitationFragment contributeSendInvitationFragment();

    @NotNull
    public abstract UnownedGuestFragment contributeUnownedGuestFragment();
}
