package com.disney.wdpro.family_and_friends_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;
import com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationBaseActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 B2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001BB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J'\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\fJ\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\"2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J%\u0010.\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0007J\u0017\u00101\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001dH\u0016¢\u0006\u0004\b1\u0010 J\u0017\u00102\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\fJ\u000f\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0007J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u0010\u0007J\u001d\u00108\u001a\u00020\n2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u001d¢\u0006\u0004\b8\u00109R\"\u0010:\u001a\u00020\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010A¨\u0006C"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/QRFindMatchActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/activity/base/FriendFoundationBaseActivity;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment$QRFindMatchListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment$QRAddGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment$QRDuplicatedGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$QRLinkConfirmationListener;", "<init>", "()V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friend", "", "navigateToFriendLandingActivity", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "displayInvalidQrCodeBanner", "displayErrorLinkingChildBanner", "displayReadErrorBanner", "", "title", AlertDialogFragment.MESSAGE, "errorCode", "displayErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "messageType", "sendUserAlertAnalytics", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "success", "onFriendsLoaded", "(Z)V", "onLinkedFriend", "Lc50/a;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "onQRCodeError", "(Lc50/a;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "newGuest", "onGuestAdded", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "existingGuests", "onAddGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;Ljava/util/List;)V", "doNotAddGuest", "preventBack", "onGuestLinked", "onGoBack", "dismissActivity", "Landroidx/fragment/app/Fragment;", "fragment", "noPush", "navigateTo", "(Landroidx/fragment/app/Fragment;Z)V", QRFindMatchActivity.QR_CODE, "Ljava/lang/String;", "getQrCode", "()Ljava/lang/String;", "setQrCode", "(Ljava/lang/String;)V", "Z", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QRFindMatchActivity extends FriendFoundationBaseActivity implements QRFindMatchFragment.QRFindMatchListener, QRAddGuestFragment.QRAddGuestListener, QRDuplicatedGuestFragment.QRDuplicatedGuestListener, QRGuestConfirmationFragment.QRLinkConfirmationListener {

    @NotNull
    private static final String INVALID_QR_CODE = "INVALID_QR_CODE";

    @NotNull
    public static final String QR_CODE = "qrCode";

    @NotNull
    public static final String QR_CODE_PROFILE = "qrCodeProfile";

    @NotNull
    private static final String UNABLE_TO_READ_QR_CODE = "UNABLE_TO_READ_QR_CODE";
    private ErrorBannerFragment.d errorBannerListener;
    private boolean preventBack;
    public String qrCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = QRFindMatchActivity.class.getSimpleName();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/activity/QRFindMatchActivity$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", QRFindMatchActivity.INVALID_QR_CODE, QRFindMatchActivity.UNABLE_TO_READ_QR_CODE, "QR_CODE", "QR_CODE_PROFILE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", QRFindMatchActivity.QR_CODE, QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, QRCodeProfile qRCodeProfile, int i, Object obj) {
            if ((i & 4) != 0) {
                qRCodeProfile = null;
            }
            return companion.createIntent(context, str, qRCodeProfile);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String qrCode, @Nullable QRCodeProfile qrCodeProfile) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
            Intent intentPutExtra = new Intent(context, (Class<?>) QRFindMatchActivity.class).putExtra(QRFindMatchActivity.QR_CODE, qrCode).putExtra(QRFindMatchActivity.QR_CODE_PROFILE, (Parcelable) qrCodeProfile);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[c50.a.values().length];
            try {
                iArr[c50.a.INVALID_QR_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c50.a.ERROR_LINKING_CHILD_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @NotNull String str, @Nullable QRCodeProfile qRCodeProfile) {
        return INSTANCE.createIntent(context, str, qRCodeProfile);
    }

    private final void displayErrorBanner(String title, String message, String errorCode) {
        c.b bVarC = c.i(message, errorCode, this).C(title);
        ErrorBannerFragment.d dVar = this.errorBannerListener;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorBannerListener");
            dVar = null;
        }
        bVarC.c(dVar).y();
        sendUserAlertAnalytics(title, message, errorCode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayErrorLinkingChildBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_child_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_invalid_linking_child_error_msg_txt, new String[0]), INVALID_QR_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayInvalidQrCodeBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_invalid_code_error_msg_txt, new String[0]), INVALID_QR_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayReadErrorBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_no_read_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getApplicationContext(), R.array.fnf_scan_a_code_no_read_error_msg_txt, new String[0]), UNABLE_TO_READ_QR_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToFriendLandingActivity(UIFriend friend) {
        ((d) this).navigator.w(ProfileTabViewActivity.INSTANCE.createFnfTabIntentWithLinkedFriend(this, friend)).n().withLoginCheck().navigate();
    }

    private final void sendUserAlertAnalytics(String title, String message, String messageType) {
        Map mapR = ((d) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, title);
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, message);
        mapR.put(AnalyticsConstants.USER_ALERT_MESSAGE_TYPE, messageType);
        ((d) this).analyticsHelper.b(AnalyticsConstants.ERROR_DIALOG_TRACK_ACTION, mapR);
    }

    public final void dismissActivity() {
        onDismiss();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void doNotAddGuest() {
        ((d) this).navigator.j();
    }

    @NotNull
    public final String getQrCode() {
        String str = this.qrCode;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(QR_CODE);
        return null;
    }

    public final void navigateTo(@NotNull Fragment fragment, boolean noPush) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (noPush) {
            ((d) this).navigator.v(fragment).m().navigate();
        } else {
            ((d) this).navigator.v(fragment).navigate();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void onAddGuest(@NotNull UIManagedFriend newGuest, @NotNull List<? extends UIPerson> existingGuests) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
        navigateToFriendLandingActivity(newGuest);
    }

    public void onBackPressed() {
        if (this.preventBack) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationBaseActivity, com.disney.wdpro.family_and_friends_ui.ui.activity.base.FriendFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(QR_CODE);
        if (stringExtra != null) {
            setQrCode(stringExtra);
        }
        QRCodeProfile parcelableExtra = getIntent().getParcelableExtra(QR_CODE_PROFILE);
        if (savedInstanceState == null) {
            ((d) this).navigator.v(QRFindMatchFragment.INSTANCE.newInstance(getQrCode(), parcelableExtra)).withLoginCheck().m().navigate();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment.QRFindMatchListener
    public void onFriendsLoaded(boolean success) {
        if (success) {
            return;
        }
        onDismiss();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment.QRLinkConfirmationListener
    public void onGoBack() {
        if (getSupportFragmentManager().x0() > 0) {
            ((d) this).navigator.j();
        } else {
            onDismiss();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment.QRAddGuestListener
    public void onGuestAdded(@NotNull UIManagedFriend newGuest) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        navigateToFriendLandingActivity(newGuest);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment.QRLinkConfirmationListener
    public void onGuestLinked(@NotNull UIFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        navigateToFriendLandingActivity(friend);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment.QRFindMatchListener
    public void onLinkedFriend(@NotNull UIFriend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        navigateToFriendLandingActivity(friend);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment.QRFindMatchListener, com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment.QRAddGuestListener, com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment.QRDuplicatedGuestListener
    public void onQRCodeError(@NotNull c50.a errorCode, @NotNull ErrorBannerFragment.d errorBannerListener) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorBannerListener, "errorBannerListener");
        this.errorBannerListener = errorBannerListener;
        int i = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == 1) {
            displayInvalidQrCodeBanner();
        } else if (i != 2) {
            displayReadErrorBanner();
        } else {
            displayErrorLinkingChildBanner();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment.OnDuplicatedGuestListener
    public void preventBack(boolean preventBack) {
        this.preventBack = preventBack;
    }

    public final void setQrCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qrCode = str;
    }
}
