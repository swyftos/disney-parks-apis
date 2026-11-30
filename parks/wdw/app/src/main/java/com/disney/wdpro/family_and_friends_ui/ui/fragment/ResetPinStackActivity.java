package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinStackActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendStackActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "<init>", "()V", "resetPinBaseCode", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;", "getResetPinBaseCode", "()Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;", "setResetPinBaseCode", "(Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinBaseCode;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "navigateToResetPinView", Constants.GUEST, "Lcom/disney/wdpro/friendsservices/model/Friend;", "chargeAccountId", "", "finishResetPin", "onDestroy", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResetPinStackActivity extends FriendStackActivity implements ResetPinListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ResetPinBaseCode resetPinBaseCode;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinStackActivity$Companion;", "", "<init>", "()V", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent newInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ResetPinStackActivity.class);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newInstance(@NotNull Context context) {
        return INSTANCE.newInstance(context);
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
        Bundle bundle = new Bundle();
        bundle.putSerializable(ResetPinFragment.SELECTED_GUEST, guest);
        bundle.putString(ResetPinFragment.CHARGE_ACCOUNT_ID, chargeAccountId);
        ((com.disney.wdpro.commons.d) this).navigator.v(ResetPinFragment.INSTANCE.newInstance(bundle)).navigate();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ResetPinBaseCode resetPinBaseCode = new ResetPinBaseCode(this);
        this.resetPinBaseCode = resetPinBaseCode;
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        resetPinBaseCode.initResetPinGuestPickerFragment$family_and_friends_ui_release(savedInstanceState, cVar);
        setTitle(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.pin_reset_title, new String[0]));
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        this.resetPinBaseCode = null;
    }

    public final void setResetPinBaseCode(@Nullable ResetPinBaseCode resetPinBaseCode) {
        this.resetPinBaseCode = resetPinBaseCode;
    }
}
