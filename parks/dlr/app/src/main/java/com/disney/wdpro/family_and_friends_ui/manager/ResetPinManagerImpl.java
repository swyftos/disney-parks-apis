package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManagerImpl;", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "resetPinApiClient", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;)V", "createChargeAccountIdWithPin", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$UpdatePinEvent;", "user", "Lcom/disney/wdpro/friendsservices/model/Friend;", "pin", "", "getChargeAccountStatusByGuid", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$PinStatusEvent;", DeepLinkFamilyAndFriends.GUID, "getChargeAccountStatusBySwid", "swid", "updatePin", "friend", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResetPinManagerImpl implements ResetPinManager {

    @NotNull
    private ResetPinApiClient resetPinApiClient;

    @Inject
    public ResetPinManagerImpl(@NotNull ResetPinApiClient resetPinApiClient) {
        Intrinsics.checkNotNullParameter(resetPinApiClient, "resetPinApiClient");
        this.resetPinApiClient = resetPinApiClient;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager
    @NotNull
    public ResetPinManager.UpdatePinEvent createChargeAccountIdWithPin(@NotNull Friend user, @NotNull String pin) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(pin, "pin");
        ResetPinManager.UpdatePinEvent updatePinEvent = new ResetPinManager.UpdatePinEvent();
        try {
            updatePinEvent.setResult(this.resetPinApiClient.createChargeAccountIdWithPin(user, pin));
            return updatePinEvent;
        } catch (IOException e) {
            updatePinEvent.setException(e);
            return updatePinEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager
    @NotNull
    public ResetPinManager.PinStatusEvent getChargeAccountStatusByGuid(@NotNull String guid) {
        Intrinsics.checkNotNullParameter(guid, DeepLinkFamilyAndFriends.GUID);
        ResetPinManager.PinStatusEvent pinStatusEvent = new ResetPinManager.PinStatusEvent();
        try {
            pinStatusEvent.setResult(this.resetPinApiClient.getChargeAccountPinStatusByGuid(guid));
            return pinStatusEvent;
        } catch (IOException e) {
            pinStatusEvent.setException(e);
            return pinStatusEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager
    @NotNull
    public ResetPinManager.PinStatusEvent getChargeAccountStatusBySwid(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ResetPinManager.PinStatusEvent pinStatusEvent = new ResetPinManager.PinStatusEvent();
        try {
            pinStatusEvent.setResult(this.resetPinApiClient.getChargeAccountPinStatusBySwid(swid));
            return pinStatusEvent;
        } catch (IOException e) {
            pinStatusEvent.setException(e);
            return pinStatusEvent;
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager
    @NotNull
    public ResetPinManager.UpdatePinEvent updatePin(@NotNull Friend friend, @NotNull String pin) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        Intrinsics.checkNotNullParameter(pin, "pin");
        ResetPinManager.UpdatePinEvent updatePinEvent = new ResetPinManager.UpdatePinEvent();
        try {
            updatePinEvent.setResult(this.resetPinApiClient.updatePin(friend, pin));
            return updatePinEvent;
        } catch (IOException e) {
            updatePinEvent.setException(e);
            return updatePinEvent;
        }
    }
}
