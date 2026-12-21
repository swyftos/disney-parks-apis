package co.ujet.android.app.chat;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.TranslateAnimation;
import android.webkit.MimeTypeMap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Keep;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import co.ujet.android.R;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.activity.UjetMediaPreviewActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.EmptyApiCallback;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.EscalationRequest;
import co.ujet.android.api.request.EventRequest;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.chat.data.ChatMessageChangeListener;
import co.ujet.android.app.chat.data.ChatMessageDataSource;
import co.ujet.android.app.chat.view.ChatActionsMenuView;
import co.ujet.android.app.chat.view.ChatAfterHoursView;
import co.ujet.android.app.chat.view.ChatDismissView;
import co.ujet.android.app.chat.view.ChatOptionsMenuView;
import co.ujet.android.app.chat.view.ChatStatusView;
import co.ujet.android.app.chat.view.TypingIndicatorView;
import co.ujet.android.app.chat.viewholders.ChatEndedMessageViewHolder;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.common.BasicAlertDialogFragment;
import co.ujet.android.app.common.EmailClient;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.app.error.ConnectivityDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenu;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.menu.channel.ChatChannel;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.ChatUtil;
import co.ujet.android.common.util.EmailUtil;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.ContentCardButton;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.ChatMessagePreview;
import co.ujet.android.commons.domain.chat.message.DeflectToEDLButton;
import co.ujet.android.commons.domain.chat.message.DeflectToEmailButton;
import co.ujet.android.commons.domain.chat.message.DeflectToVirtualAgentButton;
import co.ujet.android.commons.domain.chat.message.EndUserChatMessage;
import co.ujet.android.commons.domain.chat.message.EscalationButton;
import co.ujet.android.commons.domain.chat.message.MediaChatMessage;
import co.ujet.android.commons.domain.chat.message.NotificationMessage;
import co.ujet.android.commons.domain.chat.message.QuickReplyButton;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyButtonsChatMessage;
import co.ujet.android.commons.domain.chat.message.VirtualAgentQuickReplyChatMessage;
import co.ujet.android.commons.domain.chat.message.WebFormChatMessage;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.chat.ChatMessageParser;
import co.ujet.android.data.constant.ChatStatus;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.constant.PostSessionTransferStatus;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.Escalation;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatHeaderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.EndButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.common.ui.domain.PostSessionStyle;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransport;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.UjetBinder;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.UjetCommunicationService;
import co.ujet.android.service.chat.ChatManager;
import co.ujet.android.service.chat.ChatManager$sendChatEndRequest$1;
import co.ujet.android.service.chat.ChatMessageManager;
import co.ujet.android.service.chat.ChatNotificationManager;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.PsaRouter;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.extensions.ViewExtensionsKt;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import co.ujet.android.ui.widgets.ChatInputBarLayout;
import co.ujet.android.ui.widgets.UjetProgressBar;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.WebViewInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lco/ujet/android/app/chat/ChatFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/chat/ChatContract$View;", "Lco/ujet/android/app/chat/ChatAdapter$ChatItemClickListener;", "Lco/ujet/android/app/chat/ChatServiceInteractor;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nChatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatFragment.kt\nco/ujet/android/app/chat/ChatFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragmentKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,2561:1\n1#2:2562\n1#2:2577\n136#3,14:2563\n150#3,10:2578\n315#4:2588\n329#4,4:2589\n316#4:2593\n162#4,8:2594\n177#4,2:2602\n315#4:2604\n329#4,2:2605\n162#4,8:2607\n331#4,2:2615\n316#4:2617\n162#4,8:2631\n162#4,8:2639\n315#4:2647\n329#4,4:2648\n316#4:2652\n162#4,8:2653\n329#4,4:2661\n739#5,9:2618\n1863#5,2:2629\n37#6,2:2627\n*S KotlinDebug\n*F\n+ 1 ChatFragment.kt\nco/ujet/android/app/chat/ChatFragment\n*L\n659#1:2577\n659#1:2563,14\n659#1:2578,10\n982#1:2588\n982#1:2589,4\n982#1:2593\n1215#1:2594,8\n1461#1:2602,2\n1477#1:2604\n1477#1:2605,2\n1478#1:2607,8\n1477#1:2615,2\n1477#1:2617\n2272#1:2631,8\n801#1:2639,8\n803#1:2647\n803#1:2648,4\n803#1:2652\n1041#1:2653,8\n1046#1:2661,4\n1659#1:2618,9\n1977#1:2629,2\n1659#1:2627,2\n*E\n"})
public class ChatFragment extends BaseFragment implements ChatContract.View, ChatAdapter.ChatItemClickListener, ChatServiceInteractor {
    public static final long H0 = TimeUnit.MINUTES.toMillis(5);
    public static final /* synthetic */ int I0 = 0;
    public ChatDismissView A;
    public int A0;
    public TypingIndicatorView B;
    public final ViewTreeObserver.OnGlobalLayoutListener B0;
    public boolean C;
    public final Lazy C0;
    public boolean D;
    public final ActivityResultLauncher D0;
    public String E;
    public int E0;
    public UjetChatService F;
    public final ChatFragment$bottomSheetListener$1 F0;
    public SharedPreferences G;
    public final ChatFragment$chatServiceConnection$1 G0;
    public boolean H;
    public boolean I;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public BottomSheetBehavior P;
    public SwipeRefreshLayout Q;
    public AccessibilityManager R;
    public float S;
    public boolean U;
    public WebFormChatMessage V;
    public WebFormChatMessage W;
    public int X;
    public int Y;
    public int Z;
    public String a0;
    public boolean b0;
    public int c0;
    public int d0;
    public boolean e;
    public int e0;
    public boolean f0;
    public File g;
    public boolean g0;
    public int h;
    public CoordinatorLayout h0;
    public Job i;
    public boolean i0;
    public RelativeLayout j;
    public boolean j0;
    public WebView k;
    public boolean k0;
    public LinearLayout l;
    public boolean l0;
    public LinearLayout m;
    public boolean m0;
    public LinearLayout n;
    public ChatEndedMessageViewHolder n0;
    public UjetProgressBar o;
    public int o0;
    public FrameLayout p;
    public int p0;
    public ChatPresenter q;
    public ActionMenuItemView q0;
    public ChatPresenter r;
    public String r0;
    public UjetProgressBar s;
    public ArrayList s0;
    public RecyclerView t;
    public boolean t0;
    public ChatAdapter u;
    public boolean u0;
    public ChatStatusView v;
    public String v0;
    public ChatInputBarLayout w;
    public int w0;
    public ChatOptionsMenuView x;
    public boolean x0;
    public ChatActionsMenuView y;
    public int y0;
    public ChatAfterHoursView z;
    public final LinkedHashMap z0;
    public boolean f = true;
    public final Handler J = new Handler(Looper.getMainLooper());
    public final Configuration K = Configuration.Companion.a();
    public final LinkedHashMap T = new LinkedHashMap();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u0014\u0010 \u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0007R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0004R\u0014\u0010&\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0007R\u0014\u0010'\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0007R\u0014\u0010)\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u0014\u0010*\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0007R\u0014\u0010+\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0007R\u0014\u0010-\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u0014\u0010.\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0007R\u0014\u0010/\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u0014\u00100\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0007R\u0014\u00101\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u0014\u00102\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0007R\u0014\u00103\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u0014\u00104\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0007R\u0014\u00105\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u0014\u00106\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u0007R\u0014\u00107\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u0014\u00108\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u0007R\u0014\u00109\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u0014\u0010:\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010\u0007R\u0014\u0010;\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u0014\u0010<\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010\u0007R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u0014\u0010>\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010\u0007R\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010\u0007R\u0014\u0010A\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u0014\u0010B\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010\u0007R\u0014\u0010C\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u0014\u0010D\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0007R\u0014\u0010E\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u0014\u0010F\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010#R\u0014\u0010G\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010#R\u0014\u0010H\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010#R\u0014\u0010J\u001a\u00020I8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020I8\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010M\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010\u0004R\u0014\u0010N\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bN\u0010\u0004¨\u0006O"}, d2 = {"Lco/ujet/android/app/chat/ChatFragment$Companion;", "", "", "CHANNELS_NOT_AVAILABLE_REQUEST", "I", "", "CHAT_ENDED_BY_END_USER", "Ljava/lang/String;", "CHAT_NOT_AVAILABLE_ERROR_REQUEST", "CHAT_TRANSCRIPT_MAX_DOWNLOAD_ERROR_REQUEST", "ESCALATION_ID_NONE", "EXTRA_ERROR_MESSAGE", "EXTRA_ERROR_TYPE", "MIME_TYPE_AUDIO_M4A", "MIME_TYPE_AUDIO_MP3", "MIME_TYPE_AUDIO_WAV", "MIME_TYPE_AUDIO_WEBM", "MIME_TYPE_AUDIO_X_WAV", "MIME_TYPE_DOCUMENT_CSV", "MIME_TYPE_DOCUMENT_DOC", "MIME_TYPE_DOCUMENT_PDF", "MIME_TYPE_DOCUMENT_PPT", "MIME_TYPE_DOCUMENT_TXT", "MIME_TYPE_DOCUMENT_XLS", "MIME_TYPE_IMAGE_GIF", "MIME_TYPE_IMAGE_JPEG", "MIME_TYPE_IMAGE_PNG", "MIME_TYPE_IMAGE_WEBP", "MIME_TYPE_VIDEO_AVI", "MIME_TYPE_VIDEO_MOV", "MIME_TYPE_VIDEO_MP4", "MIME_TYPE_VIDEO_WEBM", "MIME_TYPE_VIDEO_WMV", "", "POST_SESSION_ANIMATION_DURATION", "J", "POST_SESSION_ERROR_REQUEST", "REQUEST_CODE_WARNING_DIALOG_RESPONSE", "SHARED_PREFERENCE_KEY", "STATE_ATTACHMENTS_ADAPTER_POSITION", "STATE_BOTTOM_SHEET_ERROR_MSG", "STATE_BOTTOM_SHEET_STATE", "STATE_CHAT_TRANSCRIPT_CHAT_ENDED_MESSAGE_VIEW_HOLDER_ADAPTER_POSITION", "STATE_CHAT_TRANSCRIPT_DOWNLOAD_INITIATED_FROM_INLINE_BUTTON", "STATE_CHAT_TRANSCRIPT_DOWNLOAD_IS_IN_PROGRESS", "STATE_CHAT_TRANSCRIPT_ID", "STATE_CURRENT_FORM_ADAPTER_POSITION", "STATE_HEADER_CONTAINER_HEIGHT", "STATE_INPUT_CONTAINER_HEIGHT", "STATE_IS_DOWNLOAD_SUCCEEDED", "STATE_LAST_VISIBLE_ITEM_POSITION", "STATE_MEDIA_FILES", "STATE_MEDIA_FILES_DOWNLOAD_COUNT", "STATE_MEDIA_FILES_IS_INTENT_LAUNCHED", "STATE_MEDIA_TYPE", "STATE_NEW_FORM_ADAPTER_POSITION", "STATE_POST_SESSION_CHAT_IN_PROGRESS", "STATE_POST_SESSION_OPT_IN_BANNER_LOADING_VISIBILITY", "STATE_POST_SESSION_OPT_IN_BANNER_VISIBILITY", "STATE_WEB_FORM_CHAT_MESSAGE_LOCAL_ID", "STATE_WEB_FORM_CHAT_MESSAGE_MEMBER_IDENTITY", "STATE_WEB_FORM_CHAT_MESSAGE_MESSAGE_INDEX", "STATE_WEB_FORM_CHAT_MESSAGE_SID", "STATE_WEB_FORM_CHAT_MESSAGE_WEB_FORM", "STATE_WEB_FORM_IS_IN_PROGRESS", "STATE_WEB_FORM_STATE", "STATE_WEB_FORM_URL", "STATUS_TEXT_KEY", "TAG", "TAG_END_CHAT_CONFIRMATION_DIALOG", "TITLE_ANNOUNCEMENT_DELAY_DURATION", "WAITING_FOR_AGENT_TIME_DURATION", "WARNING_DIALOG_TIMER", "", "WEB_FORM_BOTTOM_SHEET_COLLAPSED_OFFSET", CoreConstants.Wrapper.Type.FLUTTER, "WEB_FORM_BOTTOM_SHEET_EXPANDED_OFFSET", "WEB_FORM_CLOSE_REQUEST", "WEB_FORM_START_NEW_FORM_REQUEST", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [co.ujet.android.app.chat.ChatFragment$bottomSheetListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [co.ujet.android.app.chat.ChatFragment$chatServiceConnection$1] */
    @Keep
    public ChatFragment() {
        new Uson();
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.a0 = "";
        this.c0 = 3;
        this.e0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.r0 = "";
        this.u0 = true;
        this.y0 = -1;
        this.z0 = new LinkedHashMap();
        this.A0 = -1;
        this.B0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ChatFragment.d(this.f$0);
            }
        };
        this.C0 = LazyKt.lazy(new Function0<ConnectivityDialogFragment>() { // from class: co.ujet.android.app.chat.ChatFragment$networkDialog$2
            {
                super(0);
            }

            public final Object invoke() {
                int i = ConnectivityDialogFragment.r;
                String string = this.a.getString(R.string.ujet_chat_internet_connection_lost);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…internet_connection_lost)");
                String string2 = this.a.getString(R.string.ujet_chat_end);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_end)");
                Intrinsics.checkNotNullParameter(string, "message");
                Intrinsics.checkNotNullParameter(string2, "buttonText");
                ConnectivityDialogFragment connectivityDialogFragment = new ConnectivityDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("dialog_message", string);
                bundle.putString("button_text", string2);
                connectivityDialogFragment.setArguments(bundle);
                final ChatFragment chatFragment = this.a;
                connectivityDialogFragment.q = new Function0<Unit>() { // from class: co.ujet.android.app.chat.ChatFragment$networkDialog$2$1$1
                    {
                        super(0);
                    }

                    public final Object invoke() {
                        ChatPresenter chatPresenter = chatFragment.r;
                        if (chatPresenter != null) {
                            chatPresenter.d("end_user");
                        }
                        return Unit.INSTANCE;
                    }
                };
                return connectivityDialogFragment;
            }
        });
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.CreateDocument("application/pdf"), new ActivityResultCallback() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda3
            public final void onActivityResult(Object obj) {
                ChatFragment.a(this.f$0, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…s = false\n        }\n    }");
        this.D0 = activityResultLauncherRegisterForActivityResult;
        this.E0 = -1;
        this.F0 = new BottomSheetUtil.BottomSheetListener() { // from class: co.ujet.android.app.chat.ChatFragment$bottomSheetListener$1
            @Override // co.ujet.android.app.chat.BottomSheetUtil.BottomSheetListener
            public final void a() {
                ChatFragment chatFragment = this.a;
                int i = ChatFragment.I0;
                chatFragment.getClass();
                ChatFragment.a(chatFragment, true, 1);
                if (BottomSheetUtil.c) {
                    ActionMenuItemView actionMenuItemView = chatFragment.q0;
                    if (actionMenuItemView != null) {
                        actionMenuItemView.requestFocus();
                        return;
                    }
                    return;
                }
                ChatInputBarLayout chatInputBarLayout = chatFragment.w;
                if (chatInputBarLayout != null) {
                    chatInputBarLayout.requestFocusOfChatActionsMenu();
                }
            }

            @Override // co.ujet.android.app.chat.BottomSheetUtil.BottomSheetListener
            public final void b() {
                ChatFragment chatFragment = this.a;
                int i = ChatFragment.I0;
                chatFragment.getClass();
                ChatFragment.a(chatFragment, false, 2);
            }
        };
        this.G0 = new ServiceConnection() { // from class: co.ujet.android.app.chat.ChatFragment$chatServiceConnection$1
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                String strD0;
                ChatManager chatManager;
                UjetChatService ujetChatService;
                TransferState transferState;
                Chat chat;
                Intrinsics.checkNotNullParameter(componentName, "name");
                Intrinsics.checkNotNullParameter(iBinder, "binder");
                ChatFragment chatFragment = this.a;
                chatFragment.C = true;
                UjetBinder ujetBinder = iBinder instanceof UjetBinder ? (UjetBinder) iBinder : null;
                chatFragment.F = ujetBinder != null ? (UjetChatService) ((UjetCommunicationService) ujetBinder.a.get()) : null;
                ChatFragment chatFragment2 = this.a;
                UjetChatService ujetChatService2 = chatFragment2.F;
                if (ujetChatService2 != null) {
                    ChatPresenter chatPresenter = chatFragment2.q;
                    if (chatPresenter == null) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(chatPresenter, "chatListener");
                    ujetChatService2.w = chatPresenter;
                    ChatMessageManager chatMessageManager = ujetChatService2.h;
                    ChatMessageParser chatMessageParser = ujetChatService2.n;
                    if (chatMessageParser == null || (transferState = chatMessageParser.i) == null) {
                        transferState = TransferState.NONE;
                    }
                    chatPresenter.a(chatMessageManager, transferState);
                    ChatManager chatManager2 = ujetChatService2.k;
                    if (chatManager2 != null && (chat = chatManager2.j) != null) {
                        ujetChatService2.c(chat);
                        VirtualAgentSettings virtualAgentSettings = ujetChatService2.v;
                        Intrinsics.checkNotNullParameter(chat, "chat");
                        chatPresenter.m = virtualAgentSettings;
                        chatPresenter.d(chat);
                    }
                    CoBrowseUI coBrowseUIE = SmartActionManager.e();
                    if (coBrowseUIE != null) {
                        CoBrowseHandler coBrowseHandler = (CoBrowseHandler) coBrowseUIE.f.getValue();
                        coBrowseHandler.getClass();
                        coBrowseHandler.a(Cobrowse.INSTANCE.getSessionState());
                    }
                    NetworkConnectionReceiver networkConnectionReceiver = ujetChatService2.x;
                    if (networkConnectionReceiver != null ? networkConnectionReceiver.a() : false) {
                        Logger.f("Network disconnected", new Object[0]);
                        ChatListener chatListener = ujetChatService2.w;
                        if (chatListener != null) {
                            chatListener.i();
                        }
                    }
                    ChatNotificationManager chatNotificationManager = ujetChatService2.m;
                    if (chatNotificationManager != null) {
                        chatNotificationManager.b(100001);
                    }
                }
                Logger.b("%s is connected with UjetChatService", this.a.getClass().getSimpleName());
                ChatFragment chatFragment3 = this.a;
                int i = chatFragment3.E0;
                if (i != -1) {
                    chatFragment3.j(i);
                    this.a.E0 = -1;
                }
                ChatFragment chatFragment4 = this.a;
                ChatPresenter chatPresenter2 = chatFragment4.r;
                if (chatPresenter2 == null || (strD0 = chatPresenter2.e.d0()) == null) {
                    strD0 = "";
                }
                ChatInputBarLayout chatInputBarLayout = chatFragment4.w;
                if (chatInputBarLayout != null) {
                    chatInputBarLayout.displaySavedChatInput(strD0);
                }
                ChatFragment chatFragment5 = this.a;
                if (!chatFragment5.b0 && (ujetChatService = chatFragment5.F) != null) {
                    for (ChatMessage chatMessage : ujetChatService.h.a) {
                        if (chatMessage instanceof WebFormChatMessage) {
                            WebFormChatMessage webFormChatMessage = (WebFormChatMessage) chatMessage;
                            if (!webFormChatMessage.getWebForm().getIsCompleted()) {
                                webFormChatMessage.getWebForm().setStatus("");
                            }
                        }
                    }
                }
                ChatFragment chatFragment6 = this.a;
                int i2 = chatFragment6.e0;
                if (i2 > 0) {
                    UjetChatService ujetChatService3 = chatFragment6.F;
                    if (ujetChatService3 != null && (chatManager = ujetChatService3.k) != null) {
                        chatManager.a(i2);
                    }
                    this.a.e0 = -1;
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                Intrinsics.checkNotNullParameter(componentName, "name");
                Logger.b("%s is disconnected with UjetChatService", this.a.getClass().getSimpleName());
                this.a.D0();
                ChatPresenter chatPresenter = this.a.r;
                if (chatPresenter != null) {
                    chatPresenter.a.l(true);
                    chatPresenter.a.B(false);
                    chatPresenter.a.H(false);
                }
            }
        };
    }

    public static final void a(ChatFragment chatFragment, WebView webView) {
        chatFragment.getClass();
        if (webView != null) {
            webView.evaluateJavascript("(function() {\n    const originalPostMessage = window.parent.postMessage;\n    window.postMessage = function(message) {\n        // Convert to string only if not already a string\n        const messageString = typeof message === 'string' ? message : JSON.stringify(message);\n        window.formCompleteEvents.postMessage(messageString);\n        originalPostMessage.apply(window, arguments);\n    };\n})();", null);
        }
    }

    public static final void d(View view) {
    }

    public static final void e(ChatFragment chatFragment) {
        int i;
        UjetChatService ujetChatService;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        if (!chatFragment.N && !chatFragment.L && (ujetChatService = chatFragment.F) != null && !ujetChatService.E && (recyclerView = chatFragment.t) != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                return;
            } else {
                recyclerView.smoothScrollToPosition(adapter.getItemCount());
            }
        }
        UjetChatService ujetChatService2 = chatFragment.F;
        if (ujetChatService2 != null && ujetChatService2.E && (i = chatFragment.y0) != -1) {
            RecyclerView recyclerView2 = chatFragment.t;
            if (recyclerView2 != null) {
                recyclerView2.smoothScrollToPosition(i);
            }
            chatFragment.y0 = -1;
        }
        UjetChatService ujetChatService3 = chatFragment.F;
        if (ujetChatService3 == null) {
            return;
        }
        ujetChatService3.E = false;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void B(boolean z) {
        ChatActionsMenuView chatActionsMenuView;
        if (isAdded() && (chatActionsMenuView = this.y) != null) {
            chatActionsMenuView.setSendPhotoEnabled(z);
        }
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void C(String str) {
        Chat chat;
        Intrinsics.checkNotNullParameter(str, "endedBy");
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            Intrinsics.checkNotNullParameter(str, "endedBy");
            UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
            UjetEventType ujetEventType = UjetEventType.SessionEnded;
            ChatManager chatManager = ujetChatService.k;
            if (chatManager == null || (chat = chatManager.j) == null) {
                return;
            }
            ujetEventNotificationManagerC.a(ujetChatService.a(ujetEventType, chat, str));
        }
    }

    public final void D0() {
        if (this.C) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.unbindService(this.G0);
                }
            } catch (RuntimeException e) {
                Logger.b(e, "Failed to unbind UjetChatService", new Object[0]);
            }
            UjetChatService ujetChatService = this.F;
            if (ujetChatService != null) {
                ChatPresenter chatPresenter = this.q;
                if (chatPresenter == null) {
                    return;
                }
                Intrinsics.checkNotNullParameter(chatPresenter, "chatListener");
                if (ujetChatService.w == chatPresenter) {
                    chatPresenter.a.n0();
                    chatPresenter.a.n1();
                    ujetChatService.w = null;
                }
            }
            this.F = null;
            this.C = false;
        }
    }

    public final void E0() {
        if (this.C) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new ChatFragment$updateDownloadAttachmentView$1(this, null), 3, (Object) null);
        } else {
            this.x0 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final void F0() {
        ChatMessage chatMessageA;
        SwipeRefreshLayout swipeRefreshLayout;
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter == null) {
            chatMessageA = null;
        } else {
            ChatMessageDataSource chatMessageDataSource = chatAdapter.f;
            int count = (chatMessageDataSource != null ? chatMessageDataSource.getCount() : 0) - 1;
            ChatMessageDataSource chatMessageDataSource2 = chatAdapter.f;
            if (chatMessageDataSource2 != null) {
                chatMessageA = chatMessageDataSource2.a(count);
            } else {
                chatMessageA = null;
            }
        }
        View view = getView();
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(R.id.post_session_quick_reply_list_view) : null;
        View view2 = getView();
        HorizontalScrollView horizontalScrollView = view2 != null ? (HorizontalScrollView) view2.findViewById(R.id.post_session_footer_quick_reply_buttons) : null;
        if ((chatMessageA instanceof VirtualAgentQuickReplyButtonsChatMessage) && ((VirtualAgentQuickReplyButtonsChatMessage) chatMessageA).getQuickReplyButtonsVisible() && !this.i0 && (swipeRefreshLayout = this.Q) != null) {
            swipeRefreshLayout.setPadding(swipeRefreshLayout.getPaddingLeft(), swipeRefreshLayout.getPaddingTop(), swipeRefreshLayout.getPaddingRight(), 0);
        }
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.updateQuickReplyButtons(chatMessageA, linearLayout, horizontalScrollView, this.t, this.i0);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void G(boolean z) {
        if (isAdded()) {
            if (!z) {
                ChatInputBarLayout chatInputBarLayout = this.w;
                if (chatInputBarLayout != null) {
                    String string = getString(R.string.ujet_common_done);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_done)");
                    chatInputBarLayout.showTransferFinishedView(string);
                    return;
                }
                return;
            }
            n1();
            ChatInputBarLayout chatInputBarLayout2 = this.w;
            if (chatInputBarLayout2 != null) {
                String string2 = getString(R.string.ujet_chat_transfer_banner_message);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…_transfer_banner_message)");
                chatInputBarLayout2.showTransferBanner(string2);
            }
        }
    }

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
    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final boolean H(String str) throws JSONException {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "message");
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            if (ujetChatService.p != null && str != null) {
                EndUserChatMessage endUserChatMessageCreatePending = EndUserChatMessage.INSTANCE.createPending(ujetChatService.i.a.incrementAndGet(), new Date(), str);
                ujetChatService.a(endUserChatMessageCreatePending);
                ujetChatService.a(endUserChatMessageCreatePending);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit != null;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void I(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(str, "statusText");
        SharedPreferences sharedPreferences = this.G;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("chat_status_text", str)) == null) {
            return;
        }
        editorPutString.apply();
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void K() {
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            chatPresenter.e.t();
            chatPresenter.a.L1();
            chatPresenter.b(true);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void L1() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = this.G;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove("chat_status_text")) == null) {
            return;
        }
        editorRemove.apply();
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void M() {
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            ujetChatService.b(false);
        }
    }

    public final ActivityResultLauncher N(final String str) {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.CreateDocument(str), new ActivityResultCallback() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda20
            public final void onActivityResult(Object obj) {
                ChatFragment.a(this.f$0, str, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…)\n            }\n        }");
        return activityResultLauncherRegisterForActivityResult;
    }

    public final void O(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        this.a0 = str;
        WebView webView = this.k;
        if (webView != null) {
            webView.setVisibility(0);
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            webView.getSettings().setJavaScriptEnabled(true);
            webView.setWebViewClient(new WebViewClient() { // from class: co.ujet.android.app.chat.ChatFragment$loadUrlInWebForm$1$1
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView2, String str2) {
                    super.onPageFinished(webView2, str2);
                    WebFormState webFormState = WebFormState.SUCCESS;
                    Intrinsics.checkNotNullParameter(webFormState, "newState");
                    Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
                    WebFormState.a = webFormState;
                    ChatFragment.a(this.a, webView2);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView2, webResourceRequest, webResourceError);
                    WebFormState webFormState = WebFormState.ERROR;
                    Intrinsics.checkNotNullParameter(webFormState, "newState");
                    Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
                    WebFormState.a = webFormState;
                }

                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                    Logger.b("Web form: web content rendering process killed", new Object[0]);
                    return true;
                }
            });
            webView.addJavascriptInterface(new Object() { // from class: co.ujet.android.app.chat.ChatFragment$loadUrlInWebForm$1$2
            }, "formCompleteEvents");
            WebViewInstrumentation.loadUrl(webView, str);
        }
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final boolean Q() {
        Chat chat;
        UjetChatService ujetChatService = this.F;
        Unit unit = null;
        if (ujetChatService != null) {
            final ChatManager chatManager = ujetChatService.k;
            if (chatManager != null) {
                Chat chat2 = chatManager.j;
                if ((chat2 != null ? chat2.t() : null) != ChatStatus.Queued && (chat = chatManager.j) != null) {
                    final int id = chat.getId();
                    chatManager.a.a(id, "queued", (String) null, new TaskCallback<Chat>() { // from class: co.ujet.android.service.chat.ChatManager$resume$1
                        @Override // co.ujet.android.common.TaskCallback
                        public final void onTaskFailure() {
                            Logger.f("Failed to queue the chat %d", Integer.valueOf(id));
                            ChatManager.ChatStatusListener chatStatusListener = chatManager.f;
                            if (chatStatusListener != null) {
                                chatStatusListener.b();
                            }
                        }

                        @Override // co.ujet.android.common.TaskCallback
                        public final void onTaskSuccess(Chat chat3) {
                            Chat chat4 = chat3;
                            Intrinsics.checkNotNullParameter(chat4, "queuedChat");
                            ChatManager.a(chatManager, chat4);
                        }
                    });
                }
            }
            unit = Unit.INSTANCE;
        }
        return unit != null;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void T0() {
        String string = getString(R.string.ujet_message_chat_deflection_overcapacity);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_deflection_overcapacity)");
        if (!isAdded() || isStateSaved()) {
            return;
        }
        Intrinsics.checkNotNullParameter(string, "errorMessage");
        AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("message", string);
        bundle.putBoolean(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, true);
        bundle.putString("args_request_key", "ChatFragment");
        bundle.putInt("args_request_code", 1);
        alertDialogFragment.setArguments(bundle);
        alertDialogFragment.show(getParentFragmentManager(), "AlertDialogFragment");
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void X() {
        ChatManager chatManager;
        final Chat chat;
        UjetChatService ujetChatService = this.F;
        if (ujetChatService == null || (chatManager = ujetChatService.k) == null || (chat = chatManager.j) == null) {
            return;
        }
        ApiManager apiManager = chatManager.a;
        int id = chat.getId();
        ApiCallback<Escalation> apiCallback = new ApiCallback<Escalation>() { // from class: co.ujet.android.service.chat.ChatManager$escalateChat$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to escalate chat %d", Integer.valueOf(chat.getId()));
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (((Escalation) apiResponse.c) == null) {
                    Logger.f("Failed to escalate chat %d", Integer.valueOf(chat.getId()));
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "chats/{chatId}/escalations", HttpMethod.Post).a("chatId", Integer.valueOf(id)).a(), Escalation.class, apiCallback);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final String X0() {
        SharedPreferences sharedPreferences = this.G;
        if (sharedPreferences != null) {
            return sharedPreferences.getString("chat_status_text", null);
        }
        return null;
    }

    public final void b(View view) {
        view.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ChatFragment.b(this.f$0);
            }
        });
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final FragmentManager c() {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        return parentFragmentManager;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final CoBrowseUI d() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(this, "fragment");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        LocalRepository localRepositoryJ = Injection.j(applicationContext);
        Context applicationContext2 = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
        return new CoBrowseUI(activity, localRepositoryJ, Injection.a(applicationContext2), this);
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final String d0() {
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            return ujetChatService.A;
        }
        return null;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final View f() {
        ChatActionsMenuView chatActionsMenuView = this.y;
        if (chatActionsMenuView != null) {
            return chatActionsMenuView.getD();
        }
        return null;
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void f0() {
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            chatPresenter.d("end_user");
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void finish() {
        FragmentActivity activity;
        if (isAdded() && (activity = getActivity()) != null) {
            ActivityHelper.a(activity);
        }
    }

    public final void g(String str, String str2) {
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.z0.get(str);
        if (activityResultLauncher == null) {
            Toast.makeText((Context) getActivity(), (CharSequence) "Failed to launch intent to download the file", 1).show();
            this.u0 = false;
            E0();
        } else {
            UjetChatService ujetChatService = this.F;
            if (ujetChatService != null) {
                ujetChatService.E = true;
            }
            activityResultLauncher.launch(str2);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void g0() {
        if (!isAdded() || isStateSaved()) {
            return;
        }
        String string = getString(R.string.ujet_chat_transcript_download_limit_reached);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…t_download_limit_reached)");
        String string2 = getString(R.string.ujet_chat_form_dismiss);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_form_dismiss)");
        ConfirmationDialogFragment.Companion.a("", string, string2, "ChatFragment", 6).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void g1() {
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter != null) {
            chatAdapter.d();
            chatAdapter.notifyDataSetChanged();
        }
        F0();
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void h(int i) {
        this.p0 = i;
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void h0() {
        ChatTransport chatTransport;
        UjetChatService ujetChatService = this.F;
        if (ujetChatService == null || (chatTransport = ujetChatService.p) == null) {
            return;
        }
        chatTransport.onTypingStarted();
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void i() {
        String string = getString(R.string.ujet_error_chat_connect_fail_android);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…hat_connect_fail_android)");
        g(string);
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void j(int i) {
        Chat chat;
        UjetChatService ujetChatService = this.F;
        if (ujetChatService == null) {
            this.E0 = i;
            return;
        }
        ChatManager chatManager = ujetChatService.k;
        if (chatManager == null || (chat = chatManager.j) == null) {
            return;
        }
        ApiManager apiManager = chatManager.a;
        int id = chat.getId();
        EmptyApiCallback emptyApiCallback = new EmptyApiCallback();
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(emptyApiCallback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "chats/{chatId}/escalations/{escalationId}", HttpMethod.Put).a("chatId", Integer.valueOf(id)).a("escalationId", Integer.valueOf(i));
        builderA.g = apiManager.b.serialize(EscalationRequest.a);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builderA.a(), Escalation.class, emptyApiCallback);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void k(String str) {
        Intrinsics.checkNotNullParameter(str, "agentName");
        if (isAdded()) {
            String string = getString(R.string.ujet_chat_title_connected, new Object[]{str});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…tle_connected, agentName)");
            this.r0 = string;
            AccessibilityManager accessibilityManager = this.R;
            if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                L(this.r0);
            } else {
                this.J.postDelayed(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatFragment.a(this.f$0);
                    }
                }, 300L);
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void l() {
        if (isAdded() && !isStateSaved() && ((ConnectivityDialogFragment) this.C0.getValue()).getShowsDialog()) {
            ConnectivityDialogFragment connectivityDialogFragment = (ConnectivityDialogFragment) this.C0.getValue();
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            connectivityDialogFragment.getClass();
            Intrinsics.checkNotNullParameter(parentFragmentManager, "fragmentManager");
            connectivityDialogFragment.a(parentFragmentManager);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void m(int i) {
        final FancyButton fancyButton;
        TextView textView;
        this.Z = i;
        WebFormState webFormState = WebFormState.ERROR;
        Intrinsics.checkNotNullParameter(webFormState, "newState");
        Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
        WebFormState.a = webFormState;
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.j;
        if (relativeLayout2 != null && (textView = (TextView) relativeLayout2.findViewById(R.id.web_form_error_text)) != null) {
            textView.setText(getString(i));
            textView.setTextColor(p0().getWebFormErrorTextColor());
        }
        RelativeLayout relativeLayout3 = this.j;
        if (relativeLayout3 == null || (fancyButton = (FancyButton) relativeLayout3.findViewById(R.id.web_form_error_close_btn)) == null) {
            return;
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatFragment.a(this.f$0, fancyButton, view);
            }
        });
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void m1() {
        LinearLayout linearLayout;
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            WebFormState webFormState = WebFormState.LOADING;
            Intrinsics.checkNotNullParameter(webFormState, "newState");
            Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
            WebFormState.a = webFormState;
            FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.web_form_bottom_sheet);
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatFragment.d(view);
                    }
                });
            } else {
                frameLayout = null;
            }
            this.p = frameLayout;
            this.f0 = true;
            if (frameLayout != null && (linearLayout = (LinearLayout) frameLayout.findViewById(R.id.web_form_container)) != null) {
                Drawable drawable = ContextCompat.getDrawable(linearLayout.getContext(), R.drawable.ujet_bottom_sheet_rounded_corner);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) drawable).setColor(p0().getPrimaryBackgroundColor());
                linearLayout.setBackground(drawable);
            }
            FrameLayout frameLayout2 = this.p;
            this.l = frameLayout2 != null ? (LinearLayout) frameLayout2.findViewById(R.id.progress_bar) : null;
            FrameLayout frameLayout3 = this.p;
            this.k = frameLayout3 != null ? (WebView) frameLayout3.findViewById(R.id.web_view) : null;
            FrameLayout frameLayout4 = this.p;
            this.j = frameLayout4 != null ? (RelativeLayout) frameLayout4.findViewById(R.id.web_form_error_container) : null;
            FrameLayout frameLayout5 = this.p;
            final TextView textView = frameLayout5 != null ? (TextView) frameLayout5.findViewById(R.id.title) : null;
            if (textView != null) {
                UjetViewStyler.overrideTypeface(p0(), textView);
            }
            FrameLayout frameLayout6 = this.p;
            if (frameLayout6 != null) {
                final RelativeLayout relativeLayout = (RelativeLayout) frameLayout6.findViewById(R.id.header_container);
                final TextView textView2 = (TextView) frameLayout6.findViewById(R.id.close_btn);
                UjetStyle ujetStyleP0 = p0();
                Intrinsics.checkNotNullExpressionValue(textView2, "closeBtn");
                UjetViewStyler.overrideTypeface(ujetStyleP0, textView2);
                final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout6);
                relativeLayout.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatFragment.a(this.f$0, relativeLayout, textView, textView2, bottomSheetBehaviorFrom);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "this");
                bottomSheetBehaviorFrom.setFitToContents(false);
                bottomSheetBehaviorFrom.setHideable(false);
                LinearLayout linearLayout2 = this.l;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                WebView webView = this.k;
                if (webView != null) {
                    webView.setVisibility(8);
                }
                RelativeLayout relativeLayout2 = this.j;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
                this.i = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new ChatFragment$initBottomSheetBehavior$1(this, null), 3, (Object) null);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatFragment.c(this.f$0, view);
                    }
                });
                this.P = bottomSheetBehaviorFrom;
                bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: co.ujet.android.app.chat.ChatFragment$showWebForm$4$2
                    public final void onSlide(View view, float f) {
                        BottomSheetBehavior bottomSheetBehavior;
                        Intrinsics.checkNotNullParameter(view, "bottomSheet");
                        ChatFragment chatFragment = this;
                        float f2 = chatFragment.S - f;
                        if (chatFragment.O) {
                            return;
                        }
                        if (f2 > 0.0f) {
                            BottomSheetBehavior bottomSheetBehavior2 = chatFragment.P;
                            if (bottomSheetBehavior2 == null) {
                                return;
                            }
                            bottomSheetBehavior2.setState(4);
                            return;
                        }
                        if (f2 >= 0.0f || (bottomSheetBehavior = chatFragment.P) == null) {
                            return;
                        }
                        bottomSheetBehavior.setState(3);
                    }

                    public final void onStateChanged(View view, int i) {
                        FrameLayout frameLayout7;
                        Intrinsics.checkNotNullParameter(view, "bottomSheet");
                        if (i != 4) {
                            FrameLayout frameLayout8 = this.p;
                            if (frameLayout8 != null) {
                                ViewGroup.LayoutParams layoutParams = frameLayout8.getLayoutParams();
                                if (layoutParams == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                                layoutParams.height = -1;
                                frameLayout8.setLayoutParams(layoutParams);
                            }
                            if (i == 3) {
                                this.S = 1.0f;
                                textView2.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        textView2.setVisibility(8);
                        int height = relativeLayout.getHeight();
                        FrameLayout frameLayout9 = this.p;
                        if (frameLayout9 != null) {
                            ViewGroup.LayoutParams layoutParams2 = frameLayout9.getLayoutParams();
                            if (layoutParams2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            layoutParams2.height = height;
                            frameLayout9.setLayoutParams(layoutParams2);
                        }
                        ChatFragment chatFragment = this;
                        BottomSheetBehavior bottomSheetBehavior = chatFragment.P;
                        if (bottomSheetBehavior != null) {
                            ChatInputBarLayout chatInputBarLayout = chatFragment.w;
                            bottomSheetBehavior.setPeekHeight(height + (chatInputBarLayout != null ? chatInputBarLayout.getMainInputContainerHeight() : 80));
                        }
                        ChatFragment chatFragment2 = this;
                        chatFragment2.S = 0.0f;
                        if (!chatFragment2.j0 || (frameLayout7 = chatFragment2.p) == null) {
                            return;
                        }
                        frameLayout7.setVisibility(8);
                    }
                });
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void n() {
        if (isAdded()) {
            int i = UjetActivity.p;
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            UjetActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void n0() {
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter != null) {
            ChatMessageDataSource chatMessageDataSource = chatAdapter.f;
            if (chatMessageDataSource != null) {
                chatMessageDataSource.a((ChatMessageChangeListener) null);
            }
            chatAdapter.f = null;
            chatAdapter.d();
            chatAdapter.notifyDataSetChanged();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void n1() {
        RecyclerView recyclerView = this.t;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFragment.e(this.f$0);
                }
            });
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void o(String str) {
        Intrinsics.checkNotNullParameter(str, "filename");
        if (isAdded()) {
            UjetChatService ujetChatService = this.F;
            if (ujetChatService != null) {
                ujetChatService.E = true;
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Intent intent = new Intent((Context) activity, (Class<?>) UjetMediaPreviewActivity.class);
            intent.putExtra("video", str);
            startActivity(intent);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("error_message")) == null) {
            string = "";
        }
        this.E = string;
        Bundle arguments2 = getArguments();
        this.D = arguments2 != null ? arguments2.getBoolean("error_type") : false;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(this, "fragment");
        BiometricsVerification biometricsVerification = new BiometricsVerification(activity, this);
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenu getMenu = new GetMenu(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        ChatPresenter chatPresenter = new ChatPresenter(this, ujetContextM0, biometricsVerification, localRepository, this, useCaseHandlerD, getCompany, getMenu, new GetSelectedMenuId(Injection.k(activity)), Injection.a(activity), this.K);
        this.r = chatPresenter;
        this.q = chatPresenter;
        x0();
        this.z0.put("image/jpeg", N("image/jpeg"));
        this.z0.put("image/png", N("image/png"));
        this.z0.put("image/gif", N("image/gif"));
        this.z0.put("image/webp", N("image/webp"));
        this.z0.put("video/mp4", N("video/mp4"));
        this.z0.put("video/webm", N("video/webm"));
        this.z0.put("video/wmv", N("video/wmv"));
        this.z0.put("video/quicktime", N("video/quicktime"));
        this.z0.put("video/avi", N("video/avi"));
        this.z0.put("audio/mpeg", N("audio/mpeg"));
        this.z0.put("audio/webm", N("audio/webm"));
        this.z0.put("audio/wav", N("audio/wav"));
        this.z0.put("audio/x-wav", N("audio/x-wav"));
        this.z0.put("audio/m4a", N("audio/m4a"));
        this.z0.put("application/pdf", N("application/pdf"));
        this.z0.put("application/msword", N("application/msword"));
        this.z0.put("application/vnd.ms-excel", N("application/vnd.ms-excel"));
        this.z0.put("application/vnd.ms-powerpoint", N("application/vnd.ms-powerpoint"));
        this.z0.put("text/comma-separated-values", N("text/comma-separated-values"));
        this.z0.put("text/plain", N("text/plain"));
        Object systemService = activity.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.R = (AccessibilityManager) systemService;
        String string2 = getString(R.string.ujet_chat_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_title)");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = string2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.r0 = upperCase;
        L(upperCase);
        v0();
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [co.ujet.android.app.chat.ChatFragment$initChatOptionsMenuView$1] */
    /* JADX WARN: Type inference failed for: r11v0, types: [co.ujet.android.app.chat.ChatFragment$initChatActionsMenuView$1] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ChatStyles chatStyles;
        ChatStyles chatStyles2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        EndButtonStyle endChatButton = null;
        if (activity == null) {
            return null;
        }
        this.G = activity.getApplicationContext().getSharedPreferences("co.ujet.android.preferences.chat", 0);
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_chat, viewGroup, false);
        viewInflate.setBackgroundColor(p0().getPrimaryBackgroundColor());
        UjetStylesOptions ujetStylesOptions = this.K.v;
        this.v = new ChatStatusView(activity, p0(), (ujetStylesOptions == null || (chatStyles2 = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles2.getHeader(), this.K.u);
        final ChatInputBarLayout chatInputBarLayout = (ChatInputBarLayout) viewInflate.findViewById(R.id.chat_input_bar_layout);
        chatInputBarLayout.setHint(getString(R.string.ujet_chat_input_placeholder));
        String string = getString(R.string.ujet_common_send);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_send)");
        chatInputBarLayout.setImeActionLabel(string);
        UjetStyle ujetStyleP0 = p0();
        ChatInputBarLayout.ChatInputBarListener chatInputBarListener = new ChatInputBarLayout.ChatInputBarListener() { // from class: co.ujet.android.app.chat.ChatFragment$onCreateView$1$1
            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final boolean getActionIconAlignment() {
                UjetChatService ujetChatService = this.a.F;
                if (ujetChatService != null) {
                    return ujetChatService.B;
                }
                return false;
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final int getTextCountPerLine() {
                UjetChatService ujetChatService = this.a.F;
                if (ujetChatService != null) {
                    return ujetChatService.D;
                }
                return 0;
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final Boolean isChatPreviewAvailable() {
                ChatPresenter chatPresenter = this.a.r;
                if (chatPresenter != null) {
                    return Boolean.valueOf(chatPresenter.p);
                }
                return null;
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void onChatActionsMenuIconClicked() {
                ChatFragment chatFragment = this.a;
                ChatActionsMenuView chatActionsMenuView = chatFragment.y;
                if (chatActionsMenuView != null) {
                    Context context = chatInputBarLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    BottomSheetUtil.Companion.a(context, chatFragment.h0, chatActionsMenuView, chatFragment.F0);
                }
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void onChatMessageSend(String str) {
                Intrinsics.checkNotNullParameter(str, "message");
                ChatPresenter chatPresenter = this.a.r;
                if (chatPresenter != null) {
                    Intrinsics.checkNotNullParameter(str, "message");
                    chatPresenter.e.H(str);
                }
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void onQuickReplyClicked(VirtualAgentQuickReplyButtonsChatMessage virtualAgentQuickReplyButtonsChatMessage, QuickReplyButton quickReplyButton) {
                RecyclerView recyclerView;
                Intrinsics.checkNotNullParameter(virtualAgentQuickReplyButtonsChatMessage, "lastMessage");
                Intrinsics.checkNotNullParameter(quickReplyButton, "quickReply");
                RecyclerView recyclerView2 = this.a.t;
                if ((recyclerView2 == null || Intrinsics.compare(recyclerView2.getPaddingBottom(), 0) != 0) && (recyclerView = this.a.t) != null) {
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), 0);
                }
                this.a.a(virtualAgentQuickReplyButtonsChatMessage, quickReplyButton);
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void onSendChatMessagePreview(String str) {
                Intrinsics.checkNotNullParameter(str, "ongoingInputMessage");
                ChatPresenter chatPresenter = this.a.r;
                if (chatPresenter != null) {
                    Intrinsics.checkNotNullParameter(str, "message");
                    chatPresenter.e.t(str);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v4, types: [co.ujet.android.app.chat.ChatPresenter$scheduleTypingStoppedEvent$1, java.util.TimerTask] */
            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void onSetChatInput(String str) {
                Intrinsics.checkNotNullParameter(str, "input");
                final ChatPresenter chatPresenter = this.a.r;
                if (chatPresenter != null) {
                    Intrinsics.checkNotNullParameter(str, "input");
                    chatPresenter.e.z(str);
                    if (str.length() == 0) {
                        ChatPresenter$scheduleTypingStoppedEvent$1 chatPresenter$scheduleTypingStoppedEvent$1 = chatPresenter.r;
                        if (chatPresenter$scheduleTypingStoppedEvent$1 != null) {
                            chatPresenter$scheduleTypingStoppedEvent$1.cancel();
                        }
                        chatPresenter.e.O();
                        return;
                    }
                    chatPresenter.e.h0();
                    ChatPresenter$scheduleTypingStoppedEvent$1 chatPresenter$scheduleTypingStoppedEvent$2 = chatPresenter.r;
                    if (chatPresenter$scheduleTypingStoppedEvent$2 != null) {
                        chatPresenter$scheduleTypingStoppedEvent$2.cancel();
                    }
                    ?? r3 = new TimerTask() { // from class: co.ujet.android.app.chat.ChatPresenter$scheduleTypingStoppedEvent$1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            chatPresenter.e.O();
                        }
                    };
                    chatPresenter.r = r3;
                    chatPresenter.q.schedule((TimerTask) r3, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS);
                }
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void setActionIconAlignment(boolean z) {
                UjetChatService ujetChatService = this.a.F;
                if (ujetChatService == null) {
                    return;
                }
                ujetChatService.B = z;
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void setTextCountPerLine(int i) {
                UjetChatService ujetChatService = this.a.F;
                if (ujetChatService == null) {
                    return;
                }
                ujetChatService.D = i;
            }

            @Override // co.ujet.android.ui.widgets.ChatInputBarLayout.ChatInputBarListener
            public final void showEscalateConfirmation() {
                ChatFragment chatFragment = this.a;
                int i = ChatFragment.I0;
                chatFragment.y0();
            }
        };
        Configuration configuration = this.K;
        boolean z = configuration.q;
        UjetStylesOptions ujetStylesOptions2 = configuration.v;
        String string2 = getString(R.string.ujet_escalation_to_human_agent);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_escalation_to_human_agent)");
        chatInputBarLayout.init(ujetStyleP0, chatInputBarListener, z, ujetStylesOptions2, string2);
        String string3 = getString(R.string.ujet_chat_action_menu_accessibility);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_…ction_menu_accessibility)");
        chatInputBarLayout.setActionsMenuContentDescription(string3);
        this.w = chatInputBarLayout;
        UjetProgressBar ujetProgressBar = (UjetProgressBar) viewInflate.findViewById(R.id.empty_view_progress_bar);
        if (ujetProgressBar != null) {
            ujetProgressBar.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(ujetProgressBar.getContext(), co.ujet.android.ui.R.color.ujet_gray_lighter), BlendModeCompat.SRC_IN));
            ujetProgressBar.setVisibility(0);
        } else {
            ujetProgressBar = null;
        }
        this.s = ujetProgressBar;
        ChatAdapter chatAdapter = new ChatAdapter(activity, p0(), this);
        this.u = chatAdapter;
        ChatStatusView chatStatusView = this.v;
        chatAdapter.h.clear();
        ArrayList arrayList = chatAdapter.h;
        if (chatStatusView != null) {
            arrayList.add(chatStatusView);
            chatAdapter.d();
            chatAdapter.notifyDataSetChanged();
        }
        ChatAdapter chatAdapter2 = this.u;
        if (chatAdapter2 != null) {
            Intrinsics.checkNotNullParameter(this, "chatItemClickListener");
            chatAdapter2.e = this;
        }
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.message_recycler_view);
        recyclerViewFindViewById.setAdapter(this.u);
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: co.ujet.android.app.chat.ChatFragment$onCreateView$3$1
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                if (i2 > 0) {
                    this.a.M = false;
                    return;
                }
                if (recyclerView.canScrollVertically(-1)) {
                    return;
                }
                ChatFragment chatFragment = this.a;
                chatFragment.M = true;
                if (chatFragment.L) {
                    chatFragment.L = false;
                }
            }
        });
        recyclerViewFindViewById.setImportantForAccessibility(2);
        ViewTreeObserver viewTreeObserver = recyclerViewFindViewById.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.B0);
        }
        this.t = recyclerViewFindViewById;
        ChatAdapter chatAdapter3 = this.u;
        if (chatAdapter3 != null) {
            chatAdapter3.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: co.ujet.android.app.chat.ChatFragment.onCreateView.4
                public final void onChanged() {
                    ViewTreeObserver viewTreeObserver2;
                    UjetChatService ujetChatService;
                    RecyclerView recyclerView;
                    ChatFragment chatFragment = ChatFragment.this;
                    int i = ChatFragment.I0;
                    chatFragment.F0();
                    ChatFragment chatFragment2 = ChatFragment.this;
                    boolean z2 = false;
                    if (!chatFragment2.N && !chatFragment2.L && !chatFragment2.g0 && !chatFragment2.f0 && (ujetChatService = chatFragment2.F) != null && !ujetChatService.E && (recyclerView = chatFragment2.t) != null) {
                        ChatAdapter chatAdapter4 = chatFragment2.u;
                        recyclerView.smoothScrollToPosition(chatAdapter4 != null ? chatAdapter4.getItemCount() : 0);
                    }
                    ChatFragment chatFragment3 = ChatFragment.this;
                    chatFragment3.g0 = false;
                    chatFragment3.f0 = false;
                    if (chatFragment3.K.w && !chatFragment3.f) {
                        UjetChatService ujetChatService2 = chatFragment3.F;
                        if (ujetChatService2 != null && ujetChatService2.s && ujetChatService2.t) {
                            z2 = true;
                        }
                        ChatFragment.a(chatFragment3, z2);
                    }
                    RecyclerView recyclerView2 = ChatFragment.this.t;
                    if (recyclerView2 == null || (viewTreeObserver2 = recyclerView2.getViewTreeObserver()) == null) {
                        return;
                    }
                    final ChatFragment chatFragment4 = ChatFragment.this;
                    viewTreeObserver2.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: co.ujet.android.app.chat.ChatFragment$onCreateView$4$onChanged$1
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            ViewTreeObserver viewTreeObserver3;
                            RecyclerView recyclerView3 = chatFragment4.t;
                            if (recyclerView3 != null && (viewTreeObserver3 = recyclerView3.getViewTreeObserver()) != null) {
                                viewTreeObserver3.removeOnPreDrawListener(this);
                            }
                            ChatFragment chatFragment5 = chatFragment4;
                            if (!chatFragment5.x0) {
                                return true;
                            }
                            chatFragment5.E0();
                            chatFragment4.x0 = false;
                            return true;
                        }
                    });
                }
            });
        }
        this.h0 = activity.findViewById(R.id.bottom_sheet_container);
        final SwipeRefreshLayout swipeRefreshLayoutFindViewById = viewInflate.findViewById(R.id.swipe_refresh_layout);
        if (swipeRefreshLayoutFindViewById != null) {
            swipeRefreshLayoutFindViewById.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda15
                public final void onRefresh() {
                    ChatFragment.a(swipeRefreshLayoutFindViewById, this);
                }
            });
        } else {
            swipeRefreshLayoutFindViewById = null;
        }
        this.Q = swipeRefreshLayoutFindViewById;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            Configuration configuration2 = this.K;
            boolean z2 = configuration2.w;
            UjetStylesOptions ujetStylesOptions3 = configuration2.v;
            if (ujetStylesOptions3 != null && (chatStyles = ujetStylesOptions3.getChatStyles()) != null) {
                endChatButton = chatStyles.getEndChatButton();
            }
            this.x = new ChatOptionsMenuView(activity2, z2, endChatButton, p0(), new ChatOptionsMenuView.ChatMenuOptionsListener() { // from class: co.ujet.android.app.chat.ChatFragment$initChatOptionsMenuView$1
                @Override // co.ujet.android.app.chat.view.ChatOptionsMenuView.ChatMenuOptionsListener
                public final void a() {
                    BottomSheetUtil.Companion.a();
                }

                @Override // co.ujet.android.app.chat.view.ChatOptionsMenuView.ChatMenuOptionsListener
                public final void b() {
                    ChatFragment chatFragment = this.a;
                    int i = ChatFragment.I0;
                    chatFragment.a(false, -1);
                }

                @Override // co.ujet.android.app.chat.view.ChatOptionsMenuView.ChatMenuOptionsListener
                public final void c() {
                    ChatOptionsMenuView chatOptionsMenuView = this.a.x;
                    Bundle bundle2 = null;
                    if (Intrinsics.areEqual(chatOptionsMenuView != null ? chatOptionsMenuView.getEndChatButtonText() : null, this.a.getString(R.string.ujet_chat_exit))) {
                        ChatPresenter chatPresenter = this.a.r;
                        if (chatPresenter != null) {
                            chatPresenter.d("end_user");
                            return;
                        }
                        return;
                    }
                    final ChatFragment chatFragment = this.a;
                    Context context = chatFragment.getContext();
                    if (context == null) {
                        return;
                    }
                    BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
                    String string4 = context.getString(R.string.ujet_chat_end);
                    String string5 = context.getString(R.string.ujet_chat_end_dialog);
                    Intrinsics.checkNotNullExpressionValue(string5, "context.getString(R.string.ujet_chat_end_dialog)");
                    BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string4, string5, context.getString(R.string.ujet_common_end), context.getString(R.string.ujet_common_cancel), 33);
                    final FragmentManager childFragmentManager = chatFragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                    if (childFragmentManager.findFragmentByTag("EndChatConfirmationDialog") != null) {
                        return;
                    }
                    final String string6 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string6, "randomUUID().toString()");
                    Bundle arguments = basicAlertDialogFragmentA.getArguments();
                    if (arguments != null) {
                        arguments.putString("ARG_REQUEST_KEY", string6);
                        bundle2 = arguments;
                    }
                    basicAlertDialogFragmentA.setArguments(bundle2);
                    childFragmentManager.setFragmentResultListener(string6, chatFragment, new FragmentResultListener() { // from class: co.ujet.android.app.chat.ChatFragment$showEndChatConfirmationDialog$$inlined$showUniqueNow$default$1
                        /* JADX WARN: Code duplicated, block: B:29:0x007d  */
                        /* JADX WARN: Code duplicated, block: B:31:0x0081  */
                        public final void onFragmentResult(String str, Bundle bundle3) {
                            ChatPresenter chatPresenter2;
                            PostSessionTransferStatus postSessionTransferStatus;
                            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                            Intrinsics.checkNotNullParameter(bundle3, "resultBundle");
                            childFragmentManager.clearFragmentResultListener(string6);
                            BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                            if (BasicAlertDialogFragment.Companion.a(bundle3).ordinal() != 1) {
                                return;
                            }
                            ChatFragment chatFragment2 = chatFragment;
                            ChatPresenter chatPresenter3 = chatFragment2.r;
                            if (chatPresenter3 != null) {
                                if (!chatPresenter3.d.getRateRepository().a.getBoolean("co.ujet.android.post_session.required", false)) {
                                    chatPresenter2 = chatFragment2.r;
                                    if (chatPresenter2 != null) {
                                        chatPresenter2.d("end_user");
                                    }
                                } else {
                                    ChatPresenter chatPresenter4 = chatFragment2.r;
                                    if ((chatPresenter4 != null ? chatPresenter4.w : null) != ChatStatus.Queued) {
                                        if (chatPresenter4 == null || !chatPresenter4.d.getRateRepository().a.getBoolean("co.ujet.android.post_session.opt_in_required", false)) {
                                            chatFragment2.b(true, true);
                                            postSessionTransferStatus = PostSessionTransferStatus.InProgress;
                                        } else {
                                            postSessionTransferStatus = PostSessionTransferStatus.Ready;
                                        }
                                        UjetChatService ujetChatService = chatFragment2.F;
                                        if (ujetChatService != null) {
                                            ChatPresenter chatPresenter5 = chatFragment2.r;
                                            boolean z3 = chatPresenter5 != null ? chatPresenter5.d.getRateRepository().a.getBoolean("co.ujet.android.post_session.opt_in_required", false) : false;
                                            Intrinsics.checkNotNullParameter(postSessionTransferStatus, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                                            ChatManager chatManager = ujetChatService.k;
                                            if (chatManager != null) {
                                                chatManager.a(postSessionTransferStatus, z3);
                                            }
                                        }
                                    } else {
                                        chatPresenter2 = chatFragment2.r;
                                        if (chatPresenter2 != null) {
                                            chatPresenter2.d("end_user");
                                        }
                                    }
                                }
                            } else {
                                chatPresenter2 = chatFragment2.r;
                                if (chatPresenter2 != null) {
                                    chatPresenter2.d("end_user");
                                }
                            }
                            BottomSheetUtil.Companion.a();
                        }
                    });
                    basicAlertDialogFragmentA.showNow(childFragmentManager, "EndChatConfirmationDialog");
                }
            });
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            UjetStyle ujetStyleP1 = p0();
            Configuration configuration3 = this.K;
            this.y = new ChatActionsMenuView(activity3, ujetStyleP1, configuration3.v, configuration3.q, new ChatActionsMenuView.ChatActionsMenuListener() { // from class: co.ujet.android.app.chat.ChatFragment$initChatActionsMenuView$1
                @Override // co.ujet.android.app.chat.view.ChatActionsMenuView.ChatActionsMenuListener
                public final void a() {
                    BottomSheetUtil.Companion.a();
                }

                @Override // co.ujet.android.app.chat.view.ChatActionsMenuView.ChatActionsMenuListener
                public final void b() {
                    Lazy lazy = SmartActionManager.a;
                    Context context = this.a.getContext();
                    if (context == null) {
                        return;
                    }
                    SmartActionManager.a(context, SmartActionType.SELECT_PHOTO_FROM_LIBRARY, CommunicationType.Chat);
                }

                @Override // co.ujet.android.app.chat.view.ChatActionsMenuView.ChatActionsMenuListener
                public final void c() {
                    Lazy lazy = SmartActionManager.a;
                    Context context = this.a.getContext();
                    if (context == null) {
                        return;
                    }
                    SmartActionManager.a(context, SmartActionType.COBROWSE, CommunicationType.Chat);
                }

                @Override // co.ujet.android.app.chat.view.ChatActionsMenuView.ChatActionsMenuListener
                public final void d() {
                    Lazy lazy = SmartActionManager.a;
                    Context context = this.a.getContext();
                    if (context == null) {
                        return;
                    }
                    SmartActionManager.a(context, SmartActionType.TAKE_PHOTO, CommunicationType.Chat);
                }
            });
        }
        H(false);
        l(false);
        B(false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        c(viewInflate);
        ChatOptionsMenuView chatOptionsMenuView = this.x;
        if (chatOptionsMenuView != null) {
            String string4 = getString(R.string.ujet_chat_end);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_chat_end)");
            Intrinsics.checkNotNullParameter(string4, MessagingConstants.ContentCard.UIKeys.TEXT);
            chatOptionsMenuView.c.setText((CharSequence) string4);
        }
        this.f = !this.K.w;
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_chat, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.app.chat.ChatFragment$setupNavigationBarMenu$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                ChatFragment chatFragment = this.a;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = ChatFragment.I0;
                chatFragment.K(strValueOf);
                menuItem.setVisible(this.a.f);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.app.chat.ChatFragment$setupNavigationBarMenu$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                ChatInputBarLayout chatInputBarLayout2;
                boolean z3 = false;
                if (((Number) obj).intValue() == R.id.ujet_menu_item_more_options) {
                    Context context = this.a.getContext();
                    if (context == null) {
                        return Boolean.TRUE;
                    }
                    ChatFragment chatFragment = this.a;
                    ChatOptionsMenuView chatOptionsMenuView2 = chatFragment.x;
                    if (chatOptionsMenuView2 != null) {
                        BottomSheetUtil.Companion.a(context, chatFragment.h0, chatOptionsMenuView2, chatFragment.F0);
                        UjetChatService ujetChatService = chatFragment.F;
                        ViewExtensionsKt.setVisibility(chatOptionsMenuView2.d, (ujetChatService != null && ujetChatService.s && ujetChatService.t) && !ChatUtil.Companion.a(DownloadChatTranscriptVisibilityOption.HIDE_FROM_OPTIONS_MENU), 0, 8);
                    }
                    Context activity4 = this.a.getActivity();
                    if (activity4 != null && (chatInputBarLayout2 = this.a.w) != null) {
                        chatInputBarLayout2.hideKeyboard(activity4);
                    }
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            }
        });
        b(viewInflate);
        if (bundle != null) {
            this.b0 = true;
            a(bundle, viewInflate);
            if (bundle.getBoolean("ujetPostSessionOptInBannerVisibility", false)) {
                u(bundle.getBoolean("ujetPostSessionOptInBannerLoadingVisibility", false));
                this.j0 = true;
            } else if (bundle.getBoolean("ujetPostSessionChatInProgress", false)) {
                v();
            }
            a(bundle);
            this.s0 = bundle.getParcelableArrayList("ujetChatMediaAttachments");
            this.t0 = bundle.getBoolean("ujetChatMediaAttachmentsIsIntentLaunched");
            this.u0 = bundle.getBoolean("ujetChatMediaAttachmentsIsDownloadSucceeded");
            this.v0 = bundle.getString("ujetChatMediaAttachmentsMediaType");
            this.w0 = bundle.getInt("ujetChatMediaAttachmentsDownloadCount");
            this.A0 = bundle.getInt("ujetChatMediaAttachmentsAdapterPosition");
            this.y0 = bundle.getInt("ujetChatLastVisibleItemPosition");
        }
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        super.onDestroy();
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter != null) {
            ChatMessageDataSource chatMessageDataSource = chatAdapter.f;
            if (chatMessageDataSource != null) {
                chatMessageDataSource.a((ChatMessageChangeListener) null);
            }
            chatAdapter.f = null;
            chatAdapter.d();
            chatAdapter.notifyDataSetChanged();
        }
        this.u = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        CoroutineScope coroutineScope;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        this.t = null;
        this.v = null;
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.clearResources();
        }
        this.w = null;
        this.z = null;
        this.A = null;
        this.B = null;
        RecyclerView recyclerView = this.t;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.B0);
        }
        this.j = null;
        this.k = null;
        this.l = null;
        this.Q = null;
        this.p = null;
        this.P = null;
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            chatPresenter.m();
        }
        ChatPresenter chatPresenter2 = this.r;
        if (chatPresenter2 != null && (coroutineScope = chatPresenter2.v) != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, (CancellationException) null, 1, (Object) null);
        }
        WebFormState webFormState = WebFormState.NONE;
        Intrinsics.checkNotNullParameter(webFormState, "newState");
        Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
        WebFormState.a = webFormState;
        this.s = null;
        BottomSheetUtil.Companion.a();
        ChatOptionsMenuView chatOptionsMenuView = this.x;
        if (chatOptionsMenuView != null) {
            CoroutineScopeKt.cancel$default(chatOptionsMenuView.g, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void onPause() {
        UjetEventListener ujetEventListener;
        D0();
        Logger.b("Unbind UjetChatService to %s", getClass().getSimpleName());
        if (this.r != null) {
            UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
            Intrinsics.checkNotNullParameter("chat", "type");
            ujetEventNotificationManagerC.b = false;
            ujetEventNotificationManagerC.d = "chat";
            if (ujetEventNotificationManagerC.a && (ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener()) != null) {
                UjetEventType ujetEventType = UjetEventType.SessionPaused;
                ujetEventListener.onEvent(ujetEventType, EventNotificationDataHelper.b(ujetEventType, "chat"));
            }
        }
        this.N = true;
        super.onPause();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        String str;
        ChatStyles chatStyles;
        String str2;
        super.onResume();
        if (this.D) {
            ChatPresenter chatPresenter = this.r;
            if (chatPresenter != null && (str2 = this.E) != null && str2.length() != 0) {
                chatPresenter.n = true;
                chatPresenter.a.a(true, str2);
                chatPresenter.a.f(R.string.ujet_chat_exit);
            }
        } else {
            ChatPresenter chatPresenter2 = this.r;
            if (chatPresenter2 != null && (str = this.E) != null && str.length() != 0) {
                chatPresenter2.a.g(str);
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded() && ServiceUtil.a(activity, UjetChatService.class)) {
            activity.bindService(new Intent((Context) activity, (Class<?>) UjetChatService.class), this.G0, 0);
            this.C = true;
            Logger.b("Bind UjetChatService to %s", getClass().getSimpleName());
            ChatPresenter chatPresenter3 = this.r;
            if (chatPresenter3 != null) {
                chatPresenter3.o();
            }
            this.N = false;
        } else {
            ChatPresenter chatPresenter4 = this.r;
            if (chatPresenter4 != null) {
                chatPresenter4.a.l(true);
                chatPresenter4.a.B(false);
                chatPresenter4.a.H(false);
            }
        }
        if (this.H) {
            this.J.removeCallbacksAndMessages(null);
            if (this.I) {
                finish();
            } else if (isAdded()) {
                String string = getString(R.string.ujet_external_deflection_link_message);
                String string2 = getString(R.string.ujet_common_yes);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_common_yes)");
                String string3 = getString(R.string.ujet_common_no);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_common_no)");
                ConfirmationDialogFragment.Companion.a("ChatFragment", 10009, string, null, string2, string3).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
            }
        }
        UjetStylesOptions ujetStylesOptions = this.K.v;
        ChatHeaderStyle header = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getHeader();
        ChatStatusView chatStatusView = this.v;
        if (chatStatusView != null) {
            chatStatusView.a(header != null ? header.getTextContent() : null);
        }
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.updateActionIconsAlignment();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        String memberIdentity;
        Long messageIndex;
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        BottomSheetBehavior bottomSheetBehavior = this.P;
        bundle.putInt("ujetBottomSheetState", bottomSheetBehavior != null ? bottomSheetBehavior.getState() : 3);
        bundle.putInt("ujetBottomSheetErrorMsg", this.Z);
        bundle.putBoolean("ujetWebFormIsInProgress", this.U);
        bundle.putInt("ujetNewFormAdapterPosition", this.Y);
        bundle.putInt("ujetCurrentFormAdapterPosition", this.X);
        bundle.putString("ujetWebFormState", WebFormState.a.name());
        bundle.putString("ujetWebFormUrl", this.a0);
        bundle.putInt("ujetHeaderContainerHeight", this.h);
        ChatInputBarLayout chatInputBarLayout = this.w;
        bundle.putInt("ujetInputContainerHeight", chatInputBarLayout != null ? chatInputBarLayout.getMainInputContainerHeight() : 80);
        WebFormChatMessage webFormChatMessage = this.V;
        bundle.putInt("ujetWebFormChatMessageLocalId", webFormChatMessage != null ? webFormChatMessage.getLocalId() : 0);
        WebFormChatMessage webFormChatMessage2 = this.V;
        bundle.putString("ujetWebFormChatMessageSid", webFormChatMessage2 != null ? webFormChatMessage2.getSid() : null);
        WebFormChatMessage webFormChatMessage3 = this.V;
        bundle.putSerializable("ujetWebFormChatMessageWebForm", webFormChatMessage3 != null ? webFormChatMessage3.getWebForm() : null);
        WebFormChatMessage webFormChatMessage4 = this.V;
        if (webFormChatMessage4 == null || (memberIdentity = webFormChatMessage4.getMemberIdentity()) == null) {
            memberIdentity = "";
        }
        bundle.putString("ujetWebFormChatMessageMemberIdentity", memberIdentity);
        WebFormChatMessage webFormChatMessage5 = this.V;
        bundle.putLong("ujetWebFormChatMessageMessageIndex", (webFormChatMessage5 == null || (messageIndex = webFormChatMessage5.getMessageIndex()) == null) ? 0L : messageIndex.longValue());
        bundle.putBoolean("ujetPostSessionOptInBannerVisibility", this.j0);
        bundle.putBoolean("ujetPostSessionOptInBannerLoadingVisibility", this.k0);
        bundle.putBoolean("ujetPostSessionChatInProgress", this.i0);
        bundle.putBoolean("ujetChatTranscriptDownloadIsInProgress", this.l0);
        bundle.putBoolean("ujetChatTranscriptDownloadInitiatedFromInlineButton", this.m0);
        bundle.putInt("ujetChatTranscriptChatEndedMessageViewHolderAdapterPosition", this.o0);
        bundle.putInt("ujetChatTranscriptId", this.p0);
        bundle.putParcelableArrayList("ujetChatMediaAttachments", this.s0);
        bundle.putBoolean("ujetChatMediaAttachmentsIsIntentLaunched", this.t0);
        bundle.putBoolean("ujetChatMediaAttachmentsIsDownloadSucceeded", this.u0);
        bundle.putString("ujetChatMediaAttachmentsMediaType", this.v0);
        bundle.putInt("ujetChatMediaAttachmentsDownloadCount", this.w0);
        bundle.putInt("ujetChatMediaAttachmentsAdapterPosition", this.A0);
        bundle.putInt("ujetChatLastVisibleItemPosition", this.y0);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onStop() {
        super.onStop();
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.onStop();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void q(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        ChatStatusView chatStatusView = this.v;
        if (chatStatusView != null) {
            chatStatusView.a(str);
        }
    }

    public final void q0() {
        BottomSheetBehavior bottomSheetBehavior = this.P;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setHideable(true);
        }
        BottomSheetBehavior bottomSheetBehavior2 = this.P;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setState(5);
        }
        this.O = true;
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setQuickReplyButtonsBottomMargin(0);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.Q;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setPadding(swipeRefreshLayout.getPaddingLeft(), swipeRefreshLayout.getPaddingTop(), swipeRefreshLayout.getPaddingRight(), 0);
        }
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            chatPresenter.m();
        }
        this.U = false;
        this.X = -1;
        Job job = this.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        WebFormState webFormState = WebFormState.NONE;
        Intrinsics.checkNotNullParameter(webFormState, "newState");
        Intrinsics.checkNotNullParameter(webFormState, "<set-?>");
        WebFormState.a = webFormState;
        this.c0 = 3;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void s() {
        ChatMessageDataSource chatMessageDataSource;
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter == null || (chatMessageDataSource = chatAdapter.f) == null) {
            return;
        }
        chatMessageDataSource.s();
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final boolean t() {
        Unit unit;
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            ujetChatService.a(false);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit != null;
    }

    public final void u(boolean z) {
        FrameLayout frameLayout;
        ViewTreeObserver viewTreeObserver;
        Activity activity = getActivity();
        if (activity != null && isAdded()) {
            this.j0 = true;
            this.k0 = z;
            f(R.string.ujet_chat_exit);
            LinearLayout linearLayout = this.m;
            if (linearLayout != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.chat.ChatFragment$showPostSessionOptInBannerAnimation$1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2;
                        LinearLayout linearLayout2 = this.a.m;
                        if (linearLayout2 != null && (viewTreeObserver2 = linearLayout2.getViewTreeObserver()) != null) {
                            viewTreeObserver2.removeOnGlobalLayoutListener(this);
                        }
                        LinearLayout linearLayout3 = this.a.m;
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, linearLayout3 != null ? linearLayout3.getHeight() : 0.0f, 0.0f);
                        translateAnimation.setDuration(300L);
                        LinearLayout linearLayout4 = this.a.m;
                        if (linearLayout4 != null) {
                            linearLayout4.startAnimation(translateAnimation);
                        }
                    }
                });
            }
            LinearLayout linearLayout2 = this.m;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            if (z) {
                UjetProgressBar ujetProgressBar = this.o;
                if (ujetProgressBar != null) {
                    ujetProgressBar.setVisibility(0);
                }
                LinearLayout linearLayout3 = this.n;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
            } else {
                UjetProgressBar ujetProgressBar2 = this.o;
                if (ujetProgressBar2 != null) {
                    ujetProgressBar2.setVisibility(8);
                }
                LinearLayout linearLayout4 = this.n;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
            }
            SwipeRefreshLayout swipeRefreshLayout = this.Q;
            ViewGroup.LayoutParams layoutParams = swipeRefreshLayout != null ? swipeRefreshLayout.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.removeRule(2);
                layoutParams2.addRule(2, R.id.post_session_opt_in_banner_container);
                SwipeRefreshLayout swipeRefreshLayout2 = this.Q;
                if (swipeRefreshLayout2 != null) {
                    swipeRefreshLayout2.setLayoutParams(layoutParams2);
                }
            }
            ChatInputBarLayout chatInputBarLayout = this.w;
            if (chatInputBarLayout != null) {
                chatInputBarLayout.setChatInputVisible(activity, false);
            }
            BottomSheetBehavior bottomSheetBehavior = this.P;
            if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 4 || (frameLayout = this.p) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void u1() {
        if (!isAdded() || isStateSaved()) {
            return;
        }
        String string = getString(R.string.ujet_chat_post_session_survey_failed_to_load);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…on_survey_failed_to_load)");
        String string2 = getString(R.string.ujet_chat_form_close);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_chat_form_close)");
        ConfirmationDialogFragment.Companion.a("", string, string2, "ChatFragment", 5).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void v(boolean z) {
        FragmentActivity activity;
        if (isAdded()) {
            if (!z) {
                ChatAdapter chatAdapter = this.u;
                if (chatAdapter != null) {
                    TypingIndicatorView typingIndicatorView = this.B;
                    if (typingIndicatorView == null) {
                        return;
                    }
                    chatAdapter.i.remove(typingIndicatorView);
                    chatAdapter.d();
                    chatAdapter.notifyDataSetChanged();
                }
                this.B = null;
                return;
            }
            if (this.B != null || (activity = getActivity()) == null) {
                return;
            }
            TypingIndicatorView typingIndicatorView2 = new TypingIndicatorView(activity, p0());
            this.B = typingIndicatorView2;
            ChatAdapter chatAdapter2 = this.u;
            if (chatAdapter2 != null) {
                chatAdapter2.i.add(typingIndicatorView2);
                chatAdapter2.d();
                chatAdapter2.notifyDataSetChanged();
            }
        }
    }

    public final void v0() {
        this.J.postDelayed(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                ChatFragment.c(this.f$0);
            }
        }, 3000L);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void x(boolean z) {
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setEscalateEnabled(z);
        }
        this.e = z;
    }

    public final void x0() {
        getParentFragmentManager().setFragmentResultListener("ChatFragment", this, new FragmentResultListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda4
            public final void onFragmentResult(String str, Bundle bundle) {
                ChatFragment.a(this.f$0, str, bundle);
            }
        });
    }

    public final void y0() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).setMessage(R.string.ujet_escalation_dialog).setPositiveButton(R.string.ujet_common_yes, new DialogInterface.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatFragment.a(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton(R.string.ujet_common_no, new DialogInterface.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatFragment.b(this.f$0, dialogInterface, i);
            }
        }).create();
        alertDialogCreate.show();
        UjetStyle ujetStyleP0 = p0();
        View viewFindViewById = alertDialogCreate.findViewById(android.R.id.message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dialog.findViewById<Text…ew>(android.R.id.message)");
        UjetViewStyler.overrideTypeface(ujetStyleP0, (TextView) viewFindViewById);
        Button button = alertDialogCreate.getButton(-1);
        if (button != null) {
            button.setTypeface(p0().getTypeFace());
        }
        Button button2 = alertDialogCreate.getButton(-2);
        if (button2 == null) {
            return;
        }
        button2.setTypeface(p0().getTypeFace());
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void z(String str) {
        Intrinsics.checkNotNullParameter(str, "input");
        UjetChatService ujetChatService = this.F;
        if (ujetChatService == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        ujetChatService.A = str;
    }

    public static final void a(ChatFragment chatFragment, boolean z) {
        FragmentActivity activity = chatFragment.getActivity();
        if (activity == null) {
            return;
        }
        chatFragment.f = z;
        activity.invalidateOptionsMenu();
    }

    public static final void b(final ChatFragment chatFragment) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        FragmentActivity activity = chatFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_more_options);
        chatFragment.q0 = actionMenuItemViewA;
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.app.chat.ChatFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                ChatOptionsMenuView chatOptionsMenuView;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                if (!BottomSheetUtil.b ? (chatOptionsMenuView = this.a.t) != null : (chatOptionsMenuView = this.a.x) != null) {
                    chatOptionsMenuView.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, null, 246, null);
    }

    public static final void d(ChatFragment chatFragment) {
        ChatInputBarLayout chatInputBarLayout;
        ChatInputBarLayout chatInputBarLayout2;
        ChatInputBarLayout chatInputBarLayout3;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Rect rect = new Rect();
        View view = chatFragment.getView();
        if (view != null) {
            view.getWindowVisibleDisplayFrame(rect);
            int i = chatFragment.getResources().getDisplayMetrics().heightPixels;
            int height = view.getRootView().getHeight() - (rect.bottom - rect.top);
            boolean z = ((double) height) > ((double) i) * 0.15d;
            if (z && height != chatFragment.d0) {
                chatFragment.n1();
            }
            if (chatFragment.e) {
                if (z && (chatInputBarLayout3 = chatFragment.w) != null && chatInputBarLayout3.isEscalateButtonVisible()) {
                    ChatInputBarLayout chatInputBarLayout4 = chatFragment.w;
                    if (chatInputBarLayout4 != null) {
                        chatInputBarLayout4.setEscalateEnabled(false);
                    }
                } else if (!z && (chatInputBarLayout = chatFragment.w) != null && !chatInputBarLayout.isEscalateButtonVisible() && (chatInputBarLayout2 = chatFragment.w) != null) {
                    chatInputBarLayout2.setEscalateEnabled(true);
                }
            }
            chatFragment.d0 = height;
        }
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void O() {
        ChatTransport chatTransport;
        UjetChatService ujetChatService = this.F;
        if (ujetChatService == null || (chatTransport = ujetChatService.p) == null) {
            return;
        }
        chatTransport.onTypingStopped();
    }

    public final void c(View view) {
        int iDpToPx;
        this.o = (UjetProgressBar) view.findViewById(R.id.post_session_progress_bar);
        this.n = (LinearLayout) view.findViewById(R.id.post_session_opt_in_banner);
        TextView textView = (TextView) view.findViewById(R.id.post_session_opt_in_banner_title);
        if (textView != null) {
            textView.setTextColor(p0().getTextPrimaryColor());
            UjetViewStyler.overrideTypeface(p0(), textView);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.post_session_opt_in_banner_subtitle);
        if (textView2 != null) {
            textView2.setTextColor(p0().getTextSecondaryColor());
            UjetViewStyler.overrideTypeface(p0(), textView2);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.post_session_opt_in_banner_container);
        if (linearLayout != null) {
            Context context = getContext();
            int iDpToPx2 = -1;
            if (context != null) {
                Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ujet_post_session_opt_in_banner_background);
                InsetDrawable insetDrawable = drawable instanceof InsetDrawable ? (InsetDrawable) drawable : null;
                Drawable drawable2 = insetDrawable != null ? insetDrawable.getDrawable() : null;
                GradientDrawable gradientDrawable = drawable2 instanceof GradientDrawable ? (GradientDrawable) drawable2 : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(p0().getPrimaryBackgroundColor());
                }
                linearLayout.setBackground(new InsetDrawable((Drawable) gradientDrawable, (int) DesignUtil.dpToPx(context, -1), (int) DesignUtil.dpToPx(context, 1), (int) DesignUtil.dpToPx(context, -1), (int) DesignUtil.dpToPx(context, -1)));
            }
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.button_container);
            if (linearLayout2 != null) {
                linearLayout2.setOrientation(!Degrees.a(Degrees.a(linearLayout2.getContext())) ? 1 : 0);
            }
            FancyButton fancyButton = (FancyButton) linearLayout.findViewById(R.id.yes_button);
            if (fancyButton != null) {
                Intrinsics.checkNotNullExpressionValue(fancyButton, "findViewById<FancyButton>(R.id.yes_button)");
                UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
                fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ChatFragment.a(this.f$0, view2);
                    }
                });
                ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
                Context context2 = fancyButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context2)) {
                    ViewGroup.LayoutParams layoutParams = fancyButton.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    if (Degrees.b(Degrees.a(fancyButton.getContext()))) {
                        iDpToPx = -1;
                    } else {
                        Context context3 = fancyButton.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "context");
                        iDpToPx = (int) DesignUtil.dpToPx(context3, PushTemplateConstants.DefaultValues.CAROUSEL_MAX_BITMAP_HEIGHT);
                    }
                    layoutParams.width = iDpToPx;
                    fancyButton.setLayoutParams(layoutParams);
                }
            }
            FancyButton fancyButton2 = (FancyButton) linearLayout.findViewById(R.id.no_button);
            if (fancyButton2 != null) {
                Intrinsics.checkNotNullExpressionValue(fancyButton2, "findViewById<FancyButton>(R.id.no_button)");
                UjetViewStyler.styleInvertedButton(p0(), fancyButton2);
                fancyButton2.setCustomTypeFace(p0().getTypeFace());
                fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ChatFragment.b(this.f$0, view2);
                    }
                });
                ResizeTextAccessibilityUtil resizeTextAccessibilityUtil2 = ResizeTextAccessibilityUtil.INSTANCE;
                Context context4 = fancyButton2.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                if (resizeTextAccessibilityUtil2.isLargeTextAccessibilityEnabled(context4)) {
                    ViewGroup.LayoutParams layoutParams2 = fancyButton2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    if (!Degrees.b(Degrees.a(fancyButton2.getContext()))) {
                        Context context5 = fancyButton2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "context");
                        iDpToPx2 = (int) DesignUtil.dpToPx(context5, PushTemplateConstants.DefaultValues.CAROUSEL_MAX_BITMAP_HEIGHT);
                    }
                    layoutParams2.width = iDpToPx2;
                    fancyButton2.setLayoutParams(layoutParams2);
                }
            }
        } else {
            linearLayout = null;
        }
        this.m = linearLayout;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void f(boolean z) {
        UjetProgressBar ujetProgressBar = this.s;
        if (ujetProgressBar == null) {
            return;
        }
        ujetProgressBar.setVisibility(z ? 0 : 8);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void h(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (!z) {
                ChatAdapter chatAdapter = this.u;
                if (chatAdapter != null) {
                    ChatDismissView chatDismissView = this.A;
                    ArrayList arrayList = chatAdapter.i;
                    if (chatDismissView != null) {
                        arrayList.remove(chatDismissView);
                        chatAdapter.d();
                        chatAdapter.notifyDataSetChanged();
                    }
                }
                this.A = null;
                return;
            }
            f(R.string.ujet_chat_exit);
            if (this.A == null) {
                ChatDismissView chatDismissView2 = new ChatDismissView(activity, p0());
                chatDismissView2.setResumeChatButtonClickListener(new Function0<Unit>() { // from class: co.ujet.android.app.chat.ChatFragment$setDismissViewVisible$1$1
                    {
                        super(0);
                    }

                    public final Object invoke() {
                        final ChatPresenter chatPresenter = this.a.r;
                        if (chatPresenter != null) {
                            chatPresenter.o = true;
                            chatPresenter.a(false);
                            chatPresenter.a.f(R.string.ujet_chat_end);
                            chatPresenter.a.H(true);
                            chatPresenter.f.a(chatPresenter.i, new GetSelectedMenuId.RequestValues(chatPresenter.b.c), new UseCase.UseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.app.chat.ChatPresenter$onChatResumeClicked$1
                                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                public final void a(Object obj) {
                                    GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                                    Intrinsics.checkNotNullParameter(responseValue, "response");
                                    final ChatPresenter chatPresenter2 = chatPresenter;
                                    chatPresenter2.f.a(chatPresenter2.h, new GetMenu.RequestValues(responseValue.a, chatPresenter2.b.c, true), new UseCase.UseCaseCallback<GetMenu.ResponseValue>() { // from class: co.ujet.android.app.chat.ChatPresenter$resumeChatForMenu$1
                                        /* JADX WARN: Code duplicated, block: B:27:0x0068 A[PHI: r4
  0x0068: PHI (r4v3 co.ujet.android.app.chat.ChatContract$View) = (r4v2 co.ujet.android.app.chat.ChatContract$View), (r4v6 co.ujet.android.app.chat.ChatContract$View) binds: [B:26:0x0066, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
                                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                        public final void a(Object obj2) {
                                            ChatContract.View view;
                                            GetMenu.ResponseValue responseValue2 = (GetMenu.ResponseValue) obj2;
                                            Intrinsics.checkNotNullParameter(responseValue2, "response");
                                            Menu menu = responseValue2.a;
                                            ChatChannel chatChannel = menu.getChannels().getChatChannel();
                                            boolean z2 = false;
                                            if (chatChannel != null) {
                                                ChatPresenter chatPresenter3 = chatPresenter2;
                                                if (chatChannel.getIsEnabled()) {
                                                    chatPresenter3.e.Q();
                                                    return;
                                                }
                                                if (chatChannel.c()) {
                                                    chatPresenter3.n = true;
                                                    chatPresenter3.a.a(true, (String) null);
                                                    chatPresenter3.a.f(R.string.ujet_chat_exit);
                                                    return;
                                                } else {
                                                    if (chatChannel.e()) {
                                                        chatPresenter3.a.T0();
                                                        return;
                                                    }
                                                    view = chatPresenter3.a;
                                                    List<Channel> enabledChannels = menu.getEnabledChannels();
                                                    if ((enabledChannels != null ? enabledChannels.size() : 0) > 0) {
                                                        z2 = true;
                                                    }
                                                }
                                            } else {
                                                view = chatPresenter2.a;
                                                List<Channel> enabledChannels2 = menu.getEnabledChannels();
                                                if ((enabledChannels2 != null ? enabledChannels2.size() : 0) > 0) {
                                                    z2 = true;
                                                }
                                            }
                                            view.q(z2);
                                        }

                                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                        public final void onError() {
                                            ChatPresenter chatPresenter3 = chatPresenter2;
                                            chatPresenter3.o = false;
                                            chatPresenter3.a.q(false);
                                        }
                                    });
                                }

                                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                                public final void onError() {
                                    Logger.c("Can't resume chat: can't get selected menu ID", new Object[0]);
                                    chatPresenter.a.i();
                                    chatPresenter.b(false);
                                    chatPresenter.o = false;
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                });
                chatDismissView2.setNewChatButtonClickListener(new Function0<Unit>() { // from class: co.ujet.android.app.chat.ChatFragment$setDismissViewVisible$1$2
                    {
                        super(0);
                    }

                    public final Object invoke() {
                        ChatPresenter chatPresenter = this.a.r;
                        if (chatPresenter != null) {
                            chatPresenter.a(false);
                            chatPresenter.a.H(false);
                            chatPresenter.e.C("dismissed");
                            chatPresenter.e.t();
                            chatPresenter.a.L1();
                            chatPresenter.b(true);
                        }
                        return Unit.INSTANCE;
                    }
                });
                ChatAdapter chatAdapter2 = this.u;
                if (chatAdapter2 != null) {
                    chatAdapter2.i.add(chatDismissView2);
                    chatAdapter2.d();
                    chatAdapter2.notifyDataSetChanged();
                }
                this.A = chatDismissView2;
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void i(int i) {
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(stringRes)");
        g(string);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void q(boolean z) {
        if (z) {
            String string = getString(R.string.ujet_message_chat_deflection_overcapacity);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_deflection_overcapacity)");
            if (!isAdded() || isStateSaved()) {
                return;
            }
            Intrinsics.checkNotNullParameter(string, "errorMessage");
            AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("message", string);
            bundle.putBoolean(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, true);
            bundle.putString("args_request_key", "ChatFragment");
            bundle.putInt("args_request_code", 1);
            alertDialogFragment.setArguments(bundle);
            alertDialogFragment.show(getParentFragmentManager(), "AlertDialogFragment");
            return;
        }
        String string2 = getString(R.string.ujet_message_chat_deflection_overcapacity);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…_deflection_overcapacity)");
        if (!isAdded() || isStateSaved()) {
            return;
        }
        Intrinsics.checkNotNullParameter(string2, "errorMessage");
        AlertDialogFragment alertDialogFragment2 = new AlertDialogFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("message", string2);
        bundle2.putBoolean(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, true);
        bundle2.putString("args_request_key", "ChatFragment");
        bundle2.putInt("args_request_code", 2);
        alertDialogFragment2.setArguments(bundle2);
        alertDialogFragment2.show(getParentFragmentManager(), "AlertDialogFragment");
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final void t(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            Intrinsics.checkNotNullParameter(str, "message");
            ChatTransport chatTransport = ujetChatService.p;
            if (chatTransport == null) {
                Logger.f("Chat client hasn't been initialized", new Object[0]);
                return;
            }
            ChatManager chatManager = ujetChatService.k;
            if (chatManager == null || !chatManager.i) {
                chatTransport.sendMessagePreview(ChatMessagePreview.INSTANCE.from(str));
            } else {
                Logger.d("End user is in task va session, chat preview not sent", new Object[0]);
            }
        }
    }

    public static final void b(ChatFragment chatFragment, View view) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        ChatPresenter chatPresenter = chatFragment.r;
        if (chatPresenter != null) {
            chatPresenter.d("end_user");
        }
    }

    public static final void f(ChatFragment chatFragment) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        chatFragment.I = true;
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void g(int i) {
        this.o0 = i;
        RecyclerView recyclerView = this.t;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
        this.n0 = viewHolderFindViewHolderForAdapterPosition instanceof ChatEndedMessageViewHolder ? (ChatEndedMessageViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
        a(true, -1);
    }

    public final void k(int i) {
        UjetChatService ujetChatService = this.F;
        if (ujetChatService != null) {
            ChatManager chatManager = ujetChatService.k;
            if (chatManager != null) {
                chatManager.a(i);
                return;
            }
            return;
        }
        this.e0 = i;
        String string = getString(R.string.ujet_chat_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_title)");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.r0 = upperCase;
        L(upperCase);
    }

    public final boolean a(Uri uri, File file) throws FileNotFoundException {
        FileInputStream fileInputStream;
        Context context = getContext();
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (uri != null) {
            if (file != null) {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                fileInputStream = null;
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
            if (fileInputStream != null) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        try {
                            ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, (Object) null);
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                            return true;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(fileInputStream, th3);
                            throw th4;
                        }
                    }
                }
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            }
        }
        if (uri != null) {
            DocumentsContract.deleteDocument(contentResolver, uri);
        }
        return false;
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void b(SendableChatMessage sendableChatMessage) {
        Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
            chatPresenter.e.a(sendableChatMessage);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void d(boolean z) {
        ChatInputBarLayout chatInputBarLayout;
        ChatActionsMenuStyle chatActionsMenuStyle;
        IconStyle cobrowseIcon;
        ChatActionsMenuView chatActionsMenuView = this.y;
        boolean z2 = chatActionsMenuView != null && z && ((chatActionsMenuStyle = chatActionsMenuView.a) == null || (cobrowseIcon = chatActionsMenuStyle.getCobrowseIcon()) == null || cobrowseIcon.getVisible());
        Lazy lazy = SmartActionManager.a;
        CommunicationType communicationType = CommunicationType.Chat;
        ChatActionsMenuView chatActionsMenuView2 = this.y;
        SmartActionManager.a(communicationType, chatActionsMenuView2 != null ? chatActionsMenuView2.getD() : null, z2);
        if (!z2 || (chatInputBarLayout = this.w) == null) {
            return;
        }
        chatInputBarLayout.showChatActionsMenuButton();
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void f(int i) {
        ChatOptionsMenuView chatOptionsMenuView;
        if (isAdded() && (chatOptionsMenuView = this.x) != null) {
            String string = getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(stringId)");
            Intrinsics.checkNotNullParameter(string, MessagingConstants.ContentCard.UIKeys.TEXT);
            chatOptionsMenuView.c.setText((CharSequence) string);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void g() {
        if (!isAdded() || isStateSaved()) {
            return;
        }
        ConnectivityDialogFragment connectivityDialogFragment = (ConnectivityDialogFragment) this.C0.getValue();
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        connectivityDialogFragment.show(parentFragmentManager, "Connectivity Dialog Fragment");
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void k(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            if (z) {
                int i = UjetSurveyActivity.i;
                Intrinsics.checkNotNullParameter(activity, "context");
                Intent intent = new Intent((Context) activity, (Class<?>) UjetSurveyActivity.class);
                intent.addFlags(268435456);
                intent.addFlags(131072);
                intent.putExtra("new_comm_state", z);
                activity.startActivity(intent);
                return;
            }
            int i2 = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }

    public static final void a(ChatFragment chatFragment, Uri uri) {
        Context context;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        if (uri != null) {
            File file = chatFragment.g;
            if (file != null && (context = chatFragment.getContext()) != null) {
                Intrinsics.checkNotNullExpressionValue(context, "context");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(file, "sourceFile");
                Intrinsics.checkNotNullParameter(uri, "destinationUri");
                try {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                ByteStreamsKt.copyTo(fileInputStream, outputStreamOpenOutputStream, 4096);
                                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                outputStreamOpenOutputStream.flush();
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(outputStreamOpenOutputStream, th3);
                                throw th4;
                            }
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            BottomSheetUtil.Companion.a();
        } else {
            Logger.b("User did not save the chat transcript pdf file.", new Object[0]);
        }
        chatFragment.l0 = false;
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void b(boolean z, boolean z2) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        if (z && (linearLayout2 = this.m) != null && linearLayout2.getVisibility() == 8) {
            u(z2);
            return;
        }
        if (z || (linearLayout = this.m) == null || linearLayout.getVisibility() != 0) {
            return;
        }
        this.j0 = false;
        LinearLayout linearLayout3 = this.m;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        UjetProgressBar ujetProgressBar = this.o;
        if (ujetProgressBar != null) {
            ujetProgressBar.setVisibility(8);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.Q;
        ViewGroup.LayoutParams layoutParams = swipeRefreshLayout != null ? swipeRefreshLayout.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(2, R.id.chat_input_bar_layout);
            SwipeRefreshLayout swipeRefreshLayout2 = this.Q;
            if (swipeRefreshLayout2 == null) {
                return;
            }
            swipeRefreshLayout2.setLayoutParams(layoutParams2);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void t(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            if (z) {
                int i = UjetCsatActivity.i;
                Intrinsics.checkNotNullParameter(activity, "context");
                Intent intent = new Intent((Context) activity, (Class<?>) UjetCsatActivity.class);
                intent.addFlags(268435456);
                intent.addFlags(131072);
                intent.putExtra("new_comm_state", true);
                activity.startActivity(intent);
                return;
            }
            int i2 = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    public static final void b(ChatFragment chatFragment, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        ChatInputBarLayout chatInputBarLayout = chatFragment.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.invokeFocusEventOnEscalateButton();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void H(boolean z) {
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        ChatInputBarLayout chatInputBarLayout = this.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setChatInputVisible(activity, z);
        }
        BottomSheetBehavior bottomSheetBehavior = this.P;
        if (bottomSheetBehavior == null) {
            return;
        }
        int i = this.h;
        ChatInputBarLayout chatInputBarLayout2 = this.w;
        bottomSheetBehavior.setPeekHeight(i + (chatInputBarLayout2 != null ? chatInputBarLayout2.getMainInputContainerHeight() : 80));
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "filename");
        if (isAdded()) {
            UjetChatService ujetChatService = this.F;
            if (ujetChatService != null) {
                ujetChatService.E = true;
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Intent intent = new Intent((Context) activity, (Class<?>) UjetMediaPreviewActivity.class);
            intent.putExtra("photo", str);
            startActivity(intent);
        }
    }

    public static final void a(ChatFragment chatFragment) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        chatFragment.L(chatFragment.r0);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "url");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            try {
                Injection.e(activity).d(str, str2);
                startActivity(intent);
                this.H = true;
                this.J.postDelayed(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatFragment.f(this.f$0);
                    }
                }, H0);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText((Context) activity, R.string.ujet_invalid_url_message, 1).show();
                Logger.d("Invalid url configured in external deflection link", new Object[0]);
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(BiometricsVerification biometricsVerification) {
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Lazy lazy = SmartActionManager.a;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        SmartActionManager.a(biometricsVerification, parentFragmentManager, true);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void g(String str) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(str, "message");
        if (isAdded() && (activity = getActivity()) != null) {
            Toast.makeText((Context) activity, (CharSequence) str, 1).show();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void l(boolean z) {
        ChatOptionsMenuView chatOptionsMenuView;
        if (isAdded() && (chatOptionsMenuView = this.x) != null) {
            chatOptionsMenuView.c.setEnabled(z);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void v() {
        ChatStyles chatStyles;
        PostSessionStyle postSession;
        BorderStyle border;
        ChatStyles chatStyles2;
        PostSessionStyle postSession2;
        BorderStyle border2;
        Integer width;
        ChatStyles chatStyles3;
        PostSessionStyle postSession3;
        Context activity = getActivity();
        if (activity == null || !isAdded() || this.i0) {
            return;
        }
        v(true);
        SwipeRefreshLayout swipeRefreshLayout = this.Q;
        float height = swipeRefreshLayout != null ? swipeRefreshLayout.getHeight() : 0.0f;
        SwipeRefreshLayout swipeRefreshLayout2 = this.Q;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setVisibility(0);
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -height, 0.0f);
        translateAnimation.setDuration(300L);
        SwipeRefreshLayout swipeRefreshLayout3 = this.Q;
        if (swipeRefreshLayout3 != null) {
            swipeRefreshLayout3.startAnimation(translateAnimation);
        }
        f(R.string.ujet_chat_exit);
        ChatStatusView chatStatusView = this.v;
        if (chatStatusView != null) {
            chatStatusView.a("");
        }
        this.i0 = true;
        SwipeRefreshLayout swipeRefreshLayout4 = this.Q;
        String color = null;
        if (swipeRefreshLayout4 != null) {
            StyleUtil styleUtil = StyleUtil.INSTANCE;
            UjetStylesOptions ujetStylesOptions = this.K.v;
            int colorResIdByName = styleUtil.getColorResIdByName(activity, (ujetStylesOptions == null || (chatStyles3 = ujetStylesOptions.getChatStyles()) == null || (postSession3 = chatStyles3.getPostSession()) == null) ? null : postSession3.getBackgroundColor());
            if (colorResIdByName == 0) {
                colorResIdByName = co.ujet.android.ui.R.color.ujet_primary;
            }
            swipeRefreshLayout4.setBackgroundColor(ContextCompat.getColor(activity, colorResIdByName));
            int iDpToPx = (int) DesignUtil.dpToPx(activity, 12);
            swipeRefreshLayout4.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        }
        UjetStylesOptions ujetStylesOptions2 = this.K.v;
        int iDpToPx2 = (ujetStylesOptions2 == null || (chatStyles2 = ujetStylesOptions2.getChatStyles()) == null || (postSession2 = chatStyles2.getPostSession()) == null || (border2 = postSession2.getBorder()) == null || (width = border2.getWidth()) == null || width.intValue() != 0) ? (int) DesignUtil.dpToPx(activity, 1) : 0;
        Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.ujet_post_session_chat_background);
        GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(p0().getPrimaryBackgroundColor());
        }
        StyleUtil styleUtil2 = StyleUtil.INSTANCE;
        UjetStylesOptions ujetStylesOptions3 = this.K.v;
        if (ujetStylesOptions3 != null && (chatStyles = ujetStylesOptions3.getChatStyles()) != null && (postSession = chatStyles.getPostSession()) != null && (border = postSession.getBorder()) != null) {
            color = border.getColor();
        }
        int colorResIdByName2 = styleUtil2.getColorResIdByName(activity, color);
        if (colorResIdByName2 != 0) {
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(iDpToPx2, ContextCompat.getColor(activity, colorResIdByName2));
            }
        } else if (gradientDrawable != null) {
            colorResIdByName2 = co.ujet.android.ui.R.color.ujet_chat_post_session_border_color;
            gradientDrawable.setStroke(iDpToPx2, ContextCompat.getColor(activity, colorResIdByName2));
        }
        RecyclerView recyclerView = this.t;
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            recyclerView.setPadding(recyclerView.getPaddingLeft(), (int) DesignUtil.dpToPx(context, 10), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
            recyclerView.setLayoutParams(layoutParams);
            recyclerView.setBackground(gradientDrawable);
        }
    }

    public final void a(boolean z, int i) {
        Context context = getContext();
        File file = new File(context != null ? context.getCacheDir() : null, "ChatTranscript");
        if (!file.exists()) {
            file.mkdir();
        }
        this.l0 = true;
        this.m0 = z;
        ChatPresenter chatPresenter = this.r;
        if (i == -1) {
            if (chatPresenter != null) {
                chatPresenter.a(file, z);
            }
        } else if (chatPresenter != null) {
            chatPresenter.a(file, i, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    public static final void a(ChatFragment chatFragment, String str, Uri uri) {
        String str2;
        boolean zA;
        String cacheFilePath;
        boolean zA2;
        String cacheFilePath2;
        ArrayList arrayList;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "$mimeType");
        Unit unit = null;
        if (uri != null) {
            chatFragment.getClass();
            if (StringsKt.contains$default(str, "/", false, 2, (Object) null)) {
                List listSplit = new Regex("/").split(str, 0);
                if (!listSplit.isEmpty()) {
                    ListIterator listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listEmptyList = CollectionsKt.emptyList();
                            break;
                        } else if (((String) listIterator.previous()).length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                if (strArr.length == 0) {
                    str2 = "document";
                } else {
                    str2 = strArr[0];
                    int iHashCode = str2.hashCode();
                    if (iHashCode != 3556653) {
                        if (iHashCode != 100313435) {
                            if (iHashCode == 1554253136 && str2.equals("application")) {
                                str2 = "document";
                            }
                        } else if (str2.equals(MessagingConstants.ContentCard.UIKeys.IMAGE)) {
                            str2 = "photo";
                        }
                    } else if (str2.equals(MessagingConstants.ContentCard.UIKeys.TEXT)) {
                        str2 = "document";
                    }
                }
            } else {
                str2 = "document";
            }
            chatFragment.v0 = str2;
            ArrayList arrayList2 = chatFragment.s0;
            int size = arrayList2 != null ? arrayList2.size() : 0;
            int i = chatFragment.w0;
            MediaFile mediaFile = (i >= size || (arrayList = chatFragment.s0) == null) ? null : (MediaFile) arrayList.get(i);
            if (chatFragment.t0) {
                try {
                    zA2 = chatFragment.a(uri, (mediaFile == null || (cacheFilePath2 = mediaFile.getCacheFilePath()) == null) ? null : new File(cacheFilePath2));
                } catch (Exception e) {
                    e.printStackTrace();
                    zA2 = false;
                }
                chatFragment.a(Integer.valueOf(size), zA2);
                int i2 = chatFragment.w0 + 1;
                chatFragment.w0 = i2;
                if (i2 < size) {
                    ArrayList arrayList3 = chatFragment.s0;
                    int iIndexOf = arrayList3 != null ? CollectionsKt.indexOf(arrayList3, mediaFile) : -1;
                    ArrayList arrayList4 = chatFragment.s0;
                    unit = arrayList4 != null ? (MediaFile) arrayList4.get(iIndexOf + 1) : null;
                    if (unit != null) {
                        String filename = unit.getFilename();
                        if (filename == null) {
                            filename = "";
                        }
                        String strSubstringAfterLast = StringsKt.substringAfterLast(filename, '.', "");
                        MimeTypeMap singleton = MimeTypeMap.getSingleton();
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        String lowerCase = strSubstringAfterLast.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        chatFragment.g(singleton.getMimeTypeFromExtension(lowerCase), filename);
                    }
                } else {
                    chatFragment.t0 = false;
                    chatFragment.w0 = 0;
                    chatFragment.E0();
                }
            } else {
                try {
                    zA = chatFragment.a(uri, (mediaFile == null || (cacheFilePath = mediaFile.getCacheFilePath()) == null) ? null : new File(cacheFilePath));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    zA = false;
                }
                ArrayList arrayList5 = chatFragment.s0;
                chatFragment.a((Integer) (arrayList5 != null ? Integer.valueOf(arrayList5.size()) : null), zA);
                chatFragment.E0();
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            chatFragment.u0 = false;
            chatFragment.E0();
        }
    }

    public static final void c(ChatFragment chatFragment) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        UjetBaseActivity activity = chatFragment.getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (ujetBaseActivity != null && chatFragment.isAdded()) {
            ActionBar supportActionBar = ujetBaseActivity.getSupportActionBar();
            CharSequence title = supportActionBar != null ? supportActionBar.getTitle() : null;
            String string = chatFragment.getString(R.string.ujet_chat_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_title)");
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (!Intrinsics.areEqual(title, upperCase) || (accessibilityManager = chatFragment.R) == null) {
                return;
            }
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            String string2 = chatFragment.getString(R.string.ujet_chat_agent_assignment_announcement_talkback);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…nt_announcement_talkback)");
            accessibilityUtil.invokeTalkbackAnnouncementEvent(accessibilityManager, string2);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void c(boolean z) {
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter != null) {
            chatAdapter.d = Boolean.valueOf(z);
        }
    }

    public static final void c(ChatFragment chatFragment, View view) {
        UjetChatService ujetChatService;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        if (WebFormState.a == WebFormState.ERROR) {
            chatFragment.g0 = true;
            WebFormChatMessage webFormChatMessage = chatFragment.V;
            if (webFormChatMessage != null && (ujetChatService = chatFragment.F) != null) {
                ujetChatService.a(webFormChatMessage, "", chatFragment.getContext());
            }
            chatFragment.q0();
            return;
        }
        if (!chatFragment.isAdded() || chatFragment.isStateSaved()) {
            return;
        }
        String string = chatFragment.getString(R.string.ujet_chat_form_close_form_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…lose_form_dialog_message)");
        String string2 = chatFragment.getString(R.string.ujet_chat_form_close_form_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…_close_form_dialog_title)");
        String upperCase = string2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String string3 = chatFragment.getString(R.string.ujet_chat_form_close_dialog_close_btn);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_…m_close_dialog_close_btn)");
        String string4 = chatFragment.getString(R.string.ujet_common_cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_common_cancel)");
        ConfirmationDialogFragment.Companion.a("ChatFragment", 3, upperCase, string, string3, string4).show(chatFragment.getParentFragmentManager(), "Confirmation Dialog Fragment");
    }

    public static final void a(ChatFragment chatFragment, View view) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        UjetChatService ujetChatService = chatFragment.F;
        if (ujetChatService != null) {
            PostSessionTransferStatus postSessionTransferStatus = PostSessionTransferStatus.InProgress;
            Intrinsics.checkNotNullParameter(postSessionTransferStatus, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            ChatManager chatManager = ujetChatService.k;
            if (chatManager != null) {
                chatManager.a(postSessionTransferStatus, true);
            }
        }
        LinearLayout linearLayout = chatFragment.n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        UjetProgressBar ujetProgressBar = chatFragment.o;
        if (ujetProgressBar != null) {
            ujetProgressBar.setVisibility(0);
        }
        chatFragment.k0 = true;
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(ChatMessage chatMessage, int i) {
        RecyclerView recyclerView = this.t;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        this.y0 = linearLayoutManager != null ? linearLayoutManager.findLastVisibleItemPosition() : -1;
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter == null || chatMessage == null) {
            return;
        }
        chatPresenter.a(chatMessage, i);
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(ContentCardButton contentCardButton, ContentCard contentCard, int i) {
        Intrinsics.checkNotNullParameter(contentCardButton, "button");
        Intrinsics.checkNotNullParameter(contentCard, "contentCard");
        String title = contentCard.getTitle();
        if (title != null) {
            ChatPresenter chatPresenter = this.r;
            if (chatPresenter != null) {
                HashMap<String, Object> eventParams = contentCardButton.getEventParams();
                String title2 = contentCard.getTitle();
                String title3 = contentCardButton.getTitle();
                Injection.c();
                if (eventParams == null) {
                    eventParams = new HashMap<>();
                }
                Intrinsics.checkNotNullParameter(eventParams, "eventData");
                UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
                if (ujetEventListener != null) {
                    ujetEventListener.onEvent(UjetEventType.ContentCardClicked, eventParams);
                    Unit unit = Unit.INSTANCE;
                }
                Communication ongoingCommunication = chatPresenter.d.getOngoingCommunication();
                EventRequest.EventRequestPayload eventRequestPayload = new EventRequest.EventRequestPayload(title2, title3, null, 4);
                Intrinsics.checkNotNullParameter("content_card_button_clicked", "name");
                Intrinsics.checkNotNullParameter(eventRequestPayload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
                chatPresenter.j.a(ongoingCommunication.getA(), ongoingCommunication.getId(), new EventRequest(new EventRequest.EventRequestData("content_card_button_clicked", eventRequestPayload)));
            }
            Boolean autoReply = contentCardButton.getAutoReply();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(autoReply, bool)) {
                if (this.T.containsKey(Integer.valueOf(i))) {
                    return;
                }
                ChatPresenter chatPresenter2 = this.r;
                if (chatPresenter2 != null) {
                    Intrinsics.checkNotNullParameter(title, "message");
                    chatPresenter2.e.H(title);
                }
                this.T.put(Integer.valueOf(i), bool);
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(ContentCard contentCard) {
        Intrinsics.checkNotNullParameter(contentCard, "contentCard");
        ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            HashMap<String, Object> eventParams = contentCard.getEventParams();
            String title = contentCard.getTitle();
            Injection.c();
            if (eventParams == null) {
                eventParams = new HashMap<>();
            }
            Intrinsics.checkNotNullParameter(eventParams, "eventData");
            UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
            if (ujetEventListener != null) {
                ujetEventListener.onEvent(UjetEventType.ContentCardClicked, eventParams);
                Unit unit = Unit.INSTANCE;
            }
            Communication ongoingCommunication = chatPresenter.d.getOngoingCommunication();
            EventRequest.EventRequestPayload eventRequestPayload = new EventRequest.EventRequestPayload(title, null, null, 6);
            Intrinsics.checkNotNullParameter("content_card_clicked", "name");
            Intrinsics.checkNotNullParameter(eventRequestPayload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
            chatPresenter.j.a(ongoingCommunication.getA(), ongoingCommunication.getId(), new EventRequest(new EventRequest.EventRequestData("content_card_clicked", eventRequestPayload)));
        }
    }

    public static final void a(SwipeRefreshLayout swipeRefreshLayout, ChatFragment chatFragment) {
        Intrinsics.checkNotNullParameter(swipeRefreshLayout, "$this_apply");
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        swipeRefreshLayout.setRefreshing(false);
        if (!chatFragment.M || chatFragment.L) {
            return;
        }
        chatFragment.L = true;
        ChatPresenter chatPresenter = chatFragment.r;
        if (chatPresenter != null) {
            chatPresenter.e.M();
        }
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(ArrayList arrayList, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "mediaType");
        if (arrayList == null || !arrayList.isEmpty()) {
            this.s0 = arrayList;
            this.v0 = str;
            this.A0 = i;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MediaFile mediaFile = (MediaFile) it.next();
                    MediaFile.Type type = mediaFile.getType();
                    String filename = mediaFile.getFilename();
                    if (filename == null) {
                        filename = "";
                    }
                    String strSubstringAfterLast = StringsKt.substringAfterLast(filename, '.', "");
                    MimeTypeMap singleton = MimeTypeMap.getSingleton();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String lowerCase = strSubstringAfterLast.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                    int i2 = type == null ? -1 : WhenMappings.a[type.ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        a(Integer.valueOf(arrayList.size()), a(mediaFile));
                    } else {
                        UjetChatService ujetChatService = this.F;
                        if (ujetChatService != null) {
                            ujetChatService.E = true;
                        }
                        RecyclerView recyclerView = this.t;
                        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        this.y0 = linearLayoutManager != null ? linearLayoutManager.findLastVisibleItemPosition() : -1;
                        g(mimeTypeFromExtension, filename);
                    }
                }
            }
            if (Intrinsics.areEqual(str, "photo") || Intrinsics.areEqual(str, "video")) {
                E0();
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(VirtualAgentQuickReplyChatMessage virtualAgentQuickReplyChatMessage, QuickReplyButton quickReplyButton) {
        Intrinsics.checkNotNullParameter(virtualAgentQuickReplyChatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(quickReplyButton, "quickReplyButton");
        final ChatPresenter chatPresenter = this.r;
        if (chatPresenter != null) {
            Intrinsics.checkNotNullParameter(virtualAgentQuickReplyChatMessage, "chatMessage");
            Intrinsics.checkNotNullParameter(quickReplyButton, "quickReplyButton");
            virtualAgentQuickReplyChatMessage.setQuickReplyButtonsVisible(false);
            chatPresenter.a.g1();
            if (quickReplyButton instanceof EscalationButton) {
                chatPresenter.e.X();
                return;
            }
            if (quickReplyButton instanceof DeflectToEmailButton) {
                final DeflectToEmailButton deflectToEmailButton = (DeflectToEmailButton) quickReplyButton;
                chatPresenter.f.b(chatPresenter.g, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.chat.ChatPresenter$showEmail$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                        Intrinsics.checkNotNullParameter(responseValue, "response");
                        ChatPresenter chatPresenter2 = chatPresenter;
                        boolean zJ = responseValue.a.j();
                        String strH = responseValue.a.h();
                        Intrinsics.checkNotNullExpressionValue(strH, "response.company.supportEmail");
                        String menuPath = deflectToEmailButton.getMenuPath();
                        String deflectionType = deflectToEmailButton.getDeflectionType();
                        int escalationId = deflectToEmailButton.getEscalationId();
                        if (zJ) {
                            chatPresenter2.a.a(deflectionType, escalationId);
                        } else {
                            chatPresenter2.a.a(strH, menuPath, deflectionType);
                            chatPresenter2.e.t();
                        }
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        chatPresenter.a.i(R.string.ujet_error_request);
                    }
                });
                return;
            }
            if (quickReplyButton instanceof DeflectToVirtualAgentButton) {
                DeflectToVirtualAgentButton deflectToVirtualAgentButton = (DeflectToVirtualAgentButton) quickReplyButton;
                Intrinsics.checkNotNullParameter(deflectToVirtualAgentButton, "deflectToVirtualAgentButton");
                chatPresenter.e.j(deflectToVirtualAgentButton.getEscalationId());
                return;
            }
            if (quickReplyButton instanceof DeflectToEDLButton) {
                virtualAgentQuickReplyChatMessage.setQuickReplyButtonsVisible(true);
                DeflectToEDLButton deflectToEDLButton = (DeflectToEDLButton) quickReplyButton;
                chatPresenter.a.b(deflectToEDLButton.getUrl(), deflectToEDLButton.getDeflectionType());
                return;
            }
            HashMap<String, Object> eventParams = quickReplyButton.getEventParams();
            if (eventParams != null) {
                Injection.c();
                Intrinsics.checkNotNullParameter(eventParams, "eventData");
                UjetEventListener ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener();
                if (ujetEventListener != null) {
                    ujetEventListener.onEvent(UjetEventType.QuickReplyClicked, eventParams);
                    Unit unit = Unit.INSTANCE;
                }
            }
            String title = quickReplyButton.getTitle();
            Intrinsics.checkNotNullParameter(title, "message");
            chatPresenter.e.H(title);
        }
    }

    @Override // co.ujet.android.app.chat.ChatAdapter.ChatItemClickListener
    public final void a(WebFormChatMessage webFormChatMessage, int i) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(webFormChatMessage, "webFormChatMessage");
        if (!this.U) {
            ChatPresenter chatPresenter = this.r;
            if (chatPresenter != null) {
                WebForm webForm = webFormChatMessage.getWebForm();
                Intrinsics.checkNotNullParameter(webForm, "webForm");
                chatPresenter.a.m1();
                chatPresenter.a(webForm);
                Communication ongoingCommunication = chatPresenter.d.getOngoingCommunication();
                EventRequest.EventRequestPayload eventRequestPayload = new EventRequest.EventRequestPayload(null, null, webForm.getName(), 3);
                Intrinsics.checkNotNullParameter("form_clicked", "name");
                Intrinsics.checkNotNullParameter(eventRequestPayload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
                chatPresenter.j.a(ongoingCommunication.getA(), ongoingCommunication.getId(), new EventRequest(new EventRequest.EventRequestData("form_clicked", eventRequestPayload)));
            }
            this.U = true;
            this.X = i;
            this.V = webFormChatMessage;
            UjetChatService ujetChatService = this.F;
            if (ujetChatService != null) {
                String string = getString(R.string.ujet_chat_form_status_in_progress);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_form_status_in_progress)");
                ujetChatService.a(webFormChatMessage, string, getContext());
                return;
            }
            return;
        }
        if (this.X == i) {
            FrameLayout frameLayout2 = this.p;
            if (frameLayout2 != null && frameLayout2.getVisibility() == 8 && (frameLayout = this.p) != null) {
                frameLayout.setVisibility(0);
            }
            BottomSheetBehavior bottomSheetBehavior = this.P;
            if (bottomSheetBehavior == null) {
                return;
            }
            bottomSheetBehavior.setState(3);
            return;
        }
        this.W = webFormChatMessage;
        this.Y = i;
        if (!isAdded() || isStateSaved()) {
            return;
        }
        String string2 = getString(R.string.ujet_chat_form_start_new_form_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_…_new_form_dialog_message)");
        String string3 = getString(R.string.ujet_chat_form_start_new_form_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_…rt_new_form_dialog_title)");
        String upperCase = string3.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String string4 = getString(R.string.ujet_chat_form_start_new_form_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_…rt_new_form_dialog_title)");
        String string5 = getString(R.string.ujet_common_cancel);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(R.string.ujet_common_cancel)");
        ConfirmationDialogFragment.Companion.a("ChatFragment", 4, upperCase, string2, string4, string5).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(String str, File file) {
        this.g = file;
        this.D0.launch(str);
    }

    public static final void a(ChatFragment chatFragment, String str, Bundle bundle) {
        ChatPresenter chatPresenter;
        UjetChatService ujetChatService;
        int iNextIndex;
        ChatManager chatManager;
        Chat chat;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("ChatFragment", str)) {
            int i = bundle.getInt("request_code");
            if (i == 10009) {
                if (bundle.getInt("result_code") == -1 && bundle.getBoolean("extras_first_button_clicked", false) && (chatPresenter = chatFragment.r) != null) {
                    chatPresenter.d("end_user");
                    return;
                }
                return;
            }
            if (i == 1) {
                ChatPresenter chatPresenter2 = chatFragment.r;
                if (chatPresenter2 != null) {
                    chatPresenter2.e.C("end_user");
                    chatPresenter2.e.t();
                    chatPresenter2.a.L1();
                    chatPresenter2.b(true);
                    return;
                }
                return;
            }
            if (i == 2) {
                ChatPresenter chatPresenter3 = chatFragment.r;
                if (chatPresenter3 != null) {
                    chatPresenter3.e.C("end_user");
                    chatPresenter3.e.t();
                    chatPresenter3.a.L1();
                    chatPresenter3.b(true);
                    return;
                }
                return;
            }
            if (i == 3) {
                if (bundle.getInt("result_code") == -1 && bundle.getBoolean("extras_first_button_clicked", false)) {
                    chatFragment.g0 = true;
                    WebFormChatMessage webFormChatMessage = chatFragment.V;
                    if (webFormChatMessage != null && (ujetChatService = chatFragment.F) != null) {
                        ujetChatService.a(webFormChatMessage, "", chatFragment.getContext());
                    }
                    chatFragment.q0();
                    return;
                }
                return;
            }
            if (i == 4) {
                if (bundle.getInt("result_code") == -1 && bundle.getBoolean("extras_first_button_clicked", false)) {
                    chatFragment.q0();
                    WebFormChatMessage webFormChatMessage2 = chatFragment.W;
                    chatFragment.V = webFormChatMessage2;
                    if (webFormChatMessage2 != null) {
                        chatFragment.a(webFormChatMessage2, chatFragment.Y);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 && bundle.getInt("result_code") == -1 && bundle.getBoolean("extras_first_button_clicked", false)) {
                UjetChatService ujetChatService2 = chatFragment.F;
                if (ujetChatService2 != null && (chatManager = ujetChatService2.k) != null && (chat = chatManager.j) != null) {
                    int id = chat.getId();
                    chatManager.a.a(id, "finished", (String) null, new ChatManager$sendChatEndRequest$1(chatManager, true, id));
                }
                UjetChatService ujetChatService3 = chatFragment.F;
                if (ujetChatService3 != null) {
                    String string = chatFragment.getString(R.string.ujet_chat_notification_ended);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_chat_notification_ended)");
                    Intrinsics.checkNotNullParameter(string, "message");
                    ChatMessageManager chatMessageManager = ujetChatService3.h;
                    chatMessageManager.getClass();
                    Intrinsics.checkNotNullParameter(string, "message");
                    ArrayList arrayList = chatMessageManager.a;
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            iNextIndex = -1;
                            break;
                        }
                        ChatMessage chatMessage = (ChatMessage) listIterator.previous();
                        if ((chatMessage instanceof NotificationMessage) && Intrinsics.areEqual(((NotificationMessage) chatMessage).getMessage(), string)) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                    if (iNextIndex != -1) {
                        chatMessageManager.a.remove(iNextIndex);
                        ChatMessageChangeListener chatMessageChangeListener = chatMessageManager.e;
                        if (chatMessageChangeListener != null) {
                            chatMessageChangeListener.b();
                        }
                    }
                }
            }
        }
    }

    @Override // co.ujet.android.app.chat.ChatServiceInteractor
    public final boolean a(SendableChatMessage sendableChatMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
        UjetChatService ujetChatService = this.F;
        Unit unit = null;
        if (ujetChatService != null) {
            Intrinsics.checkNotNullParameter(sendableChatMessage, "chatMessage");
            if (sendableChatMessage instanceof MediaChatMessage) {
                Logger.b("resend media message %s", sendableChatMessage);
                MediaChatMessage mediaChatMessage = (MediaChatMessage) sendableChatMessage;
                if (mediaChatMessage.getMediaFile().getStatus() == MediaFile.Status.Uploaded) {
                    ujetChatService.a(mediaChatMessage);
                } else {
                    Lazy lazy = SmartActionManager.a;
                    SmartActionResultsDelegate.a(mediaChatMessage.getMediaFile().getType(), true, (PsaPresenter) null);
                }
            } else {
                Logger.b("resend message %s", sendableChatMessage);
                ujetChatService.a(sendableChatMessage);
            }
            unit = Unit.INSTANCE;
        }
        return unit != null;
    }

    public final void a(final Bundle bundle) {
        Context context;
        RecyclerView recyclerView;
        this.l0 = bundle.getBoolean("ujetChatTranscriptDownloadIsInProgress", false);
        this.m0 = bundle.getBoolean("ujetChatTranscriptDownloadInitiatedFromInlineButton", false);
        this.p0 = bundle.getInt("ujetChatTranscriptId", -1);
        if (this.m0 && (recyclerView = this.t) != null) {
            recyclerView.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFragment.a(this.f$0, bundle);
                }
            });
        }
        if (BottomSheetUtil.b && (context = getContext()) != null) {
            View view = BottomSheetUtil.c ? this.x : this.y;
            if (view != null) {
                BottomSheetUtil.Companion.a(context, this.h0, view, this.F0);
            }
            if (this.l0) {
                a(false, this.p0);
            }
            a(this.l0, false, this.m0);
        }
    }

    public static final void a(ChatFragment chatFragment, Bundle bundle) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Intrinsics.checkNotNullParameter(bundle, "$savedInstanceState");
        int i = bundle.getInt("ujetChatTranscriptChatEndedMessageViewHolderAdapterPosition", -1);
        chatFragment.o0 = i;
        RecyclerView recyclerView = chatFragment.t;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
        chatFragment.n0 = viewHolderFindViewHolderForAdapterPosition instanceof ChatEndedMessageViewHolder ? (ChatEndedMessageViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
        if (chatFragment.l0) {
            chatFragment.a(true, chatFragment.p0);
        }
        chatFragment.a(chatFragment.l0, false, chatFragment.m0);
    }

    public final void a(Bundle bundle, View view) {
        boolean z = bundle.getBoolean("ujetWebFormIsInProgress", false);
        this.U = z;
        if (z) {
            Serializable serializable = bundle.getSerializable("ujetWebFormChatMessageWebForm");
            WebFormChatMessage webFormChatMessageCreateSent = null;
            WebForm webForm = serializable instanceof WebForm ? (WebForm) serializable : null;
            String string = bundle.getString("ujetWebFormChatMessageMemberIdentity", "");
            long j = bundle.getLong("ujetWebFormChatMessageMessageIndex", 0L);
            int i = bundle.getInt("ujetWebFormChatMessageLocalId", 0);
            String string2 = bundle.getString("ujetWebFormChatMessageSid", "");
            if (webForm != null) {
                WebFormChatMessage.Companion companion = WebFormChatMessage.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(string2, "sid");
                Date date = new Date();
                Intrinsics.checkNotNullExpressionValue(string, "memberIdentity");
                webFormChatMessageCreateSent = companion.createSent(i, string2, date, webForm, string, j);
            }
            this.V = webFormChatMessageCreateSent;
            this.Y = bundle.getInt("ujetNewFormAdapterPosition", -1);
            this.X = bundle.getInt("ujetCurrentFormAdapterPosition", -1);
            this.Z = bundle.getInt("ujetBottomSheetErrorMsg", R.string.ujet_chat_form_loading_failed_message);
            String string3 = bundle.getString("ujetWebFormUrl", "");
            Intrinsics.checkNotNullExpressionValue(string3, "savedInstanceState.getSt…g(STATE_WEB_FORM_URL, \"\")");
            this.a0 = string3;
            final SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(R.id.swipe_refresh_layout);
            this.c0 = bundle.getInt("ujetBottomSheetState", 3);
            final int i2 = bundle.getInt("ujetHeaderContainerHeight", 0);
            final int i3 = bundle.getInt("ujetInputContainerHeight", 0);
            String string4 = bundle.getString("ujetWebFormState", "NONE");
            Intrinsics.checkNotNullExpressionValue(string4, "savedInstanceState.getSt…, WebFormState.NONE.name)");
            WebFormState webFormStateValueOf = WebFormState.valueOf(string4);
            Intrinsics.checkNotNullParameter(webFormStateValueOf, "newState");
            Intrinsics.checkNotNullParameter(webFormStateValueOf, "<set-?>");
            WebFormState.a = webFormStateValueOf;
            m1();
            if (webFormStateValueOf == WebFormState.ERROR || this.a0.length() == 0) {
                m(this.Z);
            } else {
                O(this.a0);
            }
            swipeRefreshLayoutFindViewById.post(new Runnable() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFragment.a(this.f$0, i2, swipeRefreshLayoutFindViewById, i3);
                }
            });
            this.Q = swipeRefreshLayoutFindViewById;
        }
    }

    public static final void a(ChatFragment chatFragment, int i, SwipeRefreshLayout swipeRefreshLayout, int i2) {
        TextView textView;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        ChatInputBarLayout chatInputBarLayout = chatFragment.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setQuickReplyButtonsBottomMargin(i);
        }
        Intrinsics.checkNotNullExpressionValue(swipeRefreshLayout, "swipeRefreshLayout");
        swipeRefreshLayout.setPadding(swipeRefreshLayout.getPaddingLeft(), swipeRefreshLayout.getPaddingTop(), swipeRefreshLayout.getPaddingRight(), i);
        if (chatFragment.c0 == 4) {
            FrameLayout frameLayout = chatFragment.p;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = i;
                frameLayout.setLayoutParams(layoutParams);
            }
            BottomSheetBehavior bottomSheetBehavior = chatFragment.P;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(i + i2);
            }
            FrameLayout frameLayout2 = chatFragment.p;
            if (frameLayout2 == null || (textView = (TextView) frameLayout2.findViewById(R.id.close_btn)) == null) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public final boolean a(MediaFile mediaFile) {
        String lowerCase;
        Pair pair;
        Context context = getContext();
        if (context == null) {
            return false;
        }
        String filename = mediaFile.getFilename();
        if (filename == null) {
            filename = "";
        }
        String cacheFilePath = mediaFile.getCacheFilePath();
        File file = cacheFilePath != null ? new File(cacheFilePath) : null;
        MediaFile.Type type = mediaFile.getType();
        String extension = file != null ? FilesKt.getExtension(file) : null;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        if (extension != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            lowerCase = extension.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        String strC = ApplicationUtil.c(context);
        if (file != null && !file.exists()) {
            return false;
        }
        int i = type == null ? -1 : WhenMappings.a[type.ordinal()];
        if (i == 1) {
            pair = new Pair("Pictures", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        } else {
            if (i != 2) {
                return false;
            }
            pair = new Pair("Movies", MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        }
        String str = (String) pair.component1();
        Uri uri = (Uri) pair.component2();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", filename);
            contentValues.put("mime_type", mimeTypeFromExtension);
            contentValues.put("relative_path", str + "/" + strC);
            ContentResolver contentResolver = context.getContentResolver();
            return a(contentResolver != null ? contentResolver.insert(uri, contentValues) : null, file);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(boolean z, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (z) {
                if (this.z == null) {
                    ChatAfterHoursView chatAfterHoursView = new ChatAfterHoursView(activity, p0());
                    chatAfterHoursView.setMessage$ujet_basicRelease(str);
                    chatAfterHoursView.setRestartChatButtonClickListener$ujet_basicRelease(new Function0<Unit>() { // from class: co.ujet.android.app.chat.ChatFragment$setAfterHoursView$1$1
                        {
                            super(0);
                        }

                        public final Object invoke() {
                            ChatPresenter chatPresenter = this.a.r;
                            if (chatPresenter != null) {
                                chatPresenter.a.a(false, (String) null);
                                chatPresenter.b(true);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    this.z = chatAfterHoursView;
                    ChatAdapter chatAdapter = this.u;
                    if (chatAdapter != null) {
                        chatAdapter.i.add(chatAfterHoursView);
                        chatAdapter.d();
                        chatAdapter.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                return;
            }
            ChatAdapter chatAdapter2 = this.u;
            if (chatAdapter2 != null) {
                ChatAfterHoursView chatAfterHoursView2 = this.z;
                if (chatAfterHoursView2 == null) {
                    return;
                }
                chatAdapter2.i.remove(chatAfterHoursView2);
                chatAdapter2.d();
                chatAdapter2.notifyDataSetChanged();
            }
            this.z = null;
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(String str) {
        ChatStatusView chatStatusView;
        Context activity;
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        if (!isAdded() || (chatStatusView = this.v) == null || (activity = getActivity()) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(str, "avatarURL");
        UjetViewStyler.INSTANCE.applyAvatarBackgroundColor(chatStatusView.a, chatStatusView.f);
        Graffiti.INSTANCE.with(activity).from(str).fallback(R.drawable.ujet_agent_sample).into(chatStatusView.f);
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(ChatMessageDataSource chatMessageDataSource) {
        Intrinsics.checkNotNullParameter(chatMessageDataSource, "dataSource");
        f(chatMessageDataSource.getCount() <= 0);
        ChatAdapter chatAdapter = this.u;
        if (chatAdapter != null) {
            chatAdapter.f = chatMessageDataSource;
            chatMessageDataSource.a(chatAdapter);
            chatAdapter.d();
            chatAdapter.notifyDataSetChanged();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(String str, String str2, String str3) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Injection.e(activity).a(str3, "email", null);
        new EmailClient();
        if (str == null || str.length() == 0) {
            finish();
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/rfc822");
        if (activity.getPackageManager().queryIntentActivities(intent, 0).size() <= 0) {
            Toast.makeText((Context) activity, R.string.ujet_error_no_email_client, 1).show();
            return;
        }
        EmailUtil.a(activity, str, activity.getString(R.string.ujet_email_subject, "[" + str2 + "]"));
        finish();
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(String str, final int i) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Injection.e(activity).a(str, "email", null);
            EmailFragment emailFragment = new EmailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_email", null);
            bundle.putString("email_deflection_type", str);
            bundle.putBoolean("deflected_from_call", false);
            emailFragment.setArguments(bundle);
            FragmentHelper.a(this, emailFragment, "EmailFragment");
            getParentFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: co.ujet.android.app.chat.ChatFragment$$ExternalSyntheticLambda0
                public final void onBackStackChanged() {
                    ChatFragment.a(this.f$0, i);
                }
            });
        }
    }

    public static final void a(ChatFragment chatFragment, int i) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        if (chatFragment.getParentFragmentManager().getBackStackEntryCount() == 0) {
            ChatPresenter chatPresenter = chatFragment.r;
            if (chatPresenter == null || !chatPresenter.d.isEmailSent()) {
                ChatPresenter chatPresenter2 = chatFragment.r;
                if (chatPresenter2 != null) {
                    chatPresenter2.e.j(i);
                    return;
                }
                return;
            }
            ChatPresenter chatPresenter3 = chatFragment.r;
            if (chatPresenter3 != null) {
                chatPresenter3.d("end_user");
            }
        }
    }

    public static final void a(ChatFragment chatFragment, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        ChatPresenter chatPresenter = chatFragment.r;
        if (chatPresenter != null) {
            chatPresenter.e.X();
        }
        ChatInputBarLayout chatInputBarLayout = chatFragment.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.invokeFocusEventOnEscalateButton();
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(int i) {
        ChannelType channelType = ChannelType.ChannelChat;
        Intrinsics.checkNotNullParameter(this, "baseFragment");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        PsaRouter.a(this, PsaFragment.Companion.a(channelType, i));
    }

    public static final void a(ChatFragment chatFragment, RelativeLayout relativeLayout, TextView textView, TextView textView2, BottomSheetBehavior bottomSheetBehavior) {
        WebForm webForm;
        SwipeRefreshLayout swipeRefreshLayout;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Intrinsics.checkNotNullParameter(bottomSheetBehavior, "$this_apply");
        int height = relativeLayout.getHeight();
        chatFragment.h = height;
        ChatInputBarLayout chatInputBarLayout = chatFragment.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setQuickReplyButtonsBottomMargin(height);
        }
        ChatInputBarLayout chatInputBarLayout2 = chatFragment.w;
        if (chatInputBarLayout2 != null && !chatInputBarLayout2.getIsQuickReplyButtonsVisible() && (swipeRefreshLayout = chatFragment.Q) != null) {
            swipeRefreshLayout.setPadding(swipeRefreshLayout.getPaddingLeft(), swipeRefreshLayout.getPaddingTop(), swipeRefreshLayout.getPaddingRight(), chatFragment.h);
        }
        if (textView != null) {
            WebFormChatMessage webFormChatMessage = chatFragment.V;
            textView.setText((webFormChatMessage == null || (webForm = webFormChatMessage.getWebForm()) == null) ? null : webForm.getTitle());
            textView.setTextColor(chatFragment.p0().getWebFormTitleTextColor());
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int width = textView2.getWidth();
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            marginLayoutParams.setMarginEnd(width + ((int) DesignUtil.dpToPx(context, 80)));
            textView.setLayoutParams(marginLayoutParams);
        }
        textView2.setText(chatFragment.getString(R.string.ujet_chat_form_close));
        int i = chatFragment.c0;
        if (i == 5 || i == 4 || i == 3) {
            bottomSheetBehavior.setState(i);
        }
    }

    public static final void a(ChatFragment chatFragment, FancyButton fancyButton, View view) {
        UjetChatService ujetChatService;
        Intrinsics.checkNotNullParameter(chatFragment, "this$0");
        Intrinsics.checkNotNullParameter(fancyButton, "$this_apply");
        WebFormChatMessage webFormChatMessage = chatFragment.V;
        if (webFormChatMessage != null && (ujetChatService = chatFragment.F) != null) {
            ujetChatService.a(webFormChatMessage, "", fancyButton.getContext());
        }
        chatFragment.q0();
    }

    public static void a(ChatFragment chatFragment, boolean z, int i) {
        ActionMenuItemView actionMenuItemView = chatFragment.q0;
        if (actionMenuItemView != null) {
            actionMenuItemView.setFocusable(z);
            actionMenuItemView.setFocusableInTouchMode(z);
            actionMenuItemView.setClickable(z);
            actionMenuItemView.setImportantForAccessibility(i);
        }
        String str = chatFragment.r0;
        ArrayList<View> arrayList = new ArrayList<>();
        FragmentActivity activity = chatFragment.getActivity();
        Toolbar toolbarFindViewById = activity != null ? activity.findViewById(R.id.toolbar) : null;
        if (toolbarFindViewById != null) {
            toolbarFindViewById.findViewsWithText(arrayList, str, 1);
        }
        View view = arrayList.isEmpty() ? null : arrayList.get(0);
        if (view != null) {
            view.setImportantForAccessibility(z ? 0 : 2);
        }
        View view2 = chatFragment.a;
        if (view2 != null) {
            view2.setFocusable(z);
            view2.setFocusableInTouchMode(z);
            view2.setClickable(z);
            view2.setImportantForAccessibility(i);
        }
        RecyclerView recyclerView = chatFragment.t;
        if (recyclerView != null) {
            recyclerView.setFocusable(z);
            recyclerView.setImportantForAccessibility(z ? 1 : 4);
        }
        ChatInputBarLayout chatInputBarLayout = chatFragment.w;
        if (chatInputBarLayout != null) {
            chatInputBarLayout.setFocus(z);
        }
    }

    @Override // co.ujet.android.app.chat.ChatContract.View
    public final void a(boolean z, boolean z2, boolean z3) {
        if (z3) {
            ChatEndedMessageViewHolder chatEndedMessageViewHolder = this.n0;
            if (chatEndedMessageViewHolder != null) {
                chatEndedMessageViewHolder.a(z, z2);
                return;
            }
            return;
        }
        ChatOptionsMenuView chatOptionsMenuView = this.x;
        if (chatOptionsMenuView != null) {
            chatOptionsMenuView.a(z, z2);
        }
    }

    public final void a(Integer num, boolean z) {
        if ((num != null ? num.intValue() : 0) > 1) {
            z = this.u0 && z;
        }
        this.u0 = z;
    }
}
