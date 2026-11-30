package com.disney.wdpro.family_and_friends_ui.ui;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "", "navigateToResetPinView", "", Constants.GUEST, "Lcom/disney/wdpro/friendsservices/model/Friend;", "chargeAccountId", "", "finishResetPin", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResetPinListener {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateToResetPinView$default(ResetPinListener resetPinListener, Friend friend, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToResetPinView");
        }
        if ((i & 2) != 0) {
            str = "";
        }
        resetPinListener.navigateToResetPinView(friend, str);
    }

    void finishResetPin();

    void navigateToResetPinView(@NotNull Friend guest, @NotNull String chargeAccountId);
}
