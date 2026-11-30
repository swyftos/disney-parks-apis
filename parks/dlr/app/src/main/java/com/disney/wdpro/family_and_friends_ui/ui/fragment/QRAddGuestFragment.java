package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter;
import com.disney.wdpro.family_and_friends_ui.adapter.QRAddGuestAdapter;
import com.disney.wdpro.family_and_friends_ui.analytics.AddAGuestAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentQrAddGuestBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIFriendsByPlans;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextAccessibilityStatefulBehavior;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.family_and_friends_ui.util.FriendBannerConstants;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u0088\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0089\u0001\u0088\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J%\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J-\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020,2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b2\u0010'J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020$H\u0016¢\u0006\u0004\b4\u0010'J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b7\u00108J%\u0010=\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00122\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u00072\b\u0010?\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b@\u0010\rJ\u0019\u0010A\u001a\u00020\u00072\b\u0010?\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bA\u0010\rJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010}R;\u0010\u007f\u001a&\u0012\f\u0012\n ~*\u0004\u0018\u00010 0  ~*\u0012\u0012\f\u0012\n ~*\u0004\u0018\u00010 0 \u0018\u00010\u001f0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001R\u0016\u0010\u0085\u0001\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u00106R\u0016\u0010\u0087\u0001\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u00106¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "initKeyboardVisibilityListener", "processQRProfile", "", "avatarUri", "showAvatar", "(Ljava/lang/String;)V", "retrieveFriends", "observeQrCodeScanViewModel", "", "age", "", "isAgeValid", "(I)Z", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "newFriend", "validateDuplicatedGuests", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "addManagedFriend", "msg", "showInlineLoader", "hideInlineLoader", "updateButtonState", "duplicatedFriend", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "existingGuests", "showQRDuplicatedGuestFragment", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "outState", "onSaveInstanceState", "getAnalyticsPageName", "()Ljava/lang/String;", "provideFriendsToManagedGuestForm", "()Ljava/util/ArrayList;", "isValid", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "fieldsWithErrors", "onFormValidationListener", "(ZLjava/util/List;)V", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;", "event", "onFriendsByPlansEvent", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager$FriendsByPlansEvent;)V", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "getFriendManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "setFriendManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;)V", "Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "addAGuestAnalyticsHelper", "Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "getAddAGuestAnalyticsHelper", "()Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;", "setAddAGuestAnalyticsHelper", "(Lcom/disney/wdpro/family_and_friends_ui/analytics/AddAGuestAnalyticsHelper;)V", "Lf50/c;", "viewModelFactory", "Lf50/c;", "getViewModelFactory", "()Lf50/c;", "setViewModelFactory", "(Lf50/c;)V", "Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel$delegate", "Lkotlin/Lazy;", "getQrCodeScanViewModel", "()Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel", QRFindMatchActivity.QR_CODE, "Ljava/lang/String;", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment$QRAddGuestListener;", "qrAddGuestListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment$QRAddGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRAddGuestAdapter;", "addGuestAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/QRAddGuestAdapter;", "Landroid/widget/TextView;", "scannedGuestName", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "friendLandingRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/Button;", "addGuestButton", "Landroid/widget/Button;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAccessibilityStatefulBehavior;", "accessibilityAddGuestButton", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAccessibilityStatefulBehavior;", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrAddGuestBinding;", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrAddGuestBinding;", "newManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "Ljava/util/List;", "kotlin.jvm.PlatformType", "friendsList", "Ljava/util/ArrayList;", "formValid", "Z", "addingGuest", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "QRAddGuestListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRAddGuestFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRAddGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,392:1\n106#2,15:393\n774#3:408\n865#3,2:409\n*S KotlinDebug\n*F\n+ 1 QRAddGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment\n*L\n78#1:393,15\n306#1:408\n306#1:409,2\n*E\n"})
public final class QRAddGuestFragment extends FriendBaseSecondLevelFragment implements ManagedGuestFormAdapter.FriendProvider, ManagedGuestFormAdapter.ManagedGuestOnValidationListener, ErrorBannerFragment.d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FORM_VALID_KEY = "FORM_VALID_KEY";

    @NotNull
    private static final String INVALID_AGE_BAND = "INVALID_AGE_BAND";

    @NotNull
    private static final String MANAGED_GUEST_FORM_DATA_KEY = "MANAGED_GUEST_FORM_DATA";

    @NotNull
    private static final String QR_CODE = "QR_CODE";

    @NotNull
    private static final String QR_CODE_PROFILE = "QR_CODE_PROFILE";
    private static final int SINGLE_QUANTITY = 1;
    private GlueTextAccessibilityStatefulBehavior accessibilityAddGuestButton;

    @Inject
    public AddAGuestAnalyticsHelper addAGuestAnalyticsHelper;
    private QRAddGuestAdapter addGuestAdapter;
    private Button addGuestButton;
    private boolean addingGuest;
    private FragmentQrAddGuestBinding binding;

    @Nullable
    private List<? extends AbstractFloatLabelTextField> fieldsWithErrors;
    private boolean formValid;
    private RecyclerView friendLandingRecyclerView;

    @Inject
    public FriendManager friendManager;
    private ArrayList<UIPerson> friendsList;

    @NotNull
    private UIManagedFriend newManagedFriend;
    private QRAddGuestListener qrAddGuestListener;
    private String qrCode;

    @Nullable
    private QRCodeProfile qrCodeProfile;

    /* JADX INFO: renamed from: qrCodeScanViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrCodeScanViewModel;
    private TextView scannedGuestName;

    @Inject
    public f50.c viewModelFactory;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment$Companion;", "", "<init>", "()V", QRAddGuestFragment.QR_CODE, "", QRAddGuestFragment.QR_CODE_PROFILE, QRAddGuestFragment.INVALID_AGE_BAND, QRAddGuestFragment.FORM_VALID_KEY, "MANAGED_GUEST_FORM_DATA_KEY", "SINGLE_QUANTITY", "", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment;", QRFindMatchActivity.QR_CODE, QRFindMatchActivity.QR_CODE_PROFILE, "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final QRAddGuestFragment newInstance(@NotNull String qrCode, @Nullable QRCodeProfile qrCodeProfile) {
            Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
            QRAddGuestFragment qRAddGuestFragment = new QRAddGuestFragment();
            Bundle bundle = new Bundle();
            bundle.putString(QRAddGuestFragment.QR_CODE, qrCode);
            bundle.putParcelable(QRAddGuestFragment.QR_CODE_PROFILE, qrCodeProfile);
            qRAddGuestFragment.setArguments(bundle);
            return qRAddGuestFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRAddGuestFragment$QRAddGuestListener;", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "newGuest", "", "onGuestAdded", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "Lc50/a;", "errorCode", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "onQRCodeError", "(Lc50/a;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface QRAddGuestListener {
        void onGuestAdded(@NotNull UIManagedFriend newGuest);

        void onQRCodeError(@NotNull c50.a errorCode, @NotNull ErrorBannerFragment.d errorBannerListener);
    }

    public QRAddGuestFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.u0
            public final Object invoke() {
                return this.a.getViewModelFactory();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m121invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m122invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.qrCodeScanViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.qr_core.scan.ui.a.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m123invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment$special$$inlined$viewModels$default$4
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
        this.newManagedFriend = new UIManagedFriend.Builder(new UIFriend.Builder(new UIPerson.Builder("", "", false), null), null).build();
        this.friendsList = com.google.common.collect.n1.i();
    }

    private final void addManagedFriend() {
        String strG;
        String str;
        showInlineLoader(ProfileGlueTextUtilsKt.resolveGlueTextForPluralsRes(getResources(), R.array.fnf_add_guests_footer_loader_msg, 1, new String[0]));
        QRAddGuestAdapter qRAddGuestAdapter = this.addGuestAdapter;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        UIManagedFriend managedFriendToCreate = qRAddGuestAdapter.getManagedFriendToCreate();
        String dateOfBirth = managedFriendToCreate.getDateOfBirth();
        if (dateOfBirth == null || StringsKt.isBlank(dateOfBirth)) {
            strG = null;
        } else {
            Locale locale = Locale.US;
            strG = com.disney.wdpro.commons.x.g(managedFriendToCreate.getDateOfBirth(), new SimpleDateFormat("MMMM dd, yyyy", locale), new SimpleDateFormat(Constants.FRIEND_SERVICE_DATE_FORMAT, locale));
        }
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        Intrinsics.checkNotNull(qRCodeProfile);
        AgeBand ageBandA = qRCodeProfile.a();
        com.disney.wdpro.qr_core.scan.ui.a qrCodeScanViewModel = getQrCodeScanViewModel();
        String str2 = this.qrCode;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            str = null;
        } else {
            str = str2;
        }
        qrCodeScanViewModel.H(ageBandA, str, managedFriendToCreate.getFirstName(), managedFriendToCreate.getLastName(), managedFriendToCreate.getAge(), strG);
        getAddAGuestAnalyticsHelper().sendAddManualGuestClickedEvent(1);
    }

    private final com.disney.wdpro.qr_core.scan.ui.a getQrCodeScanViewModel() {
        return (com.disney.wdpro.qr_core.scan.ui.a) this.qrCodeScanViewModel.getValue();
    }

    private final void hideInlineLoader() {
        this.addingGuest = false;
        QRAddGuestAdapter qRAddGuestAdapter = this.addGuestAdapter;
        Button button = null;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        qRAddGuestAdapter.hideAddingGuestLoader();
        getSnowballHeaderActionsListener().showHeader();
        Button button2 = this.addGuestButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            button = button2;
        }
        button.setVisibility(0);
    }

    private final void initKeyboardVisibilityListener() {
        androidx.core.view.r0.A0(requireActivity().getWindow().getDecorView().getRootView(), new androidx.core.view.d0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.t0
            public final androidx.core.view.l1 a(View view, androidx.core.view.l1 l1Var) {
                return QRAddGuestFragment.initKeyboardVisibilityListener$lambda$0(this.a, view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.core.view.l1 initKeyboardVisibilityListener$lambda$0(QRAddGuestFragment qRAddGuestFragment, View view, androidx.core.view.l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        Button button = null;
        if (l1Var.v(androidx.core.view.l1.r.d())) {
            Button button2 = qRAddGuestFragment.addGuestButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
            } else {
                button = button2;
            }
            button.setVisibility(8);
            return l1Var;
        }
        Button button3 = qRAddGuestFragment.addGuestButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            button = button3;
        }
        button.setVisibility(0);
        qRAddGuestFragment.updateButtonState();
        return l1Var;
    }

    private final boolean isAgeValid(int age) {
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        Intrinsics.checkNotNull(qRCodeProfile);
        if (qRCodeProfile.a() != AgeBand.CHILD || age < 13) {
            return true;
        }
        com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_txt, new String[0]), INVALID_AGE_BAND, getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_scan_a_code_age_band_error_msg_hdr, new String[0])).c(this).y();
        return false;
    }

    @JvmStatic
    @NotNull
    public static final QRAddGuestFragment newInstance(@NotNull String str, @Nullable QRCodeProfile qRCodeProfile) {
        return INSTANCE.newInstance(str, qRCodeProfile);
    }

    private final void observeQrCodeScanViewModel() {
        getQrCodeScanViewModel().D().observe(getViewLifecycleOwner(), new QRAddGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.w0
            public final Object invoke(Object obj) {
                return QRAddGuestFragment.observeQrCodeScanViewModel$lambda$0(this.a, (h50.a) obj);
            }
        }));
        getQrCodeScanViewModel().C().observe(getViewLifecycleOwner(), new QRAddGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.x0
            public final Object invoke(Object obj) {
                return QRAddGuestFragment.observeQrCodeScanViewModel$lambda$1(this.a, (c50.a) obj);
            }
        }));
        getQrCodeScanViewModel().A().observe(getViewLifecycleOwner(), new QRAddGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.y0
            public final Object invoke(Object obj) {
                return QRAddGuestFragment.observeQrCodeScanViewModel$lambda$2(this.a, (h50.d) obj);
            }
        }));
        getQrCodeScanViewModel().z().observe(getViewLifecycleOwner(), new QRAddGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.z0
            public final Object invoke(Object obj) {
                return QRAddGuestFragment.observeQrCodeScanViewModel$lambda$3(this.a, (c50.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$0(QRAddGuestFragment qRAddGuestFragment, h50.a aVar) {
        qRAddGuestFragment.qrCodeProfile = aVar.a();
        qRAddGuestFragment.processQRProfile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$1(QRAddGuestFragment qRAddGuestFragment, c50.a aVar) {
        QRAddGuestAdapter qRAddGuestAdapter = qRAddGuestFragment.addGuestAdapter;
        QRAddGuestListener qRAddGuestListener = null;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        qRAddGuestAdapter.showCreateManagedGuestForm(qRAddGuestFragment.newManagedFriend);
        QRAddGuestListener qRAddGuestListener2 = qRAddGuestFragment.qrAddGuestListener;
        if (qRAddGuestListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrAddGuestListener");
        } else {
            qRAddGuestListener = qRAddGuestListener2;
        }
        Intrinsics.checkNotNull(aVar);
        qRAddGuestListener.onQRCodeError(aVar, qRAddGuestFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$2(QRAddGuestFragment qRAddGuestFragment, h50.d dVar) {
        QRAddGuestListener qRAddGuestListener = qRAddGuestFragment.qrAddGuestListener;
        if (qRAddGuestListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrAddGuestListener");
            qRAddGuestListener = null;
        }
        qRAddGuestListener.onGuestAdded(qRAddGuestFragment.newManagedFriend);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$3(QRAddGuestFragment qRAddGuestFragment, c50.a aVar) {
        qRAddGuestFragment.hideInlineLoader();
        QRAddGuestListener qRAddGuestListener = qRAddGuestFragment.qrAddGuestListener;
        if (qRAddGuestListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrAddGuestListener");
            qRAddGuestListener = null;
        }
        Intrinsics.checkNotNull(aVar);
        qRAddGuestListener.onQRCodeError(aVar, qRAddGuestFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFriendsByPlansEvent$lambda$0(QRAddGuestFragment qRAddGuestFragment) {
        qRAddGuestFragment.retrieveFriends();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1$0(QRAddGuestFragment qRAddGuestFragment, View view) {
        QRAddGuestAdapter qRAddGuestAdapter = qRAddGuestFragment.addGuestAdapter;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        UIManagedFriend managedFriendToCreate = qRAddGuestAdapter.getManagedFriendToCreate();
        if (qRAddGuestFragment.isAgeValid(managedFriendToCreate.getAge())) {
            qRAddGuestFragment.validateDuplicatedGuests(managedFriendToCreate);
        }
    }

    private final void processQRProfile() {
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        String str = null;
        QRAddGuestAdapter qRAddGuestAdapter = null;
        if (qRCodeProfile == null) {
            com.disney.wdpro.qr_core.scan.ui.a qrCodeScanViewModel = getQrCodeScanViewModel();
            String str2 = this.qrCode;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            } else {
                str = str2;
            }
            qrCodeScanViewModel.B(str);
            return;
        }
        TextView textView = this.scannedGuestName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scannedGuestName");
            textView = null;
        }
        CharSequence text = textView.getText();
        if (text == null || text.length() == 0) {
            TextView textView2 = this.scannedGuestName;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scannedGuestName");
                textView2 = null;
            }
            textView2.setText(qRCodeProfile.d());
        }
        String firstName = this.newManagedFriend.getFirstName();
        if (firstName == null || firstName.length() == 0) {
            this.newManagedFriend.setFirstName(qRCodeProfile.b());
        }
        String strA = qRCodeProfile.c().a().a();
        if (strA != null) {
            showAvatar(strA);
        }
        QRAddGuestAdapter qRAddGuestAdapter2 = this.addGuestAdapter;
        if (qRAddGuestAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
        } else {
            qRAddGuestAdapter = qRAddGuestAdapter2;
        }
        qRAddGuestAdapter.showCreateManagedGuestForm(this.newManagedFriend);
        retrieveFriends();
    }

    private final void retrieveFriends() {
        if (this.friendsList.isEmpty()) {
            getFriendManager().fetchFriendsByPlans((com.disney.wdpro.service.model.AgeBand) null);
        }
    }

    private final void showAvatar(String avatarUri) {
        com.bumptech.glide.j jVarY = com.bumptech.glide.b.t(requireContext()).l(avatarUri).d().Y(c50.i.default_avatar);
        FragmentQrAddGuestBinding fragmentQrAddGuestBinding = this.binding;
        if (fragmentQrAddGuestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrAddGuestBinding = null;
        }
        jVarY.D0(fragmentQrAddGuestBinding.scannedGuestSection.scannedGuestImage);
    }

    private final void showInlineLoader(String msg) {
        this.addingGuest = true;
        QRAddGuestAdapter qRAddGuestAdapter = this.addGuestAdapter;
        Button button = null;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        RecyclerView recyclerView = this.friendLandingRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("friendLandingRecyclerView");
            recyclerView = null;
        }
        qRAddGuestAdapter.showAddingGuestLoader(recyclerView, msg);
        getSnowballHeaderActionsListener().hideHeader();
        Button button2 = this.addGuestButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestButton");
        } else {
            button = button2;
        }
        button.setVisibility(8);
    }

    private final void showQRDuplicatedGuestFragment(UIManagedFriend duplicatedFriend, ArrayList<UIPerson> existingGuests) {
        QRFindMatchActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        QRFindMatchActivity qRFindMatchActivity = activity;
        QRDuplicatedGuestFragment.Companion companion = QRDuplicatedGuestFragment.INSTANCE;
        String str = this.qrCode;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            str = null;
        }
        QRCodeProfile qRCodeProfile = this.qrCodeProfile;
        Intrinsics.checkNotNull(qRCodeProfile);
        qRFindMatchActivity.navigateTo(companion.newInstance(str, qRCodeProfile.a(), duplicatedFriend, existingGuests), false);
    }

    private final void updateButtonState() {
        if (this.addingGuest) {
            return;
        }
        String strExtractErrorMessages = ProfileUIViewUtils.extractErrorMessages(new com.disney.wdpro.support.accessibility.d(getContext()), this.fieldsWithErrors);
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.accessibilityAddGuestButton;
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior2 = null;
        if (glueTextAccessibilityStatefulBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
            glueTextAccessibilityStatefulBehavior = null;
        }
        glueTextAccessibilityStatefulBehavior.setText(R.array.fnf_add_single_guest_btn_text);
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior3 = this.accessibilityAddGuestButton;
        if (glueTextAccessibilityStatefulBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityAddGuestButton");
        } else {
            glueTextAccessibilityStatefulBehavior2 = glueTextAccessibilityStatefulBehavior3;
        }
        glueTextAccessibilityStatefulBehavior2.setEnabled(this.formValid, strExtractErrorMessages);
    }

    private final void validateDuplicatedGuests(UIManagedFriend newFriend) {
        ArrayList<UIPerson> arrayList = this.friendsList;
        Intrinsics.checkNotNullExpressionValue(arrayList, "friendsList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            UIPerson uIPerson = (UIPerson) obj;
            if (StringsKt.equals(uIPerson.getFirstName(), newFriend.getFirstName(), true) && StringsKt.equals(uIPerson.getLastName(), newFriend.getLastName(), true)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            addManagedFriend();
            return;
        }
        this.newManagedFriend = newFriend;
        QRAddGuestAdapter qRAddGuestAdapter = this.addGuestAdapter;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        qRAddGuestAdapter.setUiManagedFriendForm();
        Intrinsics.checkNotNull(getActivity(), "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        ArrayList<UIPerson> arrayListJ = com.google.common.collect.n1.j(arrayList2);
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
        showQRDuplicatedGuestFragment(newFriend, arrayListJ);
    }

    @NotNull
    public final AddAGuestAnalyticsHelper getAddAGuestAnalyticsHelper() {
        AddAGuestAnalyticsHelper addAGuestAnalyticsHelper = this.addAGuestAnalyticsHelper;
        if (addAGuestAnalyticsHelper != null) {
            return addAGuestAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addAGuestAnalyticsHelper");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_ADD_GUEST;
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
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_button_add_a_guest, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_button_add_a_guest, new String[0]);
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

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_a_guest_fragment_screen, new String[0]));
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        if (savedInstanceState != null) {
            this.formValid = savedInstanceState.getBoolean(FORM_VALID_KEY, false);
            UIManagedFriend uIManagedFriend = (UIManagedFriend) savedInstanceState.getParcelable(MANAGED_GUEST_FORM_DATA_KEY);
            if (uIManagedFriend != null) {
                this.newManagedFriend = uIManagedFriend;
            }
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentQrAddGuestBinding fragmentQrAddGuestBindingInflate = FragmentQrAddGuestBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentQrAddGuestBindingInflate, "inflate(...)");
        this.binding = fragmentQrAddGuestBindingInflate;
        if (fragmentQrAddGuestBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrAddGuestBindingInflate = null;
        }
        return fragmentQrAddGuestBindingInflate.getRoot();
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        if (Intrinsics.areEqual(tag, INVALID_AGE_BAND)) {
            return;
        }
        QRFindMatchActivity qRFindMatchActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(qRFindMatchActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        qRFindMatchActivityRequireActivity.dismissActivity();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter.ManagedGuestOnValidationListener
    public void onFormValidationListener(boolean isValid, @NotNull List<? extends AbstractFloatLabelTextField> fieldsWithErrors) {
        Intrinsics.checkNotNullParameter(fieldsWithErrors, "fieldsWithErrors");
        this.formValid = isValid;
        this.fieldsWithErrors = fieldsWithErrors;
        updateButtonState();
    }

    @Subscribe
    public final void onFriendsByPlansEvent(@NotNull FriendManager.FriendsByPlansEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            showErrorBanner(R.array.banner_error_general_error, FriendBannerConstants.SHARING_FRIENDS, new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.a1
                public final Object invoke() {
                    return QRAddGuestFragment.onFriendsByPlansEvent$lambda$0(this.a);
                }
            });
            return;
        }
        ArrayList<UIPerson> arrayList = this.friendsList;
        Object payload = event.getPayload();
        Intrinsics.checkNotNull(payload);
        arrayList.addAll(((UIFriendsByPlans) payload).getFriendsWithPlans());
        ArrayList<UIPerson> arrayList2 = this.friendsList;
        Object payload2 = event.getPayload();
        Intrinsics.checkNotNull(payload2);
        arrayList2.addAll(((UIFriendsByPlans) payload2).getFriendsWithoutPlans());
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean(FORM_VALID_KEY, this.formValid);
        QRAddGuestAdapter qRAddGuestAdapter = this.addGuestAdapter;
        if (qRAddGuestAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            qRAddGuestAdapter = null;
        }
        outState.putParcelable(MANAGED_GUEST_FORM_DATA_KEY, qRAddGuestAdapter.getManagedFriendToCreate());
        super.onSaveInstanceState(outState);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Object obj = requireArguments().get(QR_CODE);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.qrCode = (String) obj;
        this.qrCodeProfile = (QRCodeProfile) requireArguments().get(QR_CODE_PROFILE);
        FragmentQrAddGuestBinding fragmentQrAddGuestBinding = this.binding;
        FragmentQrAddGuestBinding fragmentQrAddGuestBinding2 = null;
        if (fragmentQrAddGuestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrAddGuestBinding = null;
        }
        AppCompatTextView appCompatTextView = fragmentQrAddGuestBinding.scannedGuestSection.scannedGuestName;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "scannedGuestName");
        this.scannedGuestName = appCompatTextView;
        this.addGuestAdapter = new QRAddGuestAdapter(this, this);
        QRAddGuestListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.QRAddGuestFragment.QRAddGuestListener");
        this.qrAddGuestListener = activity;
        FragmentQrAddGuestBinding fragmentQrAddGuestBinding3 = this.binding;
        if (fragmentQrAddGuestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrAddGuestBinding3 = null;
        }
        RecyclerView recyclerView = fragmentQrAddGuestBinding3.recyclerViewAddAGuest;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerViewAddAGuest");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView.h hVar = this.addGuestAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addGuestAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        this.friendLandingRecyclerView = recyclerView;
        FragmentQrAddGuestBinding fragmentQrAddGuestBinding4 = this.binding;
        if (fragmentQrAddGuestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentQrAddGuestBinding2 = fragmentQrAddGuestBinding4;
        }
        HyperionButton hyperionButton = fragmentQrAddGuestBinding2.addGuestBtn;
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QRAddGuestFragment.onViewCreated$lambda$1$0(this.a, view2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "apply(...)");
        this.addGuestButton = hyperionButton;
        this.accessibilityAddGuestButton = new GlueTextAccessibilityStatefulBehavior(hyperionButton, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_add_single_guest_btn_text, new String[0]), "", "");
        observeQrCodeScanViewModel();
        updateButtonState();
        processQRProfile();
        initKeyboardVisibilityListener();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.ManagedGuestFormAdapter.FriendProvider
    @NotNull
    public ArrayList<UIPerson> provideFriendsToManagedGuestForm() {
        ArrayList<UIPerson> arrayListI = com.google.common.collect.n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    public final void setAddAGuestAnalyticsHelper(@NotNull AddAGuestAnalyticsHelper addAGuestAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(addAGuestAnalyticsHelper, "<set-?>");
        this.addAGuestAnalyticsHelper = addAGuestAnalyticsHelper;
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
