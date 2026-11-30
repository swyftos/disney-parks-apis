package com.disney.wdpro.family_and_friends_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.support.anim.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001 B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u001e\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\u0010\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u0012\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/AddGuestActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendStackActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddGuestFragment$OnGuestAddedListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "<init>", "()V", "preventBack", "", "onBackPressed", "", "onGuestAdded", "onDuplicatedGuest", "managedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "existingGuests", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "onAddGuest", "newGuest", "doNotAddGuest", "prevent", "onAddFriendByQRCode", "uiManagedFriend", "friendAddedByQRCode", "onNewFriendAddedByQRCode", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE, "", "onManagedGuestAddedByQRCode", "managedGuest", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddGuestActivity extends FriendStackActivity implements AddGuestFragment.OnGuestAddedListener, DuplicatedGuestFragment.OnDuplicatedGuestListener, AddFriendByQRCodeFragment.AddFriendByQRCodeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private boolean preventBack;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/AddGuestActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pendingNavigation, "pendingNavigation");
            Intent intentCreateDefaultIntent = FriendStackActivity.INSTANCE.createDefaultIntent(context, pendingNavigation);
            intentCreateDefaultIntent.setClass(context, AddGuestActivity.class);
            return intentCreateDefaultIntent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createIntent(context, fragmentNavigationEntry);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void doNotAddGuest() {
        onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void friendAddedByQRCode(@Nullable UIManagedFriend uiManagedFriend) {
        setResult(-1);
        onDismiss();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onAddFriendByQRCode(@Nullable UIManagedFriend uiManagedFriend) {
        ((d) this).navigator.v(AddFriendByQRCodeFragment.INSTANCE.newInstance()).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void onAddGuest(@NotNull UIManagedFriend newGuest, @NotNull List<? extends UIPerson> existingGuests) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
        setResult(-1);
        onDismiss();
    }

    public void onBackPressed() {
        if (this.preventBack) {
            return;
        }
        super.onBackPressed();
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
    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendStackActivity
    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment.OnGuestAddedListener
    public void onDuplicatedGuest(@NotNull UIManagedFriend managedFriend, @NotNull List<? extends UIPerson> existingGuests) {
        Intrinsics.checkNotNullParameter(managedFriend, "managedFriend");
        Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
        ((d) this).navigator.v(DuplicatedGuestFragment.INSTANCE.newInstance(managedFriend, existingGuests)).withAnimations(new g()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment.OnGuestAddedListener
    public void onGuestAdded() {
        setResult(-1);
        onDismiss();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onManagedGuestAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull UIManagedFriend managedGuest, @NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(qrCodeProfile, QRFindMatchActivity.QR_CODE_PROFILE);
        Intrinsics.checkNotNullParameter(managedGuest, "managedGuest");
        Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener
    public void onNewFriendAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull String qrCode) {
        Intrinsics.checkNotNullParameter(qrCodeProfile, QRFindMatchActivity.QR_CODE_PROFILE);
        Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
        ((d) this).navigator.o(new IntentNavigationEntry.b(QRFindMatchActivity.INSTANCE.createIntent(this, qrCode, qrCodeProfile)).withLoginCheck().m());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void preventBack(boolean prevent) {
        this.preventBack = prevent;
    }
}
