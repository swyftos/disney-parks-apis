package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0002J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinSwipeActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendSecondLevelActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "<init>", "()V", "resetPinBaseCode", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;", "getResetPinBaseCode", "()Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;", "setResetPinBaseCode", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "clearSnowballHeader", "navigateToResetPinView", Constants.GUEST, "Lcom/disney/wdpro/friendsservices/model/Friend;", "chargeAccountId", "", "finishResetPin", "onDestroy", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResetPinSwipeActivity extends FriendSecondLevelActivity implements ResetPinListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ResetPinBaseCode resetPinBaseCode;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinSwipeActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ResetPinBaseCode.INSTANCE.createIntent(context);
        }

        private Companion() {
        }
    }

    private final void clearSnowballHeader() {
        super.getSnowballHeader().getRightViewContainer().removeAllViews();
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener
    public void finishResetPin() {
        onDismiss();
    }

    @Nullable
    public final ResetPinBaseCode getResetPinBaseCode() {
        return this.resetPinBaseCode;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener
    public void navigateToResetPinView(@NotNull Friend guest, @NotNull String chargeAccountId) {
        Intrinsics.checkNotNullParameter(guest, Constants.GUEST);
        Intrinsics.checkNotNullParameter(chargeAccountId, "chargeAccountId");
        clearSnowballHeader();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ResetPinFragment.SELECTED_GUEST, guest);
        bundle.putString(ResetPinFragment.CHARGE_ACCOUNT_ID, chargeAccountId);
        ((com.disney.wdpro.commons.d) this).navigator.v(ResetPinFragment.INSTANCE.newInstance(bundle)).withAnimations(new com.disney.wdpro.support.anim.g()).navigate();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendSecondLevelActivity, com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ResetPinBaseCode resetPinBaseCode = new ResetPinBaseCode(this);
        this.resetPinBaseCode = resetPinBaseCode;
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        resetPinBaseCode.initResetPinGuestPickerFragment$family_and_friends_ui_release(savedInstanceState, cVar);
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.resetPinBaseCode = null;
    }

    public final void setResetPinBaseCode(@Nullable ResetPinBaseCode resetPinBaseCode) {
        this.resetPinBaseCode = resetPinBaseCode;
    }
}
