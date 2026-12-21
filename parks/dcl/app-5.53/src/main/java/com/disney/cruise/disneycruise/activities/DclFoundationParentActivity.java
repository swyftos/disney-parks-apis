package com.disney.cruise.disneycruise.activities;

import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.braze.Constants;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.activities.photopass.PhotoPassDownloadsHostActivity;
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
import com.disney.cruise.disneycruise.fragments.MyAccountFragment;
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
import com.disney.id.android.Guest;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.photopassdownloads.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopassdownloads.domain.model.DownloadsScreenState;
import com.disney.wdpro.photopassdownloads.ui.progress.DownloadProgress;
import com.disney.wdpro.photopassdownloads.ui.progress.DownloadProgressCard;
import com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBar;
import com.disney.wdpro.photopassdownloads.ui.snackbar.SnackBarCard;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiMediaDownloadViewModel;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.actionsheet.ActionItemListener;
import com.go.disney.disneycruise.actionsheet.ActionSheetFragment;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ActionItemData;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.app.state.AppVoyageState;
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
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.observer.ActivityResultObserver;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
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
import io.flutter.embedding.engine.FlutterEngineCache;
import java.io.InvalidClassException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DclFoundationParentActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 ï\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0002ï\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\fJ\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\fJ9\u00101\u001a\u00020\r2\u0006\u0010*\u001a\u00020\"2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u0010\fJ\u000f\u00104\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u0010\fJ\u0017\u00106\u001a\u00020\r2\u0006\u0010#\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u0010\fJ\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010\fJ\u0019\u0010=\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0013H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bD\u0010!J\u000f\u0010E\u001a\u00020\"H\u0014¢\u0006\u0004\bE\u0010FJ\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010K\u001a\u00020JH\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\rH\u0014¢\u0006\u0004\bN\u0010\fJ'\u0010S\u001a\u00020\r2\b\u0010P\u001a\u0004\u0018\u00010O2\f\u0010R\u001a\b\u0012\u0002\b\u0003\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\rH\u0016¢\u0006\u0004\bU\u0010\fJ\u000f\u0010V\u001a\u00020\rH\u0016¢\u0006\u0004\bV\u0010\fJ\u0019\u0010Y\u001a\u00020\r2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0013H\u0016¢\u0006\u0004\b[\u0010BJ\u000f\u0010\\\u001a\u00020\rH\u0016¢\u0006\u0004\b\\\u0010\fJO\u0010d\u001a\u00020\r2\b\u0010]\u001a\u0004\u0018\u00010O2\u0006\u0010^\u001a\u00020\u00132\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010_2\b\u0010a\u001a\u0004\u0018\u00010O2\b\u0010b\u001a\u0004\u0018\u00010O2\b\u0010c\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\rH\u0016¢\u0006\u0004\bf\u0010\fJ\u001f\u0010i\u001a\u00020\r2\u0006\u0010g\u001a\u00020\"2\u0006\u0010h\u001a\u00020,H\u0016¢\u0006\u0004\bi\u0010jJ!\u0010m\u001a\u00020\r2\u0006\u0010k\u001a\u00020O2\b\u0010l\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\bm\u0010nJ)\u0010q\u001a\u00020\r2\u0006\u0010o\u001a\u00020\"2\u0006\u0010p\u001a\u00020\"2\b\u0010X\u001a\u0004\u0018\u00010JH\u0014¢\u0006\u0004\bq\u0010rJ\u0017\u0010u\u001a\u00020\r2\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020WH\u0016¢\u0006\u0004\bx\u0010ZJ\u0017\u0010{\u001a\u00020\r2\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\u0013H\u0016¢\u0006\u0004\b}\u0010BJ\u001a\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0082\u0001\u0010\fJ\u001a\u0010\u0084\u0001\u001a\u00020\r2\u0007\u0010\u0083\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0016JB\u0010\u0089\u0001\u001a\u00020\r2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0085\u00012\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0085\u00012\u000e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0085\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J!\u0010\u008c\u0001\u001a\u0011\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020O\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\r2\u0006\u0010z\u001a\u00020OH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0090\u0001\u0010\fJ\u0011\u0010\u0091\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\fR*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010 \u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R!\u0010§\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¬\u0001\u001a\u00030«\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001a\u0010¯\u0001\u001a\u00030®\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001a\u0010²\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010µ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010½\u0001\u001a\u00030¼\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001a\u0010À\u0001\u001a\u00030¿\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0019\u0010Â\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010»\u0001R\u001a\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ç\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ç\u0001R\u001b\u0010Ê\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ç\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010Õ\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001a\u0010Ø\u0001\u001a\u00030×\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Ç\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010»\u0001R\u001a\u0010à\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0019\u0010â\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010»\u0001R\u001a\u0010ä\u0001\u001a\u00030ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001a\u0010ç\u0001\u001a\u00030æ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001a\u0010ê\u0001\u001a\u00030é\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001a\u0010í\u0001\u001a\u00030ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001¨\u0006ð\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/DclFoundationParentActivity;", "Lcom/disney/cruise/disneycruise/activities/BaseActivity;", "Lcom/disney/cruise/disneycruise/activities/BackgroundForegroundEventsActivity;", "Lcom/disney/cruise/disneycruise/fragments/FinderDetailsOverviewFragment$onInteractionDiningMenuListener;", "Lcom/disney/cruise/disneycruise/activities/OnMinorDeactivatedListener;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/HowDoesItWorkFragment$OnHowDoesItWorkListener;", "Lcom/go/disney/disneycruise/actionsheet/ActionItemListener;", "Lcom/disney/cruise/disneycruise/activities/result/PrepareLaunchListener;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment$DclFlutterFragmentListener;", "Lcom/go/disney/flutter/view/DclFlutterFinderSearchFragment$ContextDelegate;", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment$FinderContextDelegate;", "<init>", "()V", "", "setupPhotoPassBulkDownloadsUi", "setupBulkDownloadObservers", "applyOnboardFoundationSystemBars", "applyFinderSearchStatusBar", "restoreExploreStatusBar", "", "showAddPlansTab", "setupTabBarState", "(Z)V", "Landroid/view/MenuItem;", "menuItem", "onMenuItemReceived", "(Landroid/view/MenuItem;)V", "verifyIntentExtras", "verifyFlutterEngines", "executeChatWorker", "Landroid/os/Bundle;", InAppMessageBase.EXTRAS, "selectTab", "(Landroid/os/Bundle;)V", "", "tabId", "navButtonTapped", "onTabItemTapped", "(IZ)V", "openDashboardFragment", "openExploreFragment", "openFinderSearchFlutterFragment", "previousTabId", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lkotlin/collections/ArrayList;", "actionItems", "Lcom/go/disney/disneycruise/common/model/Analytics;", "closeButtonAnalytics", "openAddPlansFragment", "(ILjava/util/ArrayList;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "openMyPlansFragment", "openMoreFragment", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "openLinkReservationFragment", "(Lcom/go/disney/disneycruise/app/navigation/TabValue;)V", "validateIfThereIsSavedData", "checkPushNotificationsTapped", "handleBackPressed", "Landroidx/fragment/app/Fragment;", "fragment", "enableVacationPlanningAccessibility", "(Landroidx/fragment/app/Fragment;)V", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "isMyAccountScreenVisible", "()Z", "savedInstanceState", "onCreate", "getMenuResId", "()I", "Lcom/disney/cruise/disneycruise/viewmodels/ChatViewModel;", "getChatViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/ChatViewModel;", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "", FeatureFlag.ID, "Lcom/disney/wdpro/aligator/NavigationEntry;", "entry", "navigate", "(Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "onForegrounded", "onBackgrounded", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;", Guest.DATA, "onRefresh", "(Lcom/go/disney/disneycruise/deeplink/config/DeepLinkData;)V", "onDeepLinkShouldRefresh", "onMinorDeactivated", "scheduleId", "isRoomService", "", "menus", "title", "mealPeriodType", "mealPeriod", "onDiningMenuCtaClicked", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onBookingFlowCompleted", "position", "actionItem", "onActionItemSelected", "(ILcom/go/disney/disneycruise/actionsheet/model/ActionItem;)V", "trackAction", "analyticsData", "trackActionSheetAnalytics", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "requestCode", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;", "listener", "createLaunch", "(Lcom/go/disney/disneycruise/observer/ActivityResultObserver$IntentListener;)V", "deepLinkData", "validatePreDeepLink", "Landroid/net/Uri;", Constants.BRAZE_WEBVIEW_URL_EXTRA, "deeplinkWith", "(Landroid/net/Uri;)V", "isUserAuthenticated", "Lcom/go/disney/flutter/listeners/AuthTokenListener;", "authTokenListener", "getAuthToken", "(Lcom/go/disney/flutter/listeners/AuthTokenListener;)V", "onFlutterFragmentResume", "hidden", "onFlutterFragmentHiddenChanged", "Lkotlin/Function0;", "positiveAction", "negativeAction", "uiAction", "showMyPlansFavoriteAlertDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "getAnalyticsBaseContextData", "()Ljava/util/Map;", "openInBrowser", "(Ljava/lang/String;)V", "openExplorePage", "addOrShowFinderSearch", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "viewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "getViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "setViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;)V", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "onBoardFoundationActivityViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "notificationsSettings", "Lcom/go/disney/disneycruise/onboard/settings/NotificationsSettings;", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansAnalytics$delegate", "Lkotlin/Lazy;", "getMyPlansAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "vacationPlanningAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/VacationPlanningAnalytics;", "Lcom/go/disney/disneycruise/onboard/analytics/HowDoesItWorkAnalytics;", "howDoesItWorkAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/HowDoesItWorkAnalytics;", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "commonsComponent", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "onBoardCommonsComponent", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponent;", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "recreated", "Z", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "needRefreshAuthState", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver;", "activityResultObserver", "Lcom/go/disney/disneycruise/observer/ActivityResultObserver;", "cmp", "Ljava/lang/String;", "tab", "presentation", "source", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "finderFragment", "Lcom/disney/cruise/disneycruise/fragments/FinderFragment;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Landroidx/work/WorkManager;", "workManager", "Landroidx/work/WorkManager;", "Landroidx/work/OneTimeWorkRequest;", "warmWorker", "Landroidx/work/OneTimeWorkRequest;", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "contextualDashboardPreferences", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "virtualAssistantManager", "Lcom/go/disney/disneycruise/dcl_vga/manager/VirtualAssistantManager;", "shipName", "isVGAOpeningExternalDeeplink", "Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "contextualDashboardFragment", "Lcom/go/disney/flutter/view/DclFlutterContextualDashboardFragment;", "wasFinderSearchVisible", "Landroidx/activity/OnBackPressedCallback;", "backCallback", "Landroidx/activity/OnBackPressedCallback;", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiMediaDownloadViewModel;", "mediaDownloadViewModel", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiMediaDownloadViewModel;", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "floatingProgressView", "Lcom/disney/wdpro/photopassdownloads/ui/progress/DownloadProgressCard;", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "snackBarCard", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDclFoundationParentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFoundationParentActivity.kt\ncom/disney/cruise/disneycruise/activities/DclFoundationParentActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,900:1\n1#2:901\n*E\n"})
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
    private DownloadProgressCard floatingProgressView;
    private GtmConfig gtmConfig;
    private HowDoesItWorkAnalytics howDoesItWorkAnalytics;
    private boolean isVGAOpeningExternalDeeplink;
    private DpiMediaDownloadViewModel mediaDownloadViewModel;

    /* JADX INFO: renamed from: myPlansAnalytics$delegate, reason: from kotlin metadata */
    private final Lazy myPlansAnalytics = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda5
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
    private SnackBarCard snackBarCard;
    private String source;
    private String tab;
    private VacationPlanningAnalytics vacationPlanningAnalytics;

    @Inject
    public OnBoardFoundationActivityViewModelFactory viewModelFactory;
    private VirtualAssistantManager virtualAssistantManager;
    private OneTimeWorkRequest warmWorker;
    private boolean wasFinderSearchVisible;
    private WorkManager workManager;

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, TabValue tabValue, String str, String str2) {
        return INSTANCE.getNavigationEntry(context, tabValue, str, str2);
    }

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, String str) {
        return INSTANCE.getNavigationEntry(context, str);
    }

    public boolean onDeepLinkShouldRefresh() {
        return true;
    }

    public void onFlutterFragmentHiddenChanged(boolean hidden) {
    }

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
    /* JADX WARN: Multi-variable type inference failed */
    public static final MyPlansAnalytics myPlansAnalytics_delegate$lambda$0(DclFoundationParentActivity dclFoundationParentActivity) {
        Application application = dclFoundationParentActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper = ((DclApplication) application).getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper, "provideDclOnBoardAnalyticsHelper(...)");
        return new MyPlansAnalytics(dclOnBoardAnalyticsHelperProvideDclOnBoardAnalyticsHelper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.activities.BaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.backCallback = new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                DclFoundationParentActivity.this.handleBackPressed();
            }
        };
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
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
        setNavigator(new Navigator((FragmentActivity) this, savedInstanceState, R.id.container, getNavigationListener()));
        this.workManager = WorkManager.getInstance(getApplicationContext());
        this.warmWorker = new OneTimeWorkRequest.Builder(WarmUpWorker.class).build();
        this.contextualDashboardPreferences = DclApplication.getInstance().provideFlutterComponent().providesContextualDashboardPreference();
        this.activityResultObserver = new ActivityResultObserver(getActivityResultRegistry());
        Lifecycle lifecycle = getLifecycle();
        LifecycleObserver lifecycleObserver = this.activityResultObserver;
        if (lifecycleObserver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityResultObserver");
            lifecycleObserver = null;
        }
        lifecycle.addObserver(lifecycleObserver);
        DclCommonsComponentProvider application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.commonsComponent = application2.getDclCommonsComponent();
        DclOnBoardCommonsComponentProvider application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        this.onBoardCommonsComponent = application3.getDclOnBoardCommonsComponent();
        Application application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application4).getDclOnBoardAuthenticationComponent().inject(this);
        this.shipNetworkViewModel = ShipNetworkViewModel.Companion.getInstance(this);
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
            public final void onChanged(Object obj) {
                DclFoundationParentActivity.onCreate$lambda$4(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda4
            public final void onBackStackChanged() {
                DclFoundationParentActivity.onCreate$lambda$5(this.f$0);
            }
        });
        applyOnboardFoundationSystemBars();
        setupPhotoPassBulkDownloadsUi();
        setupBulkDownloadObservers();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    /* synthetic */ class AnonymousClass2 implements Observer, FunctionAdapter {
        AnonymousClass2() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, DclFoundationParentActivity.this, DclFoundationParentActivity.class, "onMenuItemReceived", "onMenuItemReceived(Landroid/view/MenuItem;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final void onChanged(MenuItem menuItem) {
            DclFoundationParentActivity.this.onMenuItemReceived(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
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
        String string = dclFoundationParentActivity.getResources().getString(R.string.banner_general_service_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = dclFoundationParentActivity.getResources().getString(R.string.banner_general_service_error_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dclFoundationParentActivity.showServiceErrorBanner(string, string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(DclFoundationParentActivity dclFoundationParentActivity) {
        Fragment fragmentFindFragmentByTag = dclFoundationParentActivity.getSupportFragmentManager().findFragmentByTag("finder_search_flutter_fragment");
        boolean z = false;
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isVisible()) {
            z = true;
        }
        if (dclFoundationParentActivity.wasFinderSearchVisible && !z) {
            dclFoundationParentActivity.restoreExploreStatusBar();
        }
        dclFoundationParentActivity.wasFinderSearchVisible = z;
        if (z || !dclFoundationParentActivity.isMyAccountScreenVisible()) {
            return;
        }
        dclFoundationParentActivity.applyOnboardFoundationSystemBars();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupPhotoPassBulkDownloadsUi() {
        PhotoPassComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopassdownloads.di.PhotoPassComponentProvider");
        this.mediaDownloadViewModel = ViewModelProviders.of(this, application.getPhotoPassComponent().viewModelFactory()).get(DpiMediaDownloadViewModel.class);
        SnackBarCard snackBarCard = null;
        this.floatingProgressView = DownloadProgressCard.setViewAction$default(DownloadProgress.INSTANCE.make(this), PhotoPassDownloadsHostActivity.Companion.newInstance$default(PhotoPassDownloadsHostActivity.INSTANCE, this, false, 2, null), (String) null, 2, (Object) null);
        SnackBarCard snackBarCardMake = SnackBar.INSTANCE.make(this, findViewById(R.id.tabContainer));
        this.snackBarCard = snackBarCardMake;
        if (snackBarCardMake == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarCard");
            snackBarCardMake = null;
        }
        snackBarCardMake.setOnShowListener(new Function0() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda6
            public final Object invoke() {
                return DclFoundationParentActivity.setupPhotoPassBulkDownloadsUi$lambda$6(this.f$0);
            }
        });
        SnackBarCard snackBarCard2 = this.snackBarCard;
        if (snackBarCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarCard");
            snackBarCard2 = null;
        }
        snackBarCard2.setOnRetryListener(new Function0() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda7
            public final Object invoke() {
                return DclFoundationParentActivity.setupPhotoPassBulkDownloadsUi$lambda$7(this.f$0);
            }
        });
        SnackBarCard snackBarCard3 = this.snackBarCard;
        if (snackBarCard3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snackBarCard");
        } else {
            snackBarCard = snackBarCard3;
        }
        snackBarCard.setOnCardClickedListener(new Function0() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda8
            public final Object invoke() {
                return DclFoundationParentActivity.setupPhotoPassBulkDownloadsUi$lambda$8(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPhotoPassBulkDownloadsUi$lambda$6(DclFoundationParentActivity dclFoundationParentActivity) {
        DpiMediaDownloadViewModel dpiMediaDownloadViewModel = dclFoundationParentActivity.mediaDownloadViewModel;
        if (dpiMediaDownloadViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaDownloadViewModel");
            dpiMediaDownloadViewModel = null;
        }
        dpiMediaDownloadViewModel.notificationDisplayed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupPhotoPassBulkDownloadsUi$lambda$7(DclFoundationParentActivity dclFoundationParentActivity) {
        DpiMediaDownloadViewModel dpiMediaDownloadViewModel = dclFoundationParentActivity.mediaDownloadViewModel;
        if (dpiMediaDownloadViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaDownloadViewModel");
            dpiMediaDownloadViewModel = null;
        }
        dpiMediaDownloadViewModel.retryFailedDownloads();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit setupPhotoPassBulkDownloadsUi$lambda$8(DclFoundationParentActivity dclFoundationParentActivity) {
        dclFoundationParentActivity.getNavigator().navigateTo(new IntentNavigationEntry.Builder(PhotoPassDownloadsHostActivity.Companion.newInstance$default(PhotoPassDownloadsHostActivity.INSTANCE, dclFoundationParentActivity, false, 2, null)).build2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$setupBulkDownloadObservers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$setupBulkDownloadObservers$1", f = "DclFoundationParentActivity.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
    static final class C02641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C02641(Continuation<? super C02641> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFoundationParentActivity.this.new C02641(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$setupBulkDownloadObservers$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$setupBulkDownloadObservers$1$1", f = "DclFoundationParentActivity.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
        static final class C00231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DclFoundationParentActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00231(DclFoundationParentActivity dclFoundationParentActivity, Continuation<? super C00231> continuation) {
                super(2, continuation);
                this.this$0 = dclFoundationParentActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00231(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DpiMediaDownloadViewModel dpiMediaDownloadViewModel = this.this$0.mediaDownloadViewModel;
                    if (dpiMediaDownloadViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaDownloadViewModel");
                        dpiMediaDownloadViewModel = null;
                    }
                    StateFlow uiState = dpiMediaDownloadViewModel.getUiState();
                    final DclFoundationParentActivity dclFoundationParentActivity = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity.setupBulkDownloadObservers.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((DownloadsScreenState) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(DownloadsScreenState downloadsScreenState, Continuation<? super Unit> continuation) {
                            DownloadProgressCard downloadProgressCard = dclFoundationParentActivity.floatingProgressView;
                            SnackBarCard snackBarCard = null;
                            if (downloadProgressCard == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("floatingProgressView");
                                downloadProgressCard = null;
                            }
                            downloadProgressCard.updateState(downloadsScreenState);
                            SnackBarCard snackBarCard2 = dclFoundationParentActivity.snackBarCard;
                            if (snackBarCard2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("snackBarCard");
                            } else {
                                snackBarCard = snackBarCard2;
                            }
                            snackBarCard.updateState(downloadsScreenState.getSnackBar());
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (uiState.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = DclFoundationParentActivity.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.STARTED;
                C00231 c00231 = new C00231(DclFoundationParentActivity.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00231, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void setupBulkDownloadObservers() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new C02641(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyOnboardFoundationSystemBars() {
        int color = ContextCompat.getColor(this, R.color.primary);
        if (Build.VERSION.SDK_INT >= 36) {
            applySystemBarBackgrounds(color, -16777216);
        } else {
            setStatusBarColor(R.color.primary);
        }
        setLightStatusBarMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyFinderSearchStatusBar() {
        int color = ContextCompat.getColor(this, R.color.primary);
        if (Build.VERSION.SDK_INT >= 36) {
            getWindow().setStatusBarColor(color);
            View viewFindViewById = findViewById(R.id.foundation_root);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(color);
            }
            applyStatusBarScrim(R.color.primary);
        } else {
            setStatusBarColor(R.color.primary);
        }
        setLightStatusBarMode();
    }

    private final void restoreExploreStatusBar() {
        if (Build.VERSION.SDK_INT >= 36) {
            applyOnboardFoundationSystemBars();
        } else {
            setStatusBarColor(R.color.primary);
            setLightStatusBarMode();
        }
    }

    private final void setupTabBarState(boolean showAddPlansTab) {
        getBottomBar().getMenu().findItem(R.id.add_plans_menu).setVisible(showAddPlansTab);
    }

    protected int getMenuResId() {
        return R.menu.dcl_onboard_bottom_menu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMenuItemReceived(MenuItem menuItem) {
        if (menuItem != null && !this.recreated) {
            onTabItemTapped(menuItem.getItemId(), getNavButtonTapped());
        } else {
            this.recreated = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void verifyIntentExtras() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            try {
                if (extras.get("plan_to_focus") != null) {
                    verifyFlutterEngines();
                    selectTabById(TabValue.MY_PLANS, false);
                } else if (extras.get("tab_focus") != null) {
                    this.cmp = extras.getString("cmp");
                    this.presentation = extras.getString("presentation");
                    selectTab(extras);
                } else if (extras.get("chatId") != null) {
                    verifyFlutterEngines();
                    Intent intent = new Intent((Context) this, (Class<?>) ChatInboxActivity.class);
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
            WorkRequest workRequest = null;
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
            WorkRequest workRequest2 = this.warmWorker;
            if (workRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
            } else {
                workRequest = workRequest2;
            }
            workManager.enqueue(workRequest);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ChatViewModel getChatViewModel() {
        ChatComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ChatComponent chatComponent = application.getChatComponent();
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
    protected void onNewIntent(Intent newIntent) {
        Intrinsics.checkNotNullParameter(newIntent, "newIntent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(newIntent);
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
                    Intent intent = new Intent((Context) this, (Class<?>) ChatInboxActivity.class);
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
            workManager.enqueue(OneTimeWorkRequest.Companion.from(ChatWorker.class));
        }
    }

    private final void selectTab(Bundle extras) {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel;
        Enum r5;
        Enum[] enumArrValues = TabValue.values();
        int length = enumArrValues.length;
        int i = 0;
        while (true) {
            onBoardFoundationActivityViewModel = null;
            if (i >= length) {
                r5 = null;
                break;
            }
            r5 = enumArrValues[i];
            if (Intrinsics.areEqual(r5.name(), extras.get("tab_focus"))) {
                break;
            } else {
                i++;
            }
        }
        if (r5 != null) {
            selectTabById(r5, false);
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            } else {
                onBoardFoundationActivityViewModel = onBoardFoundationActivityViewModel2;
            }
            onBoardFoundationActivityViewModel.onTabItemTapped(r5.getTabId(), false);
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
        Fragment fragment = null;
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
            this.contextualDashboardFragment = DclFlutterContextualDashboardFragment.Companion.newInstance(EngineType.CONTEXTUALDASHBOARD, "dcl-contextual-dashboard");
        }
        Fragment fragment2 = this.contextualDashboardFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextualDashboardFragment");
        } else {
            fragment = fragment2;
        }
        addFragment(fragment);
    }

    private final void openExploreFragment() {
        WorkManager workManager = this.workManager;
        if (workManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
            workManager = null;
        }
        WorkRequest workRequest = this.warmWorker;
        if (workRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("warmWorker");
            workRequest = null;
        }
        workManager.enqueue(workRequest);
        FinderFragment finderFragmentNewInstance = FinderFragment.INSTANCE.newInstance(this.cmp, Intrinsics.areEqual("stack", this.presentation), null);
        this.finderFragment = finderFragmentNewInstance;
        Intrinsics.checkNotNull(finderFragmentNewInstance);
        addFragment(finderFragmentNewInstance);
    }

    private final void openFinderSearchFlutterFragment() {
        applyFinderSearchStatusBar();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        DclFlutterFinderSearchFragment dclFlutterFinderSearchFragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("finder_search_flutter_fragment");
        DclFlutterFinderSearchFragment dclFlutterFinderSearchFragment = dclFlutterFinderSearchFragmentFindFragmentByTag instanceof DclFlutterFinderSearchFragment ? dclFlutterFinderSearchFragmentFindFragmentByTag : null;
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.fade_in, com.disney.wdpro.support.R$anim.fade_out);
        if (dclFlutterFinderSearchFragment != null) {
            fragmentTransactionBeginTransaction.show(dclFlutterFinderSearchFragment);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.fragment_container, DclFlutterFinderSearchFragment.Companion.newInstance(EngineType.FINDERSEARCH), "finder_search_flutter_fragment");
            fragmentTransactionBeginTransaction.addToBackStack((String) null);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    private final void openAddPlansFragment(final int previousTabId, ArrayList<ActionItem> actionItems, Analytics closeButtonAnalytics) {
        new Handler().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                DclFoundationParentActivity.openAddPlansFragment$lambda$13(this.f$0, previousTabId);
            }
        });
        if (actionItems == null || actionItems.isEmpty()) {
            return;
        }
        ActionSheetFragment.Companion.newInstance$default(ActionSheetFragment.Companion, actionItems, closeButtonAnalytics, 0, 4, (Object) null).showNow(getSupportFragmentManager(), "actionSheet");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAddPlansFragment$lambda$13(DclFoundationParentActivity dclFoundationParentActivity, int i) {
        MenuItem menuItemFindItem = dclFoundationParentActivity.getBottomBar().getMenu().findItem(i);
        if (menuItemFindItem != null) {
            menuItemFindItem.setChecked(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    protected void onResume() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onResume();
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
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("finder_search_flutter_fragment");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) {
            applyOnboardFoundationSystemBars();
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
        workManager.enqueue(OneTimeWorkRequest.Companion.from(ChatWorker.class));
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String id, NavigationEntry<?> entry) {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        this.needRefreshAuthState = !onBoardFoundationActivityViewModel.isGuestAuthenticated() && Intrinsics.areEqual("DeepLink", id);
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.navigate(id, entry);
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

    public void onRefresh(DeepLinkData data) {
        Uri uri;
        String str;
        Uri uri2;
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onRefresh(data);
        if (data != null) {
            this.cmp = String.valueOf(data.getUri().getQueryParameter("cmp"));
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
        if (StringsKt.contains$default(String.valueOf(this.tab), "myplans", false, 2, (Object) null)) {
            selectTabById(TabValue.MY_PLANS, false);
            return;
        }
        MenuItem menuItem = (MenuItem) getViewModel().getCurrentItem().getValue();
        if (menuItem != null && menuItem.getItemId() == TabValue.EXPLORE.getTabId()) {
            openExploreFragment();
            return;
        }
        if (StringsKt.contains$default(String.valueOf(data != null ? data.getUri() : null), "chat-bot", false, 2, (Object) null)) {
            selectTabById(TabValue.DASHBOARD, false);
            return;
        }
        if (!Intrinsics.areEqual(this.source, "vga") && ((str = this.tab) == null || !StringsKt.contains$default(str, "openExternalUrl", false, 2, (Object) null))) {
            selectTabById(TabValue.EXPLORE, false);
        } else {
            if (data == null || (uri = data.getUri()) == null) {
                return;
            }
            deeplinkWith(uri);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void validateIfThereIsSavedData() {
        Bundle extras = getIntent().getExtras();
        NetworkConnectionHelper networkConnectionHelper = null;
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
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        if (onBoardFoundationActivityViewModel.validateIfShouldShowPrePopulatedLogin()) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = this.onBoardFoundationActivityViewModel;
            if (onBoardFoundationActivityViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
                onBoardFoundationActivityViewModel2 = null;
            }
            if (onBoardFoundationActivityViewModel2.hasBiometricOrDeviceCredentialsToAuth(this)) {
                DclDataStorage dclDataStorage = this.dclDataStorage;
                if (dclDataStorage == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dclDataStorage");
                    dclDataStorage = null;
                }
                dclDataStorage.firstTimeLinkYourStateroomOpen();
                startSecondLevelActivityForResult(new Intent((Context) this, (Class<?>) AuthenticationActivity.class), 102);
            } else {
                startSecondLevelActivityForResult(new Intent((Context) this, (Class<?>) AuthenticationActivity.class), 102);
            }
            NetworkConnectionHelper networkConnectionHelper3 = this.onBoardFoundationActivityViewModel;
            if (networkConnectionHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            } else {
                networkConnectionHelper = networkConnectionHelper3;
            }
            networkConnectionHelper.setPrePopulatedLoginShowed();
            return;
        }
        NetworkConnectionHelper networkConnectionHelper4 = this.onBoardFoundationActivityViewModel;
        if (networkConnectionHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
        } else {
            networkConnectionHelper = networkConnectionHelper4;
        }
        if (networkConnectionHelper.isGuestAuthenticated()) {
            return;
        }
        startSecondLevelActivityForResult(new Intent((Context) this, (Class<?>) AuthenticationActivity.class), 102);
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

    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX WARN: Multi-variable type inference failed */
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
        getOnBackPressedDispatcher().onBackPressed();
        OnBackPressedCallback onBackPressedCallback2 = this.backCallback;
        if (onBackPressedCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backCallback");
            onBackPressedCallback2 = null;
        }
        onBackPressedCallback2.setEnabled(true);
        enableVacationPlanningAccessibility(getCurrentFragment());
        if ((currentFragment instanceof MyPlansFragment) && Intrinsics.areEqual(this.source, "vga")) {
            this.source = null;
            DclFoundationActivityType.selectTabById$default(this, getCurrentFragment() instanceof MoreScreenFragment ? TabValue.MORE : TabValue.DASHBOARD, false, 2, (Object) null);
        }
    }

    private final void enableVacationPlanningAccessibility(Fragment fragment) {
        if (fragment instanceof VacationPlanningFragment) {
            ((VacationPlanningFragment) fragment).enableAccessibility();
        }
    }

    private final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    private final boolean isMyAccountScreenVisible() {
        return getCurrentFragment() instanceof MyAccountFragment;
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment.OnHowDoesItWorkListener
    public void onBookingFlowCompleted() {
        handleBackPressed();
        VacationPlanningFragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof VacationPlanningFragment) {
            currentFragment.onBookingCompleted();
        }
    }

    public void onActionItemSelected(int position, ActionItem actionItem) {
        String str;
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        HashMap map = new HashMap();
        map.put("bookablesTitles", Uri.encode(actionItem.getTitle()));
        ActionItemData actionItemData = actionItem.getActionItemData();
        if (actionItemData == null || (str = (String) actionItemData.getValue()) == null) {
            str = "";
        }
        map.put("dayOfVoyage", str);
        map.put("requestCode", "1");
        Navigator navigator = getNavigator();
        DclRouter dclRouter = this.onBoardDclRouter;
        if (dclRouter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardDclRouter");
            dclRouter = null;
        }
        Uri uri = Uri.parse(Utils.buildDeepLink(actionItem.getAction(), map));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navigator.navigateTo(dclRouter.getNavigationEntry(uri));
    }

    public void trackActionSheetAnalytics(String trackAction, Analytics analyticsData) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        getMyPlansAnalytics().trackAnalytics(analyticsData);
    }

    @Override // com.disney.cruise.disneycruise.activities.BaseActivity
    protected void onActivityResult(int requestCode, int resultCode, final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 3) {
            getBottomBar().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DclFoundationParentActivity.onActivityResult$lambda$18(data, this);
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
    public static final void onActivityResult$lambda$18(Intent intent, DclFoundationParentActivity dclFoundationParentActivity) {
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

    public void validatePreDeepLink(DeepLinkData deepLinkData) {
        FinderFragment finderFragment;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        super.validatePreDeepLink(deepLinkData);
        String string = deepLinkData.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.contains$default(string, "explore/daily_activities", false, 2, (Object) null) && (finderFragment = this.finderFragment) != null) {
            finderFragment.setCallTrackState(false);
        }
        String string2 = deepLinkData.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (StringsKt.contains$default(string2, "chat-bot", false, 2, (Object) null)) {
            this.shipName = deepLinkData.getUri().getQueryParameter("shipName");
            this.isVGAOpeningExternalDeeplink = true;
        }
    }

    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/DclFoundationParentActivity$Companion;", "", "<init>", "()V", "LINK_RESERVATION_REQUEST", "", "BOOKABLE_CTA_REQUEST", "AUTO_LINK_RESERVATION_REQUEST", "LOAD_CHAT_FLAG", "", "ARGS_TAB_FOCUS", "DEEPLINK_FRAGMENT", "KEY_CMP", "KEY_PRESENTATION", "FROM_DEEP_LINK", "isChatbotDeeplinkPressed", "", "()Z", "setChatbotDeeplinkPressed", "(Z)V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "tabValue", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "cmp", "presentation", "deeplink", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
                intent.putExtra("cmp", cmp);
                intent.putExtra("from_deep_link", presentation);
                intent.putExtra("foundation", true);
            }
            IntentNavigationEntry.Builder builder = new IntentNavigationEntry.Builder(intent);
            if (Intrinsics.areEqual(presentation, "stepToRight")) {
                builder.clearTop().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left));
            }
            ?? Build2 = builder.build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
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
            if (!isChatbotDeeplinkPressed() && StringsKt.contains$default(deeplink, "chat-bot", false, 2, (Object) null)) {
                z = true;
            }
            setChatbotDeeplinkPressed(z);
            ?? Build2 = new IntentNavigationEntry.Builder(intent).build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
            return Build2;
        }
    }

    public void deeplinkWith(Uri url) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = this.onBoardCommonsComponent;
        if (dclOnBoardCommonsComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardCommonsComponent");
            dclOnBoardCommonsComponent = null;
        }
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        String host = url.getHost();
        if (host != null && StringsKt.contains$default(host, "openExternalUrl", false, 2, (Object) null)) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(url, this, null), 3, (Object) null);
        } else {
            hideServiceErrorBanner();
            getNavigator().navigateTo(onBoardDclRouterProvideOnBoardDclRouter.getNavigationEntry(url));
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$deeplinkWith$1, reason: invalid class name */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$url, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.go.disney.disneycruise.athome.utils.Utils.openInBrowserDialog(this.$url.getQueryParameter(Constants.BRAZE_WEBVIEW_URL_EXTRA), this.this$0);
            return Unit.INSTANCE;
        }
    }

    public boolean isUserAuthenticated() {
        OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = this.onBoardFoundationActivityViewModel;
        if (onBoardFoundationActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardFoundationActivityViewModel");
            onBoardFoundationActivityViewModel = null;
        }
        return onBoardFoundationActivityViewModel.isGuestAuthenticated();
    }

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
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1", f = "DclFoundationParentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $negativeAction;
        final /* synthetic */ Function0<Unit> $positiveAction;
        final /* synthetic */ Function0<Unit> $uiAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02651(Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Continuation<? super C02651> continuation) {
            super(2, continuation);
            this.$positiveAction = function0;
            this.$uiAction = function1;
            this.$negativeAction = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DclFoundationParentActivity.this.new C02651(this.$positiveAction, this.$uiAction, this.$negativeAction, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AlertDialog.Builder builder = new AlertDialog.Builder(DclFoundationParentActivity.this);
            builder.setTitle(R$string.my_plans_dialog_remove_item_title);
            builder.setMessage(R$string.my_plans_dialog_remove_message);
            builder.setCancelable(false);
            int i = R$string.my_plans_dialog_confirmation_button;
            final DclFoundationParentActivity dclFoundationParentActivity = DclFoundationParentActivity.this;
            final Function0<Unit> function0 = this.$positiveAction;
            final Function0<Unit> function1 = this.$uiAction;
            builder.setPositiveButton(i, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    DclFoundationParentActivity.C02651.invokeSuspend$lambda$0(dclFoundationParentActivity, function0, function1, dialogInterface, i2);
                }
            });
            int i2 = R$string.my_plans_dialog_cancel_button;
            final DclFoundationParentActivity dclFoundationParentActivity2 = DclFoundationParentActivity.this;
            final Function0<Unit> function2 = this.$negativeAction;
            final Function0<Unit> function3 = this.$uiAction;
            builder.setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    DclFoundationParentActivity.C02651.invokeSuspend$lambda$1(dclFoundationParentActivity2, function2, function3, dialogInterface, i3);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.show();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(DclFoundationParentActivity dclFoundationParentActivity, Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dclFoundationParentActivity), Dispatchers.getIO(), (CoroutineStart) null, new DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$1$1(function0, function1, null), 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(DclFoundationParentActivity dclFoundationParentActivity, Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dclFoundationParentActivity), Dispatchers.getIO(), (CoroutineStart) null, new DclFoundationParentActivity$showMyPlansFavoriteAlertDialog$1$2$1(function0, function1, null), 2, (Object) null);
        }
    }

    public void showMyPlansFavoriteAlertDialog(Function0<Unit> positiveAction, Function0<Unit> negativeAction, Function0<Unit> uiAction) {
        Intrinsics.checkNotNullParameter(positiveAction, "positiveAction");
        Intrinsics.checkNotNullParameter(negativeAction, "negativeAction");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new C02651(positiveAction, uiAction, negativeAction, null), 3, (Object) null);
    }

    public Map<String, String> getAnalyticsBaseContextData() {
        return getMyPlansAnalytics().getGlobalContextData();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$openInBrowser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DclFoundationParentActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.DclFoundationParentActivity$openInBrowser$1", f = "DclFoundationParentActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ DclFoundationParentActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02631(String str, DclFoundationParentActivity dclFoundationParentActivity, Continuation<? super C02631> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = dclFoundationParentActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02631(this.$url, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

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

    public void openInBrowser(String url) {
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new C02631(url, this, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
