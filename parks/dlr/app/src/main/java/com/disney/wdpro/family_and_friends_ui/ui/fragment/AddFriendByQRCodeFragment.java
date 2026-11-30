package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentAddFriendByQrCodeBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.qr_core.display.data.QRCodeData;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.qr_core.scan.ui.QrCodeScannerView;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0089\u0001\u0088\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u000bJ'\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J'\u00103\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010-J\u0019\u00106\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J-\u0010=\u001a\u0004\u0018\u00010<2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020<2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bB\u00107J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010FJ#\u0010K\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00062\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\u0005J\u0019\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bS\u0010\u000bJ\u0019\u0010T\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bT\u0010\u000bR\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010UR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010VR\u0016\u0010X\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010jR\u0016\u0010r\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010jR\u0016\u0010s\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010jR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020w8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010{\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR'\u0010\u0082\u0001\u001a\u0012\u0012\r\u0012\u000b \u0081\u0001*\u0004\u0018\u00010\b0\b0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0085\u0001\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010FR\u0016\u0010\u0087\u0001\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010F¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/scanner/zxing/client/interfaces/ScanCallback;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "checkForCameraPermission", "", "scanResultsText", "addFriendByScannedQrCode", "(Ljava/lang/String;)V", "addFriendByManuallyEnteredQrCode", QRFindMatchActivity.QR_CODE, "addFriendByQrCode", "observeQrCodeScanViewModel", "", "isQRProfileValid", "()Z", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "isAgeBandInvalid", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;)Z", "Lc50/a;", "qrErrorCode", "handleError", "(Lc50/a;)V", "displayScannerSection", "displayManualEntrySection", "enableDisplayedSection", "enable", "enableScannerSection", "(Z)V", "enableManualEntrySection", "displayInvalidQrCodeBanner", "displayErrorLinkingChildBanner", "displayScanningOwnCodeBanner", "displayInvalidAgeBandBanner", "displayReadErrorBanner", "name", "displayAlreadyLinkedBanner", "title", AlertDialogFragment.MESSAGE, "errorCode", "displayErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "uiManagedFriend", "sendUserAlertSuccessAnalytics", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "messageType", "sendUserAlertAnalytics", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onPause", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/google/zxing/r;", "scanResult", "Landroid/graphics/Bitmap;", "barcode", "onScanSuccess", "(Lcom/google/zxing/r;Landroid/graphics/Bitmap;)V", "", "e", "onScanError", "(Ljava/lang/Throwable;)V", "onScanTimeOut", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Ljava/lang/String;", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "scannerDisplayed", "Z", "Lf50/c;", "viewModelFactory", "Lf50/c;", "getViewModelFactory$family_and_friends_ui_release", "()Lf50/c;", "setViewModelFactory$family_and_friends_ui_release", "(Lf50/c;)V", "Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel$delegate", "Lkotlin/Lazy;", "getQrCodeScanViewModel", "()Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel", "qrCodeScannerSection", "Landroid/view/View;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "addFriendByQRCodeListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "Lcom/disney/wdpro/qr_core/scan/ui/QrCodeScannerView;", "qrCodeScannerView", "Lcom/disney/wdpro/qr_core/scan/ui/QrCodeScannerView;", "manualQrCodeButton", "qrCodeManualEntrySection", "scanQrCodeButton", "Lcom/google/android/material/textfield/TextInputEditText;", "qrCodeInput", "Lcom/google/android/material/textfield/TextInputEditText;", "Lcom/disney/wdpro/support/views/HyperionButton;", "submitQrCodeButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/text/TextWatcher;", "qrCodeInputTextChangeListener", "Landroid/text/TextWatcher;", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentAddFriendByQrCodeBinding;", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentAddFriendByQrCodeBinding;", "Lg/c;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lg/c;", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "AddFriendByQRCodeListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddFriendByQRCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddFriendByQRCodeFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n106#2,15:496\n1#3:511\n*S KotlinDebug\n*F\n+ 1 AddFriendByQRCodeFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment\n*L\n68#1:496,15\n*E\n"})
public final class AddFriendByQRCodeFragment extends FriendBaseSecondLevelFragment implements ScanCallback, ErrorBannerFragment.d {
    private AddFriendByQRCodeListener addFriendByQRCodeListener;
    private FragmentAddFriendByQrCodeBinding binding;
    private View manualQrCodeButton;
    private String qrCode;
    private TextInputEditText qrCodeInput;
    private TextWatcher qrCodeInputTextChangeListener;
    private View qrCodeManualEntrySection;
    private QRCodeProfile qrCodeProfile;

    /* JADX INFO: renamed from: qrCodeScanViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrCodeScanViewModel;
    private View qrCodeScannerSection;
    private QrCodeScannerView qrCodeScannerView;

    @NotNull
    private final g.c<String> requestPermissionLauncher;
    private View scanQrCodeButton;
    private boolean scannerDisplayed = true;
    private HyperionButton submitQrCodeButton;

    @Nullable
    private UIManagedFriend uiManagedFriend;

    @Inject
    public f50.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = AddFriendByQRCodeFragment.class.getSimpleName();

    @NotNull
    private static final String MANAGED_FRIEND_KEY = "MANAGED_FRIEND";

    @NotNull
    private static final String INVALID_QR_CODE = "INVALID_QR_CODE";

    @NotNull
    private static final String INVALID_AGE_BAND = "INVALID_AGE_BAND";

    @NotNull
    private static final String INVALID_OWN_SWID = "INVALID_OWN_SWID";

    @NotNull
    private static final String UNABLE_TO_READ_QR_CODE = "UNABLE_TO_READ_QR_CODE";

    @NotNull
    private static final String QR_ADD_ADULT_SUCCESS = "QR_ADD_ADULT_SUCCESS";

    @NotNull
    private static final String QR_ADD_CHILD_SUCCESS = "QR_ADD_CHILD_SUCCESS";

    @NotNull
    private static final String MANUAL_ADD_ADULT_SUCCESS = "MANUAL_ADD_ADULT_SUCCESS";

    @NotNull
    private static final String MANUAL_ADD_CHILD_SUCCESS = "MANUAL_ADD_CHILD_SUCCESS";

    @NotNull
    private static final String ALREADY_LINKED = "ALREADY_LINKED";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$AddFriendByQRCodeListener;", "", "onAddFriendByQRCode", "", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "friendAddedByQRCode", "onNewFriendAddedByQRCode", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE, "", "onManagedGuestAddedByQRCode", "managedGuest", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddFriendByQRCodeListener {
        void friendAddedByQRCode(@Nullable UIManagedFriend uiManagedFriend);

        void onAddFriendByQRCode(@Nullable UIManagedFriend uiManagedFriend);

        void onManagedGuestAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull UIManagedFriend managedGuest, @NotNull String qrCode);

        void onNewFriendAddedByQRCode(@NotNull QRCodeProfile qrCodeProfile, @NotNull String qrCode);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "MANAGED_FRIEND_KEY", "INVALID_QR_CODE", "INVALID_AGE_BAND", "INVALID_OWN_SWID", "UNABLE_TO_READ_QR_CODE", "QR_ADD_ADULT_SUCCESS", "QR_ADD_CHILD_SUCCESS", "MANUAL_ADD_ADULT_SUCCESS", "MANUAL_ADD_CHILD_SUCCESS", "ALREADY_LINKED", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AddFriendByQRCodeFragment;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AddFriendByQRCodeFragment newInstance() {
            return new AddFriendByQRCodeFragment();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final AddFriendByQRCodeFragment newInstance(@NotNull UIManagedFriend uiManagedFriend) {
            Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
            AddFriendByQRCodeFragment addFriendByQRCodeFragment = new AddFriendByQRCodeFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(AddFriendByQRCodeFragment.MANAGED_FRIEND_KEY, uiManagedFriend);
            addFriendByQRCodeFragment.setArguments(bundle);
            return addFriendByQRCodeFragment;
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
                iArr[c50.a.INVALID_OTP_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c50.a.ERROR_LINKING_CHILD_ACCOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AddFriendByQRCodeFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.f
            public final Object invoke() {
                return this.a.getViewModelFactory$family_and_friends_ui_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m116invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m117invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.qrCodeScanViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.qr_core.scan.ui.a.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m118invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (z5.a) function3.invoke()) != null) {
                    return aVar;
                }
                androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(lazy);
                androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, function0);
        g.c<String> cVarRegisterForActivityResult = registerForActivityResult(new h.h(), new g.a() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.g
            public final void a(Object obj) {
                AddFriendByQRCodeFragment.requestPermissionLauncher$lambda$0(this.a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = cVarRegisterForActivityResult;
    }

    private final void addFriendByManuallyEnteredQrCode() {
        enableManualEntrySection(false);
        AppCompatEditText appCompatEditText = this.qrCodeInput;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInput");
            appCompatEditText = null;
        }
        addFriendByQrCode(String.valueOf(appCompatEditText.getText()));
    }

    private final void addFriendByQrCode(String qrCode) {
        this.qrCode = qrCode;
        getQrCodeScanViewModel().B(qrCode);
    }

    private final void addFriendByScannedQrCode(String scanResultsText) {
        String queryParameter;
        enableScannerSection(false);
        try {
            Uri uri = Uri.parse(scanResultsText);
            if (uri == null || (queryParameter = uri.getQueryParameter(QRCodeData.Companion.a())) == null) {
                displayInvalidQrCodeBanner();
            } else {
                addFriendByQrCode(queryParameter);
            }
        } catch (Exception unused) {
            displayInvalidQrCodeBanner();
        }
    }

    private final void checkForCameraPermission() {
        if (androidx.core.content.a.checkSelfPermission(requireContext(), "android.permission.CAMERA") != 0) {
            if (shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                new com.disney.wdpro.support.dialog.h.a(getContext()).k(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_camera_permission_title, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_camera_permission_txt, new String[0])).j(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_common_ok, new String[0]), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AddFriendByQRCodeFragment.checkForCameraPermission$lambda$0(this.a, dialogInterface, i);
                    }
                }).l();
            } else {
                this.requestPermissionLauncher.a("android.permission.CAMERA");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForCameraPermission$lambda$0(AddFriendByQRCodeFragment addFriendByQRCodeFragment, DialogInterface dialogInterface, int i) {
        addFriendByQRCodeFragment.requestPermissionLauncher.a("android.permission.CAMERA");
    }

    private final void displayAlreadyLinkedBanner(String name) {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_already_added_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_already_added_msg_txt, name), ALREADY_LINKED);
    }

    private final void displayErrorBanner(String title, String message, String errorCode) {
        com.disney.wdpro.support.dialog.c.i(message, errorCode, getActivity()).C(title).c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.displayErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
                AddFriendByQRCodeFragment.this.enableDisplayedSection();
            }

            public void onErrorBannerRetry(String tag) {
            }
        }).y();
        sendUserAlertAnalytics(title, message, errorCode);
    }

    private final void displayErrorLinkingChildBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_child_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_invalid_linking_child_error_msg_txt, new String[0]), INVALID_QR_CODE);
    }

    private final void displayInvalidAgeBandBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_txt, new String[0]), INVALID_AGE_BAND);
    }

    private final void displayInvalidQrCodeBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_invalid_code_error_msg_txt, new String[0]), INVALID_QR_CODE);
    }

    private final void displayManualEntrySection() {
        this.scannerDisplayed = false;
        View view = this.qrCodeScannerSection;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerSection");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this.qrCodeManualEntrySection;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeManualEntrySection");
        } else {
            view2 = view3;
        }
        view2.setVisibility(0);
    }

    private final void displayReadErrorBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_no_read_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_no_read_error_msg_txt, new String[0]), UNABLE_TO_READ_QR_CODE);
    }

    private final void displayScannerSection() {
        this.scannerDisplayed = true;
        View view = this.qrCodeScannerSection;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerSection");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.qrCodeManualEntrySection;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeManualEntrySection");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    private final void displayScanningOwnCodeBanner() {
        displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_scan_own_code_error_msg_txt, new String[0]), INVALID_OWN_SWID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableDisplayedSection() {
        if (this.scannerDisplayed) {
            enableScannerSection(true);
        } else {
            enableManualEntrySection(true);
        }
    }

    private final void enableManualEntrySection(boolean enable) {
        View view = this.submitQrCodeButton;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitQrCodeButton");
            view = null;
        }
        view.setEnabled(enable);
        View view3 = this.scanQrCodeButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanQrCodeButton");
            view3 = null;
        }
        view3.setEnabled(enable);
        View view4 = this.qrCodeInput;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInput");
        } else {
            view2 = view4;
        }
        view2.setEnabled(enable);
    }

    private final void enableScannerSection(boolean enable) {
        View view = this.manualQrCodeButton;
        QrCodeScannerView qrCodeScannerView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualQrCodeButton");
            view = null;
        }
        view.setEnabled(enable);
        QrCodeScannerView qrCodeScannerView2 = this.qrCodeScannerView;
        if (qrCodeScannerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerView");
        } else {
            qrCodeScannerView = qrCodeScannerView2;
        }
        qrCodeScannerView.d(enable);
    }

    private final com.disney.wdpro.qr_core.scan.ui.a getQrCodeScanViewModel() {
        return (com.disney.wdpro.qr_core.scan.ui.a) this.qrCodeScanViewModel.getValue();
    }

    private final void handleError(c50.a qrErrorCode) {
        int i = WhenMappings.$EnumSwitchMapping$0[qrErrorCode.ordinal()];
        if (i == 1) {
            displayInvalidQrCodeBanner();
            return;
        }
        if (i == 2) {
            displayInvalidQrCodeBanner();
        } else if (i != 3) {
            displayReadErrorBanner();
        } else {
            displayErrorLinkingChildBanner();
        }
    }

    private final boolean isAgeBandInvalid(AgeBand ageBand) {
        UIManagedFriend uIManagedFriend = this.uiManagedFriend;
        if (uIManagedFriend != null) {
            AgeBand ageBand2 = AgeBand.CHILD;
            if (ageBand == ageBand2 && uIManagedFriend.getAge() >= 13) {
                return true;
            }
            if (ageBand != ageBand2 && uIManagedFriend.getAge() < 13) {
                return true;
            }
        }
        return false;
    }

    private final boolean isQRProfileValid() {
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        QRCodeProfile qRCodeProfile2 = null;
        if (qRCodeProfile == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE_PROFILE);
            qRCodeProfile = null;
        }
        if (Intrinsics.areEqual(qRCodeProfile.e(), ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid())) {
            displayScanningOwnCodeBanner();
            return false;
        }
        QRCodeProfile qRCodeProfile3 = this.qrCodeProfile;
        if (qRCodeProfile3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE_PROFILE);
        } else {
            qRCodeProfile2 = qRCodeProfile3;
        }
        if (!isAgeBandInvalid(qRCodeProfile2.a())) {
            return true;
        }
        displayInvalidAgeBandBanner();
        return false;
    }

    @JvmStatic
    @NotNull
    public static final AddFriendByQRCodeFragment newInstance() {
        return INSTANCE.newInstance();
    }

    private final void observeQrCodeScanViewModel() {
        getQrCodeScanViewModel().D().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.h
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$0(this.a, (h50.a) obj);
            }
        }));
        getQrCodeScanViewModel().C().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.i
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$1(this.a, (c50.a) obj);
            }
        }));
        getQrCodeScanViewModel().F().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.j
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$2(this.a, (QRStatus) obj);
            }
        }));
        getQrCodeScanViewModel().E().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.k
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$3(this.a, (c50.a) obj);
            }
        }));
        getQrCodeScanViewModel().A().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.l
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$4(this.a, (h50.d) obj);
            }
        }));
        getQrCodeScanViewModel().z().observe(getViewLifecycleOwner(), new AddFriendByQRCodeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.b
            public final Object invoke(Object obj) {
                return AddFriendByQRCodeFragment.observeQrCodeScanViewModel$lambda$5(this.a, (c50.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$0(AddFriendByQRCodeFragment addFriendByQRCodeFragment, h50.a aVar) {
        QRCodeProfile qRCodeProfileA = aVar.a();
        addFriendByQRCodeFragment.qrCodeProfile = qRCodeProfileA;
        if (addFriendByQRCodeFragment.isQRProfileValid()) {
            addFriendByQRCodeFragment.getQrCodeScanViewModel().y(qRCodeProfileA.a(), qRCodeProfileA.e());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$1(AddFriendByQRCodeFragment addFriendByQRCodeFragment, c50.a aVar) {
        Intrinsics.checkNotNull(aVar);
        addFriendByQRCodeFragment.handleError(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$2(AddFriendByQRCodeFragment addFriendByQRCodeFragment, QRStatus qRStatus) {
        QRCodeProfile qRCodeProfile = null;
        if (qRStatus == QRStatus.LINKED) {
            QRCodeProfile qRCodeProfile2 = addFriendByQRCodeFragment.qrCodeProfile;
            if (qRCodeProfile2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE_PROFILE);
            } else {
                qRCodeProfile = qRCodeProfile2;
            }
            addFriendByQRCodeFragment.displayAlreadyLinkedBanner(qRCodeProfile.b());
        } else {
            UIManagedFriend uIManagedFriend = addFriendByQRCodeFragment.uiManagedFriend;
            if (uIManagedFriend != null) {
                AddFriendByQRCodeListener addFriendByQRCodeListener = addFriendByQRCodeFragment.addFriendByQRCodeListener;
                if (addFriendByQRCodeListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addFriendByQRCodeListener");
                    addFriendByQRCodeListener = null;
                }
                QRCodeProfile qRCodeProfile3 = addFriendByQRCodeFragment.qrCodeProfile;
                if (qRCodeProfile3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE_PROFILE);
                    qRCodeProfile3 = null;
                }
                QRCodeProfile qRCodeProfile4 = addFriendByQRCodeFragment.qrCode;
                if (qRCodeProfile4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
                } else {
                    qRCodeProfile = qRCodeProfile4;
                }
                addFriendByQRCodeListener.onManagedGuestAddedByQRCode(qRCodeProfile3, uIManagedFriend, qRCodeProfile);
            } else {
                AddFriendByQRCodeListener addFriendByQRCodeListener2 = addFriendByQRCodeFragment.addFriendByQRCodeListener;
                if (addFriendByQRCodeListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addFriendByQRCodeListener");
                    addFriendByQRCodeListener2 = null;
                }
                QRCodeProfile qRCodeProfile5 = addFriendByQRCodeFragment.qrCodeProfile;
                if (qRCodeProfile5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE_PROFILE);
                    qRCodeProfile5 = null;
                }
                QRCodeProfile qRCodeProfile6 = addFriendByQRCodeFragment.qrCode;
                if (qRCodeProfile6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
                } else {
                    qRCodeProfile = qRCodeProfile6;
                }
                addFriendByQRCodeListener2.onNewFriendAddedByQRCode(qRCodeProfile5, qRCodeProfile);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$3(AddFriendByQRCodeFragment addFriendByQRCodeFragment, c50.a aVar) {
        Intrinsics.checkNotNull(aVar);
        addFriendByQRCodeFragment.handleError(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$4(AddFriendByQRCodeFragment addFriendByQRCodeFragment, h50.d dVar) {
        UIManagedFriend uIManagedFriend = addFriendByQRCodeFragment.uiManagedFriend;
        if (uIManagedFriend != null) {
            uIManagedFriend.setQrCodeEligible(false);
            uIManagedFriend.setChildSwid(dVar.a());
            addFriendByQRCodeFragment.sendUserAlertSuccessAnalytics(uIManagedFriend);
            AddFriendByQRCodeListener addFriendByQRCodeListener = addFriendByQRCodeFragment.addFriendByQRCodeListener;
            if (addFriendByQRCodeListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addFriendByQRCodeListener");
                addFriendByQRCodeListener = null;
            }
            addFriendByQRCodeListener.friendAddedByQRCode(uIManagedFriend);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$5(AddFriendByQRCodeFragment addFriendByQRCodeFragment, c50.a aVar) {
        Intrinsics.checkNotNull(aVar);
        addFriendByQRCodeFragment.handleError(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$5(AddFriendByQRCodeFragment addFriendByQRCodeFragment, Map map, View view) {
        ((com.disney.wdpro.commons.f) addFriendByQRCodeFragment).analyticsHelper.b(AnalyticsConstants.ACTION_ADD_FRIEND_BY_QR_MANUAL_ENTRY, map);
        addFriendByQRCodeFragment.displayManualEntrySection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$6(AddFriendByQRCodeFragment addFriendByQRCodeFragment, Map map, View view) {
        View currentFocus;
        ((com.disney.wdpro.commons.f) addFriendByQRCodeFragment).analyticsHelper.b(AnalyticsConstants.ACTION_ADD_FRIEND_BY_QR, map);
        androidx.fragment.app.r activity = addFriendByQRCodeFragment.getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            androidx.fragment.app.r activity2 = addFriendByQRCodeFragment.getActivity();
            Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
        addFriendByQRCodeFragment.displayScannerSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$7(AddFriendByQRCodeFragment addFriendByQRCodeFragment, Map map, View view) {
        ((com.disney.wdpro.commons.f) addFriendByQRCodeFragment).analyticsHelper.b(AnalyticsConstants.ACTION_ADD_FRIEND_BY_QR_ENTER_QR, map);
        addFriendByQRCodeFragment.addFriendByManuallyEnteredQrCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(AddFriendByQRCodeFragment addFriendByQRCodeFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "isGranted");
        if (bool.booleanValue()) {
            QrCodeScannerView qrCodeScannerView = addFriendByQRCodeFragment.qrCodeScannerView;
            if (qrCodeScannerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerView");
                qrCodeScannerView = null;
            }
            qrCodeScannerView.j();
        }
    }

    private final void sendUserAlertAnalytics(String title, String message, String messageType) {
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_TITLE, title);
        mapR.put(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, message);
        mapR.put(AnalyticsConstants.USER_ALERT_MESSAGE_TYPE, messageType);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(AnalyticsConstants.ERROR_DIALOG_TRACK_ACTION, mapR);
    }

    private final void sendUserAlertSuccessAnalytics(UIManagedFriend uiManagedFriend) {
        String str;
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_friend_linked_title, new String[0]);
        String strResolveGlueTextFromRes2 = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_friend_linked_message, uiManagedFriend.getFirstName());
        if (this.scannerDisplayed && uiManagedFriend.getIsAdult()) {
            str = QR_ADD_ADULT_SUCCESS;
        } else if (!this.scannerDisplayed || uiManagedFriend.getIsAdult()) {
            str = (this.scannerDisplayed || !uiManagedFriend.getIsAdult()) ? MANUAL_ADD_CHILD_SUCCESS : MANUAL_ADD_ADULT_SUCCESS;
        } else {
            str = QR_ADD_CHILD_SUCCESS;
        }
        sendUserAlertAnalytics(strResolveGlueTextFromRes, strResolveGlueTextFromRes2, str);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_title, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_title, new String[0]);
    }

    @NotNull
    public final f50.c getViewModelFactory$family_and_friends_ui_release() {
        f50.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_screen, new String[0]));
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        AddFriendByQRCodeListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.AddFriendByQRCodeListener");
        this.addFriendByQRCodeListener = activity;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.setClassLoader(AddFriendByQRCodeFragment.class.getClassLoader());
            Object obj = arguments.get(MANAGED_FRIEND_KEY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
            this.uiManagedFriend = (UIManagedFriend) obj;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBindingInflate = FragmentAddFriendByQrCodeBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentAddFriendByQrCodeBindingInflate, "inflate(...)");
        this.binding = fragmentAddFriendByQrCodeBindingInflate;
        if (fragmentAddFriendByQrCodeBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBindingInflate = null;
        }
        return fragmentAddFriendByQrCodeBindingInflate.getRoot();
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        enableDisplayedSection();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onPause() {
        super.onPause();
        QrCodeScannerView qrCodeScannerView = this.qrCodeScannerView;
        if (qrCodeScannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerView");
            qrCodeScannerView = null;
        }
        qrCodeScannerView.setScanCallback((ScanCallback) null);
        View view = this.manualQrCodeButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualQrCodeButton");
            view = null;
        }
        view.setOnClickListener(null);
        TextView textView = this.qrCodeInput;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInput");
            textView = null;
        }
        TextWatcher textWatcher = this.qrCodeInputTextChangeListener;
        if (textWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInputTextChangeListener");
            textWatcher = null;
        }
        textView.removeTextChangedListener(textWatcher);
        View view2 = this.scanQrCodeButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanQrCodeButton");
            view2 = null;
        }
        view2.setOnClickListener(null);
        View view3 = this.submitQrCodeButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitQrCodeButton");
            view3 = null;
        }
        view3.setOnClickListener(null);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment
    public void onResume() {
        String fullName;
        String firstName;
        super.onResume();
        final Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(AnalyticsConstants.LINK_CATEGORY, "Profile");
        UIManagedFriend uIManagedFriend = this.uiManagedFriend;
        if (uIManagedFriend != null) {
            mapR.put(AnalyticsConstants.FNF_SCREEN_VARIANT, uIManagedFriend.getIsAdult() ? AnalyticsConstants.SCREEN_VARIANT_ADULT : AnalyticsConstants.SCREEN_VARIANT_CHILD);
        }
        UIManagedFriend uIManagedFriend2 = this.uiManagedFriend;
        View view = null;
        if (uIManagedFriend2 != null && (firstName = uIManagedFriend2.getFirstName()) != null) {
            if (StringsKt.isBlank(firstName)) {
                firstName = null;
            }
            if (firstName != null) {
                FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding = this.binding;
                if (fragmentAddFriendByQrCodeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentAddFriendByQrCodeBinding = null;
                }
                fragmentAddFriendByQrCodeBinding.qrCodeScannerSection.qrCodeScanMsg.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_msg_with_name, firstName));
            }
        }
        UIManagedFriend uIManagedFriend3 = this.uiManagedFriend;
        if (uIManagedFriend3 != null && (fullName = uIManagedFriend3.getFullName()) != null) {
            if (StringsKt.isBlank(fullName)) {
                fullName = null;
            }
            if (fullName != null) {
                FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding2 = this.binding;
                if (fragmentAddFriendByQrCodeBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentAddFriendByQrCodeBinding2 = null;
                }
                fragmentAddFriendByQrCodeBinding2.qrCodeScannerSection.qrCodeScanAcceptanceMsg.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_acceptance_msg_with_name, fullName));
            }
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsConstants.STATE_QR_LINK, AddFriendByQRCodeFragment.class.getSimpleName(), mapR);
        QrCodeScannerView qrCodeScannerView = this.qrCodeScannerView;
        if (qrCodeScannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeScannerView");
            qrCodeScannerView = null;
        }
        qrCodeScannerView.setScanCallback(this);
        View view2 = this.manualQrCodeButton;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualQrCodeButton");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                AddFriendByQRCodeFragment.onResume$lambda$5(this.a, mapR, view3);
            }
        });
        TextView textView = this.qrCodeInput;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInput");
            textView = null;
        }
        TextWatcher textWatcher = this.qrCodeInputTextChangeListener;
        if (textWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeInputTextChangeListener");
            textWatcher = null;
        }
        textView.addTextChangedListener(textWatcher);
        View view3 = this.scanQrCodeButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanQrCodeButton");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                AddFriendByQRCodeFragment.onResume$lambda$6(this.a, mapR, view4);
            }
        });
        View view4 = this.submitQrCodeButton;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitQrCodeButton");
        } else {
            view = view4;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                AddFriendByQRCodeFragment.onResume$lambda$7(this.a, mapR, view5);
            }
        });
        enableDisplayedSection();
    }

    public void onScanError(@NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        displayReadErrorBanner();
    }

    public void onScanSuccess(@Nullable com.google.zxing.r scanResult, @Nullable Bitmap barcode) {
        addFriendByScannedQrCode(scanResult != null ? scanResult.f() : null);
    }

    public void onScanTimeOut() {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding = this.binding;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding2 = null;
        if (fragmentAddFriendByQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding = null;
        }
        ConstraintLayout root = fragmentAddFriendByQrCodeBinding.qrCodeScannerSection.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.qrCodeScannerSection = root;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding3 = this.binding;
        if (fragmentAddFriendByQrCodeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding3 = null;
        }
        QrCodeScannerView qrCodeScannerView = fragmentAddFriendByQrCodeBinding3.qrCodeScannerSection.qrCodeScanner;
        Intrinsics.checkNotNullExpressionValue(qrCodeScannerView, "qrCodeScanner");
        this.qrCodeScannerView = qrCodeScannerView;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding4 = this.binding;
        if (fragmentAddFriendByQrCodeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding4 = null;
        }
        LinearLayout linearLayout = fragmentAddFriendByQrCodeBinding4.qrCodeScannerSection.manualQrCodeBtn;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "manualQrCodeBtn");
        this.manualQrCodeButton = linearLayout;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding5 = this.binding;
        if (fragmentAddFriendByQrCodeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding5 = null;
        }
        ScrollView scrollViewM33getRoot = fragmentAddFriendByQrCodeBinding5.qrCodeManualEntrySection.getRoot();
        Intrinsics.checkNotNullExpressionValue(scrollViewM33getRoot, "getRoot(...)");
        this.qrCodeManualEntrySection = scrollViewM33getRoot;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding6 = this.binding;
        if (fragmentAddFriendByQrCodeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding6 = null;
        }
        TextInputEditText textInputEditText = fragmentAddFriendByQrCodeBinding6.qrCodeManualEntrySection.qrCodeInput;
        Intrinsics.checkNotNullExpressionValue(textInputEditText, "qrCodeInput");
        this.qrCodeInput = textInputEditText;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding7 = this.binding;
        if (fragmentAddFriendByQrCodeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddFriendByQrCodeBinding7 = null;
        }
        LinearLayout linearLayout2 = fragmentAddFriendByQrCodeBinding7.qrCodeManualEntrySection.scanQrCodeBtn;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "scanQrCodeBtn");
        this.scanQrCodeButton = linearLayout2;
        FragmentAddFriendByQrCodeBinding fragmentAddFriendByQrCodeBinding8 = this.binding;
        if (fragmentAddFriendByQrCodeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentAddFriendByQrCodeBinding2 = fragmentAddFriendByQrCodeBinding8;
        }
        GlueTextHyperionButton glueTextHyperionButton = fragmentAddFriendByQrCodeBinding2.qrCodeManualEntrySection.manualQrCodeEnterBtn;
        Intrinsics.checkNotNullExpressionValue(glueTextHyperionButton, "manualQrCodeEnterBtn");
        this.submitQrCodeButton = glueTextHyperionButton;
        observeQrCodeScanViewModel();
        this.qrCodeInputTextChangeListener = new TextWatcher() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.AddFriendByQRCodeFragment.onViewCreated.1
            private final int qrCodeMinLength;

            {
                this.qrCodeMinLength = AddFriendByQRCodeFragment.this.getResources().getInteger(R.integer.qr_code_min_length);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            public final int getQrCodeMinLength() {
                return this.qrCodeMinLength;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int length = s != null ? s.length() : 0;
                View view2 = AddFriendByQRCodeFragment.this.submitQrCodeButton;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("submitQrCodeButton");
                    view2 = null;
                }
                view2.setEnabled(length >= this.qrCodeMinLength);
            }
        };
        checkForCameraPermission();
    }

    public final void setViewModelFactory$family_and_friends_ui_release(@NotNull f50.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @JvmStatic
    @NotNull
    public static final AddFriendByQRCodeFragment newInstance(@NotNull UIManagedFriend uIManagedFriend) {
        return INSTANCE.newInstance(uIManagedFriend);
    }
}
