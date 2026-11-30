package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0002('B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "", "observeQrCodeScanViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "addGuestAnyway", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Lf50/c;", "viewModelFactory", "Lf50/c;", "getViewModelFactory", "()Lf50/c;", "setViewModelFactory", "(Lf50/c;)V", "Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel$delegate", "Lkotlin/Lazy;", "getQrCodeScanViewModel", "()Lcom/disney/wdpro/qr_core/scan/ui/a;", "qrCodeScanViewModel", QRFindMatchActivity.QR_CODE, "Ljava/lang/String;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "Companion", "QRDuplicatedGuestListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRDuplicatedGuestFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRDuplicatedGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,114:1\n106#2,15:115\n*S KotlinDebug\n*F\n+ 1 QRDuplicatedGuestFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment\n*L\n39#1:115,15\n*E\n"})
public final class QRDuplicatedGuestFragment extends DuplicatedGuestFragment implements ErrorBannerFragment.d {

    @NotNull
    private static final String AGE_BAND = "AGE_BAND";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String QR_CODE = "QR_CODE";
    private AgeBand ageBand;
    private String qrCode;

    /* JADX INFO: renamed from: qrCodeScanViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrCodeScanViewModel;

    @Inject
    public f50.c viewModelFactory;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment$Companion;", "", "<init>", "()V", QRDuplicatedGuestFragment.QR_CODE, "", QRDuplicatedGuestFragment.AGE_BAND, "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment;", QRFindMatchActivity.QR_CODE, "ageBand", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "newGuest", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "existingGuests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final QRDuplicatedGuestFragment newInstance(@NotNull String qrCode, @NotNull AgeBand ageBand, @Nullable UIManagedFriend newGuest, @NotNull ArrayList<UIPerson> existingGuests) {
            Intrinsics.checkNotNullParameter(qrCode, QRFindMatchActivity.QR_CODE);
            Intrinsics.checkNotNullParameter(ageBand, "ageBand");
            Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
            QRDuplicatedGuestFragment qRDuplicatedGuestFragment = new QRDuplicatedGuestFragment();
            qRDuplicatedGuestFragment.setArguments(t4.e.a(new Pair[]{TuplesKt.to(QRDuplicatedGuestFragment.QR_CODE, qrCode), TuplesKt.to(QRDuplicatedGuestFragment.AGE_BAND, ageBand), TuplesKt.to(DuplicatedGuestFragment.NEW_GUEST_KEY, newGuest), TuplesKt.to(DuplicatedGuestFragment.KEY_EXISTING_GUEST_DUPLICATED, existingGuests)}));
            return qRDuplicatedGuestFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/QRDuplicatedGuestFragment$QRDuplicatedGuestListener;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/DuplicatedGuestFragment$OnDuplicatedGuestListener;", "Lc50/a;", "errorCode", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "", "onQRCodeError", "(Lc50/a;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface QRDuplicatedGuestListener extends DuplicatedGuestFragment.OnDuplicatedGuestListener {
        void onQRCodeError(@NotNull c50.a errorCode, @NotNull ErrorBannerFragment.d errorBannerListener);
    }

    public QRDuplicatedGuestFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.d1
            public final Object invoke() {
                return this.a.getViewModelFactory();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m126invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m127invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.qrCodeScanViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.disney.wdpro.qr_core.scan.ui.a.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m128invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment$special$$inlined$viewModels$default$4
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

    @JvmStatic
    @NotNull
    public static final QRDuplicatedGuestFragment newInstance(@NotNull String str, @NotNull AgeBand ageBand, @Nullable UIManagedFriend uIManagedFriend, @NotNull ArrayList<UIPerson> arrayList) {
        return INSTANCE.newInstance(str, ageBand, uIManagedFriend, arrayList);
    }

    private final void observeQrCodeScanViewModel() {
        getQrCodeScanViewModel().A().observe(getViewLifecycleOwner(), new QRDuplicatedGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.b1
            public final Object invoke(Object obj) {
                return QRDuplicatedGuestFragment.observeQrCodeScanViewModel$lambda$0(this.a, (h50.d) obj);
            }
        }));
        getQrCodeScanViewModel().z().observe(getViewLifecycleOwner(), new QRDuplicatedGuestFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.c1
            public final Object invoke(Object obj) {
                return QRDuplicatedGuestFragment.observeQrCodeScanViewModel$lambda$1(this.a, (c50.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$0(QRDuplicatedGuestFragment qRDuplicatedGuestFragment, h50.d dVar) {
        qRDuplicatedGuestFragment.enableActionsInScreen(true);
        qRDuplicatedGuestFragment.getExistingGuestsAdapter().setNewGuestCallInProgress(false);
        qRDuplicatedGuestFragment.getOnDuplicatedGuestListener().onAddGuest(qRDuplicatedGuestFragment.getNewGuest(), qRDuplicatedGuestFragment.getExistingGuests());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeQrCodeScanViewModel$lambda$1(QRDuplicatedGuestFragment qRDuplicatedGuestFragment, c50.a aVar) {
        qRDuplicatedGuestFragment.getExistingGuestsAdapter().setNewGuestCallInProgress(false);
        DuplicatedGuestFragment.OnDuplicatedGuestListener onDuplicatedGuestListener = qRDuplicatedGuestFragment.getOnDuplicatedGuestListener();
        Intrinsics.checkNotNull(onDuplicatedGuestListener, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.fragment.QRDuplicatedGuestFragment.QRDuplicatedGuestListener");
        Intrinsics.checkNotNull(aVar);
        ((QRDuplicatedGuestListener) onDuplicatedGuestListener).onQRCodeError(aVar, qRDuplicatedGuestFragment);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment, com.disney.wdpro.family_and_friends_ui.adapter.ExistingGuestsAdapter.DuplicatedGuestActionsListener
    public void addGuestAnyway() {
        String strG;
        AgeBand ageBand;
        String str;
        enableActionsInScreen(false);
        UIManagedFriend newGuest = getNewGuest();
        String dateOfBirth = newGuest.getDateOfBirth();
        if (dateOfBirth == null || StringsKt.isBlank(dateOfBirth)) {
            strG = null;
        } else {
            Locale locale = Locale.US;
            strG = com.disney.wdpro.commons.x.g(newGuest.getDateOfBirth(), new SimpleDateFormat("MMMM dd, yyyy", locale), new SimpleDateFormat(Constants.FRIEND_SERVICE_DATE_FORMAT, locale));
        }
        com.disney.wdpro.qr_core.scan.ui.a qrCodeScanViewModel = getQrCodeScanViewModel();
        AgeBand ageBand2 = this.ageBand;
        if (ageBand2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ageBand");
            ageBand = null;
        } else {
            ageBand = ageBand2;
        }
        String str2 = this.qrCode;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(QRFindMatchActivity.QR_CODE);
            str = null;
        } else {
            str = str2;
        }
        qrCodeScanViewModel.H(ageBand, str, newGuest.getFirstName(), newGuest.getLastName(), newGuest.getAge(), strG);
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

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseSecondLevelFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        Object obj = requireArguments().get(QR_CODE);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.qrCode = (String) obj;
        Object obj2 = requireArguments().get(AGE_BAND);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.qr_core.display.rest.AgeBand");
        this.ageBand = (AgeBand) obj2;
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        enableActionsInScreen(true);
        getExistingGuestsAdapter().showNewGuestProgressWheel(getDuplicatedNewGuest(), false);
        QRFindMatchActivity qRFindMatchActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(qRFindMatchActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.activity.QRFindMatchActivity");
        qRFindMatchActivityRequireActivity.dismissActivity();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.DuplicatedGuestFragment, com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeQrCodeScanViewModel();
    }

    public final void setViewModelFactory(@NotNull f50.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
