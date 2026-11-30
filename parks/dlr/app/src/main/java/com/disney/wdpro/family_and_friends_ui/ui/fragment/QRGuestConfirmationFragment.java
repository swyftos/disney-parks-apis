package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentQrGuestConfirmationBinding;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentQrReplaceGuestSectionBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.StringExKt;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.scan.data.QRCodeProfile;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NotImplementedError;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 F2\u00020\u0001:\u0002GFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u000fR\u0014\u0010E\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u000f¨\u0006H"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "<init>", "()V", "", "setNewGuestView", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriend", "setManagedGuestView", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "", "getManagedByMessage", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Ljava/lang/String;", "initSubscribers", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "title", AlertDialogFragment.MESSAGE, "tag", "displayErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrGuestConfirmationBinding;", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentQrGuestConfirmationBinding;", "Lf50/c;", "viewModelFactory", "Lf50/c;", "getViewModelFactory$family_and_friends_ui_release", "()Lf50/c;", "setViewModelFactory$family_and_friends_ui_release", "(Lf50/c;)V", "Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrScanViewModel$delegate", "Lkotlin/Lazy;", "getQrScanViewModel$family_and_friends_ui_release", "()Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrScanViewModel", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "scannedProfile", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "uiManagedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", QRFindMatchActivity.QR_CODE, "Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$QRLinkConfirmationListener;", "qrLinkConfirmationListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$QRLinkConfirmationListener;", "Landroid/view/View$OnClickListener;", "linkClickListener", "Landroid/view/View$OnClickListener;", "getHeaderTitle", "headerTitle", "getHeaderContentDescription", "headerContentDescription", "Companion", "QRLinkConfirmationListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRGuestConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRGuestConfirmationFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,221:1\n106#2,15:222\n*S KotlinDebug\n*F\n+ 1 QRGuestConfirmationFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment\n*L\n49#1:222,15\n*E\n"})
public final class QRGuestConfirmationFragment extends FriendBaseSecondLevelFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LINKING_ERROR_TAG = "LINKING_ERROR_TAG";

    @NotNull
    private static final String MANAGED_FRIEND = "MANAGED_GUEST";

    @NotNull
    private static final String QR_CODE = "QR_CODE";

    @NotNull
    private static final String SCANNED_PROFILE = "SCANNED_PROFILE";
    private FragmentQrGuestConfirmationBinding binding;

    @NotNull
    private final View.OnClickListener linkClickListener;
    private String qrCode;

    @Nullable
    private QRLinkConfirmationListener qrLinkConfirmationListener;

    /* JADX INFO: renamed from: qrScanViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrScanViewModel;
    private QRCodeProfile scannedProfile;

    @Nullable
    private UIManagedFriend uiManagedFriend;

    @Inject
    public f50.c viewModelFactory;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$Companion;", "", "<init>", "()V", QRGuestConfirmationFragment.SCANNED_PROFILE, "", QRGuestConfirmationFragment.QR_CODE, "MANAGED_FRIEND", QRGuestConfirmationFragment.LINKING_ERROR_TAG, "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment;", "scannedProfile", "Lcom/disney/wdpro/qr_core/scan/data/QRCodeProfile;", "managedFriend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", QRFindMatchActivity.QR_CODE, "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ QRGuestConfirmationFragment newInstance$default(Companion companion, QRCodeProfile qRCodeProfile, UIManagedFriend uIManagedFriend, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                uIManagedFriend = null;
            }
            return companion.newInstance(qRCodeProfile, uIManagedFriend, str);
        }

        @JvmStatic
        @NotNull
        public final QRGuestConfirmationFragment newInstance(@NotNull QRCodeProfile scannedProfile, @Nullable UIManagedFriend managedFriend, @NotNull String qrCode) {
            Intrinsics.checkNotNullParameter(scannedProfile, "scannedProfile");
            Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
            QRGuestConfirmationFragment qRGuestConfirmationFragment = new QRGuestConfirmationFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(QRGuestConfirmationFragment.SCANNED_PROFILE, scannedProfile);
            bundle.putString(QRGuestConfirmationFragment.QR_CODE, qrCode);
            bundle.putParcelable(QRGuestConfirmationFragment.MANAGED_FRIEND, managedFriend);
            qRGuestConfirmationFragment.setArguments(bundle);
            return qRGuestConfirmationFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRGuestConfirmationFragment$QRLinkConfirmationListener;", "", "onGuestLinked", "", "friend", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "onGoBack", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface QRLinkConfirmationListener {
        void onGoBack();

        void onGuestLinked(@NotNull UIFriend friend);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[c50.a.values().length];
            try {
                iArr[c50.a.ERROR_LINKING_CHILD_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public QRGuestConfirmationFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.l1
            public final Object invoke() {
                return this.a.getViewModelFactory$family_and_friends_ui_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m136invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m137invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.qrScanViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.qr_core.scan.ui.a.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m138invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment$special$$inlined$viewModels$default$4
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
        this.linkClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QRGuestConfirmationFragment.linkClickListener$lambda$0(this.a, view);
            }
        };
    }

    public static /* synthetic */ void displayErrorBanner$default(QRGuestConfirmationFragment qRGuestConfirmationFragment, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        qRGuestConfirmationFragment.displayErrorBanner(str, str2, str3);
    }

    private final String getManagedByMessage(UIManagedFriend managedFriend) {
        if (managedFriend.isInvitationPending()) {
            return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_pending_invite, new String[0]);
        }
        if (managedFriend.getIsManagedByMe()) {
            return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_friend_item_managed_by_me, new String[0]);
        }
        Context context = getContext();
        int i = R.array.fnf_friend_item_managed_by;
        String managedBy = managedFriend.getManagedBy();
        if (managedBy == null) {
            managedBy = "";
        }
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, managedBy);
    }

    private final void initSubscribers() {
        getQrScanViewModel$family_and_friends_ui_release().A().observe(getViewLifecycleOwner(), new QRGuestConfirmationFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.o1
            public final Object invoke(Object obj) {
                return QRGuestConfirmationFragment.initSubscribers$lambda$0(this.a, (h50.d) obj);
            }
        }));
        getQrScanViewModel$family_and_friends_ui_release().z().observe(getViewLifecycleOwner(), new QRGuestConfirmationFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.p1
            public final Object invoke(Object obj) {
                return QRGuestConfirmationFragment.initSubscribers$lambda$1(this.a, (c50.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSubscribers$lambda$0(QRGuestConfirmationFragment qRGuestConfirmationFragment, h50.d dVar) {
        UIFriend uIFriendBuild = qRGuestConfirmationFragment.uiManagedFriend;
        if (uIFriendBuild == null) {
            QRCodeProfile qRCodeProfile = qRGuestConfirmationFragment.scannedProfile;
            QRCodeProfile qRCodeProfile2 = null;
            if (qRCodeProfile == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
                qRCodeProfile = null;
            }
            UIFriend.Builder builder = new UIFriend.Builder(new UIPerson.Builder(qRCodeProfile.b(), "", false), null);
            QRCodeProfile qRCodeProfile3 = qRGuestConfirmationFragment.scannedProfile;
            if (qRCodeProfile3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
            } else {
                qRCodeProfile2 = qRCodeProfile3;
            }
            uIFriendBuild = new UIRegisterFriend.Builder(builder, qRCodeProfile2.e()).build();
        }
        QRLinkConfirmationListener qRLinkConfirmationListener = qRGuestConfirmationFragment.qrLinkConfirmationListener;
        if (qRLinkConfirmationListener != null) {
            qRLinkConfirmationListener.onGuestLinked(uIFriendBuild);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initSubscribers$lambda$1(QRGuestConfirmationFragment qRGuestConfirmationFragment, c50.a aVar) {
        if ((aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()]) == 1) {
            qRGuestConfirmationFragment.displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(qRGuestConfirmationFragment.getContext(), R.array.fnf_scan_a_code_child_invalid_code_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(qRGuestConfirmationFragment.getContext(), R.array.fnf_scan_a_code_invalid_linking_child_error_msg_txt, new String[0]), LINKING_ERROR_TAG);
        } else {
            qRGuestConfirmationFragment.displayErrorBanner(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(qRGuestConfirmationFragment.getContext(), R.array.fnf_scan_a_code_no_read_error_msg_hdr, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(qRGuestConfirmationFragment.getContext(), R.array.fnf_scan_a_code_invalid_code_error_msg_txt, new String[0]), LINKING_ERROR_TAG);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void linkClickListener$lambda$0(QRGuestConfirmationFragment qRGuestConfirmationFragment, View view) {
        UIManagedFriend uIManagedFriend = qRGuestConfirmationFragment.uiManagedFriend;
        String str = null;
        if (uIManagedFriend == null) {
            com.disney.wdpro.qr_core.scan.ui.a qrScanViewModel$family_and_friends_ui_release = qRGuestConfirmationFragment.getQrScanViewModel$family_and_friends_ui_release();
            QRCodeProfile qRCodeProfile = qRGuestConfirmationFragment.scannedProfile;
            if (qRCodeProfile == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
                qRCodeProfile = null;
            }
            AgeBand ageBandA = qRCodeProfile.a();
            String str2 = qRGuestConfirmationFragment.qrCode;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            } else {
                str = str2;
            }
            qrScanViewModel$family_and_friends_ui_release.I(ageBandA, str);
            return;
        }
        com.disney.wdpro.qr_core.scan.ui.a qrScanViewModel$family_and_friends_ui_release2 = qRGuestConfirmationFragment.getQrScanViewModel$family_and_friends_ui_release();
        QRCodeProfile qRCodeProfile2 = qRGuestConfirmationFragment.scannedProfile;
        if (qRCodeProfile2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
            qRCodeProfile2 = null;
        }
        AgeBand ageBandA2 = qRCodeProfile2.a();
        String str3 = qRGuestConfirmationFragment.qrCode;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
        } else {
            str = str3;
        }
        String guid = uIManagedFriend.getGuid();
        Intrinsics.checkNotNull(guid);
        qrScanViewModel$family_and_friends_ui_release2.G(ageBandA2, str, guid);
    }

    @JvmStatic
    @NotNull
    public static final QRGuestConfirmationFragment newInstance(@NotNull QRCodeProfile qRCodeProfile, @Nullable UIManagedFriend uIManagedFriend, @NotNull String str) {
        return INSTANCE.newInstance(qRCodeProfile, uIManagedFriend, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(QRGuestConfirmationFragment qRGuestConfirmationFragment, View view) {
        QRLinkConfirmationListener qRLinkConfirmationListener = qRGuestConfirmationFragment.qrLinkConfirmationListener;
        if (qRLinkConfirmationListener != null) {
            qRLinkConfirmationListener.onGoBack();
        }
    }

    private final void setManagedGuestView(UIManagedFriend managedFriend) {
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding = this.binding;
        if (fragmentQrGuestConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrGuestConfirmationBinding = null;
        }
        fragmentQrGuestConfirmationBinding.qrScannedGuestSection.textviewDescription.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_confirmation_scanned_guest_merge, new String[0]));
        fragmentQrGuestConfirmationBinding.sharedInformation.setState(true);
        FragmentQrReplaceGuestSectionBinding fragmentQrReplaceGuestSectionBinding = fragmentQrGuestConfirmationBinding.qrReplaceGuestSection;
        fragmentQrReplaceGuestSectionBinding.getRoot().setVisibility(0);
        if (managedFriend.isInvitationPending()) {
            fragmentQrReplaceGuestSectionBinding.imageAvatar.setImageResource(R.drawable.ic_guest_pending_invite);
        } else {
            String avatarURL = managedFriend.getAvatarURL();
            ImageView imageView = fragmentQrReplaceGuestSectionBinding.imageAvatar;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageAvatar");
            StringExKt.loadInto(avatarURL, imageView);
        }
        fragmentQrReplaceGuestSectionBinding.textviewFullname.setText(managedFriend.getFullName());
        AppCompatTextView appCompatTextView = fragmentQrReplaceGuestSectionBinding.textviewAge;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        appCompatTextView.setText(FriendUtils.getAgeText(rVarRequireActivity, managedFriend.getAge()));
        fragmentQrReplaceGuestSectionBinding.textviewDescription.setText(getManagedByMessage(managedFriend));
        fragmentQrGuestConfirmationBinding.btnLinkAccount.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_confirmation_btn_link_account, new String[0]));
    }

    private final void setNewGuestView() {
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding = this.binding;
        if (fragmentQrGuestConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrGuestConfirmationBinding = null;
        }
        fragmentQrGuestConfirmationBinding.qrScannedGuestSection.textviewDescription.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_confirmation_scanned_guest_description, new String[0]));
        fragmentQrGuestConfirmationBinding.sharedInformation.setState(false);
        fragmentQrGuestConfirmationBinding.qrReplaceGuestSection.getRoot().setVisibility(8);
        fragmentQrGuestConfirmationBinding.btnLinkAccount.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_confirmation_btn_add_guest, new String[0]));
    }

    public final void displayErrorBanner(@NotNull String title, @NotNull String message, @Nullable String tag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        com.disney.wdpro.support.dialog.c.i(message, tag, requireActivity()).C(title).B().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRGuestConfirmationFragment.displayErrorBanner.1
            public void onErrorBannerDismiss(String tag2) {
                QRLinkConfirmationListener qRLinkConfirmationListener = QRGuestConfirmationFragment.this.qrLinkConfirmationListener;
                if (qRLinkConfirmationListener != null) {
                    qRLinkConfirmationListener.onGoBack();
                }
            }

            public void onErrorBannerRetry(String tag2) {
                View.OnClickListener onClickListener = QRGuestConfirmationFragment.this.linkClickListener;
                FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding = QRGuestConfirmationFragment.this.binding;
                if (fragmentQrGuestConfirmationBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentQrGuestConfirmationBinding = null;
                }
                onClickListener.onClick(fragmentQrGuestConfirmationBinding.btnLinkAccount);
            }
        }).y();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_ADD_GUEST;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderContentDescription() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), this.uiManagedFriend != null ? R.array.fnf_qr_confirmation_quest_header_managed_guest : R.array.fnf_qr_confirmation_quest_header_new_guest, new String[0]);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), this.uiManagedFriend != null ? R.array.fnf_qr_confirmation_quest_header_managed_guest : R.array.fnf_qr_confirmation_quest_header_new_guest, new String[0]);
    }

    @NotNull
    public final com.disney.wdpro.qr_core.scan.ui.a getQrScanViewModel$family_and_friends_ui_release() {
        return (com.disney.wdpro.qr_core.scan.ui.a) this.qrScanViewModel.getValue();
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public void onAttach(@NotNull Context context) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        QRLinkConfirmationListener qRLinkConfirmationListenerRequireActivity = requireActivity();
        QRLinkConfirmationListener qRLinkConfirmationListener = qRLinkConfirmationListenerRequireActivity instanceof QRLinkConfirmationListener ? qRLinkConfirmationListenerRequireActivity : null;
        if (qRLinkConfirmationListener != null) {
            this.qrLinkConfirmationListener = qRLinkConfirmationListener;
            return;
        }
        throw new NotImplementedError("Activity " + requireActivity().getLocalClassName() + " should implements " + QRLinkConfirmationListener.class.getSimpleName());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Object obj = requireArguments().get(SCANNED_PROFILE);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.qr_core.scan.data.QRCodeProfile");
        this.scannedProfile = (QRCodeProfile) obj;
        Object obj2 = requireArguments().get(QR_CODE);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        this.qrCode = (String) obj2;
        Object obj3 = requireArguments().get(MANAGED_FRIEND);
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding = null;
        this.uiManagedFriend = obj3 instanceof UIManagedFriend ? (UIManagedFriend) obj3 : null;
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBindingInflate = FragmentQrGuestConfirmationBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentQrGuestConfirmationBindingInflate, "inflate(...)");
        this.binding = fragmentQrGuestConfirmationBindingInflate;
        if (fragmentQrGuestConfirmationBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentQrGuestConfirmationBinding = fragmentQrGuestConfirmationBindingInflate;
        }
        return fragmentQrGuestConfirmationBinding.getRoot();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding = this.binding;
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding2 = null;
        if (fragmentQrGuestConfirmationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrGuestConfirmationBinding = null;
        }
        AppCompatTextView appCompatTextView = fragmentQrGuestConfirmationBinding.qrScannedGuestSection.scannedGuestName;
        QRCodeProfile qRCodeProfile = this.scannedProfile;
        if (qRCodeProfile == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
            qRCodeProfile = null;
        }
        appCompatTextView.setText(qRCodeProfile.d());
        QRCodeProfile qRCodeProfile2 = this.scannedProfile;
        if (qRCodeProfile2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scannedProfile");
            qRCodeProfile2 = null;
        }
        String strA = qRCodeProfile2.c().a().a();
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding3 = this.binding;
        if (fragmentQrGuestConfirmationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrGuestConfirmationBinding3 = null;
        }
        ImageView imageView = fragmentQrGuestConfirmationBinding3.qrScannedGuestSection.scannedGuestImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "scannedGuestImage");
        StringExKt.loadInto(strA, imageView);
        UIManagedFriend uIManagedFriend = this.uiManagedFriend;
        if (uIManagedFriend != null) {
            setManagedGuestView(uIManagedFriend);
        } else {
            setNewGuestView();
        }
        initSubscribers();
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding4 = this.binding;
        if (fragmentQrGuestConfirmationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentQrGuestConfirmationBinding4 = null;
        }
        fragmentQrGuestConfirmationBinding4.btnGoBack.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QRGuestConfirmationFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
        FragmentQrGuestConfirmationBinding fragmentQrGuestConfirmationBinding5 = this.binding;
        if (fragmentQrGuestConfirmationBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentQrGuestConfirmationBinding2 = fragmentQrGuestConfirmationBinding5;
        }
        fragmentQrGuestConfirmationBinding2.btnLinkAccount.setOnClickListener(this.linkClickListener);
    }

    public final void setViewModelFactory$family_and_friends_ui_release(@NotNull f50.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
