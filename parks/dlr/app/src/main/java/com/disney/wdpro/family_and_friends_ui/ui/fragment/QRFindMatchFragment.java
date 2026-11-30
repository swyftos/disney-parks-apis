package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.QRFindMatchAdapter;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentQrFindAMatchBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.VistaRadialLoaderFactory;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 v2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002wvB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J!\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b/\u0010\u000eJ\u0019\u00100\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b0\u0010\u000eJ\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u0005J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010eR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010p\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\br\u0010)R\u0014\u0010u\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bt\u0010)¨\u0006x"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter$FindAMatchAdapterListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "retrieveFriends", "processFriends", "observeQrCodeScanViewModel", "processQRCodeProfile", "", "avatarUri", "showAvatar", "(Ljava/lang/String;)V", "", "show", "updateConfirmLoader", "(Z)V", "startLinkAccountFlow", "noPush", "startAddGuestFlow", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriend", "navigateToQRGuestConfirmation", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friendItem", "onSelectedGuestChange", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "configureLoader", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", "event", "onFriendsByPlansEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lf50/c;", "viewModelFactory", "Lf50/c;", "getViewModelFactory", "()Lf50/c;", "setViewModelFactory", "(Lf50/c;)V", "Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel$delegate", "Lkotlin/Lazy;", "getQrCodeScanViewModel", "()Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel", QRFindMatchActivity.QR_CODE, "Ljava/lang/String;", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrFindAMatchBinding;", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrFindAMatchBinding;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "familyAndFriendsLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/disney/wdpro/support/widget/Loader;", "confirmLoader", "Lcom/disney/wdpro/support/widget/Loader;", "Landroid/widget/RelativeLayout;", "transparentLayer", "Landroid/widget/RelativeLayout;", "Landroid/widget/TextView;", "scannedGuestName", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "findAMatchRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "buttonContainer", "Landroid/view/View;", "Landroid/widget/Button;", "continueButton", "Landroid/widget/Button;", "addGuestButton", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter;", "qrFindMatchAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRFindMatchAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment$QRFindMatchListener;", "qrFindMatchListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment$QRFindMatchListener;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;", "friendsByPlans", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriendsByPlans;", "selectedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "QRFindMatchListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRFindMatchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRFindMatchFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,360:1\n106#2,15:361\n1869#3,2:376\n1869#3,2:378\n255#4:380\n*S KotlinDebug\n*F\n+ 1 QRFindMatchFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment\n*L\n64#1:361,15\n173#1:376,2\n174#1:378,2\n186#1:380\n*E\n"})
public final class QRFindMatchFragment extends FriendBaseSecondLevelFragment implements QRFindMatchAdapter.FindAMatchAdapterListener, ErrorBannerFragment.d {

    @NotNull
    private static final String ALREADY_LINKED = "ALREADY_LINKED";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String INVALID_OWN_SWID = "INVALID_OWN_SWID";

    @NotNull
    private static final String QR_CODE = "QR_CODE";

    @NotNull
    private static final String QR_CODE_PROFILE = "QR_CODE_PROFILE";
    private Button addGuestButton;
    private FragmentQrFindAMatchBinding binding;
    private View buttonContainer;
    private Loader confirmLoader;
    private Button continueButton;
    private VistaRadialLoader familyAndFriendsLoader;
    private RecyclerView findAMatchRecyclerView;

    @Inject
    public FriendManager friendManager;
    private UIFriendsByPlans friendsByPlans;
    private String qrCode;

    @Nullable
    private QRCodeProfile qrCodeProfile;

    /* JADX INFO: renamed from: qrCodeScanViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrCodeScanViewModel;
    private QRFindMatchAdapter qrFindMatchAdapter;
    private QRFindMatchListener qrFindMatchListener;
    private TextView scannedGuestName;

    @Nullable
    private UIFriend selectedFriend;
    private RelativeLayout transparentLayer;

    @Inject
    public f50.c viewModelFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment$Companion;", "", "<init>", "()V", QRFindMatchFragment.QR_CODE, "", QRFindMatchFragment.QR_CODE_PROFILE, QRFindMatchFragment.INVALID_OWN_SWID, QRFindMatchFragment.ALREADY_LINKED, "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment;", QRFindMatchActivity.QR_CODE, QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final QRFindMatchFragment newInstance(@NotNull String qrCode, @Nullable QRCodeProfile qrCodeProfile) {
            Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
            QRFindMatchFragment qRFindMatchFragment = new QRFindMatchFragment();
            Bundle bundle = new Bundle();
            bundle.putString(QRFindMatchFragment.QR_CODE, qrCode);
            bundle.putParcelable(QRFindMatchFragment.QR_CODE_PROFILE, qrCodeProfile);
            qRFindMatchFragment.setArguments(bundle);
            return qRFindMatchFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRFindMatchFragment$QRFindMatchListener;", "", "", "success", "", "onFriendsLoaded", "(Z)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "friend", "onLinkedFriend", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "Lc50/a;", "errorCode", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "onQRCodeError", "(Lc50/a;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface QRFindMatchListener {
        void onFriendsLoaded(boolean success);

        void onLinkedFriend(@NotNull UIFriend friend);

        void onQRCodeError(@NotNull c50.a errorCode, @NotNull ErrorBannerFragment.d errorBannerListener);
    }

    public QRFindMatchFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.g1
            public final Object invoke() {
                return this.a.getViewModelFactory();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m131invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m132invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.qrCodeScanViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.qr_core.scan.ui.a.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m133invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment$special$$inlined$viewModels$default$4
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
    }

    private final com.disney.wdpro.qr_core.scan.ui.a getQrCodeScanViewModel() {
        return (com.disney.wdpro.qr_core.scan.ui.a) this.qrCodeScanViewModel.getValue();
    }

    private final void navigateToQRGuestConfirmation(UIManagedFriend managedFriend, boolean noPush) {
        QRFindMatchActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        QRFindMatchActivity qRFindMatchActivity = activity;
        QRGuestConfirmationFragment.Companion companion = QRGuestConfirmationFragment.INSTANCE;
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        Intrinsics.checkNotNull(qRCodeProfile);
        String str = this.qrCode;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            str = null;
        }
        qRFindMatchActivity.navigateTo(companion.newInstance(qRCodeProfile, managedFriend, str), noPush);
    }

    @JvmStatic
    @NotNull
    public static final QRFindMatchFragment newInstance(@NotNull String str, @Nullable QRCodeProfile qRCodeProfile) {
        return INSTANCE.newInstance(str, qRCodeProfile);
    }

    private final void observeQrCodeScanViewModel() {
        getQrCodeScanViewModel().D().observe(getViewLifecycleOwner(), new QRFindMatchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.h1
            public final Object invoke(Object obj) {
                return QRFindMatchFragment.observeQrCodeScanViewModel$lambda$0(this.a, (h50.a) obj);
            }
        }));
        getQrCodeScanViewModel().C().observe(getViewLifecycleOwner(), new QRFindMatchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.i1
            public final Object invoke(Object obj) {
                return QRFindMatchFragment.observeQrCodeScanViewModel$lambda$1(this.a, (c50.a) obj);
            }
        }));
        getQrCodeScanViewModel().F().observe(getViewLifecycleOwner(), new QRFindMatchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.j1
            public final Object invoke(Object obj) {
                return QRFindMatchFragment.observeQrCodeScanViewModel$lambda$2(this.a, (QRStatus) obj);
            }
        }));
        getQrCodeScanViewModel().E().observe(getViewLifecycleOwner(), new QRFindMatchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.k1
            public final Object invoke(Object obj) {
                return QRFindMatchFragment.observeQrCodeScanViewModel$lambda$3(this.a, (c50.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$0(QRFindMatchFragment qRFindMatchFragment, h50.a aVar) {
        qRFindMatchFragment.qrCodeProfile = aVar.a();
        qRFindMatchFragment.processQRCodeProfile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$1(QRFindMatchFragment qRFindMatchFragment, c50.a aVar) {
        QRFindMatchListener qRFindMatchListener = qRFindMatchFragment.qrFindMatchListener;
        if (qRFindMatchListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchListener");
            qRFindMatchListener = null;
        }
        Intrinsics.checkNotNull(aVar);
        qRFindMatchListener.onQRCodeError(aVar, qRFindMatchFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$2(QRFindMatchFragment qRFindMatchFragment, QRStatus qRStatus) {
        if (qRStatus == QRStatus.NOT_LINKED) {
            qRFindMatchFragment.retrieveFriends();
        } else {
            Context context = qRFindMatchFragment.getContext();
            int i = R.array.fnf_scan_a_code_already_added_msg_txt;
            QRCodeProfile qRCodeProfile = qRFindMatchFragment.qrCodeProfile;
            Intrinsics.checkNotNull(qRCodeProfile);
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, qRCodeProfile.b()), ALREADY_LINKED, qRFindMatchFragment.getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(qRFindMatchFragment.getContext(), R.array.fnf_scan_a_code_already_added_msg_hdr, new String[0])).c(qRFindMatchFragment).y();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$3(QRFindMatchFragment qRFindMatchFragment, c50.a aVar) {
        QRFindMatchListener qRFindMatchListener = qRFindMatchFragment.qrFindMatchListener;
        if (qRFindMatchListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchListener");
            qRFindMatchListener = null;
        }
        Intrinsics.checkNotNull(aVar);
        qRFindMatchListener.onQRCodeError(aVar, qRFindMatchFragment);
        return Unit.INSTANCE;
    }

    private final void processFriends() {
        View view = this.familyAndFriendsLoader;
        QRFindMatchListener qRFindMatchListener = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyAndFriendsLoader");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.buttonContainer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonContainer");
            view2 = null;
        }
        view2.setVisibility(0);
        View view3 = this.findAMatchRecyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
            view3 = null;
        }
        view3.setVisibility(0);
        QRFindMatchAdapter qRFindMatchAdapter = this.qrFindMatchAdapter;
        if (qRFindMatchAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchAdapter");
            qRFindMatchAdapter = null;
        }
        UIFriendsByPlans uIFriendsByPlans = this.friendsByPlans;
        if (uIFriendsByPlans == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendsByPlans");
            uIFriendsByPlans = null;
        }
        qRFindMatchAdapter.setFriendsByPlans(uIFriendsByPlans);
        UIFriendsByPlans uIFriendsByPlans2 = this.friendsByPlans;
        if (uIFriendsByPlans2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendsByPlans");
            uIFriendsByPlans2 = null;
        }
        if (uIFriendsByPlans2.getFriendsWithPlans().isEmpty()) {
            UIFriendsByPlans uIFriendsByPlans3 = this.friendsByPlans;
            if (uIFriendsByPlans3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("friendsByPlans");
                uIFriendsByPlans3 = null;
            }
            if (uIFriendsByPlans3.getFriendsWithoutPlans().isEmpty()) {
                startAddGuestFlow(true);
                return;
            }
        }
        QRFindMatchListener qRFindMatchListener2 = this.qrFindMatchListener;
        if (qRFindMatchListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchListener");
        } else {
            qRFindMatchListener = qRFindMatchListener2;
        }
        qRFindMatchListener.onFriendsLoaded(true);
    }

    private final void processQRCodeProfile() {
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        if (qRCodeProfile != null) {
            TextView textView = this.scannedGuestName;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scannedGuestName");
                textView = null;
            }
            textView.setText(qRCodeProfile.d());
            String strA = qRCodeProfile.c().a().a();
            if (strA != null) {
                showAvatar(strA);
            }
            if (Intrinsics.areEqual(qRCodeProfile.e(), ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid())) {
                com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_scan_own_code_error_msg_txt, new String[0]), INVALID_OWN_SWID, getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_hdr, new String[0])).c(this).y();
            } else {
                getQrCodeScanViewModel().y(qRCodeProfile.a(), qRCodeProfile.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveFriends() {
        if (this.friendsByPlans != null) {
            processFriends();
            return;
        }
        View view = this.familyAndFriendsLoader;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyAndFriendsLoader");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.buttonContainer;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonContainer");
            view3 = null;
        }
        view3.setVisibility(8);
        View view4 = this.findAMatchRecyclerView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        if (qRCodeProfile != null) {
            getFriendManager().fetchFriendsByPlans(AgeBand.valueOf(qRCodeProfile.a().toString()));
        }
    }

    private final void showAvatar(String avatarUri) {
        com.bumptech.glide.j jVarY = com.bumptech.glide.b.t(requireContext()).l(avatarUri).d().Y(c50.i.default_avatar);
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding = this.binding;
        if (fragmentQrFindAMatchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding = null;
        }
        jVarY.D0(fragmentQrFindAMatchBinding.scannedGuestSection.scannedGuestImage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAddGuestFlow(boolean noPush) {
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        Intrinsics.checkNotNull(qRCodeProfile);
        String str = null;
        if (qRCodeProfile.a() != com.disney.wdpro.qr_core.display.rest.AgeBand.CHILD) {
            navigateToQRGuestConfirmation(null, noPush);
            return;
        }
        QRFindMatchActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        QRFindMatchActivity qRFindMatchActivity = activity;
        QRAddGuestFragment.Companion companion = QRAddGuestFragment.INSTANCE;
        String str2 = this.qrCode;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
        } else {
            str = str2;
        }
        qRFindMatchActivity.navigateTo(companion.newInstance(str, this.qrCodeProfile), noPush);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLinkAccountFlow() {
        UIFriend uIFriend = this.selectedFriend;
        Intrinsics.checkNotNull(uIFriend, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend");
        navigateToQRGuestConfirmation((UIManagedFriend) uIFriend, false);
    }

    private final void updateConfirmLoader(boolean show) {
        View view = this.findAMatchRecyclerView;
        Loader loader = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
            view = null;
        }
        view.setFocusable(!show);
        RelativeLayout relativeLayout = this.transparentLayer;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transparentLayer");
            relativeLayout = null;
        }
        relativeLayout.setClickable(true);
        if (show) {
            View view2 = this.buttonContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonContainer");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.findAMatchRecyclerView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
                view3 = null;
            }
            view3.setImportantForAccessibility(4);
            RelativeLayout relativeLayout2 = this.transparentLayer;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transparentLayer");
                relativeLayout2 = null;
            }
            relativeLayout2.setVisibility(0);
            Loader loader2 = this.confirmLoader;
            if (loader2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
            } else {
                loader = loader2;
            }
            loader.setVisibility(0);
            return;
        }
        View view4 = this.buttonContainer;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonContainer");
            view4 = null;
        }
        view4.setVisibility(0);
        View view5 = this.findAMatchRecyclerView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
            view5 = null;
        }
        view5.setImportantForAccessibility(1);
        RelativeLayout relativeLayout3 = this.transparentLayer;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transparentLayer");
            relativeLayout3 = null;
        }
        relativeLayout3.setVisibility(8);
        Loader loader3 = this.confirmLoader;
        if (loader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
        } else {
            loader = loader3;
        }
        loader.setVisibility(8);
    }

    public final void configureLoader() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        VistaRadialLoaderFactory vistaRadialLoaderFactory = VistaRadialLoaderFactory.INSTANCE;
        com.disney.wdpro.support.radial_spinner.g gVarCreateModel = vistaRadialLoaderFactory.createModel(context, R.array.fnf_loading_friend_list);
        String simpleName = QRFindMatchFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        com.disney.wdpro.support.radial_spinner.a aVarCreateReportModel = vistaRadialLoaderFactory.createReportModel("QRFindMatchLoader", simpleName);
        VistaRadialLoader vistaRadialLoader = this.familyAndFriendsLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyAndFriendsLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVarCreateModel, aVarCreateReportModel);
        vistaRadialLoader.u();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "FindAMatchFragment";
    }

    @NotNull
    public final FriendManager getFriendManager() {
        FriendManager friendManager = this.friendManager;
        if (friendManager != null) {
            return friendManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("friendManager");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_find_match_title, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_find_match_title, new String[0]);
    }

    @NotNull
    public final f50.c getViewModelFactory() {
        f50.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        QRFindMatchListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment.QRFindMatchListener");
        this.qrFindMatchListener = activity;
        this.qrFindMatchAdapter = new QRFindMatchAdapter(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBindingInflate = FragmentQrFindAMatchBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentQrFindAMatchBindingInflate, "inflate(...)");
        this.binding = fragmentQrFindAMatchBindingInflate;
        if (fragmentQrFindAMatchBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBindingInflate = null;
        }
        return fragmentQrFindAMatchBindingInflate.getRoot();
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        View view = this.confirmLoader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
            view = null;
        }
        if (view.getVisibility() == 0) {
            updateConfirmLoader(false);
        }
        QRFindMatchActivity qRFindMatchActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(qRFindMatchActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        qRFindMatchActivityRequireActivity.dismissActivity();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Subscribe
    public final void onFriendsByPlansEvent(@NotNull FriendManager.FriendsByPlansEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.banner_error_general_error, new String[0]), FriendBannerConstants.SHARING_FRIENDS, getActivity()).B().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRFindMatchFragment.onFriendsByPlansEvent.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    QRFindMatchListener qRFindMatchListener = QRFindMatchFragment.this.qrFindMatchListener;
                    if (qRFindMatchListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchListener");
                        qRFindMatchListener = null;
                    }
                    qRFindMatchListener.onFriendsLoaded(false);
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    QRFindMatchFragment.this.retrieveFriends();
                }
            }).g().y();
            return;
        }
        Object payload = event.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        this.friendsByPlans = (UIFriendsByPlans) payload;
        processFriends();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.QRFindMatchAdapter.FindAMatchAdapterListener
    public void onSelectedGuestChange(@NotNull UIFriend friendItem) {
        Intrinsics.checkNotNullParameter(friendItem, "friendItem");
        UIFriendsByPlans uIFriendsByPlans = this.friendsByPlans;
        Button button = null;
        if (uIFriendsByPlans == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendsByPlans");
            uIFriendsByPlans = null;
        }
        for (UIFriend uIFriend : uIFriendsByPlans.getFriendsWithPlans()) {
            uIFriend.setSelected(Intrinsics.areEqual(uIFriend, friendItem));
        }
        UIFriendsByPlans uIFriendsByPlans2 = this.friendsByPlans;
        if (uIFriendsByPlans2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendsByPlans");
            uIFriendsByPlans2 = null;
        }
        for (UIFriend uIFriend2 : uIFriendsByPlans2.getFriendsWithoutPlans()) {
            uIFriend2.setSelected(Intrinsics.areEqual(uIFriend2, friendItem));
        }
        this.selectedFriend = friendItem;
        RecyclerView.h hVar = this.qrFindMatchAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchAdapter");
            hVar = null;
        }
        hVar.notifyDataSetChanged();
        Button button2 = this.continueButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
        } else {
            button = button2;
        }
        button.setEnabled(true);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Object obj = requireArguments().get(QR_CODE);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.qrCode = (String) obj;
        this.qrCodeProfile = (QRCodeProfile) requireArguments().get(QR_CODE_PROFILE);
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding = this.binding;
        String str = null;
        if (fragmentQrFindAMatchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding = null;
        }
        AppCompatTextView appCompatTextView = fragmentQrFindAMatchBinding.scannedGuestSection.scannedGuestName;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "scannedGuestName");
        this.scannedGuestName = appCompatTextView;
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding2 = this.binding;
        if (fragmentQrFindAMatchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding2 = null;
        }
        VistaRadialLoader vistaRadialLoader = fragmentQrFindAMatchBinding2.familyAndFriendsLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "familyAndFriendsLoader");
        this.familyAndFriendsLoader = vistaRadialLoader;
        configureLoader();
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding3 = this.binding;
        if (fragmentQrFindAMatchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding3 = null;
        }
        LinearLayout linearLayout = fragmentQrFindAMatchBinding3.buttonContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "buttonContainer");
        this.buttonContainer = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding4 = this.binding;
        if (fragmentQrFindAMatchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding4 = null;
        }
        HyperionButton hyperionButton = fragmentQrFindAMatchBinding4.continueButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "continueButton");
        this.continueButton = hyperionButton;
        if (hyperionButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            hyperionButton = null;
        }
        hyperionButton.setEnabled(this.selectedFriend != null);
        Button button = this.continueButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.startLinkAccountFlow();
            }
        });
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding5 = this.binding;
        if (fragmentQrFindAMatchBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding5 = null;
        }
        HyperionButton hyperionButton2 = fragmentQrFindAMatchBinding5.addGuestButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton2, "addGuestButton");
        this.addGuestButton = hyperionButton2;
        if (hyperionButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            hyperionButton2 = null;
        }
        hyperionButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.startAddGuestFlow(false);
            }
        });
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding6 = this.binding;
        if (fragmentQrFindAMatchBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding6 = null;
        }
        Loader loader = fragmentQrFindAMatchBinding6.confirmLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "confirmLoader");
        this.confirmLoader = loader;
        if (loader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmLoader");
            loader = null;
        }
        loader.setMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_assign_ticket_confirm_loader_text, new String[0]));
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding7 = this.binding;
        if (fragmentQrFindAMatchBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding7 = null;
        }
        RelativeLayout relativeLayout = fragmentQrFindAMatchBinding7.confirmTransparency;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "confirmTransparency");
        this.transparentLayer = relativeLayout;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        FragmentQrFindAMatchBinding fragmentQrFindAMatchBinding8 = this.binding;
        if (fragmentQrFindAMatchBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrFindAMatchBinding8 = null;
        }
        RecyclerView recyclerView = fragmentQrFindAMatchBinding8.recyclerViewFindMatch;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewFindMatch");
        this.findAMatchRecyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.findAMatchRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("findAMatchRecyclerView");
            recyclerView2 = null;
        }
        RecyclerView.h hVar = this.qrFindMatchAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrFindMatchAdapter");
            hVar = null;
        }
        recyclerView2.setAdapter(hVar);
        observeQrCodeScanViewModel();
        if (this.qrCodeProfile != null) {
            processQRCodeProfile();
            return;
        }
        com.disney.wdpro.qr_core.scan.ui.a qrCodeScanViewModel = getQrCodeScanViewModel();
        String str2 = this.qrCode;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
        } else {
            str = str2;
        }
        qrCodeScanViewModel.B(str);
    }

    public final void setFriendManager(@NotNull FriendManager friendManager) {
        Intrinsics.checkNotNullParameter(friendManager, "<set-?>");
        this.friendManager = friendManager;
    }

    public final void setViewModelFactory(@NotNull f50.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
