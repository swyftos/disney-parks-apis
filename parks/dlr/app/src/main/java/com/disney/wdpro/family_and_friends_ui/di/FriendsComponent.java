package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabResetPinFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarTaxonomySelectorFragment;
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
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\fH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000eH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000fH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0010H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0015H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0018H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010!H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\"H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/FriendsComponent;", "", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "inject", "", "fragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendLandingFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/BaseGuestDetailFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/PendingInvitationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarSelectorFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/FriendAvatarTaxonomySelectorFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/OwnedGuestEditFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment;", "resetPinGuestPickerFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinGuestPickerFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/InviteFriendFragment;", "resetPinFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment;", "Lcom/disney/wdpro/family_and_friends_ui/profile/activity/ProfileTabResetPinFragment;", "addFriendByQRCodeFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment;", "qrFindMatchFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment;", "qrAddGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment;", "qrDuplicatedGuestFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/RegisteredGuestDetailFragment;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FriendsComponent {
    @NotNull
    FriendManager getFriendManager();

    void inject(@Nullable ProfileTabResetPinFragment fragment);

    void inject(@Nullable AddFriendByQRCodeFragment addFriendByQRCodeFragment);

    void inject(@Nullable AddGuestFragment fragment);

    void inject(@Nullable DuplicatedGuestFragment fragment);

    void inject(@Nullable FriendAvatarSelectorFragment fragment);

    void inject(@Nullable FriendAvatarTaxonomySelectorFragment fragment);

    void inject(@Nullable FriendLandingFragment fragment);

    void inject(@Nullable InviteFriendFragment fragment);

    void inject(@Nullable OwnedGuestEditFragment fragment);

    void inject(@Nullable OwnedGuestFragment fragment);

    void inject(@Nullable PendingInvitationFragment fragment);

    void inject(@Nullable QRAddGuestFragment qrAddGuestFragment);

    void inject(@Nullable QRDuplicatedGuestFragment qrDuplicatedGuestFragment);

    void inject(@Nullable QRFindMatchFragment qrFindMatchFragment);

    void inject(@Nullable QRGuestConfirmationFragment fragment);

    void inject(@Nullable RegisteredGuestDetailFragment fragment);

    void inject(@Nullable ResetPinFragment resetPinFragment);

    void inject(@Nullable ResetPinGuestPickerFragment resetPinGuestPickerFragment);

    void inject(@Nullable BaseGuestDetailFragment fragment);

    void inject(@Nullable FriendBaseFragment fragment);
}
