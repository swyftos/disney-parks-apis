package com.disney.cruise.disneycruise.activities;

import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.p001activity.OnBackPressedCallback;
import androidx.p001activity.OnBackPressedDispatcher;
import androidx.p001activity.result.ActivityResultRegistry;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.activities.result.PrepareLaunchListener;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuDetailsFragment;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.feature.more.view.MoreScreenFragment;
import com.disney.cruise.disneycruise.fragments.DashboardAuthenticatedFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment;
import com.disney.cruise.disneycruise.fragments.FinderFragment;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragment;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.utils.MenuIndexUtils;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.cruise.disneycruise.viewmodels.ChatViewModel;
import com.disney.cruise.disneycruise.viewmodels.ChatViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.viewstate.OnBoardFoundationViewState;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$menu;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.actionsheet.ActionItemListener;
import com.go.disney.disneycruise.actionsheet.ActionSheetFragment;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ActionItemData;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.dcl_vga.manager.VirtualAssistantManager;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.observer.ActivityResultObserver;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.listeners.AuthTokenListener;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import com.go.disney.flutter.view.DclFlutterContextualDashboardFragment;
import com.go.disney.flutter.view.DclFlutterFinderSearchFragment;
import com.go.disney.flutter.workers.WarmUpWorker;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.flutter.embedding.engine.FlutterEngineCache;
import java.io.InvalidClassException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DclFoundationParentActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 ß\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0002ß\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\fJ9\u0010,\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001d2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u0010\fJ\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u0010\fJ\u000f\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u0010\fJ\u0019\u00108\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b=\u0010\u001cJ\u000f\u0010>\u001a\u00020\u001dH\u0014¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u00020\u000f2\b\u0010D\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000fH\u0014¢\u0006\u0004\bG\u0010\fJ'\u0010L\u001a\u00020\u000f2\b\u0010I\u001a\u0004\u0018\u00010H2\f\u0010K\u001a\b\u0012\u0002\b\u0003\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000fH\u0016¢\u0006\u0004\bN\u0010\fJ\u000f\u0010O\u001a\u00020\u000fH\u0016¢\u0006\u0004\bO\u0010\fJ\u0019\u0010R\u001a\u00020\u000f2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\rH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u000fH\u0016¢\u0006\u0004\bV\u0010\fJO\u0010^\u001a\u00020\u000f2\b\u0010W\u001a\u0004\u0018\u00010H2\u0006\u0010X\u001a\u00020\r2\u000e\u0010Z\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010Y2\b\u0010[\u001a\u0004\u0018\u00010H2\b\u0010\\\u001a\u0004\u0018\u00010H2\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u000fH\u0016¢\u0006\u0004\b`\u0010\fJ\u001f\u0010c\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\u001d2\u0006\u0010b\u001a\u00020'H\u0016¢\u0006\u0004\bc\u0010dJ!\u0010g\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020H2\b\u0010f\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\bg\u0010hJ)\u0010k\u001a\u00020\u000f2\u0006\u0010i\u001a\u00020\u001d2\u0006\u0010j\u001a\u00020\u001d2\b\u0010Q\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u000f2\u0006\u0010q\u001a\u00020PH\u0016¢\u0006\u0004\br\u0010SJ\u0017\u0010u\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\rH\u0016¢\u0006\u0004\bw\u0010UJ\u0017\u0010z\u001a\u00020\u000f2\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b|\u0010\fJ\u0017\u0010~\u001a\u00020\u000f2\u0006\u0010}\u001a\u00020\rH\u0016¢\u0006\u0004\b~\u0010\u0011J?\u0010\u0083\u0001\u001a\u00020\u000f2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u007f2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u007f2\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u007fH\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J!\u0010\u0086\u0001\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H\u0018\u00010\u0085\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020HH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008a\u0001\u0010\fJ\u0011\u0010\u008b\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008b\u0001\u0010\fR*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R!\u0010¡\u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010£\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010¦\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¬\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010¯\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001a\u0010²\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0019\u0010´\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010·\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010º\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¼\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010µ\u0001R\u001a\u0010¾\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Á\u0001R\u001b\u0010Ã\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Á\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Á\u0001R\u001c\u0010Æ\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001a\u0010Ì\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001a\u0010Ï\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Á\u0001R\u0019\u0010Ø\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010µ\u0001R\u001a\u0010Ú\u0001\u001a\u00030Ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001a\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001¨\u0006à\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/DclFoundationParentActivity;", "Lcom/disney/cruise/disneycruise/activities/BaseActivity;", "Lcom/disney/cruise/disneycruise/activities/BackgroundForegroundEventsActivity;", "Lcom/disney/cruise/disneycruise/fragments/FinderDetailsOverviewFragment$onInteractionDiningMenuListener;", "Lcom/disney/cruise/disneycruise/activities/OnMinorDeactivatedListener;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/HowDoesItWorkFragment$OnHowDoesItWorkListener;", "Lcom/go/disney/disneycruise/actionsheet/ActionItemListener;", "Lcom/disney/cruise/disneycruise/activities/result/PrepareLaunchListener;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", "Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment$ContextDelegate;", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$FinderContextDelegate;", "<init>", "()V", "", "showAddPlansTab", "", "setupTabBarState", "(Z)V", "Landroid/view/MenuItem;", "menuItem", "onMenuItemReceived", "(Landroid/view/MenuItem;)V", "verifyIntentExtras", "verifyFlutterEngines", "executeChatWorker", "Landroid/os/Bundle;", InAppMessageBase.EXTRAS, "selectTab", "(Landroid/os/Bundle;)V", "", "tabId", "navButtonTapped", "onTabItemTapped", "(IZ)V", "openDashboardFragment", "openExploreFragment", "openFinderSearchFlutterFragment", "previousTabId", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lkotlin/collections/ArrayList;", "actionItems", "Lcom/go/disney/disneycruise/common/model/Analytics;", "closeButtonAnalytics", "openAddPlansFragment", "(ILjava/util/ArrayList;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "openMyPlansFragment", "openMoreFragment", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "openLinkReservationFragment", "(Lcom/go/disney/disneycruise/app/navigation/TabValue;)V", "validateIfThereIsSavedData", "checkPushNotificationsTapped", "handleBackPressed", "Landroidx/fragment/app/Fragment;", "fragment", "enableVacationPlanningAccessibility", "(Landroidx/fragment/app/Fragment;)V", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "savedInstanceState", "onCreate", "getMenuResId", "()I", "Lcom/disney/cruise/disneycruise/viewmodels/ChatViewModel;", "getChatViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/ChatViewModel;", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "", "id", "Lcom/disney/wdpro/aligator/NavigationEntry;", "entry", WebConstants.HYBRID_PLUGIN_CMD_NAVIGATE, "(Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "onForegrounded", "onBackgrounded", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", "data", "onRefresh", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;)V", "onDeepLinkShouldRefresh", "()Z", "onMinorDeactivated", "scheduleId", "isRoomService", "", OnBoardMetricsAnalyticsConstants.MENUS, "title", "mealPeriodType", "mealPeriod", "onDiningMenuCtaClicked", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onBookingFlowCompleted", "position", "actionItem", "onActionItemSelected", "(ILcom/go/disney/disneycruise/actionsheet/model/ActionItem;)V", "trackAction", "analyticsData", "trackActionSheetAnalytics", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "requestCode", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "createLaunch", "(Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;)V", "deepLinkData", "validatePreDeepLink", "Landroid/net/Uri;", "url", "deeplinkWith", "(Landroid/net/Uri;)V", "isUserAuthenticated", "Lcom/go/disney/flutter/listeners/AuthTokenListener;", "authTokenListener", "getAuthToken", "(Lcom/go/disney/flutter/listeners/AuthTokenListener;)V", "onFlutterFragmentResume", "hidden", "onFlutterFragmentHiddenChanged", "Lkotlin/Function0;", "positiveAction", "negativeAction", "uiAction", "showMyPlansFavoriteAlertDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "getAnalyticsBaseContextData", "()Ljava/util/Map;", "openInBrowser", "(Ljava/lang/String;)V", "openExplorePage", "addOrShowFinderSearch", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "viewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "getViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "setViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;)V", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "onBoardFoundationActivityViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "notificationsSettings", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansAnalytics$delegate", "Lkotlin/Lazy;", "getMyPlansAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "vacationPlanningAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "Lcom/go/disney/disneycruise/onboard/analytics/HowDoesItWorkAnalytics;", "howDoesItWorkAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/HowDoesItWorkAnalytics;", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "commonsComponent", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "onBoardCommonsComponent", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "recreated", "Z", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "needRefreshAuthState", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver;", "activityResultObserver", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver;", AnalyticsConstants.CAMPAIGN_ID, "Ljava/lang/String;", "tab", "presentation", "source", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "finderFragment", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Landroidx/work/WorkManager;", "workManager", "Landroidx/work/WorkManager;", "Landroidx/work/OneTimeWorkRequest;", "warmWorker", "Landroidx/work/OneTimeWorkRequest;", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "contextualDashboardPreferences", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "virtualAssistantManager", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "shipName", "isVGAOpeningExternalDeeplink", "Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "contextualDashboardFragment", "Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "Landroidx/activity/OnBackPressedCallback;", "backCallback", "Landroidx/activity/OnBackPressedCallback;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDclFoundationParentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFoundationParentActivity.kt\ncom/disney/cruise/disneycruise/activities/DclFoundationParentActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,784:1\n1#2:785\n*E\n"})
public class DclFoundationParentActivity extends BaseActivity implements BackgroundForegroundEventsActivity, FinderDetailsOverviewFragment.onInteractionDiningMenuListener, OnMinorDeactivatedListener, HowDoesItWorkFragment.OnHowDoesItWorkListener, ActionItemListener, PrepareLaunchListener, DclFlutterBaseFragment.DclFlutterFragmentListener, DclFlutterFinderSearchFragment.ContextDelegate, FinderFragment.FinderContextDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isChatbotDeeplinkPressed;
    private ActivityResultObserver activityResultObserver;
    private OnBackPressedCallback backCallback;
    private String cmp;
    private DclCommonsComponent commonsComponent;
    private DclFlutterContextualDashboardFragment contextualDashboardFragment;
    private ContextualDashboardPreferences contextualDashboardPreferences;
    private DclDataStorage dclDataStorage;
    private FinderFragment finderFragment;
    private GtmConfig gtmConfig;
    private HowDoesItWorkAnalytics howDoesItWorkAnalytics;
    private boolean isVGAOpeningExternalDeeplink;

    /* JADX INFO: renamed from: myPlansAnalytics$delegate, reason: from kotlin metadata */
    private final Lazy myPlansAnalytics = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DclFoundationParentActivity.myPlansAnalytics_delegate$lambda$0(this.f$0);
        }
    });
    private boolean needRefreshAuthState;
    private NetworkConnectionHelper networkConnectionHelper;
    private NotificationsSettings notificationsSettings;
    private DclOnBoardCommonsComponent onBoardCommonsComponent;
    private OnBoardDclRouter onBoardDclRouter;
    private OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel;
    private OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private String presentation;
    private boolean recreated;
    private String shipName;
    private ShipNetworkViewModel shipNetworkViewModel;
    private String source;
    private String tab;
    private VacationPlanningAnalytics vacationPlanningAnalytics;

    @Inject
    public OnBoardFoundationActivityViewModelFactory viewModelFactory;
    private VirtualAssistantManager virtualAssistantManager;
    private OneTimeWorkRequest warmWorker;
    private WorkManager workManager;

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, TabValue tabValue, String str, String str2) {
        return INSTANCE.getNavigationEntry(context, tabValue, str, str2);
    }

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, String str) {
        return INSTANCE.getNavigationEntry(context, str);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public boolean onDeepLinkShouldRefresh() {
        return true;
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void onFlutterFragmentHiddenChanged(boolean hidden) {
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void onFlutterFragmentResume() {
    }

    public final OnBoardFoundationActivityViewModelFactory getViewModelFactory() {
        OnBoardFoundationActivityViewModelFactory onBoardFoundationActivityViewModelFactory = this.viewModelFactory;
        if (onBoardFoundationActivityViewModelFactory != null) {
            return onBoardFoundationActivityViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    private final MyPlansAnalytics getMyPlansAnalytics() {
        return (MyPlansAnalytics) this.myPlansAnalytics.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MyPlansAnalytics myPlansAnalytics_delegate$lambda$0(DclFoundationParentActivity dclFoundationParentActivity) {
        Application application = dclFoundationParentActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = ((DclApplication) application).getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        return new MyPlansAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
    }

    @Override // com.disney.cruise.disneycruise.activities.BaseActivity, com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.backCallback = new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity.onCreate.1
            {
                super(true);
            }

            @Override // androidx.p001activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                DclFoundationParentActivity.this.handleBackPressed();
            }
        };
        OnBackPressedDispatcher onBackPressedDispatcher = getDispatcher();
        OnBackPressedCallback onBackPressedCallback = this.backCallback;
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = null;
        if (onBackPressedCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback = null;
        }
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        setNavigationListener(((DclAppComponentProvider) application).getDclAppComponent().getNavigationListener());
        setNavigator(new Navigator(this, savedInstanceState, R$id.container, getNavigationListener()));
        this.workManager = WorkManager.getInstance(getApplicationContext());
        this.warmWorker = new OneTimeWorkRequest.Builder(WarmUpWorker.class).build();
        this.contextualDashboardPreferences = DclApplication.getInstance().provideFlutterComponent().providesContextualDashboardPreference();
        ActivityResultRegistry activityResultRegistry = getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "<get-activityResultRegistry>(...)");
        this.activityResultObserver = new ActivityResultObserver(activityResultRegistry);
        Lifecycle lifecycle = getLifecycle();
        ActivityResultObserver activityResultObserver = this.activityResultObserver;
        if (activityResultObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityResultObserver");
            activityResultObserver = null;
        }
        lifecycle.addObserver(activityResultObserver);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.commonsComponent = ((DclCommonsComponentProvider) application2).getDclCommonsComponent();
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.onBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application3).getDclOnBoardCommonsComponent();
        Application application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application4).getDclOnBoardAuthenticationComponent().inject(this);
        this.shipNetworkViewModel = ShipNetworkViewModel.INSTANCE.getInstance(this);
        this.onBoardFoundationActivityViewModel = (OnBoardFoundationActivityViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(OnBoardFoundationActivityViewModel.class);
        Application application5 = getApplication();
        Intrinsics.checkNotNull(application5, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        this.notificationsSettings = ((DclApplication) application5).getDclOnBoardCommonsComponent().provideNotificationsSettings();
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent = null;
        }
        this.vacationPlanningAnalytics = new VacationPlanningAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent2 = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent2 = null;
        }
        this.howDoesItWorkAnalytics = new HowDoesItWorkAnalytics(dclOnBoardCommonsComponent2.provideDclOnBoardAnalyticsHelper());
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent3 = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent3 = null;
        }
        this.onBoardDclRouter = dclOnBoardCommonsComponent3.provideOnBoardDclRouter();
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent4 = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent4 = null;
        }
        this.onBoardMetricsAnalyticsHelper = dclOnBoardCommonsComponent4.provideOnBoardMetricsAnalyticsHelper();
        DclCommonsComponent dclCommonsComponent = this.commonsComponent;
        if (dclCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
            dclCommonsComponent = null;
        }
        this.dclDataStorage = dclCommonsComponent.provideDclDataStorage();
        DclCommonsComponent dclCommonsComponent2 = this.commonsComponent;
        if (dclCommonsComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
            dclCommonsComponent2 = null;
        }
        this.networkConnectionHelper = dclCommonsComponent2.provideNetworkConnectionHelper();
        DclCommonsComponent dclCommonsComponent3 = this.commonsComponent;
        if (dclCommonsComponent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonsComponent");
            dclCommonsComponent3 = null;
        }
        this.gtmConfig = dclCommonsComponent3.provideGtmConfig();
        Application application6 = getApplication();
        Intrinsics.checkNotNull(application6, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        this.virtualAssistantManager = ((DclApplication) application6).provideVirtualAssistantComponent().provideVirtualAssistantManager();
        this.recreated = savedInstanceState != null;
        getViewModel().getCurrentItem().observe(this, new AnonymousClass2());
        verifyFlutterEngines();
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel2 = null;
        }
        onBoardFoundationActivityViewModel2.getGuestDeactivatedLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DclFoundationParentActivity.onCreate$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel3 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel3 = null;
        }
        onBoardFoundationActivityViewModel3.getOnBoardFoundationState().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DclFoundationParentActivity.onCreate$lambda$3(this.f$0, (OnBoardFoundationViewState) obj);
            }
        });
        setBottomBarItemsAccessibility();
        verifyIntentExtras();
        checkPushNotificationsTapped();
        validateIfThereIsSavedData();
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel4 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
        } else {
            onBoardFoundationActivityViewModel = onBoardFoundationActivityViewModel4;
        }
        onBoardFoundationActivityViewModel.isRegisteredDevice().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DclFoundationParentActivity.onCreate$lambda$4(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 implements Observer, FunctionAdapter {
        AnonymousClass2() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, DclFoundationParentActivity.this, DclFoundationParentActivity.class, "onMenuItemReceived", "onMenuItemReceived(Landroid/view/MenuItem;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final void onChanged(MenuItem menuItem) {
            DclFoundationParentActivity.this.onMenuItemReceived(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(DclFoundationParentActivity dclFoundationParentActivity, boolean z) {
        if (z) {
            DeactivatedMinorDialog.show(dclFoundationParentActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(DclFoundationParentActivity dclFoundationParentActivity, OnBoardFoundationViewState onBoardFoundationViewState) {
        if (onBoardFoundationViewState != null) {
            if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.TabBarState) {
                dclFoundationParentActivity.setupTabBarState(((OnBoardFoundationViewState.TabBarState) onBoardFoundationViewState).getShowAddPlansTab());
                return;
            }
            if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.DashboardTabState) {
                dclFoundationParentActivity.openDashboardFragment();
                return;
            }
            if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.ExploreTabState) {
                dclFoundationParentActivity.openExploreFragment();
                return;
            }
            if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.AddPlansTabState) {
                OnBoardFoundationViewState.AddPlansTabState addPlansTabState = (OnBoardFoundationViewState.AddPlansTabState) onBoardFoundationViewState;
                dclFoundationParentActivity.openAddPlansFragment(addPlansTabState.getPreviousTabId(), addPlansTabState.getActionItems(), addPlansTabState.getCloseButtonAnalytics());
            } else if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.MyPlansTabState) {
                dclFoundationParentActivity.openMyPlansFragment();
            } else if (onBoardFoundationViewState instanceof OnBoardFoundationViewState.MoreTabState) {
                dclFoundationParentActivity.openMoreFragment();
            } else {
                if (!(onBoardFoundationViewState instanceof OnBoardFoundationViewState.LinkReservation)) {
                    throw new NoWhenBranchMatchedException();
                }
                dclFoundationParentActivity.openLinkReservationFragment(((OnBoardFoundationViewState.LinkReservation) onBoardFoundationViewState).getTabValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(DclFoundationParentActivity dclFoundationParentActivity, boolean z) {
        if (z) {
            VirtualAssistantManager virtualAssistantManager = dclFoundationParentActivity.virtualAssistantManager;
            if (virtualAssistantManager != null) {
                virtualAssistantManager.startAgent(dclFoundationParentActivity.shipName);
                return;
            }
            return;
        }
        String string = dclFoundationParentActivity.getResources().getString(R$string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = dclFoundationParentActivity.getResources().getString(R$string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dclFoundationParentActivity.showServiceErrorBanner(string, string2);
    }

    private final void setupTabBarState(boolean showAddPlansTab) {
        getBottomBar().getMenu().findItem(R$id.add_plans_menu).setVisible(showAddPlansTab);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected int getMenuResId() {
        return R$menu.dcl_onboard_bottom_menu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMenuItemReceived(MenuItem menuItem) {
        if (menuItem != null && !this.recreated) {
            onTabItemTapped(menuItem.getItemId(), getNavButtonTapped());
        } else {
            this.recreated = false;
        }
    }

    private final void verifyIntentExtras() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            try {
                if (extras.get("plan_to_focus") != null) {
                    verifyFlutterEngines();
                    selectTabById(TabValue.MY_PLANS, false);
                } else if (extras.get("tab_focus") != null) {
                    this.cmp = extras.getString(AnalyticsConstants.CAMPAIGN_ID);
                    this.presentation = extras.getString("presentation");
                    selectTab(extras);
                } else if (extras.get("chatId") != null) {
                    verifyFlutterEngines();
                    Intent intent = new Intent(this, (Class<?>) ChatInboxActivity.class);
                    intent.putExtras(extras);
                    startActivity(intent);
                    int i = R$anim.do_nothing;
                    overridePendingTransition(i, i);
                } else {
                    selectTabById(TabValue.DASHBOARD, false);
                }
            } catch (InvalidClassException e) {
                OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = this.onBoardMetricsAnalyticsHelper;
                if (onBoardMetricsAnalyticsHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                    onBoardMetricsAnalyticsHelper = null;
                }
                onBoardMetricsAnalyticsHelper.recordHandledException(e);
                selectTabById(TabValue.DASHBOARD, false);
            }
        }
    }

    private final void verifyFlutterEngines() {
        if (FlutterEngineCache.getInstance().get("DclEngine") == null) {
            ContextualDashboardPreferences contextualDashboardPreferences = this.contextualDashboardPreferences;
            OneTimeWorkRequest oneTimeWorkRequest = null;
            if (contextualDashboardPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contextualDashboardPreferences");
                contextualDashboardPreferences = null;
            }
            contextualDashboardPreferences.setIsPendingV2(true);
            WorkManager workManager = this.workManager;
            if (workManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workManager");
                workManager = null;
            }
            OneTimeWorkRequest oneTimeWorkRequest2 = this.warmWorker;
            if (oneTimeWorkRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
            } else {
                oneTimeWorkRequest = oneTimeWorkRequest2;
            }
            workManager.enqueue(oneTimeWorkRequest);
        }
    }

    public final ChatViewModel getChatViewModel() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ChatComponent chatComponent = ((ChatComponentProvider) application).getChatComponent();
        ChatMessageRepository chatMessageRepositoryProvideChatMessageRepository = chatComponent.provideChatMessageRepository();
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = this.onBoardCommonsComponent;
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent2 = null;
        if (dclOnBoardCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent = null;
        }
        GuestData guestDataProvideGuestData = dclOnBoardCommonsComponent.provideGuestData();
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent3 = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
        } else {
            dclOnBoardCommonsComponent2 = dclOnBoardCommonsComponent3;
        }
        return (ChatViewModel) ViewModelProviders.of(this, new ChatViewModelFactory(chatMessageRepositoryProvideChatMessageRepository, guestDataProvideGuestData, dclOnBoardCommonsComponent2.provideRefreshSchedulerLiveData(), chatComponent.provideChatManager())).get(ChatViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent newIntent) {
        super.onNewIntent(newIntent);
        setIntent(newIntent);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            try {
                if (extras.get("plan_to_focus") != null) {
                    verifyFlutterEngines();
                    executeChatWorker();
                    selectTabById(TabValue.MY_PLANS, false);
                    openMyPlansFragment();
                    this = Unit.INSTANCE;
                } else if (extras.get("tab_focus") != null) {
                    selectTab(extras);
                    this = Unit.INSTANCE;
                } else if (extras.get("chatId") != null) {
                    verifyFlutterEngines();
                    Intent intent = new Intent(this, (Class<?>) ChatInboxActivity.class);
                    intent.putExtras(extras);
                    startActivity(intent);
                    int i = R$anim.do_nothing;
                    overridePendingTransition(i, i);
                    this = Unit.INSTANCE;
                } else {
                    DLog.d("No extra value to navigate", new Object[0]);
                    this = this;
                }
            } catch (InvalidClassException e) {
                OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = this.onBoardMetricsAnalyticsHelper;
                if (onBoardMetricsAnalyticsHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                    onBoardMetricsAnalyticsHelper = null;
                }
                onBoardMetricsAnalyticsHelper.recordHandledException(e);
                this.selectTabById(TabValue.DASHBOARD, false);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void executeChatWorker() {
        if (getGuestData().isAuthenticated()) {
            WorkManager workManager = this.workManager;
            if (workManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workManager");
                workManager = null;
            }
            workManager.enqueue(OneTimeWorkRequest.INSTANCE.from(ChatWorker.class));
        }
    }

    private final void selectTab(Bundle extras) {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel;
        TabValue tabValue;
        TabValue[] tabValueArrValues = TabValue.values();
        int length = tabValueArrValues.length;
        int i = 0;
        while (true) {
            onBoardFoundationActivityViewModel = null;
            if (i >= length) {
                tabValue = null;
                break;
            }
            tabValue = tabValueArrValues[i];
            if (Intrinsics.areEqual(tabValue.name(), extras.get("tab_focus"))) {
                break;
            } else {
                i++;
            }
        }
        if (tabValue != null) {
            selectTabById(tabValue, false);
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            } else {
                onBoardFoundationActivityViewModel = onBoardFoundationActivityViewModel2;
            }
            onBoardFoundationActivityViewModel.onTabItemTapped(tabValue.getTabId(), false);
        }
    }

    private final void onTabItemTapped(int tabId, boolean navButtonTapped) {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        onBoardFoundationActivityViewModel.onTabItemTapped(tabId, navButtonTapped);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    private final void openDashboardFragment() {
        GtmConfig gtmConfig;
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        DclFlutterContextualDashboardFragment dclFlutterContextualDashboardFragment = null;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        if (onBoardFoundationActivityViewModel.isContextualDashboard()) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                onBoardFoundationActivityViewModel2 = null;
            }
            if (!onBoardFoundationActivityViewModel2.isGuestAuthenticated()) {
                gtmConfig = this.gtmConfig;
                if (gtmConfig != null) {
                }
                DashboardAuthenticatedFragment dashboardAuthenticatedFragmentNewInstance = DashboardAuthenticatedFragment.newInstance(true);
                Intrinsics.checkNotNullExpressionValue(dashboardAuthenticatedFragmentNewInstance, "newInstance(...)");
                addFragment(dashboardAuthenticatedFragmentNewInstance);
                return;
            }
        } else {
            gtmConfig = this.gtmConfig;
            if (gtmConfig != null || !gtmConfig.isContextualDashboardToggleOverride()) {
                DashboardAuthenticatedFragment dashboardAuthenticatedFragmentNewInstance2 = DashboardAuthenticatedFragment.newInstance(true);
                Intrinsics.checkNotNullExpressionValue(dashboardAuthenticatedFragmentNewInstance2, "newInstance(...)");
                addFragment(dashboardAuthenticatedFragmentNewInstance2);
                return;
            }
        }
        if (this.contextualDashboardFragment == null) {
            this.contextualDashboardFragment = DclFlutterContextualDashboardFragment.INSTANCE.newInstance(EngineType.CONTEXTUALDASHBOARD, "dcl-contextual-dashboard");
        }
        DclFlutterContextualDashboardFragment dclFlutterContextualDashboardFragment2 = this.contextualDashboardFragment;
        if (dclFlutterContextualDashboardFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextualDashboardFragment");
        } else {
            dclFlutterContextualDashboardFragment = dclFlutterContextualDashboardFragment2;
        }
        addFragment(dclFlutterContextualDashboardFragment);
    }

    private final void openExploreFragment() {
        WorkManager workManager = this.workManager;
        if (workManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
            workManager = null;
        }
        OneTimeWorkRequest oneTimeWorkRequest = this.warmWorker;
        if (oneTimeWorkRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
            oneTimeWorkRequest = null;
        }
        workManager.enqueue(oneTimeWorkRequest);
        FinderFragment finderFragmentNewInstance = FinderFragment.INSTANCE.newInstance(this.cmp, Intrinsics.areEqual("stack", this.presentation), null);
        this.finderFragment = finderFragmentNewInstance;
        Intrinsics.checkNotNull(finderFragmentNewInstance);
        addFragment(finderFragmentNewInstance);
    }

    private final void openFinderSearchFlutterFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("finder_search_flutter_fragment");
        DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment = fragmentFindFragmentByTag instanceof DclFlutterFinderSearchFragment ? (DclFlutterFinderSearchFragment) fragmentFindFragmentByTag : null;
        fragmentTransactionBeginTransaction.setCustomAnimations(com.go.disney.disneycruise.R$anim.fade_in, com.disney.wdpro.support.R$anim.fade_out);
        if (dclFlutterFinderSearchFragment != null) {
            fragmentTransactionBeginTransaction.show(dclFlutterFinderSearchFragment);
        } else {
            fragmentTransactionBeginTransaction.add(R$id.fragment_container, DclFlutterFinderSearchFragment.INSTANCE.newInstance(EngineType.FINDERSEARCH), "finder_search_flutter_fragment");
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    private final void openAddPlansFragment(final int previousTabId, ArrayList<ActionItem> actionItems, Analytics closeButtonAnalytics) {
        new Handler().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                DclFoundationParentActivity.openAddPlansFragment$lambda$9(this.f$0, previousTabId);
            }
        });
        if (actionItems == null || actionItems.isEmpty()) {
            return;
        }
        ActionSheetFragment.Companion.newInstance$default(ActionSheetFragment.INSTANCE, actionItems, closeButtonAnalytics, 0, 4, null).showNow(getSupportFragmentManager(), "actionSheet");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAddPlansFragment$lambda$9(DclFoundationParentActivity dclFoundationParentActivity, int i) {
        MenuItem menuItemFindItem = dclFoundationParentActivity.getBottomBar().getMenu().findItem(i);
        if (menuItemFindItem != null) {
            menuItemFindItem.setChecked(true);
        }
    }

    private final void openMyPlansFragment() {
        MyPlansFragment myPlansFragmentNewInstance = MyPlansFragment.newInstance(getIntent().getExtras());
        String str = this.source;
        if (str != null && Intrinsics.areEqual(str, "vga")) {
            Intrinsics.checkNotNull(myPlansFragmentNewInstance);
            replaceFragment(myPlansFragmentNewInstance, true);
        } else {
            Intrinsics.checkNotNull(myPlansFragmentNewInstance);
            addFragment(myPlansFragmentNewInstance);
        }
    }

    private final void openMoreFragment() {
        addFragment(MoreScreenFragment.Companion.newInstance$default(MoreScreenFragment.INSTANCE, null, 1, null));
    }

    private final void openLinkReservationFragment(TabValue tabId) {
        addFragment(LinkYourReservationFragment.INSTANCE.newInstance(tabId));
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        WorkManager workManager = null;
        this.source = null;
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        onBoardFoundationActivityViewModel.onResume();
        if (this.needRefreshAuthState) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                onBoardFoundationActivityViewModel2 = null;
            }
            if (onBoardFoundationActivityViewModel2.isGuestAuthenticated()) {
                OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel3 = this.onBoardFoundationActivityViewModel;
                if (onBoardFoundationActivityViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                    onBoardFoundationActivityViewModel3 = null;
                }
                onBoardFoundationActivityViewModel3.onTabItemTapped(getBottomBar().getSelectedItemId(), false);
            }
            this.needRefreshAuthState = false;
        }
        if (isChatbotDeeplinkPressed || this.isVGAOpeningExternalDeeplink) {
            isChatbotDeeplinkPressed = false;
            this.isVGAOpeningExternalDeeplink = false;
            if (getGuestData().getCastawayId() != null) {
                OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel4 = this.onBoardFoundationActivityViewModel;
                if (onBoardFoundationActivityViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                    onBoardFoundationActivityViewModel4 = null;
                }
                onBoardFoundationActivityViewModel4.registerDevice();
            }
        }
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel5 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel5 = null;
        }
        if (!onBoardFoundationActivityViewModel5.isGuestAuthenticated() || getChatViewModel().isOFConnectionAvailable()) {
            return;
        }
        WorkManager workManager2 = this.workManager;
        if (workManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
        } else {
            workManager = workManager2;
        }
        workManager.enqueue(OneTimeWorkRequest.INSTANCE.from(ChatWorker.class));
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String id, NavigationEntry<?> entry) {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        this.needRefreshAuthState = !onBoardFoundationActivityViewModel.isGuestAuthenticated() && Intrinsics.areEqual("DeepLink", id);
        super.navigate(id, entry);
    }

    @Override // com.disney.cruise.disneycruise.activities.BackgroundForegroundEventsActivity
    public void onForegrounded() {
        ShipNetworkViewModel shipNetworkViewModel = this.shipNetworkViewModel;
        if (shipNetworkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
            shipNetworkViewModel = null;
        }
        shipNetworkViewModel.onForegrounded();
    }

    @Override // com.disney.cruise.disneycruise.activities.BackgroundForegroundEventsActivity
    public void onBackgrounded() {
        ShipNetworkViewModel shipNetworkViewModel = this.shipNetworkViewModel;
        if (shipNetworkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shipNetworkViewModel");
            shipNetworkViewModel = null;
        }
        shipNetworkViewModel.onBackgrounded();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onRefresh(DeepLinkData data) {
        Uri uri;
        String str;
        Uri uri2;
        super.onRefresh(data);
        if (data != null) {
            this.cmp = String.valueOf(data.getUri().getQueryParameter(AnalyticsConstants.CAMPAIGN_ID));
            this.presentation = String.valueOf(data.getUri().getQueryParameter("presentation"));
            this.tab = data.getUri().toString();
            this.source = String.valueOf(data.getUri().getQueryParameter("source"));
        }
        if (Intrinsics.areEqual(this.presentation, "stepToRight")) {
            if (data == null || (uri2 = data.getUri()) == null) {
                return;
            }
            deeplinkWith(uri2);
            return;
        }
        if (StringsKt.contains$default((CharSequence) String.valueOf(this.tab), (CharSequence) "myplans", false, 2, (Object) null)) {
            selectTabById(TabValue.MY_PLANS, false);
            return;
        }
        MenuItem value = getViewModel().getCurrentItem().getValue();
        if (value != null && value.getItemId() == TabValue.EXPLORE.getTabId()) {
            openExploreFragment();
            return;
        }
        if (StringsKt.contains$default((CharSequence) String.valueOf(data != null ? data.getUri() : null), (CharSequence) "chat-bot", false, 2, (Object) null)) {
            selectTabById(TabValue.DASHBOARD, false);
            return;
        }
        if (!Intrinsics.areEqual(this.source, "vga") && ((str = this.tab) == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "openExternalUrl", false, 2, (Object) null))) {
            selectTabById(TabValue.EXPLORE, false);
        } else {
            if (data == null || (uri = data.getUri()) == null) {
                return;
            }
            deeplinkWith(uri);
        }
    }

    @Override // com.disney.cruise.disneycruise.activities.OnMinorDeactivatedListener
    public void onMinorDeactivated() {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        onBoardFoundationActivityViewModel.onGuestDeactivated();
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).logOutGuest();
    }

    private final void validateIfThereIsSavedData() {
        Bundle extras = getIntent().getExtras();
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = null;
        NetworkConnectionHelper networkConnectionHelper = null;
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = null;
        if (extras != null && extras.getBoolean("foundation")) {
            if (AppStateManager.getInstance().calculateState() != AppVoyageState.IN_VOYAGE) {
                NetworkConnectionHelper networkConnectionHelper2 = this.networkConnectionHelper;
                if (networkConnectionHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("networkConnectionHelper");
                } else {
                    networkConnectionHelper = networkConnectionHelper2;
                }
                if (networkConnectionHelper.isConnectedToShipNetwork()) {
                    return;
                }
                finish();
                return;
            }
            return;
        }
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel3 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel3 = null;
        }
        if (onBoardFoundationActivityViewModel3.validateIfShouldShowPrePopulatedLogin()) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel4 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                onBoardFoundationActivityViewModel4 = null;
            }
            if (onBoardFoundationActivityViewModel4.hasBiometricOrDeviceCredentialsToAuth(this)) {
                DclDataStorage dclDataStorage = this.dclDataStorage;
                if (dclDataStorage == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dclDataStorage");
                    dclDataStorage = null;
                }
                dclDataStorage.firstTimeLinkYourStateroomOpen();
                startSecondLevelActivityForResult(new Intent(this, (Class<?>) AuthenticationActivity.class), 102);
            } else {
                startSecondLevelActivityForResult(new Intent(this, (Class<?>) AuthenticationActivity.class), 102);
            }
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel5 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            } else {
                onBoardFoundationActivityViewModel2 = onBoardFoundationActivityViewModel5;
            }
            onBoardFoundationActivityViewModel2.setPrePopulatedLoginShowed();
            return;
        }
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel6 = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
        } else {
            onBoardFoundationActivityViewModel = onBoardFoundationActivityViewModel6;
        }
        if (onBoardFoundationActivityViewModel.isGuestAuthenticated()) {
            return;
        }
        startSecondLevelActivityForResult(new Intent(this, (Class<?>) AuthenticationActivity.class), 102);
    }

    @Override // com.disney.cruise.disneycruise.fragments.FinderDetailsOverviewFragment.onInteractionDiningMenuListener
    public void onDiningMenuCtaClicked(String scheduleId, boolean isRoomService, List<String> menus, String title, String mealPeriodType, String mealPeriod) {
        Fragment fragmentNewInstance;
        Bundle bundle = new Bundle();
        bundle.putString("scheduleId", scheduleId);
        bundle.putBoolean("isRoomService", isRoomService);
        bundle.putStringArrayList("menuType", menus != null ? (ArrayList) CollectionsKt.toCollection(menus, new ArrayList()) : null);
        bundle.putString("mealPeriodType", mealPeriodType);
        bundle.putString("title", title);
        if (MenuIndexUtils.INSTANCE.shouldLoadMenuIndex(menus, mealPeriodType)) {
            bundle.putString("mealPeriodType", mealPeriodType);
            bundle.putBoolean("finder", true);
            bundle.putString("selectedDate", "");
            bundle.putString("day", "");
            bundle.putString("mealPeriod", mealPeriod);
            fragmentNewInstance = DiningMenuListFragment.INSTANCE.newInstance(bundle);
        } else {
            fragmentNewInstance = DiningMenuDetailsFragment.INSTANCE.newInstance(bundle);
        }
        replaceFragment(fragmentNewInstance);
    }

    private final void checkPushNotificationsTapped() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = null;
            try {
                if (extras.get("plan_to_focus") != null) {
                    Serializable serializable = extras.getSerializable("plan_to_focus");
                    if ((serializable instanceof Plan ? (Plan) serializable : null) != null) {
                        getMyPlansAnalytics().trackPushNotificationsTapped();
                    }
                }
            } catch (InvalidClassException e) {
                OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper2 = this.onBoardMetricsAnalyticsHelper;
                if (onBoardMetricsAnalyticsHelper2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                } else {
                    onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper2;
                }
                onBoardMetricsAnalyticsHelper.recordHandledException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPressed() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof HowDoesItWorkFragment) {
            HowDoesItWorkAnalytics howDoesItWorkAnalytics = this.howDoesItWorkAnalytics;
            if (howDoesItWorkAnalytics == null) {
                Intrinsics.throwUninitializedPropertyAccessException("howDoesItWorkAnalytics");
                howDoesItWorkAnalytics = null;
            }
            howDoesItWorkAnalytics.trackBackButtonAction();
        } else if (currentFragment instanceof VacationPlanningFragment) {
            VacationPlanningAnalytics vacationPlanningAnalytics = this.vacationPlanningAnalytics;
            if (vacationPlanningAnalytics == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vacationPlanningAnalytics");
                vacationPlanningAnalytics = null;
            }
            vacationPlanningAnalytics.trackBackButtonAction();
        }
        if (currentFragment instanceof DclFlutterFinderSearchFragment) {
            getSupportFragmentManager().popBackStack();
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getBoolean("foundation") && getSupportFragmentManager().getBackStackEntryCount() == 0) {
            finishAffinity();
            return;
        }
        OnBackPressedCallback onBackPressedCallback = this.backCallback;
        if (onBackPressedCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback = null;
        }
        onBackPressedCallback.setEnabled(false);
        getDispatcher().onBackPressed();
        OnBackPressedCallback onBackPressedCallback2 = this.backCallback;
        if (onBackPressedCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback2 = null;
        }
        onBackPressedCallback2.setEnabled(true);
        enableVacationPlanningAccessibility(getCurrentFragment());
        if ((currentFragment instanceof MyPlansFragment) && Intrinsics.areEqual(this.source, "vga")) {
            this.source = null;
            DclFoundationActivityType.selectTabById$default(this, getCurrentFragment() instanceof MoreScreenFragment ? TabValue.MORE : TabValue.DASHBOARD, false, 2, null);
        }
    }

    private final void enableVacationPlanningAccessibility(Fragment fragment) {
        if (fragment instanceof VacationPlanningFragment) {
            ((VacationPlanningFragment) fragment).enableAccessibility();
        }
    }

    private final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R$id.fragment_container);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment.OnHowDoesItWorkListener
    public void onBookingFlowCompleted() {
        handleBackPressed();
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof VacationPlanningFragment) {
            ((VacationPlanningFragment) currentFragment).onBookingCompleted();
        }
    }

    @Override // com.go.disney.disneycruise.actionsheet.ActionItemListener
    public void onActionItemSelected(int position, ActionItem actionItem) {
        String value;
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        HashMap map = new HashMap();
        map.put("bookablesTitles", Uri.encode(actionItem.getTitle()));
        ActionItemData<String> actionItemData = actionItem.getActionItemData();
        if (actionItemData == null || (value = actionItemData.getValue()) == null) {
            value = "";
        }
        map.put("dayOfVoyage", value);
        map.put("requestCode", "1");
        Navigator navigator = getNavigator();
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        if (onBoardDclRouter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardDclRouter");
            onBoardDclRouter = null;
        }
        Uri uri = Uri.parse(Utils.buildDeepLink(actionItem.getAction(), map));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navigator.navigateTo(onBoardDclRouter.getNavigationEntry(uri));
    }

    @Override // com.go.disney.disneycruise.actionsheet.ActionItemListener
    public void trackActionSheetAnalytics(String trackAction, Analytics analyticsData) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        getMyPlansAnalytics().trackAnalytics(analyticsData);
    }

    @Override // com.disney.cruise.disneycruise.activities.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 3) {
            getBottomBar().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DclFoundationParentActivity.onActivityResult$lambda$14(data, this);
                }
            });
        }
        if (resultCode == -1 && requestCode == 102) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = null;
            if (onBoardFoundationActivityViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                onBoardFoundationActivityViewModel = null;
            }
            onBoardFoundationActivityViewModel.onGuestAuthenticated();
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel3 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            } else {
                onBoardFoundationActivityViewModel2 = onBoardFoundationActivityViewModel3;
            }
            onBoardFoundationActivityViewModel2.onTabItemTapped(getCurrentMenuItem().getItemId(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$14(Intent intent, DclFoundationParentActivity dclFoundationParentActivity) {
        String stringExtra = intent != null ? intent.getStringExtra("errorTitle") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent != null ? intent.getStringExtra("errorMessage") : null;
        dclFoundationParentActivity.showServiceErrorBanner(stringExtra2 != null ? stringExtra2 : "", stringExtra);
    }

    @Override // com.disney.cruise.disneycruise.activities.result.PrepareLaunchListener
    public void createLaunch(ActivityResultObserver.IntentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ActivityResultObserver activityResultObserver = this.activityResultObserver;
        if (activityResultObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityResultObserver");
            activityResultObserver = null;
        }
        activityResultObserver.setObserver(listener);
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    public void validatePreDeepLink(DeepLinkData deepLinkData) {
        FinderFragment finderFragment;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        super.validatePreDeepLink(deepLinkData);
        String string = deepLinkData.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) "explore/daily_activities", false, 2, (Object) null) && (finderFragment = this.finderFragment) != null) {
            finderFragment.setCallTrackState(false);
        }
        String string2 = deepLinkData.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "chat-bot", false, 2, (Object) null)) {
            this.shipName = deepLinkData.getUri().getQueryParameter("shipName");
            this.isVGAOpeningExternalDeeplink = true;
        }
    }

    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/DclFoundationParentActivity$Companion;", "", "<init>", "()V", "LINK_RESERVATION_REQUEST", "", "BOOKABLE_CTA_REQUEST", "AUTO_LINK_RESERVATION_REQUEST", "LOAD_CHAT_FLAG", "", "ARGS_TAB_FOCUS", "DEEPLINK_FRAGMENT", "KEY_CMP", "KEY_PRESENTATION", "FROM_DEEP_LINK", "isChatbotDeeplinkPressed", "", "()Z", "setChatbotDeeplinkPressed", "(Z)V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "tabValue", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", AnalyticsConstants.CAMPAIGN_ID, "presentation", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isChatbotDeeplinkPressed() {
            return DclFoundationParentActivity.isChatbotDeeplinkPressed;
        }

        public final void setChatbotDeeplinkPressed(boolean z) {
            DclFoundationParentActivity.isChatbotDeeplinkPressed = z;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, TabValue tabValue, String cmp, String presentation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DclFoundationParentActivity.class);
            if (tabValue != null) {
                intent.putExtra("tab_focus", tabValue.name());
                intent.putExtra(AnalyticsConstants.CAMPAIGN_ID, cmp);
                intent.putExtra("from_deep_link", presentation);
                intent.putExtra("foundation", true);
            }
            IntentNavigationEntry.Builder builder = new IntentNavigationEntry.Builder(intent);
            if (Intrinsics.areEqual(presentation, "stepToRight")) {
                builder.clearTop().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left));
            }
            ?? Build2 = builder.build2();
            Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
            return Build2;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, String deeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intent intent = new Intent(context, (Class<?>) DclFoundationParentActivity.class);
            intent.putExtra("deeplink_fragment", deeplink);
            boolean z = false;
            if (!isChatbotDeeplinkPressed() && StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "chat-bot", false, 2, (Object) null)) {
                z = true;
            }
            setChatbotDeeplinkPressed(z);
            ?? Build2 = new IntentNavigationEntry.Builder(intent).build2();
            Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
            return Build2;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void deeplinkWith(Uri url) {
        Intrinsics.checkNotNullParameter(url, "url");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent = null;
        }
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        String host = url.getHost();
        if (host != null && StringsKt.contains$default((CharSequence) host, (CharSequence) "openExternalUrl", false, 2, (Object) null)) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(url, this, null), 3, null);
        } else {
            hideServiceErrorBanner();
            getNavigator().navigateTo(onBoardDclRouterProvideOnBoardDclRouter.getNavigationEntry(url));
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$deeplinkWith$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$deeplinkWith$1", f = "DclFoundationParentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $url;
        int label;
        final /* synthetic */ DclFoundationParentActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Uri uri, DclFoundationParentActivity dclFoundationParentActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = uri;
            this.this$0 = dclFoundationParentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.go.disney.disneycruise.athome.utils.Utils.openInBrowserDialog(this.$url.getQueryParameter("url"), this.this$0);
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public boolean isUserAuthenticated() {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        return onBoardFoundationActivityViewModel.isGuestAuthenticated();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void getAuthToken(AuthTokenListener authTokenListener) {
        Intrinsics.checkNotNullParameter(authTokenListener, "authTokenListener");
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        authTokenListener.onAuthTokenReady(onBoardFoundationActivityViewModel.getAuthenticationToken());
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1", f = "DclFoundationParentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $negativeAction;
        final /* synthetic */ Function0<Unit> $positiveAction;
        final /* synthetic */ Function0<Unit> $uiAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11471(Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Continuation<? super C11471> continuation) {
            super(2, continuation);
            this.$positiveAction = function0;
            this.$uiAction = function1;
            this.$negativeAction = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFoundationParentActivity.this.new C11471(this.$positiveAction, this.$uiAction, this.$negativeAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AlertDialog.Builder builder = new AlertDialog.Builder(DclFoundationParentActivity.this);
            builder.setTitle(com.disney.cruise.disneycruise.R$string.my_plans_dialog_remove_item_title);
            builder.setMessage(com.disney.cruise.disneycruise.R$string.my_plans_dialog_remove_message);
            builder.setCancelable(false);
            int i = com.disney.cruise.disneycruise.R$string.my_plans_dialog_confirmation_button;
            final DclFoundationParentActivity dclFoundationParentActivity = DclFoundationParentActivity.this;
            final Function0<Unit> function0 = this.$positiveAction;
            final Function0<Unit> function1 = this.$uiAction;
            builder.setPositiveButton(i, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    DclFoundationParentActivity.C11471.invokeSuspend$lambda$0(dclFoundationParentActivity, function0, function1, dialogInterface, i2);
                }
            });
            int i2 = com.disney.cruise.disneycruise.R$string.my_plans_dialog_cancel_button;
            final DclFoundationParentActivity dclFoundationParentActivity2 = DclFoundationParentActivity.this;
            final Function0<Unit> function2 = this.$negativeAction;
            final Function0<Unit> function3 = this.$uiAction;
            builder.setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    DclFoundationParentActivity.C11471.invokeSuspend$lambda$1(dclFoundationParentActivity2, function2, function3, dialogInterface, i3);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.show();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(DclFoundationParentActivity dclFoundationParentActivity, Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dclFoundationParentActivity), Dispatchers.getIO(), null, new DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$1$1(function0, function1, null), 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(DclFoundationParentActivity dclFoundationParentActivity, Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dclFoundationParentActivity), Dispatchers.getIO(), null, new DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$2$1(function0, function1, null), 2, null);
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void showMyPlansFavoriteAlertDialog(Function0<Unit> positiveAction, Function0<Unit> negativeAction, Function0<Unit> uiAction) {
        Intrinsics.checkNotNullParameter(positiveAction, "positiveAction");
        Intrinsics.checkNotNullParameter(negativeAction, "negativeAction");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C11471(positiveAction, uiAction, negativeAction, null), 3, null);
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public Map<String, String> getAnalyticsBaseContextData() {
        return getMyPlansAnalytics().getGlobalContextData();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$openInBrowser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$openInBrowser$1", f = "DclFoundationParentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ DclFoundationParentActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11461(String str, DclFoundationParentActivity dclFoundationParentActivity, Continuation<? super C11461> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = dclFoundationParentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11461(this.$url, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.go.disney.disneycruise.athome.utils.Utils.openInBrowserDialog(this.$url, this.this$0);
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment.DclFlutterFragmentListener
    public void openInBrowser(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C11461(url, this, null), 3, null);
    }

    @Override // com.go.disney.flutter.view.DclFlutterFinderSearchFragment.ContextDelegate
    public void openExplorePage() {
        FinderFragment finderFragment;
        if (isFinishing() || isDestroyed() || (finderFragment = this.finderFragment) == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().show(finderFragment).commitAllowingStateLoss();
    }

    @Override // com.disney.cruise.disneycruise.fragments.FinderFragment.FinderContextDelegate
    public void addOrShowFinderSearch() {
        openFinderSearchFlutterFragment();
    }
}
