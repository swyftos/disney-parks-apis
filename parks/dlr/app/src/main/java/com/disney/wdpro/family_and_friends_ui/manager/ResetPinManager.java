package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0002\u000f\u0010J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H'J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H'J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "", "createChargeAccountIdWithPin", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$UpdatePinEvent;", "user", "Lcom/disney/wdpro/friendsservices/model/Friend;", "pin", "", "getChargeAccountStatusByGuid", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;", DeepLinkFamilyAndFriends.GUID, "getChargeAccountStatusBySwid", "swid", "updatePin", "friend", "UpdatePinEvent", "PinStatusEvent", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResetPinManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PinStatusEvent extends t<ResetPinApiClient.ChargeAccountPinStatus> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$UpdatePinEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdatePinEvent extends t<Boolean> {
    }

    @UIEvent
    @NotNull
    UpdatePinEvent createChargeAccountIdWithPin(@NotNull Friend user, @NotNull String pin);

    @UIEvent
    @NotNull
    PinStatusEvent getChargeAccountStatusByGuid(@NotNull String guid);

    @UIEvent
    @NotNull
    PinStatusEvent getChargeAccountStatusBySwid(@NotNull String swid);

    @UIEvent
    @NotNull
    UpdatePinEvent updatePin(@NotNull Friend friend, @NotNull String pin);
}
