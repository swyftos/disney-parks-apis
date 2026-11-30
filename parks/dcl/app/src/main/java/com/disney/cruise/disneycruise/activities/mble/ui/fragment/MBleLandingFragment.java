package com.disney.cruise.disneycruise.activities.mble.ui.fragment;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.p001activity.result.ActivityResult;
import androidx.p001activity.result.ActivityResultCallback;
import androidx.p001activity.result.ActivityResultLauncher;
import androidx.p001activity.result.contract.ActivityResultContracts$RequestMultiplePermissions;
import androidx.p001activity.result.contract.ActivityResultContracts$StartActivityForResult;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.bumptech.glide.Glide;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.activities.mble.ui.state.MBlePageScreenState;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideFragment;
import com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.TitleBodyButtonMBleM;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template441;
import com.go.disney.disneycruise.common.view.ProgressStatusView;
import com.go.disney.disneycruise.common.view.TitleBodyButtonView;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.view.Template42PageFragment;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MBleLandingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001d\u0010\u0017\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\u0005J!\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\b\u0010\u0007\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b?\u0010=J)\u0010C\u001a\u00020\b2\u0006\u0010@\u001a\u0002032\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002030A¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\b\u0010E\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bF\u00102J\u0017\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR#\u0010S\u001a\n N*\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR#\u0010X\u001a\n N*\u0004\u0018\u00010T0T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010P\u001a\u0004\bV\u0010WR#\u0010]\u001a\n N*\u0004\u0018\u00010Y0Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010\\R#\u0010b\u001a\n N*\u0004\u0018\u00010^0^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010P\u001a\u0004\b`\u0010aR#\u0010e\u001a\n N*\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010P\u001a\u0004\bd\u0010RR#\u0010h\u001a\n N*\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010P\u001a\u0004\bg\u0010RR(\u0010k\u001a\b\u0012\u0004\u0012\u00020j0i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001b\u0010t\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010P\u001a\u0004\br\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010P\u001a\u0004\bw\u0010xR#\u0010~\u001a\n N*\u0004\u0018\u00010z0z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010P\u001a\u0004\b|\u0010}R)\u0010\u0081\u0001\u001a\u0012\u0012\u000e\u0012\f N*\u0005\u0018\u00010\u0080\u00010\u0080\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R3\u0010\u0084\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u000203 N*\u000b\u0012\u0004\u0012\u000203\u0018\u00010\u0083\u00010\u0083\u00010\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment;", "Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "action", "", "assignActionAnalyticsValues", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "screenState", "handleMBleScreenState", "(Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "currentHeader", "setupHeader", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;)V", "preloadCompletedImage", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", OnBoardMetricsAnalyticsConstants.SECTIONS, "setupTemplate441", "(Ljava/util/List;)V", "setupLoadingTemplate", "setupButtonListeners", "observeViewModels", "requestBluetoothPermission", "retryHandleMBleScreenState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "", "actionEventId", "", "onClickEvent", "(ILjava/lang/Object;)V", "", "url", "onHyperlinkClicked", "(Ljava/lang/String;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "stateAnalytics", "trackState", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "dismissAnalytics", "trackDismiss", "value", "", "data", "trackAction", "(Ljava/lang/String;Ljava/util/Map;)V", "analytics", "onItemVisibleEvent", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;", "event", "onStartAdvertisingEvent", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager$MbleStartAdvertisingEvent;)V", "", "isTracked", "Z", "kotlin.jvm.PlatformType", "closeButton$delegate", "Lkotlin/Lazy;", "getCloseButton", "()Landroid/view/View;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lcom/go/disney/disneycruise/common/view/ProgressStatusView;", "status$delegate", "getStatus", "()Lcom/go/disney/disneycruise/common/view/ProgressStatusView;", "status", "Landroid/widget/ImageView;", "headerImage$delegate", "getHeaderImage", "()Landroid/widget/ImageView;", "headerImage", "Lcom/go/disney/disneycruise/common/view/TitleBodyButtonView;", "titleBodyButton$delegate", "getTitleBodyButton", "()Lcom/go/disney/disneycruise/common/view/TitleBodyButtonView;", "titleBodyButton", "progressContainer$delegate", "getProgressContainer", "progressContainer", "cardView$delegate", "getCardView", "cardView", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel;", "factory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "getViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel;", "viewModel", "Lcom/squareup/otto/StickyEventBus;", "eventBus$delegate", "getEventBus", "()Lcom/squareup/otto/StickyEventBus;", "eventBus", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig$delegate", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "requestBluetooth", "Landroidx/activity/result/ActivityResultLauncher;", "", "requestMultiplePermissions", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMBleLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MBleLandingFragment.kt\ncom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 7 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,399:1\n1#2:400\n216#3,2:401\n295#4,2:403\n1557#4:405\n1628#4,3:406\n1734#4,3:418\n37#5:409\n36#5,3:410\n11#6,3:413\n14#6:417\n11#7:416\n*S KotlinDebug\n*F\n+ 1 MBleLandingFragment.kt\ncom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment\n*L\n154#1:401,2\n198#1:403,2\n249#1:405\n249#1:406,3\n350#1:418,3\n292#1:409\n292#1:410,3\n76#1:413,3\n76#1:417\n76#1:416\n*E\n"})
public final class MBleLandingFragment extends Template42PageFragment implements DelegateClickEventListener, DelegateCarouselEventListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public DclViewModelFactory<MBleLandingViewModel> factory;
    private boolean isTracked;
    private ActivityResultLauncher<Intent> requestBluetooth;
    private final ActivityResultLauncher<String[]> requestMultiplePermissions;

    /* JADX INFO: renamed from: closeButton$delegate, reason: from kotlin metadata */
    private final Lazy closeButton = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.closeButton_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: status$delegate, reason: from kotlin metadata */
    private final Lazy status = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.status_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: headerImage$delegate, reason: from kotlin metadata */
    private final Lazy headerImage = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.headerImage_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: titleBodyButton$delegate, reason: from kotlin metadata */
    private final Lazy titleBodyButton = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.titleBodyButton_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: renamed from: progressContainer$delegate, reason: from kotlin metadata */
    private final Lazy progressContainer = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.progressContainer_delegate$lambda$4(this.f$0);
        }
    });

    /* JADX INFO: renamed from: cardView$delegate, reason: from kotlin metadata */
    private final Lazy cardView = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.cardView_delegate$lambda$5(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.viewModel_delegate$lambda$6(this.f$0);
        }
    });

    /* JADX INFO: renamed from: eventBus$delegate, reason: from kotlin metadata */
    private final Lazy eventBus = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.eventBus_delegate$lambda$7(this.f$0);
        }
    });

    /* JADX INFO: renamed from: remoteConfig$delegate, reason: from kotlin metadata */
    private final Lazy remoteConfig = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MBleLandingFragment.remoteConfig_delegate$lambda$8(this.f$0);
        }
    });

    @JvmStatic
    public static final List<String> getAllBluetoothPermissions() {
        return INSTANCE.getAllBluetoothPermissions();
    }

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onItemVisibleEvent(int actionEventId, Object analytics) {
    }

    public MBleLandingFragment() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda15
            @Override // androidx.p001activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MBleLandingFragment.requestBluetooth$lambda$33(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestBluetooth = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts$RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda6
            @Override // androidx.p001activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MBleLandingFragment.requestMultiplePermissions$lambda$35(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.requestMultiplePermissions = activityResultLauncherRegisterForActivityResult2;
    }

    private final View getCloseButton() {
        return (View) this.closeButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View closeButton_delegate$lambda$0(MBleLandingFragment mBleLandingFragment) {
        return mBleLandingFragment.requireView().findViewById(R$id.whiteCloseButton);
    }

    private final ProgressStatusView getStatus() {
        return (ProgressStatusView) this.status.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProgressStatusView status_delegate$lambda$1(MBleLandingFragment mBleLandingFragment) {
        return (ProgressStatusView) mBleLandingFragment.requireView().findViewById(R$id.status);
    }

    private final ImageView getHeaderImage() {
        return (ImageView) this.headerImage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView headerImage_delegate$lambda$2(MBleLandingFragment mBleLandingFragment) {
        return (ImageView) mBleLandingFragment.requireView().findViewById(R$id.header_image_view);
    }

    private final TitleBodyButtonView getTitleBodyButton() {
        return (TitleBodyButtonView) this.titleBodyButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TitleBodyButtonView titleBodyButton_delegate$lambda$3(MBleLandingFragment mBleLandingFragment) {
        return (TitleBodyButtonView) mBleLandingFragment.requireView().findViewById(R$id.titleBodyButton);
    }

    private final View getProgressContainer() {
        return (View) this.progressContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View progressContainer_delegate$lambda$4(MBleLandingFragment mBleLandingFragment) {
        return mBleLandingFragment.requireView().findViewById(R$id.progressStatusViewContainer);
    }

    private final View getCardView() {
        return (View) this.cardView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View cardView_delegate$lambda$5(MBleLandingFragment mBleLandingFragment) {
        return mBleLandingFragment.requireView().findViewById(R$id.card_view);
    }

    public final DclViewModelFactory<MBleLandingViewModel> getFactory() {
        DclViewModelFactory<MBleLandingViewModel> dclViewModelFactory = this.factory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    private final MBleLandingViewModel getViewModel() {
        return (MBleLandingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MBleLandingViewModel viewModel_delegate$lambda$6(MBleLandingFragment mBleLandingFragment) {
        return (MBleLandingViewModel) ViewModelProviders.of(mBleLandingFragment, mBleLandingFragment.getFactory()).get(MBleLandingViewModel.class);
    }

    private final StickyEventBus getEventBus() {
        return (StickyEventBus) this.eventBus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StickyEventBus eventBus_delegate$lambda$7(MBleLandingFragment mBleLandingFragment) {
        ComponentCallbacks2 application = mBleLandingFragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        return ((DclAppComponentProvider) application).getDclAppComponent().provideStickyEventBus();
    }

    private final RemoteConfig getRemoteConfig() {
        return (RemoteConfig) this.remoteConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConfig remoteConfig_delegate$lambda$8(MBleLandingFragment mBleLandingFragment) {
        ComponentCallbacks2 application = mBleLandingFragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider");
        return ((DclOnBoardComponentProvider) application).getDclOnBoardCommonsComponent().provideRemoteConfig();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclBaseApplication");
        ((DclBaseApplication) application).provideMbleUiComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_mble_landing, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        getEventBus().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        getEventBus().unregister(this);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().logMagicBLEFlowStarted();
        getViewModel().logCustomMagicBLEEvent("Calling handle MagicBLE Flow");
        observeViewModels();
        setupButtonListeners();
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment
    public void trackState(Template415 stateAnalytics) {
        String value;
        Map<String, String> data;
        if (stateAnalytics == null || (value = stateAnalytics.getValue()) == null || (data = stateAnalytics.getData()) == null) {
            return;
        }
        getViewModel().trackMBleState(value, data);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment
    public void trackDismiss(Template415 dismissAnalytics) {
        String value;
        Map<String, String> data;
        if (dismissAnalytics == null || (value = dismissAnalytics.getValue()) == null || (data = dismissAnalytics.getData()) == null) {
            return;
        }
        getViewModel().trackMBleAction(value, data);
    }

    public final void trackAction(String value, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, "data");
        getViewModel().trackMBleAction(value, data);
    }

    private final void assignActionAnalyticsValues(ActionEvent action) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsParams = action.getAnalyticsParams();
        if (analyticsParams != null) {
            for (Map.Entry<String, String> entry : analyticsParams.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String analyticsAction = action.getAnalyticsAction();
        if (analyticsAction != null) {
            trackAction(analyticsAction, linkedHashMap);
        }
    }

    private final void handleMBleScreenState(MBlePageScreenState screenState) {
        Object next;
        if (!isAdded()) {
            retryHandleMBleScreenState(screenState);
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (screenState != null) {
            if (screenState instanceof MBlePageScreenState.Loading) {
                setupLoadingTemplate();
                getCardView().setVisibility(8);
                getProgressContainer().setVisibility(0);
                ProgressStatusView status = getStatus();
                if (status != null) {
                    status.startLoading();
                    return;
                }
                return;
            }
            if (screenState instanceof MBlePageScreenState.Success) {
                preloadCompletedImage();
                MBlePageScreenState.Success success = (MBlePageScreenState.Success) screenState;
                Template header = success.getHeader();
                Intrinsics.checkNotNull(header, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.sdui.templates.Template210");
                setupHeader((Template210) header);
                setupTemplate441(success.getSections());
                setStateAnalytics(success.getStateAnalytics());
                if (!this.isTracked) {
                    trackState(success.getStateAnalytics());
                    this.isTracked = true;
                }
                setDismissAnalytics(success.getDismissAnalytics());
                ProgressStatusView status2 = getStatus();
                if (status2 != null) {
                    status2.finishLoading();
                }
                getProgressContainer().setVisibility(8);
                getCardView().setVisibility(0);
                return;
            }
            if (screenState instanceof MBlePageScreenState.Completed) {
                MBlePageScreenState.Completed completed = (MBlePageScreenState.Completed) screenState;
                Template header2 = completed.getHeader();
                Intrinsics.checkNotNull(header2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.sdui.templates.Template210");
                setupHeader((Template210) header2);
                setupTemplate441(completed.getSections());
                setDismissAnalytics(completed.getDismissAnalytics());
                setStateAnalytics(completed.getStateAnalytics());
                Iterator<T> it = completed.getSections().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Template) next) instanceof Template441));
                Template template = (Template) next;
                if (template != null) {
                    Object actionData = GenericSectionsMapperUtilsKt.toModel((Template441) template).getCta().getActionData();
                    Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
                    assignActionAnalyticsValues((ActionEvent) actionData);
                }
                ProgressStatusView status3 = getStatus();
                if (status3 != null) {
                    status3.finishLoading();
                }
                getProgressContainer().setVisibility(8);
                return;
            }
            if (!(screenState instanceof MBlePageScreenState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            setupLoadingTemplate();
            ProgressStatusView status4 = getStatus();
            if (status4 != null) {
                status4.showError();
            }
            showGeneralServiceErrorBanner(true);
            handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    MBleLandingFragment.handleMBleScreenState$lambda$21$lambda$20(this.f$0);
                }
            }, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleMBleScreenState$lambda$21$lambda$20(MBleLandingFragment mBleLandingFragment) {
        mBleLandingFragment.requireActivity().finish();
    }

    private final void setupHeader(Template210 currentHeader) {
        String mediaPath;
        ImageView headerImage = getHeaderImage();
        if (headerImage != null) {
            headerImage.setVisibility(0);
        }
        Media media = currentHeader.getMedia();
        if (media != null && media.getMediaPath() != null) {
            Media media2 = currentHeader.getMedia();
            if (media2 != null && (mediaPath = media2.getMediaPath()) != null) {
                Glide.with(this).load(mediaPath).placeholder(R$drawable.mble_placeholder).into(getHeaderImage());
            }
            View closeButton = getCloseButton();
            if (closeButton == null || closeButton.getVisibility() != 0) {
                focusOnViewForAccessibility(getHeaderImage(), 250L);
            }
        }
        ImageView headerImage2 = getHeaderImage();
        if (headerImage2 != null) {
            Media media3 = currentHeader.getMedia();
            headerImage2.setContentDescription(media3 != null ? media3.getAccessibilityDescription() : null);
        }
        getCloseButton().setContentDescription("Close Button");
    }

    private final void preloadCompletedImage() {
        Glide.with(this).load(getViewModel().getCompletedImgUrl()).preload();
    }

    private final void setupTemplate441(List<? extends Template> sections) {
        List<? extends Template> list = sections;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Template template : list) {
            if (template instanceof Template441) {
                final TitleBodyButtonMBleM model = GenericSectionsMapperUtilsKt.toModel((Template441) template);
                TitleBodyButtonView titleBodyButton = getTitleBodyButton();
                model.getCta().setOnClickListener(new Function1() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MBleLandingFragment.setupTemplate441$lambda$27$lambda$26$lambda$25(this.f$0, model, (RoundedButtonViewState) obj);
                    }
                });
                titleBodyButton.render(model);
            }
            arrayList.add(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTemplate441$lambda$27$lambda$26$lambda$25(MBleLandingFragment mBleLandingFragment, TitleBodyButtonMBleM titleBodyButtonMBleM, RoundedButtonViewState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!mBleLandingFragment.getViewModel().getIsCompleted()) {
            Object actionData = titleBodyButtonMBleM.getCta().getActionData();
            MBleLandingViewModel viewModel = mBleLandingFragment.getViewModel();
            Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
            ActionEvent actionEvent = (ActionEvent) actionData;
            viewModel.setActionEvent(actionEvent);
            mBleLandingFragment.assignActionAnalyticsValues(actionEvent);
            mBleLandingFragment.requestBluetoothPermission();
        }
        return Unit.INSTANCE;
    }

    private final void setupLoadingTemplate() {
        getCloseButton().setVisibility(0);
    }

    private final void setupButtonListeners() {
        getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MBleLandingFragment.setupButtonListeners$lambda$28(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtonListeners$lambda$28(MBleLandingFragment mBleLandingFragment, View view) {
        mBleLandingFragment.trackDismiss(mBleLandingFragment.getDismissAnalytics());
        mBleLandingFragment.getViewModel().logFlowClosed();
        mBleLandingFragment.requireActivity().finish();
    }

    private final void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new MBleLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MBleLandingFragment.observeViewModels$lambda$29(this.f$0, (MBlePageScreenState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModels$lambda$29(MBleLandingFragment mBleLandingFragment, MBlePageScreenState mBlePageScreenState) {
        mBleLandingFragment.handleMBleScreenState(mBlePageScreenState);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void requestBluetoothPermission() {
        getViewModel().logPermissionRequestInitiated();
        getViewModel().logCustomMagicBLEEvent("Bluetooth authorization");
        if (Build.VERSION.SDK_INT >= 31) {
            this.requestMultiplePermissions.launch(INSTANCE.getAllBluetoothPermissions().toArray(new String[0]));
        } else {
            this.requestBluetooth.launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        }
    }

    @Subscribe
    public final void onStartAdvertisingEvent(MbleCoreManager.MbleStartAdvertisingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Handler handler = new Handler(Looper.getMainLooper());
        if (event.isSuccess()) {
            handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MBleLandingFragment.onStartAdvertisingEvent$lambda$30(this.f$0);
                }
            }, 1200L);
        } else {
            getViewModel().logCustomMagicBLEEvent("Advertising failed to start");
            if (getViewModel().getTurnOnCounter() <= getRemoteConfig().getDclMbleRetryMaxAmount()) {
                handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        MBleLandingFragment.onStartAdvertisingEvent$lambda$31(this.f$0);
                    }
                }, getRemoteConfig().getDclMbleRetryDelayTime());
            } else {
                handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        MBleLandingFragment.onStartAdvertisingEvent$lambda$32(this.f$0);
                    }
                }, 1200L);
            }
        }
        getRemoteConfig().setMbleDidCallTurnOnByCTA(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStartAdvertisingEvent$lambda$30(MBleLandingFragment mBleLandingFragment) {
        if (mBleLandingFragment.isAdded()) {
            mBleLandingFragment.requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStartAdvertisingEvent$lambda$31(MBleLandingFragment mBleLandingFragment) {
        mBleLandingFragment.getViewModel().turnOnMble();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStartAdvertisingEvent$lambda$32(MBleLandingFragment mBleLandingFragment) {
        if (mBleLandingFragment.isAdded()) {
            mBleLandingFragment.requireActivity().finish();
        }
    }

    private final void retryHandleMBleScreenState(MBlePageScreenState screenState) {
        handleMBleScreenState(screenState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestBluetooth$lambda$33(MBleLandingFragment mBleLandingFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            mBleLandingFragment.getViewModel().logUserAcceptedPermissions();
            mBleLandingFragment.getViewModel().logPermissionEvent(true);
            mBleLandingFragment.getViewModel().onActionEvent();
        } else {
            mBleLandingFragment.getViewModel().logUserRejectedPermissions();
            mBleLandingFragment.getViewModel().logPermissionEvent(false);
            mBleLandingFragment.getViewModel().logCustomMagicBLEEvent("canUseMagicBLE false, user did not accept BLE flow");
            mBleLandingFragment.requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestMultiplePermissions$lambda$35(MBleLandingFragment mBleLandingFragment, Map map) {
        boolean zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(mBleLandingFragment.requireActivity(), "android.permission.BLUETOOTH_SCAN");
        boolean zShouldShowRequestPermissionRationale2 = ActivityCompat.shouldShowRequestPermissionRationale(mBleLandingFragment.requireActivity(), "android.permission.BLUETOOTH_CONNECT");
        Set setEntrySet = map.entrySet();
        if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    if (!zShouldShowRequestPermissionRationale && !zShouldShowRequestPermissionRationale2) {
                        mBleLandingFragment.getViewModel().logUserRejectedPermissions();
                        mBleLandingFragment.getViewModel().logPermissionEvent(false);
                        mBleLandingFragment.getViewModel().logCustomMagicBLEEvent("canUseMagicBLE false, user did not accept BLE flow");
                        mBleLandingFragment.requireActivity().finish();
                        return;
                    }
                    mBleLandingFragment.getViewModel().logUserRejectedPermissions();
                    mBleLandingFragment.getViewModel().logPermissionEvent(false);
                    mBleLandingFragment.getViewModel().logCustomMagicBLEEvent("canUseMagicBLE false, user did not accept BLE flow");
                    mBleLandingFragment.requireActivity().finish();
                    return;
                }
            }
        }
        mBleLandingFragment.getViewModel().logUserAcceptedPermissions();
        mBleLandingFragment.getViewModel().logPermissionEvent(true);
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            mBleLandingFragment.requestBluetooth.launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } else {
            mBleLandingFragment.getViewModel().onActionEvent();
        }
    }

    /* JADX INFO: compiled from: MBleLandingFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\f\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "CLOSE_BUTTON", "", "PERMISSION_BLUETOOTH_SCAN", "PERMISSION_BLUETOOTH_ADVERTISE", "PERMISSION_BLUETOOTH_CONNECT", "getAllBluetoothPermissions", "", "DISMISS_DELAY_MILLIS", "", "DISMISS_DELAY_ON_ERROR_MILLIS", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MBleLandingFragment newInstance() {
            return new MBleLandingFragment();
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry.Builder builderWithContainerId = new FragmentNavigationEntry.Builder(MagicBandGuideFragment.INSTANCE.newInstance()).withContainerId(com.go.disney.disneycruise.R$id.fragment_container);
            int i = R$anim.pull_up_from_bottom;
            int i2 = R$anim.pull_down_to_bottom;
            NavigationEntry<Fragment> navigationEntryBuild2 = builderWithContainerId.withAnimations(new NavigationEntry.CustomAnimations(i, i2, i, i2)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }

        @JvmStatic
        public final List<String> getAllBluetoothPermissions() {
            return CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT"});
        }
    }
}
