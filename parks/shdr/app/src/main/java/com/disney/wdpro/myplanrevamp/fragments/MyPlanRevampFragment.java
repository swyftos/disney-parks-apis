package com.disney.wdpro.myplanrevamp.fragments;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieListener;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity;
import com.disney.wdpro.myplanrevamp.activities.AddedSuccessOrFail;
import com.disney.wdpro.myplanrevamp.activities.AllPlanActivity;
import com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback;
import com.disney.wdpro.myplanrevamp.activities.MyPlanDetailActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanEntryPassActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanMapListActivity;
import com.disney.wdpro.myplanrevamp.activities.TemplateListActivity;
import com.disney.wdpro.myplanrevamp.adapters.BaseItemHolder;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.MyPlanListTopBannerType;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.FragmentMyplanRevampBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.CommonConfiguration;
import com.disney.wdpro.myplanrevamp.model.EarlyEntryItem;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInData;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.model.MyPlanTicketListResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpcomingResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpsellResponse;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.myplanrevamp.model.PremierItem;
import com.disney.wdpro.myplanrevamp.model.TicketInfo;
import com.disney.wdpro.myplanrevamp.model.TicketListData;
import com.disney.wdpro.myplanrevamp.model.UpcomingData;
import com.disney.wdpro.myplanrevamp.model.UpsellResponse;
import com.disney.wdpro.myplanrevamp.page_param.AddMyPlanListParam;
import com.disney.wdpro.myplanrevamp.page_param.EditPlanPageParam;
import com.disney.wdpro.myplanrevamp.page_param.EntryAddMyPlanListType;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanDetailsPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanListUtil;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory;
import com.disney.wdpro.myplanrevamp.utlis.ParkHoursUtils;
import com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanEntryPassViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AllPlanIcon;
import com.disney.wdpro.support.acp.model.CalendarPage;
import com.disney.wdpro.support.acp.model.CreatePlanBtnText;
import com.disney.wdpro.support.acp.model.EarlyEntryTip;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EmptyPage;
import com.disney.wdpro.support.acp.model.EntryPassPage;
import com.disney.wdpro.support.acp.model.JoyBlock;
import com.disney.wdpro.support.acp.model.KindReminderToCancelEditing;
import com.disney.wdpro.support.acp.model.MenuMore;
import com.disney.wdpro.support.acp.model.MyPlanGengeralConfiguration;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.acp.model.MyPlanShareConfig;
import com.disney.wdpro.support.acp.model.MyPlanTemplateConfiguration;
import com.disney.wdpro.support.acp.model.NoPlanPageConfig;
import com.disney.wdpro.support.anim.SlideInOutFromRightAnimation;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfoUtil;
import com.disney.wdpro.support.calendar.mulan_calender.util.DateUtil;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.disney.wdpro.support.views.SlidingUpPanelLayout;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.ArrayListMultimap;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 \u009f\u00022\u00020\u00012\u00020\u0002:\u0004\u009e\u0002\u009f\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0098\u0001\u001a\u00030\u0099\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J,\u0010\u009c\u0001\u001a\u00030\u009d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009f\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J \u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010£\u0001\u001a\u00030\u009d\u00012\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0016J\n\u0010¤\u0001\u001a\u00030\u0099\u0001H\u0016J\u0012\u0010¥\u0001\u001a\u00030\u0099\u00012\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\n\u0010¦\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010§\u0001\u001a\u00030\u0099\u0001H\u0016J(\u0010¨\u0001\u001a\u00030\u0099\u00012\u0007\u0010©\u0001\u001a\u00020!2\u0007\u0010ª\u0001\u001a\u00020!2\n\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001H\u0016J\t\u0010\u00ad\u0001\u001a\u00020\u001bH\u0016J\u0013\u0010®\u0001\u001a\u00030\u0099\u00012\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u001bJ\n\u0010°\u0001\u001a\u00030\u0099\u0001H\u0002J\u0016\u0010±\u0001\u001a\u00030\u0099\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002J\n\u0010´\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010µ\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010¶\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010·\u0001\u001a\u00030\u0099\u0001H\u0002J\u001d\u0010¸\u0001\u001a\u00030\u0099\u00012\b\u0010¹\u0001\u001a\u00030º\u00012\u0007\u0010»\u0001\u001a\u00020\u0018H\u0002J\n\u0010¼\u0001\u001a\u00030\u0099\u0001H\u0002J\u001d\u0010½\u0001\u001a\u00030\u0099\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0007\u0010¾\u0001\u001a\u00020\u0016H\u0002J=\u0010¿\u0001\u001a\u00030\u0099\u00012\b\u0010À\u0001\u001a\u00030º\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0007\u0010Á\u0001\u001a\u00020\u001b2\t\u0010Â\u0001\u001a\u0004\u0018\u00010\u001b2\t\b\u0001\u0010Ã\u0001\u001a\u00020!H\u0002J\u0014\u0010Ä\u0001\u001a\u00030\u0099\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001b\u0010Å\u0001\u001a\u00020\u001b2\u0007\u0010Æ\u0001\u001a\u00020\u001b2\u0007\u0010Ç\u0001\u001a\u00020!H\u0002J\n\u0010È\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010É\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ê\u0001\u001a\u00030Ë\u0001H\u0002J\n\u0010Ì\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Í\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Î\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ï\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ð\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ñ\u0001\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010Ò\u0001\u001a\u00030\u0099\u00012\u0007\u0010Ó\u0001\u001a\u00020\u0016H\u0002J\t\u0010Ô\u0001\u001a\u00020\u0016H\u0002J\n\u0010Õ\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ö\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010×\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ø\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010Ù\u0001\u001a\u00030\u0099\u0001H\u0002J\u0014\u0010Ú\u0001\u001a\u00030\u0099\u00012\b\u0010Û\u0001\u001a\u00030Ü\u0001H\u0002J\u0013\u0010Ý\u0001\u001a\u00030\u0099\u00012\u0007\u0010Þ\u0001\u001a\u00020\u0016H\u0002J\u0013\u0010ß\u0001\u001a\u00030\u0099\u00012\u0007\u0010¾\u0001\u001a\u00020\u0016H\u0002J\u001d\u0010à\u0001\u001a\u00030\u0099\u00012\u0006\u0010\u001f\u001a\u00020\u00162\t\b\u0002\u0010á\u0001\u001a\u00020\u0016H\u0002J\n\u0010â\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ã\u0001\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010ä\u0001\u001a\u00030\u0099\u00012\u0007\u0010å\u0001\u001a\u00020\u0016H\u0002J\t\u0010å\u0001\u001a\u00020\u0016H\u0002J\u001d\u0010æ\u0001\u001a\u00030\u0099\u00012\b\u0010»\u0001\u001a\u00030ç\u00012\u0007\u0010À\u0001\u001a\u00020!H\u0002J\b\u0010è\u0001\u001a\u00030\u0099\u0001J\u0011\u0010é\u0001\u001a\u00030\u0099\u00012\u0007\u0010ê\u0001\u001a\u00020)J\u0013\u0010ë\u0001\u001a\u00030\u0099\u00012\u0007\u0010Þ\u0001\u001a\u00020\u0016H\u0002J\n\u0010ì\u0001\u001a\u00030\u0099\u0001H\u0016J\u0014\u0010í\u0001\u001a\u00030\u0099\u00012\b\u0010À\u0001\u001a\u00030î\u0001H\u0016J\u0014\u0010ï\u0001\u001a\u00030\u0099\u00012\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002J\n\u0010ò\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ó\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ô\u0001\u001a\u00030\u0099\u0001H\u0002J\t\u0010õ\u0001\u001a\u00020\u001bH\u0002J\u0014\u0010ö\u0001\u001a\u00030\u0099\u00012\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002J\u0014\u0010÷\u0001\u001a\u00030\u0099\u00012\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0002J\n\u0010ø\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ù\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ú\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010û\u0001\u001a\u00030\u0099\u0001H\u0002J\u0014\u0010ü\u0001\u001a\u00030\u0099\u00012\b\u0010£\u0001\u001a\u00030\u009d\u0001H\u0003J\u001d\u0010ý\u0001\u001a\u00030\u0099\u00012\b\u0010þ\u0001\u001a\u00030ÿ\u00012\u0007\u0010\u0080\u0002\u001a\u00020!H\u0002J\u0013\u0010\u0081\u0002\u001a\u00020\u00162\b\u0010þ\u0001\u001a\u00030ÿ\u0001H\u0002J\n\u0010\u0082\u0002\u001a\u00030\u0099\u0001H\u0002J\n\u0010\u0083\u0002\u001a\u00030\u0099\u0001H\u0002J\u001b\u0010\u0084\u0002\u001a\u00030\u0099\u00012\u000f\u0010\u0085\u0002\u001a\n\u0012\u0005\u0012\u00030\u0087\u00020\u0086\u0002H\u0002J(\u0010\u0088\u0002\u001a\u00030\u0099\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0007\u0010\u0089\u0002\u001a\u00020\u00162\t\b\u0002\u0010\u008a\u0002\u001a\u00020\u0016H\u0002J\u0015\u0010\u008b\u0002\u001a\u00030\u0099\u00012\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u001bH\u0002J\u0015\u0010\u008d\u0002\u001a\u00030\u0099\u00012\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u001bH\u0002J2\u0010\u008e\u0002\u001a\u00030\u0099\u00012\t\b\u0002\u0010\u008f\u0002\u001a\u00020\u001b2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010!2\t\b\u0002\u0010\u008a\u0002\u001a\u00020\u0016H\u0002¢\u0006\u0003\u0010\u0090\u0002J\u0012\u0010\u0091\u0002\u001a\u00030\u0099\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\n\u0010\u0092\u0002\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010\u0093\u0002\u001a\u00030\u0099\u00012\u0007\u0010\u0094\u0002\u001a\u00020\u0016H\u0002J\u001b\u0010\u0095\u0002\u001a\u00030\u0099\u00012\t\u0010\u0096\u0002\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0003\u0010\u0097\u0002J\u001b\u0010\u0098\u0002\u001a\u00030\u0099\u00012\t\u0010\u0096\u0002\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0003\u0010\u0097\u0002J\n\u0010\u0099\u0002\u001a\u00030\u0099\u0001H\u0002J\n\u0010\u009a\u0002\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010\u009b\u0002\u001a\u00030\u0099\u00012\u0007\u0010\u009c\u0002\u001a\u00020!H\u0002J\n\u0010\u009d\u0002\u001a\u00030\u0099\u0001H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0016\u0010A\u001a\u0004\u0018\u00010!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001e\u0010D\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001e\u0010J\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001e\u0010P\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001e\u0010V\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001e\u0010\\\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001e\u0010b\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001e\u0010h\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001e\u0010n\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001e\u0010t\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001e\u0010z\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR$\u0010\u0080\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R$\u0010\u0086\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R$\u0010\u008c\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R$\u0010\u0092\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006 \u0002"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;", "<init>", "()V", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "adapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanRevampAdapter;", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/FragmentMyplanRevampBinding;", "entryPassViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;", "itemMoveHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "upsellPopWindow", "Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow;", "isUpsellPopWindowHide", "", "plan", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "hidden", "dynamicJoyUrl", "", "settingNotificationDialog", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$Builder;", "fromEntryPass", "editMode", "dragViewHeight", "", "dragViewEditHeight", "removePosition", "checkInPosition", "loginBtnText", "unloginBtnText", "shouldRevertItems", "clickListener", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment$OnPopupButtonClickListener;", "beforeFilterPurchasedItemEditButtonVisibility", "comma", "itemNumber", "hideLoadingDialog", "hideLoadingDialogUI", "upsellResponse", "Lcom/disney/wdpro/myplanrevamp/model/UpsellResponse;", "showAllBtnText", "editBtnText", "doneBtnText", "cancelBtnText", "countdownTimer", "Lcom/disney/wdpro/myplanrevamp/utlis/PausableCountdownTimer;", "popVerticalPosition", "deepLinkUrlKey", "deepLinkPlanIdKey", "deepLinkPlanDateKey", "tipDialog", "Landroid/app/Dialog;", "checkInToastBanner", "Lcom/disney/wdpro/support/dialog/MulanBannerFragment;", "isTokenExpired", "()Z", "planWindow", "getPlanWindow", "()Ljava/lang/Integer;", "myPlanRevampViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "getMyPlanRevampViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "setMyPlanRevampViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "getSchedulesAndWaitTimesWrapper", "()Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "setSchedulesAndWaitTimesWrapper", "(Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;)V", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "setFacilityStatusRule", "(Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;)V", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "setFacilityUIManager", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "schedulesFilter", "Lcom/disney/wdpro/facilityui/util/SchedulesFilter;", "getSchedulesFilter", "()Lcom/disney/wdpro/facilityui/util/SchedulesFilter;", "setSchedulesFilter", "(Lcom/disney/wdpro/facilityui/util/SchedulesFilter;)V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getHttpApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setHttpApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "shareEnvironment", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "getShareEnvironment", "()Lcom/disney/wdpro/share_lib/ShareEnvironment;", "setShareEnvironment", "(Lcom/disney/wdpro/share_lib/ShareEnvironment;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onHiddenChanged", "onPause", "onDestroy", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "getAnalyticsPageName", "loadForDeepLink", "deepLink", "observeLiveData", "editPlanDoneHandle", "myPlanEditResponse", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanEditResponse;", "closeUpsellPopWindow", "hideUpsellPopWindow", "showUpsellPopWindow", "handleErrorCodePlanDateHasBeforeCurrentDay", "handlerTopBannerStatus", "topBannerType", "Lcom/disney/wdpro/myplanrevamp/constants/MyPlanListTopBannerType;", "planData", "initShareButton", "initMapEntryView", "isEditStatus", "initTopBannerView", "type", "bannerTitle", "staticJoyUrl", "imageDrawable", "updateItemNumber", "truncateText", "text", "maxLen", "initLoadingDialog", "initSlidingLayoutHeight", "getPullRefreshHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "dismissDialogAndRefreshComplete", "showDialog", "dismissDialog", "handleTipsLayout", "setTipsWithOpenParkTime", "setTipsWithEarlyTip", "setPanelState", "isExpand", "isPanelStateExpanded", "playJoyAnimation", "showReminderFragment", "showSettingNotificationDialog", "getPlanListData", "closeLeftSlideRefreshItem", "setButtonDisplayStatus", "textBtn", "Landroid/widget/TextView;", "backToNormalMode", "hasEditPlan", "setEditModeStatus", "requestLayoutScroll", "noAnimation", "refreshLogoutUI", "clearPlanIdAndDate", "refreshCreatePlanBtn", "isUserLoggedIn", "handlePlanUI", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpcomingResponse;", "showExitEditModePopup", "setOnPopupButtonClickListener", "listener", "exitEditMode", "dismiss", "addedCallback", "Lcom/disney/wdpro/myplanrevamp/activities/AddedSuccessOrFail;", "handleListItemClickEvent", "planItem", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "handleShareClickEvent", "showShareMenuPopWindow", "showDialogAndGetPlanTicketList", "hasLoginTag", "navigatorToFinderDetailsActivity", "navigatorToMyPlanDetailActivity", "clickSwitchDateArea", "navigateToAllPlanPage", "enterAllPlanPageWithLoginCheck", "navigateToEditPlanPage", "showMorePopupMenu", "setItemIconLeftMargin", MapController.ITEM_LAYER_TAG, "Landroid/view/MenuItem;", "marginLeft", "onMenuItemClick", "clickFilterPurchasedPopupItem", "navigateToMyPlanCalenderPage", "navigateToMyPlanEntryPassPage", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "navigatorToAddMyPlanListActivity", "isEmptyPlanList", "alwaysShowPlanWindow", "navigateToWebPage", "url", "navigateToDeeplink", "navigateToTemplateListPage", "planId", "(Ljava/lang/String;Ljava/lang/Integer;Z)V", "navigatorToMyPlanMapListPage", "navigateToLoginPage", "showNoPlanLayout", "isShow", "clickNoPlanLayoutPrimaryBtn", "chooseTemplateButtonIsPrimary", "(Ljava/lang/Boolean;)V", "clickNoPlanLayoutSecondaryBtn", "clickNoPlanLayoutChooseTemplateBtn", "clickNoPlanLayoutManualChooseBtn", "schedulePopupWindow", "upsellRequestDelaySeconds", "dismissCheckInToastBanner", "OnPopupButtonClickListener", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanRevampFragment extends BaseFragment implements MyPlanCalenderDismissCallback {
    public static final String CHECKIN_BANNER_TAG = "checkInBannerTag";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EDIT_PLAN_HAS_CHANGE = "edit_plan_has_change";
    public static final String HAS_LOGIN_TAG = "has_login_tag";
    public static final String IS_PLAN_ONDAY = "is_plan_onday";
    public static final String PANEL_STATE_EXPANDED_KEY = "panel_state_expanded";
    public static final String PLAN_ID = "myplan_plan_id";
    private static final int QUERY_TYPE = 1;
    private static final int UPCOMING_TYPE = 2;
    private static boolean slideHasInited;

    @Inject
    public ACPUtils acpUtils;
    private MyPlanRevampAdapter adapter;

    @Inject
    public AuthenticationManager authenticationManager;
    private int beforeFilterPurchasedItemEditButtonVisibility;
    private FragmentMyplanRevampBinding binding;
    private MulanBannerFragment checkInToastBanner;
    private OnPopupButtonClickListener clickListener;
    private MulanLoadingDialog dialog;
    private int dragViewEditHeight;
    private int dragViewHeight;
    private boolean editMode;
    private MyPlanEntryPassViewModel entryPassViewModel;

    @Inject
    public FacilityStatusRule facilityStatusRule;

    @Inject
    public FacilityUIManager facilityUIManager;
    private boolean fromEntryPass;
    private boolean hidden;
    private boolean hideLoadingDialog;
    private boolean hideLoadingDialogUI;

    @Inject
    public OAuthApiClient httpApiClient;
    private boolean isUpsellPopWindowHide;
    private ItemTouchHelper itemMoveHelper;
    private int itemNumber;
    private GridLayoutManager layoutManager;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanRevampViewModel myPlanRevampViewModel;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private NavigationExecutor navigator;
    private Plan plan;
    private int popVerticalPosition;

    @Inject
    public SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    @Inject
    public SchedulesFilter schedulesFilter;
    private MulanStyleDialog.Builder settingNotificationDialog;

    @Inject
    public ShareEnvironment shareEnvironment;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private boolean shouldRevertItems;

    @Inject
    public Time time;
    private Dialog tipDialog;
    private UpsellPopWindow upsellPopWindow;
    private UpsellResponse upsellResponse;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private String dynamicJoyUrl = "";
    private int removePosition = -1;
    private int checkInPosition = -1;
    private String loginBtnText = "";
    private String unloginBtnText = "";
    private String comma = "";
    private String showAllBtnText = "";
    private String editBtnText = "";
    private String doneBtnText = "";
    private String cancelBtnText = "";
    private final PausableCountdownTimer countdownTimer = new PausableCountdownTimer();
    private final String deepLinkUrlKey = "url";
    private final String deepLinkPlanIdKey = "planId";
    private final String deepLinkPlanDateKey = "planDate";

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment;", "slideHasInited", "", "getSlideHasInited", "()Z", "setSlideHasInited", "(Z)V", "PANEL_STATE_EXPANDED_KEY", "", "PLAN_ID", "HAS_LOGIN_TAG", "IS_PLAN_ONDAY", "EDIT_PLAN_HAS_CHANGE", "CHECKIN_BANNER_TAG", "QUERY_TYPE", "", "UPCOMING_TYPE", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getSlideHasInited() {
            return MyPlanRevampFragment.slideHasInited;
        }

        public final MyPlanRevampFragment newInstance() {
            return new MyPlanRevampFragment();
        }

        public final void setSlideHasInited(boolean z) {
            MyPlanRevampFragment.slideHasInited = z;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanRevampFragment$OnPopupButtonClickListener;", "", "onConfirmExitButtonClick", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnPopupButtonClickListener {
        void onConfirmExitButtonClick();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[MyPlanRevampViewModel.ItemControl.values().length];
            try {
                iArr[MyPlanRevampViewModel.ItemControl.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MyPlanRevampViewModel.ItemControl.OnlyPurchased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MyPlanRevampViewModel.ItemControl.Edit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MyPlanRevampViewModel.ItemControl.Delete.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MyPlanRevampViewModel.ItemControl.Move.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MyPlanListTopBannerType.values().length];
            try {
                iArr2[MyPlanListTopBannerType.Reminder.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MyPlanListTopBannerType.OnDay.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MyPlanListTopBannerType.PreArrival.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EntitlementType.values().length];
            try {
                iArr3[EntitlementType.DPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EntitlementType.AAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EntitlementType.DSP.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EntitlementType.SMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EntitlementType.TERRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EntitlementType.VIP_TOUR.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[EntitlementType.DREAM_DAY_WITHOUT_EPEP.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[EntitlementType.DREAM_DAY_EPEP.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[EntitlementType.STAYCATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[EntitlementType.HOTEL.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EntitlementType.PAID_EPEP.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[EntitlementType.COMP_EPEP.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[EntitlementType.STAND_EPA.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[EntitlementType.MH1_PA.ordinal()] = 14;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[EntitlementType.MH1_EPA.ordinal()] = 15;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[EntitlementType.MH2_PA.ordinal()] = 16;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[EntitlementType.MH2_EPA.ordinal()] = 17;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[EntitlementType.MH3_PA.ordinal()] = 18;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[EntitlementType.MH3_EPA.ordinal()] = 19;
            } catch (NoSuchFieldError unused27) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$clickNoPlanLayoutManualChooseBtn$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        AnonymousClass1(Object obj) {
            super(0, obj, MyPlanRevampFragment.class, "navigateToMyPlanCalenderPage", "navigateToMyPlanCalenderPage()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo3339invoke() {
            m2542invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2542invoke() {
            ((MyPlanRevampFragment) this.receiver).navigateToMyPlanCalenderPage();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$handlerTopBannerStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$handlerTopBannerStatus$1", f = "MyPlanRevampFragment.kt", l = {1011}, m = "invokeSuspend")
    static final class C03941 extends SuspendLambda implements Function2 {
        int label;

        C03941(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanRevampFragment.this.new C03941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding = MyPlanRevampFragment.this.binding;
            if (fragmentMyplanRevampBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding = null;
            }
            fragmentMyplanRevampBinding.slidingLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$loadForDeepLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$loadForDeepLink$1", f = "MyPlanRevampFragment.kt", l = {696}, m = "invokeSuspend")
    static final class C03961 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deepLink;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03961(String str, Continuation continuation) {
            super(2, continuation);
            this.$deepLink = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanRevampFragment.this.new C03961(this.$deepLink, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:25:0x0077 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:26:0x0079  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:16:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            String parameterValueFromDeepLink;
            String parameterValueFromDeepLink2;
            String parameterValueFromDeepLink3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                i = 0;
                if (MyPlanRevampFragment.this.navigator == null || i >= 5) {
                    if (MyPlanRevampFragment.this.navigator != null) {
                        MyPlanListUtil myPlanListUtil = MyPlanListUtil.INSTANCE;
                        parameterValueFromDeepLink = myPlanListUtil.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkUrlKey);
                        parameterValueFromDeepLink2 = myPlanListUtil.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkPlanIdKey);
                        parameterValueFromDeepLink3 = myPlanListUtil.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkPlanDateKey);
                        if (parameterValueFromDeepLink == null && parameterValueFromDeepLink.length() != 0) {
                            MyPlanRevampFragment.this.navigateToWebPage(parameterValueFromDeepLink);
                        } else if (parameterValueFromDeepLink2 != null && parameterValueFromDeepLink2.length() != 0 && parameterValueFromDeepLink3 != null && parameterValueFromDeepLink3.length() != 0) {
                            MyPlanRevampFragment.this.clearPlanIdAndDate();
                            MyPlanRevampFragment myPlanRevampFragment = MyPlanRevampFragment.this;
                            Plan plan = new Plan(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
                            plan.setId(parameterValueFromDeepLink2);
                            plan.setPlanDate(parameterValueFromDeepLink3);
                            myPlanRevampFragment.plan = plan;
                            MyPlanRevampFragment.this.showDialog();
                            MyPlanRevampFragment.this.getPlanListData();
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.I$0 = i;
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
            }
            i++;
            if (MyPlanRevampFragment.this.navigator == null) {
            }
            if (MyPlanRevampFragment.this.navigator != null) {
                MyPlanListUtil myPlanListUtil2 = MyPlanListUtil.INSTANCE;
                parameterValueFromDeepLink = myPlanListUtil2.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkUrlKey);
                parameterValueFromDeepLink2 = myPlanListUtil2.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkPlanIdKey);
                parameterValueFromDeepLink3 = myPlanListUtil2.getParameterValueFromDeepLink(this.$deepLink, MyPlanRevampFragment.this.deepLinkPlanDateKey);
                if (parameterValueFromDeepLink == null) {
                    if (parameterValueFromDeepLink2 != null) {
                        MyPlanRevampFragment.this.clearPlanIdAndDate();
                        MyPlanRevampFragment myPlanRevampFragment2 = MyPlanRevampFragment.this;
                        Plan plan2 = new Plan(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
                        plan2.setId(parameterValueFromDeepLink2);
                        plan2.setPlanDate(parameterValueFromDeepLink3);
                        myPlanRevampFragment2.plan = plan2;
                        MyPlanRevampFragment.this.showDialog();
                        MyPlanRevampFragment.this.getPlanListData();
                    }
                } else if (parameterValueFromDeepLink2 != null) {
                    MyPlanRevampFragment.this.clearPlanIdAndDate();
                    MyPlanRevampFragment myPlanRevampFragment3 = MyPlanRevampFragment.this;
                    Plan plan3 = new Plan(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
                    plan3.setId(parameterValueFromDeepLink2);
                    plan3.setPlanDate(parameterValueFromDeepLink3);
                    myPlanRevampFragment3.plan = plan3;
                    MyPlanRevampFragment.this.showDialog();
                    MyPlanRevampFragment.this.getPlanListData();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$navigateToAllPlanPage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class C03971 extends FunctionReferenceImpl implements Function0 {
        C03971(Object obj) {
            super(0, obj, MyPlanRevampFragment.class, "enterAllPlanPageWithLoginCheck", "enterAllPlanPageWithLoginCheck()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo3339invoke() {
            m2543invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2543invoke() {
            ((MyPlanRevampFragment) this.receiver).enterAllPlanPageWithLoginCheck();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$schedulePopupWindow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$schedulePopupWindow$1", f = "MyPlanRevampFragment.kt", l = {}, m = "invokeSuspend")
    static final class C03981 extends SuspendLambda implements Function1 {
        int label;

        C03981(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return MyPlanRevampFragment.this.new C03981(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C03981) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyPlanRevampViewModel myPlanRevampViewModel = MyPlanRevampFragment.this.getMyPlanRevampViewModel();
            Plan plan = MyPlanRevampFragment.this.plan;
            String id = plan != null ? plan.getId() : null;
            if (id == null) {
                id = "";
            }
            myPlanRevampViewModel.getUpsell(id);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$showReminderFragment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$showReminderFragment$1", f = "MyPlanRevampFragment.kt", l = {1267}, m = "invokeSuspend")
    static final class C04021 extends SuspendLambda implements Function2 {
        int label;

        C04021(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MyPlanRevampFragment.this.new C04021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C04021 c04021;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory = MyPlanReminderAdaptationFactory.INSTANCE;
                Context contextRequireContext = MyPlanRevampFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Time time = MyPlanRevampFragment.this.getTime();
                FacilityUIManager facilityUIManager = MyPlanRevampFragment.this.getFacilityUIManager();
                Plan getCurrentPlanData = MyPlanRevampFragment.this.getMyPlanRevampViewModel().getCurrentUpcomingPlanData();
                this.label = 1;
                c04021 = this;
                obj = myPlanReminderAdaptationFactory.buildMyPlanReminderList(contextRequireContext, time, facilityUIManager, getCurrentPlanData, c04021);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c04021 = this;
            }
            List<MyPlanReminderModel> list = (List) obj;
            if (!list.isEmpty()) {
                MyPlanSetReminderFragment.Companion companion = MyPlanSetReminderFragment.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = MyPlanRevampFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                companion.showSetReminderFragment(fragmentActivityRequireActivity, list);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$showUpsellPopWindow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$showUpsellPopWindow$1", f = "MyPlanRevampFragment.kt", l = {}, m = "invokeSuspend")
    static final class C04041 extends SuspendLambda implements Function1 {
        int label;

        C04041(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return MyPlanRevampFragment.this.new C04041(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C04041) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyPlanRevampViewModel myPlanRevampViewModel = MyPlanRevampFragment.this.getMyPlanRevampViewModel();
            Plan plan = MyPlanRevampFragment.this.plan;
            String id = plan != null ? plan.getId() : null;
            Intrinsics.checkNotNull(id);
            myPlanRevampViewModel.getUpsell(id);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backToNormalMode(boolean hasEditPlan) {
        setEditModeStatus(false);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        TextView textView = fragmentMyplanRevampBinding.editTv;
        Plan plan = this.plan;
        textView.setText(plan != null ? Intrinsics.areEqual(plan.getEditable(), Boolean.TRUE) : false ? this.editBtnText : "");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
        if (fragmentMyplanRevampBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding2 = null;
        }
        fragmentMyplanRevampBinding2.doneTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.cancelTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        fragmentMyplanRevampBinding4.slidingLayout.setTouchEnabled(true);
        requestLayoutScroll$default(this, this.editMode, false, 2, null);
        exitEditMode(hasEditPlan);
        handleTipsLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearPlanIdAndDate() {
        Plan plan = this.plan;
        if (plan != null) {
            plan.setId("");
            plan.setPlanDate("");
        }
    }

    private final void clickFilterPurchasedPopupItem() {
        closeLeftSlideRefreshItem();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = null;
        if (getMyPlanRevampViewModel().getControl() == MyPlanRevampViewModel.ItemControl.OnlyPurchased) {
            getMyPlanRevampViewModel().enterNormalMode();
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            String showAllItemsToast = getAcpUtils().getMyPlanListPage().getMenuMore().getShowAllItemsToast();
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, showAllItemsToast == null ? "" : showAllItemsToast, MulanBanner.BannerType.SUCCESS, false, 8, null);
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
            if (fragmentMyplanRevampBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding2 = null;
            }
            fragmentMyplanRevampBinding2.editTv.setText(this.beforeFilterPurchasedItemEditButtonVisibility == 0 ? this.editBtnText : "");
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
            if (fragmentMyplanRevampBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding = fragmentMyplanRevampBinding3;
            }
            fragmentMyplanRevampBinding.showAllTv.setText("");
            return;
        }
        getMyPlanRevampViewModel().enterOnlyPurchasedItemMode();
        ViewUtils viewUtils2 = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        String onlyShowPurchaseItemsToast = getAcpUtils().getMyPlanListPage().getMenuMore().getOnlyShowPurchaseItemsToast();
        ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, onlyShowPurchaseItemsToast == null ? "" : onlyShowPurchaseItemsToast, MulanBanner.BannerType.SUCCESS, false, 8, null);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        this.beforeFilterPurchasedItemEditButtonVisibility = !TextUtils.isEmpty(fragmentMyplanRevampBinding4.editTv.getText()) ? 0 : 8;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        fragmentMyplanRevampBinding5.editTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding = fragmentMyplanRevampBinding6;
        }
        fragmentMyplanRevampBinding.showAllTv.setText(this.showAllBtnText);
    }

    private final void clickNoPlanLayoutChooseTemplateBtn() {
        navigateToTemplateListPage$default(this, null, null, false, 7, null);
    }

    private final void clickNoPlanLayoutManualChooseBtn() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        } else {
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            viewUtils.checkIsTncAccepted(fragmentActivityRequireActivity2, getAcpUtils(), new AnonymousClass1(this));
        }
    }

    private final void clickNoPlanLayoutPrimaryBtn(Boolean chooseTemplateButtonIsPrimary) {
        if (Intrinsics.areEqual(chooseTemplateButtonIsPrimary, Boolean.FALSE)) {
            clickNoPlanLayoutChooseTemplateBtn();
        } else {
            clickNoPlanLayoutManualChooseBtn();
        }
    }

    private final void clickNoPlanLayoutSecondaryBtn(Boolean chooseTemplateButtonIsPrimary) {
        if (Intrinsics.areEqual(chooseTemplateButtonIsPrimary, Boolean.FALSE)) {
            clickNoPlanLayoutManualChooseBtn();
        } else {
            clickNoPlanLayoutChooseTemplateBtn();
        }
    }

    private final void clickSwitchDateArea() {
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
        } else {
            MyPlanCalenderActivity.Companion companion = MyPlanCalenderActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Plan plan = this.plan;
            String planDate = plan != null ? plan.getPlanDate() : null;
            Intrinsics.checkNotNull(planDate);
            IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(MyPlanCalenderActivity.Companion.createIntent$default(companion, contextRequireContext, planDate, MyPlanCalenderFragment.ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE, null, null, null, 56, null)).withAnimations(new SlidingUpAnimation())).withRequestCode(10).clearTop().build();
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            navigationExecutor.navigate(null, intentNavigationEntryBuild);
        }
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(getMyPlanTrackingHelper(), MyPlanTrackingConstants.SWITCH_DATE_CTA_NAME, Boolean.FALSE, getPlanWindow(), null, null, false, 56, null);
    }

    private final void closeLeftSlideRefreshItem() {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.recyclerView.closeMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeUpsellPopWindow() {
        UpsellPopWindow upsellPopWindow = this.upsellPopWindow;
        if (upsellPopWindow != null) {
            upsellPopWindow.dismiss();
        }
        this.countdownTimer.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissCheckInToastBanner() {
        MulanBannerFragment mulanBannerFragment = this.checkInToastBanner;
        if (mulanBannerFragment == null || !mulanBannerFragment.isAdded() || mulanBannerFragment.isRemoving()) {
            return;
        }
        mulanBannerFragment.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    private final void dismissDialogAndRefreshComplete() {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.refreshLayout.refreshComplete();
        dismissDialog();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    private final void editPlanDoneHandle(MyPlanEditResponse myPlanEditResponse) {
        EditPage editPage;
        String str;
        String saveFailedToast;
        String successfullySavedToast;
        if (myPlanEditResponse == null) {
            return;
        }
        String code = myPlanEditResponse.getCode();
        if (code == null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            editPage = getAcpUtils().getEditPage();
            if (editPage != null || (saveFailedToast = editPage.getSaveFailedToast()) == null) {
                str = "";
            } else {
                str = saveFailedToast;
            }
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, str, MulanBanner.BannerType.ERROR, false, 8, null);
        } else {
            int iHashCode = code.hashCode();
            if (iHashCode != -121152040) {
                if (iHashCode != -91599427) {
                    if (iHashCode == 48 && code.equals("0")) {
                        ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                        EditPage editPage2 = getAcpUtils().getEditPage();
                        ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, (editPage2 == null || (successfullySavedToast = editPage2.getSuccessfullySavedToast()) == null) ? "" : successfullySavedToast, MulanBanner.BannerType.SUCCESS, false, 8, null);
                    }
                } else if (code.equals("0602B0003")) {
                    handleErrorCodePlanDateHasBeforeCurrentDay();
                }
                ViewUtils viewUtils3 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                editPage = getAcpUtils().getEditPage();
                if (editPage != null) {
                    str = "";
                } else {
                    str = "";
                }
                ViewUtils.showToast$default(viewUtils3, fragmentActivityRequireActivity3, str, MulanBanner.BannerType.ERROR, false, 8, null);
            } else if (code.equals(ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE)) {
                handleErrorCodePlanDateHasBeforeCurrentDay();
            } else {
                ViewUtils viewUtils4 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
                editPage = getAcpUtils().getEditPage();
                if (editPage != null) {
                    str = "";
                } else {
                    str = "";
                }
                ViewUtils.showToast$default(viewUtils4, fragmentActivityRequireActivity4, str, MulanBanner.BannerType.ERROR, false, 8, null);
            }
        }
        getPlanListData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterAllPlanPageWithLoginCheck() {
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
            return;
        }
        AllPlanActivity.Companion companion = AllPlanActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext)).withAnimations(new SlideInOutFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    private final void exitEditMode(boolean hasEditPlan) {
        SharedPreferenceUtility.putBoolean(requireContext(), EDIT_PLAN_HAS_CHANGE, false);
        if (this.shouldRevertItems) {
            getMyPlanRevampViewModel().revertToNormalMode();
            this.shouldRevertItems = false;
        } else {
            getMyPlanRevampViewModel().enterNormalMode();
        }
        if (hasEditPlan) {
            showDialog();
            MyPlanRevampViewModel myPlanRevampViewModel = getMyPlanRevampViewModel();
            Plan plan = this.plan;
            Intrinsics.checkNotNull(plan);
            myPlanRevampViewModel.postEditPlan(plan);
        } else {
            showUpsellPopWindow();
        }
        getMyPlanRevampViewModel().clearExcludeEarlyFacilityList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    public final void getPlanListData() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            dismissDialogAndRefreshComplete();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
            return;
        }
        closeUpsellPopWindow();
        closeLeftSlideRefreshItem();
        getMyPlanRevampViewModel().enterNormalMode();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.showAllTv.setText("");
        if (!this.hideLoadingDialog) {
            if (!this.hideLoadingDialogUI) {
                showDialog();
            }
            Plan plan = this.plan;
            if (plan == null) {
                getMyPlanRevampViewModel().getUpcomingPlan();
            } else {
                if (TextUtils.isEmpty(plan != null ? plan.getPlanDate() : null)) {
                    Plan plan2 = this.plan;
                    if (TextUtils.isEmpty(plan2 != null ? plan2.getId() : null)) {
                        getMyPlanRevampViewModel().getUpcomingPlan();
                    }
                }
                MyPlanRevampViewModel myPlanRevampViewModel = getMyPlanRevampViewModel();
                Plan plan3 = this.plan;
                String id = plan3 != null ? plan3.getId() : null;
                if (id == null) {
                    id = "";
                }
                Plan plan4 = this.plan;
                String planDate = plan4 != null ? plan4.getPlanDate() : null;
                myPlanRevampViewModel.getQueryPlan(id, planDate != null ? planDate : "");
            }
        }
        this.hideLoadingDialog = false;
        this.hideLoadingDialogUI = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer getPlanWindow() {
        DateUtil dateUtil = DateUtil.INSTANCE;
        Plan plan = this.plan;
        String serverTime = plan != null ? plan.getServerTime() : null;
        if (serverTime == null) {
            serverTime = "";
        }
        Plan plan2 = this.plan;
        String planDate = plan2 != null ? plan2.getPlanDate() : null;
        return dateUtil.calculateDateInterval(serverTime, planDate != null ? planDate : "");
    }

    private final PtrHandler getPullRefreshHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.getPullRefreshHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                View viewFindViewByPosition;
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(header, "header");
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding = MyPlanRevampFragment.this.binding;
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
                if (fragmentMyplanRevampBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding = null;
                }
                RecyclerView.LayoutManager layoutManager = fragmentMyplanRevampBinding.recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager.findFirstVisibleItemPosition() <= 0 && (viewFindViewByPosition = linearLayoutManager.findViewByPosition(0)) != null) {
                    int top = viewFindViewByPosition.getTop();
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = MyPlanRevampFragment.this.binding;
                    if (fragmentMyplanRevampBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding3;
                    }
                    if (top >= fragmentMyplanRevampBinding2.recyclerView.getPaddingTop()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                MyPlanRevampFragment.this.getPlanListData();
            }
        };
    }

    private final void handleErrorCodePlanDateHasBeforeCurrentDay() {
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        errorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext, getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.handleErrorCodePlanDateHasBeforeCurrentDay.1
            @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
            public void clickPositiveButton() {
                Plan plan = MyPlanRevampFragment.this.plan;
                if (plan != null) {
                    plan.setPlanDate("");
                }
                MyPlanRevampFragment.this.plan = null;
                MyPlanRevampFragment.this.getPlanListData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleListItemClickEvent(PlanItem planItem) {
        EntitlementType entitlementType;
        EntitlementType entitlementType2 = planItem.getEntitlementType();
        int i = entitlementType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$2[entitlementType2.ordinal()];
        String str = MyPlanTrackingConstants.MYPLAN_DETAIL_PAGE_NAME;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                navigatorToMyPlanDetailActivity(planItem);
                break;
            case 9:
                navigateToWebPage(planItem.getHybridRedirectLink());
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                String redirectType = planItem.getRedirectType();
                Intrinsics.checkNotNull(redirectType);
                if (!StringsKt.equals(redirectType, MyPlanConstants.HYBRID, true)) {
                    str = "";
                } else {
                    String hybridRedirectLink = planItem.getHybridRedirectLink();
                    Intrinsics.checkNotNull(hybridRedirectLink);
                    navigateToWebPage(hybridRedirectLink);
                }
                break;
            default:
                navigatorToFinderDetailsActivity(planItem);
                str = MyPlanTrackingConstants.MYPLAN_FINDER_DETAIL_CTA_NAME;
                break;
        }
        String str2 = str;
        if (str2.length() > 0) {
            MyPlanTrackingHelper myPlanTrackingHelper = getMyPlanTrackingHelper();
            Boolean bool = Boolean.FALSE;
            Integer planWindow = getPlanWindow();
            String value = null;
            if (planItem.getEntitlementType() != EntitlementType.UNKNOWN && (entitlementType = planItem.getEntitlementType()) != null) {
                value = entitlementType.getValue();
            }
            MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanTrackingHelper, str2, bool, planWindow, value, planItem.getFacilityId(), false, 32, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:159:0x0279  */
    /* JADX WARN: Code duplicated, block: B:179:0x02d1  */
    private final void handlePlanUI(MyPlanUpcomingResponse planData, int type) {
        JoyBlock joyBlock;
        String preArrivalDynamicImage;
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3;
        boolean z;
        boolean z2;
        JoyBlock joyBlock2;
        dismissDialogAndRefreshComplete();
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        String code = planData.getCode();
        if (code == null) {
            code = "";
        }
        if (errorCodeCallBackUtils.isErrorCodeForPlanDateHasBeforeCurrentDay(code)) {
            handleErrorCodePlanDateHasBeforeCurrentDay();
            return;
        }
        UpcomingData data = planData.getData();
        if ((data != null ? data.getPlan() : null) == null && (2 == type || 1 == type)) {
            showNoPlanLayout(true);
            return;
        }
        showNoPlanLayout(false);
        if (planData.getData() == null) {
            refreshLogoutUI();
            return;
        }
        UpcomingData data2 = planData.getData();
        Plan plan = data2 != null ? data2.getPlan() : null;
        List<EarlyEntryItem> earlyEntryItems = plan != null ? plan.getEarlyEntryItems() : null;
        List<PremierItem> premierItems = plan != null ? plan.getPremierItems() : null;
        List<PlanItem> planItems = plan != null ? plan.getPlanItems() : null;
        MyPlanTrackingHelper myPlanTrackingHelper = getMyPlanTrackingHelper();
        DateUtil dateUtil = DateUtil.INSTANCE;
        String serverTime = plan != null ? plan.getServerTime() : null;
        if (serverTime == null) {
            serverTime = "";
        }
        String planDate = plan != null ? plan.getPlanDate() : null;
        if (planDate == null) {
            planDate = "";
        }
        myPlanTrackingHelper.trackingMyPlanLandingPageViewEvent(false, dateUtil.calculateDateInterval(serverTime, planDate));
        initMapEntryView(plan, this.editMode);
        if (type == 1 && StringsKt.equals$default(planData.getCode(), "0602B0003", false, 2, null)) {
            if (!TextUtils.isEmpty(plan != null ? plan.getId() : null)) {
                Context contextRequireContext = requireContext();
                String id = plan != null ? plan.getId() : null;
                SharedPreferenceUtility.putString(contextRequireContext, PLAN_ID, id + hasLoginTag());
            }
        }
        if (plan == null || planItems == null || !(!planItems.isEmpty())) {
            if (TextUtils.isEmpty(plan != null ? plan.getId() : null) && plan == null) {
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
                if (fragmentMyplanRevampBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding4 = null;
                }
                fragmentMyplanRevampBinding4.layoutBg.createPlanBtn.setVisibility(0);
            }
            MyPlanRevampAdapter myPlanRevampAdapter = this.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            myPlanRevampAdapter.resetList();
            if (plan != null) {
                this.plan = plan;
                MyPlanRevampAdapter myPlanRevampAdapter2 = this.adapter;
                if (myPlanRevampAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    myPlanRevampAdapter2 = null;
                }
                myPlanRevampAdapter2.addList(plan, (List<PlanItem>) null, false);
                handleTipsLayout();
            } else {
                this.plan = null;
            }
        } else {
            MyPlanRevampAdapter myPlanRevampAdapter3 = this.adapter;
            if (myPlanRevampAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter3 = null;
            }
            myPlanRevampAdapter3.setPlan(plan);
            this.plan = plan;
        }
        if (plan == null) {
            return;
        }
        Integer upsellRequestDelaySeconds = plan.getUpsellRequestDelaySeconds();
        if ((upsellRequestDelaySeconds != null ? upsellRequestDelaySeconds.intValue() : 0) > 0) {
            Integer upsellRequestDelaySeconds2 = plan.getUpsellRequestDelaySeconds();
            Intrinsics.checkNotNull(upsellRequestDelaySeconds2);
            schedulePopupWindow(upsellRequestDelaySeconds2.intValue());
        }
        if (this.fromEntryPass) {
            this.fromEntryPass = false;
            showDialogAndGetPlanTicketList();
        }
        Integer ticketQuantity = plan.getTicketQuantity();
        if (ticketQuantity != null) {
            int iIntValue = ticketQuantity.intValue();
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
            if (fragmentMyplanRevampBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding5 = null;
            }
            MaterialTextView materialTextView = fragmentMyplanRevampBinding5.layoutBg.myEntryPassTv;
            EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
            materialTextView.setText((entryPassPage != null ? entryPassPage.getMyEntryPass() : null) + "（" + iIntValue + "）");
        }
        if (!TextUtils.isEmpty(plan.getPlanDate())) {
            DateInfoUtil dateInfoUtil = DateInfoUtil.INSTANCE;
            String planDate2 = plan.getPlanDate();
            Intrinsics.checkNotNull(planDate2);
            Date dateStringToDate = dateInfoUtil.stringToDate(planDate2);
            if (dateStringToDate != null) {
                getMyPlanRevampViewModel().fetchParkHoursInformation(dateStringToDate);
            }
            MyPlanRevampViewModel myPlanRevampViewModel = getMyPlanRevampViewModel();
            String planDate3 = plan.getPlanDate();
            Intrinsics.checkNotNull(planDate3);
            myPlanRevampViewModel.fetchSHDRParkHours(planDate3);
        }
        Boolean onDay = plan.getOnDay();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(onDay, bool)) {
            MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
            if (myPlanListPage == null || (joyBlock2 = myPlanListPage.getJoyBlock()) == null) {
                preArrivalDynamicImage = null;
            } else {
                preArrivalDynamicImage = joyBlock2.getOnDayDynamicJoyImage();
            }
        } else {
            MyPlanListPage myPlanListPage2 = getAcpUtils().getMyPlanListPage();
            if (myPlanListPage2 == null || (joyBlock = myPlanListPage2.getJoyBlock()) == null) {
                preArrivalDynamicImage = null;
            } else {
                preArrivalDynamicImage = joyBlock.getPreArrivalDynamicImage();
            }
        }
        this.dynamicJoyUrl = preArrivalDynamicImage;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding6 = null;
        }
        fragmentMyplanRevampBinding6.editTv.setText(Intrinsics.areEqual(plan.getEditable(), bool) ? this.editBtnText : "");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding7 = null;
        }
        fragmentMyplanRevampBinding7.cancelTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
        if (fragmentMyplanRevampBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding8 = null;
        }
        fragmentMyplanRevampBinding8.showAllTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
        if (fragmentMyplanRevampBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding9 = null;
        }
        fragmentMyplanRevampBinding9.doneTv.setText("");
        if (earlyEntryItems != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : earlyEntryItems) {
                String facilityId = ((EarlyEntryItem) obj).getFacilityId();
                if (facilityId == null) {
                    z2 = false;
                } else if (facilityId.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((EarlyEntryItem) it.next()).getFacilityId());
            }
        } else {
            listEmptyList = null;
        }
        if (premierItems != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : premierItems) {
                String facilityId2 = ((PremierItem) obj2).getFacilityId();
                if (facilityId2 == null) {
                    z = false;
                } else if (facilityId2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj2);
                }
            }
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(((PremierItem) it2.next()).getFacilityId());
            }
        } else {
            listEmptyList2 = null;
        }
        if (planItems != null) {
            List<PlanItem> list = planItems;
            listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                listEmptyList3.add(((PlanItem) it3.next()).getFacilityId());
            }
        } else {
            listEmptyList3 = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus((Collection) list2, (Iterable) listEmptyList2);
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        List<String> listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) listEmptyList3);
        Intrinsics.checkNotNull(listPlus2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        getMyPlanRevampViewModel().resetItemNumber();
        if (!listPlus2.isEmpty()) {
            getMyPlanRevampViewModel().getFinderListByIds(listPlus2);
            getMyPlanRevampViewModel().loadMoreItems();
        }
        List<EarlyEntryItem> list3 = earlyEntryItems;
        if (list3 == null || list3.isEmpty()) {
            List<PremierItem> list4 = premierItems;
            if (list4 == null || list4.isEmpty()) {
                List<PlanItem> list5 = planItems;
                if (list5 == null || list5.isEmpty()) {
                    getMyPlanRevampViewModel().clearUiItems();
                }
            }
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
        if (fragmentMyplanRevampBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding10 = null;
        }
        fragmentMyplanRevampBinding10.recyclerView.setEnableSlide(true);
        String string = SharedPreferenceUtility.getString(requireContext(), PLAN_ID, "");
        if (TextUtils.isEmpty(plan.getId())) {
            return;
        }
        Intrinsics.checkNotNull(string);
        String id2 = plan.getId();
        Intrinsics.checkNotNull(id2);
        if (!StringsKt.contains((CharSequence) string, (CharSequence) id2, true)) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = this.binding;
            if (fragmentMyplanRevampBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding = null;
            } else {
                fragmentMyplanRevampBinding = fragmentMyplanRevampBinding11;
            }
            fragmentMyplanRevampBinding.slidingLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            SharedPreferenceUtility.putString(requireContext(), PLAN_ID, plan.getId() + hasLoginTag());
            return;
        }
        if (StringsKt.contains((CharSequence) string, (CharSequence) HAS_LOGIN_TAG, true)) {
            if (Intrinsics.areEqual(plan.getOnDay(), Boolean.valueOf(SharedPreferenceUtility.getBoolean(requireContext(), IS_PLAN_ONDAY, false)))) {
                return;
            }
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding12 = this.binding;
            if (fragmentMyplanRevampBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding3 = null;
            } else {
                fragmentMyplanRevampBinding3 = fragmentMyplanRevampBinding12;
            }
            fragmentMyplanRevampBinding3.slidingLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            return;
        }
        if (StringsKt.contains((CharSequence) string, (CharSequence) HAS_LOGIN_TAG, true)) {
            return;
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding13 = this.binding;
        if (fragmentMyplanRevampBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding2 = null;
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding13;
        }
        fragmentMyplanRevampBinding2.slidingLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
        SharedPreferenceUtility.putString(requireContext(), PLAN_ID, plan.getId() + hasLoginTag());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005e A[EDGE_INSN: B:31:0x005e->B:32:0x005f BREAK  A[LOOP:0: B:26:0x004a->B:105:?]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[EDGE_INSN: B:47:0x0091->B:48:0x0092 BREAK  A[LOOP:1: B:42:0x007d->B:108:?]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void handleShareClickEvent() {
        String noSharableItemsToast;
        boolean z;
        boolean z2;
        String dialogBeforeShareTitle;
        String dialogBeforeShareContent;
        String dialogBeforeShareConfirmTitle;
        String dialogBeforeShareCancelTitle;
        List<EarlyEntryItem> earlyEntryItems;
        List<PremierItem> premierItems;
        List<PlanItem> planItems;
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
            return;
        }
        Plan plan = this.plan;
        List<PlanItem> planItems2 = plan != null ? plan.getPlanItems() : null;
        String str = "";
        if (planItems2 == null || planItems2.isEmpty()) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            MyPlanShareConfig myPlanShareConfig = getAcpUtils().getMyPlanShareConfig();
            viewUtils.showToast(fragmentActivityRequireActivity, new ToastCopyCase((myPlanShareConfig == null || (noSharableItemsToast = myPlanShareConfig.getNoSharableItemsToast()) == null) ? "" : noSharableItemsToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
            return;
        }
        Plan plan2 = this.plan;
        boolean z3 = true;
        boolean z4 = false;
        if (plan2 != null && (planItems = plan2.getPlanItems()) != null) {
            List<PlanItem> list = planItems;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((PlanItem) it.next()).isPurchaseItem()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        Plan plan3 = this.plan;
        if (plan3 != null && (premierItems = plan3.getPremierItems()) != null) {
            List<PremierItem> list2 = premierItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    } else if (((PremierItem) it2.next()).isPurchaseItem()) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
        } else {
            z2 = false;
            break;
        }
        Plan plan4 = this.plan;
        if (plan4 != null && (earlyEntryItems = plan4.getEarlyEntryItems()) != null) {
            List<EarlyEntryItem> list3 = earlyEntryItems;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it3 = list3.iterator();
                do {
                    if (!it3.hasNext()) {
                        z3 = false;
                        break;
                    }
                } while (!((EarlyEntryItem) it3.next()).isPurchaseItem());
            } else {
                z3 = false;
                break;
            }
            z4 = z3;
        }
        if (!z && !z2 && !z4) {
            showShareMenuPopWindow();
            return;
        }
        MyPlanShareConfig myPlanShareConfig2 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig2 == null || (dialogBeforeShareTitle = myPlanShareConfig2.getDialogBeforeShareTitle()) == null) {
            dialogBeforeShareTitle = "";
        }
        MyPlanShareConfig myPlanShareConfig3 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig3 == null || (dialogBeforeShareContent = myPlanShareConfig3.getDialogBeforeShareContent()) == null) {
            dialogBeforeShareContent = "";
        }
        MyPlanShareConfig myPlanShareConfig4 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig4 == null || (dialogBeforeShareConfirmTitle = myPlanShareConfig4.getDialogBeforeShareConfirmTitle()) == null) {
            dialogBeforeShareConfirmTitle = "";
        }
        MyPlanShareConfig myPlanShareConfig5 = getAcpUtils().getMyPlanShareConfig();
        if (myPlanShareConfig5 != null && (dialogBeforeShareCancelTitle = myPlanShareConfig5.getDialogBeforeShareCancelTitle()) != null) {
            str = dialogBeforeShareCancelTitle;
        }
        DialogCopyCase dialogCopyCase = new DialogCopyCase(dialogBeforeShareTitle, dialogBeforeShareContent, dialogBeforeShareConfirmTitle, str);
        ViewUtils viewUtils2 = ViewUtils.INSTANCE;
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
        this.tipDialog = viewUtils2.showDialog(componentActivityRequireActivity, dialogCopyCase, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.handleShareClickEvent.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                MyPlanRevampFragment.this.showShareMenuPopWindow();
            }
        });
    }

    private final void handleTipsLayout() {
        MyPlanListUtil myPlanListUtil = MyPlanListUtil.INSTANCE;
        MyPlanRevampAdapter myPlanRevampAdapter = this.adapter;
        if (myPlanRevampAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanRevampAdapter = null;
        }
        if (myPlanListUtil.hasEarlyEntryItem(myPlanRevampAdapter.getItems())) {
            setTipsWithEarlyTip();
        } else {
            setTipsWithOpenParkTime();
        }
    }

    private final void handlerTopBannerStatus(MyPlanListTopBannerType topBannerType, Plan planData) {
        String string;
        JoyBlock joyBlock;
        JoyBlock joyBlock2;
        JoyBlock joyBlock3;
        JoyBlock joyBlock4;
        String showTimeReminderText;
        String string2;
        JoyBlock joyBlock5;
        JoyBlock joyBlock6;
        JoyBlock joyBlock7;
        String string3;
        JoyBlock joyBlock8;
        JoyBlock joyBlock9;
        JoyBlock joyBlock10;
        int i = WhenMappings.$EnumSwitchMapping$1[topBannerType.ordinal()];
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = null;
        if (i == 1) {
            List<MyPlanReminderModel> facilityReminderList = planData.getFacilityReminderList();
            String strValueOf = String.valueOf(facilityReminderList != null ? Integer.valueOf(facilityReminderList.size()) : null);
            MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
            String strReplace$default = (myPlanListPage == null || (joyBlock4 = myPlanListPage.getJoyBlock()) == null || (showTimeReminderText = joyBlock4.getShowTimeReminderText()) == null) ? null : StringsKt.replace$default(showTimeReminderText, "%@", strValueOf, false, 4, (Object) null);
            if (strReplace$default == null) {
                strReplace$default = requireContext().getString(R.string.joy_tip_reminder, strValueOf);
                Intrinsics.checkNotNullExpressionValue(strReplace$default, "getString(...)");
            }
            MyPlanListPage myPlanListPage2 = getAcpUtils().getMyPlanListPage();
            this.dynamicJoyUrl = (myPlanListPage2 == null || (joyBlock3 = myPlanListPage2.getJoyBlock()) == null) ? null : joyBlock3.getShowTimeReminderDynamicImage();
            MyPlanListPage myPlanListPage3 = getAcpUtils().getMyPlanListPage();
            String showTimeReminderStaticImage = (myPlanListPage3 == null || (joyBlock2 = myPlanListPage3.getJoyBlock()) == null) ? null : joyBlock2.getShowTimeReminderStaticImage();
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
            if (fragmentMyplanRevampBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding2 = null;
            }
            MaterialTextView materialTextView = fragmentMyplanRevampBinding2.layoutBg.reminderTv;
            MyPlanListPage myPlanListPage4 = getAcpUtils().getMyPlanListPage();
            if (myPlanListPage4 == null || (joyBlock = myPlanListPage4.getJoyBlock()) == null || (string = joyBlock.getShowTimeReminderBtnText()) == null) {
                string = requireContext().getString(R.string.plan_set_reminder_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            materialTextView.setText(string);
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
            if (fragmentMyplanRevampBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding3 = null;
            }
            fragmentMyplanRevampBinding3.layoutBg.reminderTv.setVisibility(0);
            initTopBannerView(topBannerType, planData, strReplace$default, showTimeReminderStaticImage, R.drawable.joy_reminder);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03941(null), 3, null);
            MyPlanTrackingHelper.trackingBannerViewEvent$default(getMyPlanTrackingHelper(), MyPlanTrackingConstants.REMINDER_SETTING_CTA_NAME, Boolean.FALSE, getPlanWindow(), null, null, 24, null);
            return;
        }
        if (i == 2) {
            MyPlanListPage myPlanListPage5 = getAcpUtils().getMyPlanListPage();
            if (myPlanListPage5 == null || (joyBlock7 = myPlanListPage5.getJoyBlock()) == null || (string2 = joyBlock7.getOnDayText()) == null) {
                string2 = requireContext().getString(R.string.joy_tip_onday);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            MyPlanListPage myPlanListPage6 = getAcpUtils().getMyPlanListPage();
            this.dynamicJoyUrl = (myPlanListPage6 == null || (joyBlock6 = myPlanListPage6.getJoyBlock()) == null) ? null : joyBlock6.getOnDayDynamicJoyImage();
            MyPlanListPage myPlanListPage7 = getAcpUtils().getMyPlanListPage();
            String onDayStaticJoyImage = (myPlanListPage7 == null || (joyBlock5 = myPlanListPage7.getJoyBlock()) == null) ? null : joyBlock5.getOnDayStaticJoyImage();
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
            if (fragmentMyplanRevampBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding = fragmentMyplanRevampBinding4;
            }
            fragmentMyplanRevampBinding.layoutBg.reminderTv.setVisibility(8);
            initTopBannerView(topBannerType, planData, string2, onDayStaticJoyImage, R.drawable.joy_onday);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        MyPlanListPage myPlanListPage8 = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage8 == null || (joyBlock10 = myPlanListPage8.getJoyBlock()) == null || (string3 = joyBlock10.getPreArrivalText()) == null) {
            string3 = requireContext().getString(R.string.joy_tip_prearrival);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        MyPlanListPage myPlanListPage9 = getAcpUtils().getMyPlanListPage();
        this.dynamicJoyUrl = (myPlanListPage9 == null || (joyBlock9 = myPlanListPage9.getJoyBlock()) == null) ? null : joyBlock9.getPreArrivalDynamicImage();
        MyPlanListPage myPlanListPage10 = getAcpUtils().getMyPlanListPage();
        String preArrivalStaticJoyImage = (myPlanListPage10 == null || (joyBlock8 = myPlanListPage10.getJoyBlock()) == null) ? null : joyBlock8.getPreArrivalStaticJoyImage();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding = fragmentMyplanRevampBinding5;
        }
        fragmentMyplanRevampBinding.layoutBg.reminderTv.setVisibility(8);
        initTopBannerView(topBannerType, planData, string3, preArrivalStaticJoyImage, R.drawable.joy_prearrival);
    }

    private final String hasLoginTag() {
        return isUserLoggedIn() ? HAS_LOGIN_TAG : "";
    }

    private final void hideUpsellPopWindow() {
        if (this.countdownTimer.isRunning()) {
            this.countdownTimer.pause();
            return;
        }
        UpsellPopWindow upsellPopWindow = this.upsellPopWindow;
        if (upsellPopWindow == null || !upsellPopWindow.isShowing()) {
            return;
        }
        this.isUpsellPopWindowHide = true;
        upsellPopWindow.dismiss();
    }

    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(getContext(), com.disney.wdpro.support.R.style.MulanLoadingDialog_WhiteBg);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda32
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.dismissDialog();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog3 = null;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(getContext());
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
        if (fragmentMyplanRevampBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding2 = null;
        }
        fragmentMyplanRevampBinding2.refreshLayout.setEnabled(true);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.refreshLayout.setPtrHandler(getPullRefreshHandler());
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        fragmentMyplanRevampBinding4.refreshLayout.addPtrUIHandler(ptrMulanHeader);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        PtrBaseContainer ptrBaseContainer = fragmentMyplanRevampBinding5.refreshLayout;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding6 = null;
        }
        ptrBaseContainer.setSlidingPanel(fragmentMyplanRevampBinding6.slidingLayout);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding = fragmentMyplanRevampBinding7;
        }
        fragmentMyplanRevampBinding.refreshLayout.setHeaderView(ptrMulanHeader);
    }

    private final void initMapEntryView(final Plan plan, boolean isEditStatus) {
        String mapIcon;
        List<PlanItem> planItems;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.switchMapIv.setVisibility((isEditStatus || plan == null || (planItems = plan.getPlanItems()) == null || planItems.isEmpty()) ? 8 : 0);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        ImageView switchMapIv = fragmentMyplanRevampBinding3.switchMapIv;
        Intrinsics.checkNotNullExpressionValue(switchMapIv, "switchMapIv");
        if (switchMapIv.getVisibility() != 0 || plan == null) {
            return;
        }
        MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage == null || (mapIcon = myPlanListPage.getMapIcon()) == null) {
            mapIcon = "";
        }
        RequestBuilder requestBuilderError = Glide.with(requireContext()).load(mapIcon).placeholder(R.drawable.icon_map).error(R.drawable.icon_map);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        requestBuilderError.into(fragmentMyplanRevampBinding4.switchMapIv);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding5;
        }
        fragmentMyplanRevampBinding2.switchMapIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.initMapEntryView$lambda$41(this.f$0, plan, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initMapEntryView$lambda$41(MyPlanRevampFragment myPlanRevampFragment, Plan plan, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.navigatorToMyPlanMapListPage(plan);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initShareButton() {
        String shareIcon;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsCategoryShareEnabled = ShareUIUtils.isCategoryShareEnabled(contextRequireContext, ShareCategoriesCode.MyPlanList.getCode());
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutBg.shareBtn.setVisibility(zIsCategoryShareEnabled ? 0 : 8);
        if (zIsCategoryShareEnabled) {
            MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
            if (myPlanListPage == null || (shareIcon = myPlanListPage.getShareIcon()) == null) {
                shareIcon = "";
            }
            if (!TextUtils.isEmpty(shareIcon)) {
                RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireContext()).load(shareIcon);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
                if (fragmentMyplanRevampBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding3 = null;
                }
                requestBuilderLoad.into(fragmentMyplanRevampBinding3.layoutBg.shareBtn);
            }
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
            if (fragmentMyplanRevampBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding4;
            }
            fragmentMyplanRevampBinding2.layoutBg.shareBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyPlanRevampFragment.initShareButton$lambda$40(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initShareButton$lambda$40(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.handleShareClickEvent();
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), "share", Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initSlidingLayoutHeight() {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutBg.llBgContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.initSlidingLayoutHeight.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = MyPlanRevampFragment.this.binding;
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = null;
                if (fragmentMyplanRevampBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding3 = null;
                }
                fragmentMyplanRevampBinding3.layoutBg.llBgContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = MyPlanRevampFragment.this.binding;
                if (fragmentMyplanRevampBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding5 = null;
                }
                int measuredHeight = fragmentMyplanRevampBinding5.layoutBg.llBgContainer.getMeasuredHeight();
                MyPlanRevampFragment.INSTANCE.setSlideHasInited(measuredHeight > 0);
                DensityUtils densityUtils = DensityUtils.INSTANCE;
                Context contextRequireContext = MyPlanRevampFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                int iDipToPx = densityUtils.dipToPx(contextRequireContext, 20.0f);
                int screenHeight = PlayerUtils.getScreenHeight(MyPlanRevampFragment.this.requireContext(), false);
                if (AndroidVersionUtil.isVanillaIceCreamOrAbove()) {
                    screenHeight = (screenHeight - AndroidVersionUtil.getNavigationBarHeightByInsets(MyPlanRevampFragment.this.requireActivity())) - AndroidVersionUtil.getStatusBarHeightByInsets(MyPlanRevampFragment.this.requireActivity());
                }
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = MyPlanRevampFragment.this.binding;
                if (fragmentMyplanRevampBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding6 = null;
                }
                fragmentMyplanRevampBinding6.slidingLayout.setPanelHeight((screenHeight - measuredHeight) + iDipToPx);
                int dimension = (int) MyPlanRevampFragment.this.getResources().getDimension(com.disney.wdpro.support.R.dimen.margin_xxxlarge);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = MyPlanRevampFragment.this.binding;
                if (fragmentMyplanRevampBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding7 = null;
                }
                if (fragmentMyplanRevampBinding7.layoutBg.createPlanBtn.getVisibility() == 8) {
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = MyPlanRevampFragment.this.binding;
                    if (fragmentMyplanRevampBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMyplanRevampBinding4 = fragmentMyplanRevampBinding8;
                    }
                    SlidingUpPanelLayout slidingUpPanelLayout = fragmentMyplanRevampBinding4.slidingLayout;
                    slidingUpPanelLayout.setPanelHeight(slidingUpPanelLayout.getPanelHeight() - dimension);
                }
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.layoutBg.myClickBtnLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.initSlidingLayoutHeight.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = MyPlanRevampFragment.this.binding;
                if (fragmentMyplanRevampBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding4 = null;
                }
                fragmentMyplanRevampBinding4.layoutBg.myClickBtnLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int[] iArr = new int[2];
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = MyPlanRevampFragment.this.binding;
                if (fragmentMyplanRevampBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding5 = null;
                }
                fragmentMyplanRevampBinding5.layoutBg.myClickBtnLayout.getLocationOnScreen(iArr);
                int i = iArr[1];
                int screenHeight = PlayerUtils.getScreenHeight(MyPlanRevampFragment.this.requireContext(), false);
                DensityUtils densityUtils = DensityUtils.INSTANCE;
                Context contextRequireContext = MyPlanRevampFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                int iDipToPx = densityUtils.dipToPx(contextRequireContext, 70.0f);
                Context contextRequireContext2 = MyPlanRevampFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                int iDipToPx2 = densityUtils.dipToPx(contextRequireContext2, 22.0f);
                if (AndroidVersionUtil.isVanillaIceCreamOrAbove()) {
                    screenHeight = (screenHeight - AndroidVersionUtil.getNavigationBarHeightByInsets(MyPlanRevampFragment.this.requireActivity())) - AndroidVersionUtil.getStatusBarHeightByInsets(MyPlanRevampFragment.this.requireActivity());
                }
                MyPlanRevampFragment.this.dragViewHeight = (screenHeight - i) - iDipToPx;
                MyPlanRevampFragment.this.dragViewEditHeight = (screenHeight - iDipToPx2) - iDipToPx;
                MyPlanRevampFragment.requestLayoutScroll$default(MyPlanRevampFragment.this, false, false, 2, null);
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding4;
        }
        fragmentMyplanRevampBinding2.layoutScroll.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.initSlidingLayoutHeight$lambda$44(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initSlidingLayoutHeight$lambda$44(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.closeLeftSlideRefreshItem();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initTopBannerView(MyPlanListTopBannerType type, Plan plan, String bannerTitle, String staticJoyUrl, int imageDrawable) {
        String strTruncateText;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutBg.dateTv.setText(plan != null ? plan.getPlanDateText() : null);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanRevampBinding3.layoutBg.planNameTv;
        if (TextUtils.isEmpty(plan != null ? plan.getName() : null)) {
            strTruncateText = "";
        } else {
            String name = plan != null ? plan.getName() : null;
            Intrinsics.checkNotNull(name);
            strTruncateText = truncateText(name, 15);
        }
        materialTextView.setText(strTruncateText);
        materialTextView.setMaxLines(1);
        materialTextView.setEllipsize(TextUtils.TruncateAt.END);
        materialTextView.setMaxEms(15);
        updateItemNumber(plan);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        fragmentMyplanRevampBinding4.layoutBg.joyTipTv.setText(bannerTitle);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        TextView textView = fragmentMyplanRevampBinding5.layoutBg.joyTipTv;
        MyPlanListTopBannerType myPlanListTopBannerType = MyPlanListTopBannerType.Reminder;
        textView.setTextSize(type == myPlanListTopBannerType ? 16.0f : 20.0f);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding6 = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentMyplanRevampBinding6.layoutBg.joyTipTv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        layoutParams2.topMargin = densityUtils.dipToPx(contextRequireContext, type != myPlanListTopBannerType ? 40.0f : 16.0f);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding7 = null;
        }
        fragmentMyplanRevampBinding7.layoutBg.joyTipTv.setLayoutParams(layoutParams2);
        if (!TextUtils.isEmpty(this.dynamicJoyUrl)) {
            String str = this.dynamicJoyUrl;
            Intrinsics.checkNotNull(str);
            if (StringsKt.endsWith$default(str, ".json", false, 2, (Object) null)) {
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
                if (fragmentMyplanRevampBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding8 = null;
                }
                fragmentMyplanRevampBinding8.layoutBg.joyDynamicIv.setVisibility(0);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
                if (fragmentMyplanRevampBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding9;
                }
                fragmentMyplanRevampBinding2.layoutBg.joyStaticIv.setVisibility(8);
                playJoyAnimation();
                return;
            }
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
        if (fragmentMyplanRevampBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding10 = null;
        }
        fragmentMyplanRevampBinding10.layoutBg.joyDynamicIv.setVisibility(8);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = this.binding;
        if (fragmentMyplanRevampBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding11 = null;
        }
        fragmentMyplanRevampBinding11.layoutBg.joyStaticIv.setVisibility(0);
        if (TextUtils.isEmpty(staticJoyUrl)) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding12 = this.binding;
            if (fragmentMyplanRevampBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding12;
            }
            fragmentMyplanRevampBinding2.layoutBg.joyStaticIv.setImageResource(imageDrawable);
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireContext()).load(staticJoyUrl);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding13 = this.binding;
        if (fragmentMyplanRevampBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding13;
        }
        Intrinsics.checkNotNull(requestBuilderLoad.into(fragmentMyplanRevampBinding2.layoutBg.joyStaticIv));
    }

    private final boolean isPanelStateExpanded() {
        return SharedPreferenceUtility.getBoolean(requireContext(), PANEL_STATE_EXPANDED_KEY, false);
    }

    private final boolean isTokenExpired() {
        HybridLoginManager companion = HybridLoginManager.INSTANCE.getInstance();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return companion.isNativeTokenExpire(contextRequireContext, getAuthenticationManager());
    }

    private final boolean isUserLoggedIn() {
        return getAuthenticationManager().isUserAuthenticated();
    }

    private final void navigateToAllPlanPage() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        viewUtils.checkIsTncAccepted(fragmentActivityRequireActivity, getAcpUtils(), new C03971(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToDeeplink(String url) {
        if (url == null || url.length() == 0) {
            return;
        }
        try {
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = getMyPlanRevampNavigationEntriesProvider();
            String strDecode = URLDecoder.decode(url, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            navigationExecutor.navigate(null, myPlanRevampNavigationEntriesProvider.getDeepLinkNavigationEntry(strDecode));
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e);
        }
    }

    private final void navigateToEditPlanPage() {
        Plan plan = this.plan;
        String id = plan != null ? plan.getId() : null;
        Plan plan2 = this.plan;
        String planDate = plan2 != null ? plan2.getPlanDate() : null;
        Plan plan3 = this.plan;
        String planDateText = plan3 != null ? plan3.getPlanDateText() : null;
        Plan plan4 = this.plan;
        String name = plan4 != null ? plan4.getName() : null;
        Plan plan5 = this.plan;
        Boolean canDeletePlan = plan5 != null ? plan5.getCanDeletePlan() : null;
        Plan plan6 = this.plan;
        EditPlanPageParam editPlanPageParam = new EditPlanPageParam(id, planDate, planDateText, name, canDeletePlan, plan6 != null ? plan6.getCanChangeDate() : null);
        EditPlanInfoActivity.Companion companion = EditPlanInfoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, editPlanPageParam)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    private final void navigateToLoginPage() {
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, getMyPlanRevampNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
        clearPlanIdAndDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToMyPlanCalenderPage() {
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
        } else {
            MyPlanCalenderActivity.Companion companion = MyPlanCalenderActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(MyPlanCalenderActivity.Companion.createIntent$default(companion, contextRequireContext, null, null, null, null, null, 62, null)).withAnimations(new SlidingUpAnimation())).withRequestCode(10).clearTop().build();
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            navigationExecutor.navigate(null, intentNavigationEntryBuild);
        }
        MyPlanTrackingHelper.trackingMyPlanLandingCTAClickEvent$default(getMyPlanTrackingHelper(), MyPlanTrackingConstants.VALUE_ADD_MANUALLY, true, null, false, 12, null);
    }

    private final void navigateToMyPlanEntryPassPage(List<TicketInfo> ticketInfos) {
        MyPlanEntryPassActivity.Companion companion = MyPlanEntryPassActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Plan plan = this.plan;
        String id = plan != null ? plan.getId() : null;
        Plan plan2 = this.plan;
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, id, plan2 != null ? plan2.getPlanDate() : null, ticketInfos)).withAnimations(new SlidingUpAnimation())).withRequestCode(12).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToTemplateListPage(String planId, Integer planWindow, boolean alwaysShowPlanWindow) {
        TemplateListActivity.Companion companion = TemplateListActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, planId)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
        getMyPlanTrackingHelper().trackingMyPlanLandingCTAClickEvent(MyPlanTrackingConstants.VALUE_ADD_FROM_TEMPLATE, true, planWindow, alwaysShowPlanWindow);
    }

    static /* synthetic */ void navigateToTemplateListPage$default(MyPlanRevampFragment myPlanRevampFragment, String str, Integer num, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            num = 0;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        myPlanRevampFragment.navigateToTemplateListPage(str, num, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToWebPage(String url) {
        if (url == null || url.length() == 0) {
            return;
        }
        try {
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = getMyPlanRevampNavigationEntriesProvider();
            String strDecode = URLDecoder.decode(url, StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            navigationExecutor.navigate(null, myPlanRevampNavigationEntriesProvider.webNavigationEntry(strDecode));
        } catch (UnsupportedEncodingException e) {
            ExceptionHandler.normal(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToAddMyPlanListActivity(Plan plan, boolean isEmptyPlanList, boolean alwaysShowPlanWindow) {
        List<String> listEmptyList;
        String planDate;
        List<PlanItem> planItems;
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(getMyPlanTrackingHelper(), isEmptyPlanList ? MyPlanTrackingConstants.VALUE_ADD_MANUALLY : MyPlanTrackingConstants.MYPLAN_ADD_LISTING_CTA_NAME, Boolean.valueOf(isEmptyPlanList), getPlanWindow(), null, null, alwaysShowPlanWindow, 24, null);
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
            return;
        }
        if (plan == null || (planItems = plan.getPlanItems()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<PlanItem> list = planItems;
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String facilityId = ((PlanItem) it.next()).getFacilityId();
                Intrinsics.checkNotNull(facilityId);
                listEmptyList.add(facilityId);
            }
        }
        if (plan == null || (planDate = plan.getPlanDate()) == null || planDate.length() == 0) {
            return;
        }
        EntryAddMyPlanListType entryAddMyPlanListType = EntryAddMyPlanListType.ADDING;
        String planDate2 = plan.getPlanDate();
        Intrinsics.checkNotNull(planDate2);
        AddMyPlanListParam addMyPlanListParam = new AddMyPlanListParam(entryAddMyPlanListType, planDate2);
        addMyPlanListParam.setPlanId(plan.getId());
        addMyPlanListParam.setPlanVersion(plan.getPlanVersion());
        addMyPlanListParam.setAddedFacilityIds(listEmptyList);
        AddMyPlanListActivity.Companion companion = AddMyPlanListActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, addMyPlanListParam, this)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    static /* synthetic */ void navigatorToAddMyPlanListActivity$default(MyPlanRevampFragment myPlanRevampFragment, Plan plan, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        myPlanRevampFragment.navigatorToAddMyPlanListActivity(plan, z, z2);
    }

    private final void navigatorToFinderDetailsActivity(PlanItem planItem) {
        if (planItem.getFinderItem() == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        FinderItem finderItem = planItem.getFinderItem();
        Intrinsics.checkNotNull(finderItem);
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(contextRequireContext, finderItem, null, "", "", false)).withAnimations(new SlidingFromRightAnimation())).build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    private final void navigatorToMyPlanDetailActivity(PlanItem planItem) {
        Plan plan = this.plan;
        String planDate = plan != null ? plan.getPlanDate() : null;
        Plan plan2 = this.plan;
        String id = plan2 != null ? plan2.getId() : null;
        EntitlementType entitlementType = planItem.getEntitlementType();
        String cardId = planItem.getCardId();
        String str = entitlementType == EntitlementType.SMED ? MyPlanTrackingConstants.MY_PLAN_AND_SMED_ENTRY_POINT : MyPlanTrackingConstants.MYPLAN_ENTRY_POINT;
        if (planDate == null || planDate.length() == 0 || id == null || id.length() == 0 || entitlementType == null || cardId == null || cardId.length() == 0) {
            return;
        }
        MyPlanDetailsPageParam myPlanDetailsPageParam = new MyPlanDetailsPageParam(entitlementType, planDate, id, cardId, planItem.getFacilityId(), planItem.getConfirmationNumber(), "", str, planItem.getVisualIds());
        MyPlanDetailActivity.Companion companion = MyPlanDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, myPlanDetailsPageParam)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, intentNavigationEntryBuild);
    }

    private final void navigatorToMyPlanMapListPage(Plan plan) {
        this.countdownTimer.reset();
        if (!isUserLoggedIn() || isTokenExpired()) {
            navigateToLoginPage();
            return;
        }
        Intent intentCreateIntent = MyPlanMapListActivity.INSTANCE.createIntent(requireContext(), plan);
        NavigationExecutor navigationExecutor = this.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(intentCreateIntent).withAnimations(new SlidingFromRightAnimation())).build());
    }

    private final void observeLiveData() {
        getMyPlanRevampViewModel().getTopBannerTypeLiveData().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$14(this.f$0, (Pair) obj);
            }
        }));
        getSharedViewModel().getIsRefreshPlanListTopBanner().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$15(this.f$0, (Boolean) obj);
            }
        }));
        getSharedViewModel().getDeletePlanSuccessShowToast().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$16(this.f$0, (ToastCopyCase) obj);
            }
        }));
        getSharedViewModel().getShowPlanEndDialog().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$17(this.f$0, (DialogCopyCase) obj);
            }
        }));
        getSharedViewModel().getNewPlanData().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$18(this.f$0, (NewPlanData) obj);
            }
        }));
        getSharedViewModel().getShowCopyTemplateToast().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$19(this.f$0, (String) obj);
            }
        }));
        getSharedViewModel().getShowCopyTemplateDialog().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$20(this.f$0, (DialogCopyCase) obj);
            }
        }));
        getMyPlanRevampViewModel().getUpComingPlan().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$21(this.f$0, (MyPlanUpcomingResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getQueryPlan().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$22(this.f$0, (MyPlanUpcomingResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getShowToast().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$23(this.f$0, (ToastCopyCase) obj);
            }
        }));
        getMyPlanRevampViewModel().getWaitTimes().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$24(this.f$0, (WaitTimesEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getSchedules().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$25(this.f$0, (SchedulesEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getGroupTicket().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$26(this.f$0, (FacilityUIManager.GroupedFacilityTicketQueryEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getFacilityFacets().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$27(this.f$0, (FacilityUIManager.GroupedFacilityFacetQueryEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getFacilityCoupon().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$28(this.f$0, (FacilityUIManager.GroupedFacilityCouponQueryEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getParkHours().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$29(this.f$0, (ParkHoursManager.ParkHoursEvent) obj);
            }
        }));
        getMyPlanRevampViewModel().getOpenParkTime().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$30(this.f$0, (String) obj);
            }
        }));
        getMyPlanRevampViewModel().getItems().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$31(this.f$0, (List) obj);
            }
        }));
        getMyPlanRevampViewModel().getEditPlan().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$32(this.f$0, (MyPlanEditResponse) obj);
            }
        }));
        getSharedViewModel().getEditPlanListSortEvent().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$33(this.f$0, (MyPlanEditResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getCheckInPlan().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$34(this.f$0, (MyPlanCheckInResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getItemNumber().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$35(this.f$0, (Integer) obj);
            }
        }));
        MyPlanEntryPassViewModel myPlanEntryPassViewModel = this.entryPassViewModel;
        if (myPlanEntryPassViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPassViewModel");
            myPlanEntryPassViewModel = null;
        }
        myPlanEntryPassViewModel.getTicketList().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$36(this.f$0, (MyPlanTicketListResponse) obj);
            }
        }));
        getMyPlanRevampViewModel().getUpsell().observe(getViewLifecycleOwner(), new MyPlanRevampFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.observeLiveData$lambda$37(this.f$0, (MyPlanUpsellResponse) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$14(MyPlanRevampFragment myPlanRevampFragment, Pair pair) {
        myPlanRevampFragment.handlerTopBannerStatus((MyPlanListTopBannerType) pair.getFirst(), (Plan) pair.getSecond());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$15(MyPlanRevampFragment myPlanRevampFragment, Boolean bool) {
        if (bool.booleanValue()) {
            myPlanRevampFragment.getSharedViewModel().getIsRefreshPlanListTopBanner().setValue(Boolean.FALSE);
            myPlanRevampFragment.getMyPlanRevampViewModel().updatePlanListTopBanner();
            MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            myPlanRevampAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$16(MyPlanRevampFragment myPlanRevampFragment, ToastCopyCase toastCopyCase) {
        if (toastCopyCase != null) {
            myPlanRevampFragment.plan = null;
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            viewUtils.showToast(fragmentActivityRequireActivity, toastCopyCase);
            myPlanRevampFragment.getSharedViewModel().getDeletePlanSuccessShowToast().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$17(MyPlanRevampFragment myPlanRevampFragment, DialogCopyCase dialogCopyCase) {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = myPlanRevampFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNull(dialogCopyCase);
        myPlanRevampFragment.tipDialog = ViewUtils.showDialog$default(viewUtils, contextRequireContext, dialogCopyCase, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$18(MyPlanRevampFragment myPlanRevampFragment, NewPlanData newPlanData) {
        String planInfoUpdateFailedToast;
        String successfullyCreatePlanToast;
        if (myPlanRevampFragment.plan == null) {
            myPlanRevampFragment.plan = new Plan(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        if (newPlanData != null) {
            Plan plan = myPlanRevampFragment.plan;
            if (plan != null) {
                plan.setId(newPlanData.getPlanId());
            }
            Plan plan2 = myPlanRevampFragment.plan;
            if (plan2 != null) {
                plan2.setPlanDate(newPlanData.getPlanDate());
            }
            if (Intrinsics.areEqual(newPlanData.getShowToast(), MyPlanConstants.SHOW_SUCCESS_TOAST)) {
                ViewUtils viewUtils = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                CalendarPage calendarPage = myPlanRevampFragment.getAcpUtils().getCalendarPage();
                ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, (calendarPage == null || (successfullyCreatePlanToast = calendarPage.getSuccessfullyCreatePlanToast()) == null) ? "" : successfullyCreatePlanToast, MulanBanner.BannerType.SUCCESS, false, 8, null);
                myPlanRevampFragment.hideLoadingDialogUI = true;
            } else if (Intrinsics.areEqual(newPlanData.getShowToast(), MyPlanConstants.SHOW_PLAN_NOT_EXIST_TOAST)) {
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity2 = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                EditPage editPage = myPlanRevampFragment.getAcpUtils().getEditPage();
                ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, (editPage == null || (planInfoUpdateFailedToast = editPage.getPlanInfoUpdateFailedToast()) == null) ? "" : planInfoUpdateFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
            }
            myPlanRevampFragment.getSharedViewModel().getNewPlanData().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$19(MyPlanRevampFragment myPlanRevampFragment, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual("0", str)) {
                ViewUtils viewUtils = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                MyPlanTemplateConfiguration myPlanTemplateConfiguration = myPlanRevampFragment.getAcpUtils().getMyPlanTemplateConfiguration();
                String oneDayPlanMergedSuccessfullyToast = myPlanTemplateConfiguration != null ? myPlanTemplateConfiguration.getOneDayPlanMergedSuccessfullyToast() : null;
                ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, oneDayPlanMergedSuccessfullyToast == null ? "" : oneDayPlanMergedSuccessfullyToast, MulanBanner.BannerType.SUCCESS, false, 8, null);
                myPlanRevampFragment.hideLoadingDialogUI = true;
            } else if (Intrinsics.areEqual(ErrorCodeMessageUtils.COPY_TEMPLATE_PLAN_FAILED_CODE, str)) {
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity2 = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                MyPlanTemplateConfiguration myPlanTemplateConfiguration2 = myPlanRevampFragment.getAcpUtils().getMyPlanTemplateConfiguration();
                String copyTemplateFailedToast = myPlanTemplateConfiguration2 != null ? myPlanTemplateConfiguration2.getCopyTemplateFailedToast() : null;
                ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, copyTemplateFailedToast == null ? "" : copyTemplateFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
            }
            myPlanRevampFragment.getSharedViewModel().getShowCopyTemplateToast().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$20(MyPlanRevampFragment myPlanRevampFragment, DialogCopyCase dialogCopyCase) {
        if (dialogCopyCase != null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            Context contextRequireContext = myPlanRevampFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            myPlanRevampFragment.tipDialog = ViewUtils.showDialog$default(viewUtils, contextRequireContext, dialogCopyCase, null, 4, null);
            myPlanRevampFragment.getSharedViewModel().getShowCopyTemplateDialog().setValue(null);
            myPlanRevampFragment.hideLoadingDialogUI = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$21(MyPlanRevampFragment myPlanRevampFragment, MyPlanUpcomingResponse myPlanUpcomingResponse) {
        Intrinsics.checkNotNull(myPlanUpcomingResponse);
        myPlanRevampFragment.handlePlanUI(myPlanUpcomingResponse, 2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$22(MyPlanRevampFragment myPlanRevampFragment, MyPlanUpcomingResponse myPlanUpcomingResponse) {
        Intrinsics.checkNotNull(myPlanUpcomingResponse);
        myPlanRevampFragment.handlePlanUI(myPlanUpcomingResponse, 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$23(MyPlanRevampFragment myPlanRevampFragment, ToastCopyCase toastCopyCase) {
        if (toastCopyCase == null) {
            return Unit.INSTANCE;
        }
        if (toastCopyCase.isShowNotNetworkToast()) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        } else {
            ViewUtils viewUtils2 = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            viewUtils2.showToast(fragmentActivityRequireActivity2, toastCopyCase);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$24(MyPlanRevampFragment myPlanRevampFragment, WaitTimesEvent waitTimesEvent) {
        MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
        if (myPlanRevampAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanRevampAdapter = null;
        }
        Intrinsics.checkNotNull(waitTimesEvent);
        myPlanRevampAdapter.setWaitTimes(waitTimesEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$25(MyPlanRevampFragment myPlanRevampFragment, SchedulesEvent schedulesEvent) {
        MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
        if (myPlanRevampAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanRevampAdapter = null;
        }
        Intrinsics.checkNotNull(schedulesEvent);
        myPlanRevampAdapter.setSchedules(schedulesEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$26(MyPlanRevampFragment myPlanRevampFragment, FacilityUIManager.GroupedFacilityTicketQueryEvent groupedFacilityTicketQueryEvent) {
        if (groupedFacilityTicketQueryEvent.getPayload() != null) {
            MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            ArrayListMultimap<String, RelatedTickets> payload = groupedFacilityTicketQueryEvent.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            myPlanRevampAdapter.setTickets(payload);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$27(MyPlanRevampFragment myPlanRevampFragment, FacilityUIManager.GroupedFacilityFacetQueryEvent groupedFacilityFacetQueryEvent) {
        if (groupedFacilityFacetQueryEvent.getPayload() != null) {
            MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            ArrayListMultimap<String, FacilityFacet> payload = groupedFacilityFacetQueryEvent.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            myPlanRevampAdapter.setFacets(payload);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$28(MyPlanRevampFragment myPlanRevampFragment, FacilityUIManager.GroupedFacilityCouponQueryEvent groupedFacilityCouponQueryEvent) {
        if (groupedFacilityCouponQueryEvent.getPayload() != null) {
            MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            ArrayListMultimap<String, String> payload = groupedFacilityCouponQueryEvent.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            myPlanRevampAdapter.setCoupons(payload);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$29(MyPlanRevampFragment myPlanRevampFragment, ParkHoursManager.ParkHoursEvent parkHoursEvent) {
        if (parkHoursEvent != null) {
            MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                myPlanRevampAdapter = null;
            }
            myPlanRevampAdapter.setParkHours(parkHoursEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$30(MyPlanRevampFragment myPlanRevampFragment, String str) {
        myPlanRevampFragment.handleTipsLayout();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$31(MyPlanRevampFragment myPlanRevampFragment, List list) {
        int i = WhenMappings.$EnumSwitchMapping$0[myPlanRevampFragment.getMyPlanRevampViewModel().getControl().ordinal()];
        MyPlanRevampAdapter myPlanRevampAdapter = null;
        if (i == 1 || i == 2) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
            if (fragmentMyplanRevampBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding = null;
            }
            if (!TextUtils.isEmpty(fragmentMyplanRevampBinding.showAllTv.getText())) {
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = myPlanRevampFragment.binding;
                if (fragmentMyplanRevampBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding2 = null;
                }
                fragmentMyplanRevampBinding2.showAllTv.setText("");
            }
            MyPlanRevampAdapter myPlanRevampAdapter2 = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                myPlanRevampAdapter = myPlanRevampAdapter2;
            }
            myPlanRevampAdapter.addList((List<PlanItem>) list, false, myPlanRevampFragment.getMyPlanRevampViewModel().getControl() == MyPlanRevampViewModel.ItemControl.OnlyPurchased);
            myPlanRevampFragment.handleTipsLayout();
        } else if (i == 3) {
            MyPlanRevampAdapter myPlanRevampAdapter3 = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                myPlanRevampAdapter = myPlanRevampAdapter3;
            }
            myPlanRevampAdapter.editList(list, true);
            myPlanRevampFragment.setTipsWithOpenParkTime();
        } else if (i != 4) {
            if (i == 5) {
                MyPlanRevampAdapter myPlanRevampAdapter4 = myPlanRevampFragment.adapter;
                if (myPlanRevampAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    myPlanRevampAdapter = myPlanRevampAdapter4;
                }
                Intrinsics.checkNotNull(list);
                myPlanRevampAdapter.moveItemDone(list);
                SharedPreferenceUtility.putBoolean(myPlanRevampFragment.requireContext(), EDIT_PLAN_HAS_CHANGE, true);
            }
        } else if (myPlanRevampFragment.removePosition >= 0) {
            MyPlanRevampAdapter myPlanRevampAdapter5 = myPlanRevampFragment.adapter;
            if (myPlanRevampAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                myPlanRevampAdapter = myPlanRevampAdapter5;
            }
            Intrinsics.checkNotNull(list);
            myPlanRevampAdapter.removeItem(list, myPlanRevampFragment.removePosition);
            SharedPreferenceUtility.putBoolean(myPlanRevampFragment.requireContext(), EDIT_PLAN_HAS_CHANGE, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$32(MyPlanRevampFragment myPlanRevampFragment, MyPlanEditResponse myPlanEditResponse) {
        myPlanRevampFragment.editPlanDoneHandle(myPlanEditResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$33(MyPlanRevampFragment myPlanRevampFragment, MyPlanEditResponse myPlanEditResponse) {
        if (myPlanEditResponse != null) {
            myPlanRevampFragment.editPlanDoneHandle(myPlanEditResponse);
            myPlanRevampFragment.getSharedViewModel().getEditPlanListSortEvent().setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    public static final Unit observeLiveData$lambda$34(MyPlanRevampFragment myPlanRevampFragment, MyPlanCheckInResponse myPlanCheckInResponse) {
        String checkInFailedToast;
        myPlanRevampFragment.closeLeftSlideRefreshItem();
        String code = myPlanCheckInResponse.getCode();
        if (code == null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            checkInFailedToast = myPlanRevampFragment.getAcpUtils().getMyPlanListPage().getCheckInFailedToast();
            if (checkInFailedToast == null) {
                checkInFailedToast = "";
            }
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, checkInFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
            myPlanRevampFragment.getPlanListData();
        } else {
            int iHashCode = code.hashCode();
            if (iHashCode != -121152040) {
                if (iHashCode != -91599427) {
                    if (iHashCode == 48 && code.equals("0")) {
                        MyPlanRevampAdapter myPlanRevampAdapter = myPlanRevampFragment.adapter;
                        if (myPlanRevampAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            myPlanRevampAdapter = null;
                        }
                        myPlanRevampAdapter.getItems().get(myPlanRevampFragment.checkInPosition).setCheckIn(Boolean.TRUE);
                        SharedPreferenceUtility.putBoolean(myPlanRevampFragment.requireContext(), MyPlanConstants.WISH_ITEM_ANIMATION_SHOULD_PLAYING, true);
                        MyPlanRevampAdapter myPlanRevampAdapter2 = myPlanRevampFragment.adapter;
                        if (myPlanRevampAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            myPlanRevampAdapter2 = null;
                        }
                        myPlanRevampAdapter2.notifyItemChanged(myPlanRevampFragment.checkInPosition, MyPlanRevampAdapter.PAYLOAD_CHECK_IN);
                        Plan plan = myPlanRevampFragment.plan;
                        if (plan != null) {
                            MyPlanCheckInData data = myPlanCheckInResponse.getData();
                            plan.setPlanVersion(data != null ? data.getPlanVersion() : null);
                        }
                    }
                } else if (code.equals("0602B0003")) {
                    myPlanRevampFragment.handleErrorCodePlanDateHasBeforeCurrentDay();
                }
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity2 = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                checkInFailedToast = myPlanRevampFragment.getAcpUtils().getMyPlanListPage().getCheckInFailedToast();
                if (checkInFailedToast == null) {
                    checkInFailedToast = "";
                }
                ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, checkInFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
                myPlanRevampFragment.getPlanListData();
            } else if (code.equals(ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE)) {
                myPlanRevampFragment.handleErrorCodePlanDateHasBeforeCurrentDay();
            } else {
                ViewUtils viewUtils3 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity3 = myPlanRevampFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                checkInFailedToast = myPlanRevampFragment.getAcpUtils().getMyPlanListPage().getCheckInFailedToast();
                if (checkInFailedToast == null) {
                    checkInFailedToast = "";
                }
                ViewUtils.showToast$default(viewUtils3, fragmentActivityRequireActivity3, checkInFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
                myPlanRevampFragment.getPlanListData();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$35(MyPlanRevampFragment myPlanRevampFragment, Integer num) {
        myPlanRevampFragment.itemNumber = num.intValue();
        myPlanRevampFragment.updateItemNumber(myPlanRevampFragment.plan);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$36(MyPlanRevampFragment myPlanRevampFragment, MyPlanTicketListResponse myPlanTicketListResponse) {
        List<TicketInfo> listEmptyList;
        myPlanRevampFragment.dismissDialogAndRefreshComplete();
        if (myPlanTicketListResponse == null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            viewUtils.showToast(fragmentActivityRequireActivity, myPlanRevampFragment.getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), MulanBanner.BannerType.ERROR, false);
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(myPlanTicketListResponse.getCode(), "0")) {
            TicketListData data = myPlanTicketListResponse.getData();
            if (data == null || (listEmptyList = data.getTicketInfos()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            myPlanRevampFragment.navigateToMyPlanEntryPassPage(listEmptyList);
        } else {
            ViewUtils viewUtils2 = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = myPlanRevampFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils2, fragmentActivityRequireActivity2, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$37(final MyPlanRevampFragment myPlanRevampFragment, MyPlanUpsellResponse myPlanUpsellResponse) {
        if (!Intrinsics.areEqual(myPlanUpsellResponse.getCode(), "0")) {
            return Unit.INSTANCE;
        }
        myPlanRevampFragment.upsellResponse = myPlanUpsellResponse.getData();
        int navigationBarHeightByInsets = AndroidVersionUtil.isVanillaIceCreamOrAbove() ? AndroidVersionUtil.getNavigationBarHeightByInsets(myPlanRevampFragment.requireActivity()) : Utils.getNavigationBarHeightIfRoom(myPlanRevampFragment.getContext());
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context contextRequireContext = myPlanRevampFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        myPlanRevampFragment.popVerticalPosition = navigationBarHeightByInsets + densityUtils.dipToPx(contextRequireContext, 90.0f);
        if (myPlanRevampFragment.upsellResponse != null && !myPlanRevampFragment.hidden && !myPlanRevampFragment.isTokenExpired()) {
            UpsellPopWindow.Companion companion = UpsellPopWindow.INSTANCE;
            Context contextRequireContext2 = myPlanRevampFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            UpsellPopWindow companion2 = companion.getInstance(contextRequireContext2);
            myPlanRevampFragment.upsellPopWindow = companion2;
            Intrinsics.checkNotNull(companion2);
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
            if (fragmentMyplanRevampBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding = null;
            }
            FrameLayout root = fragmentMyplanRevampBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            int i = myPlanRevampFragment.popVerticalPosition;
            UpsellResponse upsellResponse = myPlanRevampFragment.upsellResponse;
            companion2.show(root, i, upsellResponse != null ? upsellResponse.getImageUrl() : null);
            MyPlanTrackingHelper myPlanTrackingHelper = myPlanRevampFragment.getMyPlanTrackingHelper();
            UpsellResponse upsellResponse2 = myPlanRevampFragment.upsellResponse;
            String analyticId = upsellResponse2 != null ? upsellResponse2.getAnalyticId() : null;
            if (analyticId == null) {
                analyticId = "";
            }
            myPlanTrackingHelper.trackingUpsellViewEvent(MyPlanTrackingConstants.KEY_EVENT_BANNER_VIEW, analyticId);
            UpsellPopWindow upsellPopWindow = myPlanRevampFragment.upsellPopWindow;
            Intrinsics.checkNotNull(upsellPopWindow);
            upsellPopWindow.setOnUpsellClickListener(new UpsellPopWindow.OnUpsellCardClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$observeLiveData$24$1
                @Override // com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow.OnUpsellCardClickListener
                public void onCloseClick() {
                    String id;
                    MyPlanRevampViewModel myPlanRevampViewModel = this.this$0.getMyPlanRevampViewModel();
                    Plan plan = this.this$0.plan;
                    if (plan == null || (id = plan.getId()) == null) {
                        id = "";
                    }
                    myPlanRevampViewModel.closeUpsell(id);
                    this.this$0.closeUpsellPopWindow();
                }

                @Override // com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow.OnUpsellCardClickListener
                public void onUpsellClick() {
                    String id;
                    MyPlanRevampViewModel myPlanRevampViewModel = this.this$0.getMyPlanRevampViewModel();
                    Plan plan = this.this$0.plan;
                    if (plan == null || (id = plan.getId()) == null) {
                        id = "";
                    }
                    myPlanRevampViewModel.closeUpsell(id);
                    MyPlanRevampFragment myPlanRevampFragment2 = this.this$0;
                    UpsellResponse upsellResponse3 = myPlanRevampFragment2.upsellResponse;
                    Intrinsics.checkNotNull(upsellResponse3);
                    myPlanRevampFragment2.navigateToDeeplink(upsellResponse3.getClickUrl());
                    this.this$0.closeUpsellPopWindow();
                    MyPlanTrackingHelper myPlanTrackingHelper2 = this.this$0.getMyPlanTrackingHelper();
                    UpsellResponse upsellResponse4 = this.this$0.upsellResponse;
                    String analyticId2 = upsellResponse4 != null ? upsellResponse4.getAnalyticId() : null;
                    myPlanTrackingHelper2.trackingUpsellViewEvent(MyPlanTrackingConstants.KEY_EVENT_BANNER_CLICK, analyticId2 != null ? analyticId2 : "");
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(MyPlanRevampFragment myPlanRevampFragment) {
        myPlanRevampFragment.clickSwitchDateArea();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(MyPlanRevampFragment myPlanRevampFragment) {
        myPlanRevampFragment.clickSwitchDateArea();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$10(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        TextView doneTv = fragmentMyplanRevampBinding.doneTv;
        Intrinsics.checkNotNullExpressionValue(doneTv, "doneTv");
        myPlanRevampFragment.setButtonDisplayStatus(doneTv);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$11(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.showReminderFragment();
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.REMINDER_SETTING_CTA_NAME, Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$12(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.navigateToDeeplink(myPlanRevampFragment.getAcpUtils().getMyPlanListPage().getMyCouponDeepLink());
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.MY_COUPON_CTA_NAME, Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$13(MyPlanRevampFragment myPlanRevampFragment, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ItemTouchHelper itemTouchHelper = myPlanRevampFragment.itemMoveHelper;
        if (itemTouchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemMoveHelper");
            itemTouchHelper = null;
        }
        itemTouchHelper.startDrag(viewHolder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(MyPlanRevampFragment myPlanRevampFragment) {
        myPlanRevampFragment.clickSwitchDateArea();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$3(MyPlanRevampFragment myPlanRevampFragment) {
        myPlanRevampFragment.clickSwitchDateArea();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$4(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!myPlanRevampFragment.isUserLoggedIn() || myPlanRevampFragment.isTokenExpired()) {
            myPlanRevampFragment.fromEntryPass = true;
            myPlanRevampFragment.navigateToLoginPage();
        } else {
            myPlanRevampFragment.showDialogAndGetPlanTicketList();
        }
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), "park_admission", Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$5(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        AppCompatImageView moreBtn = fragmentMyplanRevampBinding.layoutBg.moreBtn;
        Intrinsics.checkNotNullExpressionValue(moreBtn, "moreBtn");
        myPlanRevampFragment.showMorePopupMenu(moreBtn);
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.MORE_ACTION_CTA_NAME, Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$6(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.navigateToMyPlanCalenderPage();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$7(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        TextView editTv = fragmentMyplanRevampBinding.editTv;
        Intrinsics.checkNotNullExpressionValue(editTv, "editTv");
        myPlanRevampFragment.setButtonDisplayStatus(editTv);
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.EDIT_MODE_CTA_NAME, Boolean.FALSE, myPlanRevampFragment.getPlanWindow(), null, null, false, 56, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$8(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.clickFilterPurchasedPopupItem();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$9(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        TextView cancelTv = fragmentMyplanRevampBinding.cancelTv;
        Intrinsics.checkNotNullExpressionValue(cancelTv, "cancelTv");
        myPlanRevampFragment.setButtonDisplayStatus(cancelTv);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final boolean onMenuItemClick(MenuItem item) {
        String str;
        NBSActionInstrumentation.onMenuItemClickEnter(item);
        int itemId = item.getItemId();
        if (itemId == R.id.all_plan) {
            navigateToAllPlanPage();
            str = MyPlanTrackingConstants.VALUE_ALL_PLAN_LIST;
        } else if (itemId == R.id.edit_plan_info) {
            navigateToEditPlanPage();
            str = MyPlanTrackingConstants.EDIT_PLAN_CTA_NAME;
        } else if (itemId == R.id.only_show_purchased_item) {
            clickFilterPurchasedPopupItem();
            str = MyPlanTrackingConstants.QUICK_FILTER_CTA_NAME;
        } else {
            str = "";
        }
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(getMyPlanTrackingHelper(), str, Boolean.FALSE, getPlanWindow(), null, null, false, 56, null);
        NBSActionInstrumentation.onMenuItemClickExit();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playJoyAnimation() {
        try {
            if (this.hideLoadingDialog) {
                return;
            }
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
            if (fragmentMyplanRevampBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding = null;
            }
            fragmentMyplanRevampBinding.layoutBg.joyDynamicIv.cancelAnimation();
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
            if (fragmentMyplanRevampBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding3 = null;
            }
            fragmentMyplanRevampBinding3.layoutBg.joyDynamicIv.setAnimationFromUrl(this.dynamicJoyUrl);
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
            if (fragmentMyplanRevampBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding4 = null;
            }
            fragmentMyplanRevampBinding4.layoutBg.joyDynamicIv.playAnimation();
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
            if (fragmentMyplanRevampBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding5;
            }
            fragmentMyplanRevampBinding2.layoutBg.joyDynamicIv.setFailureListener(new LottieListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda0
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            });
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void refreshCreatePlanBtn(boolean isUserLoggedIn) {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutBg.createPlanBtn.setText(isUserLoggedIn ? this.loginBtnText : this.unloginBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding3;
        }
        fragmentMyplanRevampBinding2.layoutBg.createPlanBtn.setVisibility(isUserLoggedIn ? 8 : 0);
    }

    private final void refreshLogoutUI() {
        String string;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        MyPlanRevampAdapter myPlanRevampAdapter = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutBg.dateTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
        if (fragmentMyplanRevampBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding2 = null;
        }
        fragmentMyplanRevampBinding2.layoutBg.planNameTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.layoutBg.itemNumberTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        fragmentMyplanRevampBinding4.layoutBg.joyTipTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanRevampBinding5.layoutBg.myEntryPassTv;
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        if (entryPassPage == null || (string = entryPassPage.getMyEntryPass()) == null) {
            string = getString(R.string.entry_park_license);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        materialTextView.setText(string);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding6 = null;
        }
        fragmentMyplanRevampBinding6.layoutBg.reminderTv.setVisibility(8);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding7 = null;
        }
        fragmentMyplanRevampBinding7.layoutBg.joyDynamicIv.setVisibility(8);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
        if (fragmentMyplanRevampBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding8 = null;
        }
        fragmentMyplanRevampBinding8.layoutBg.joyStaticIv.setVisibility(8);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
        if (fragmentMyplanRevampBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding9 = null;
        }
        fragmentMyplanRevampBinding9.tipsTitleTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
        if (fragmentMyplanRevampBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding10 = null;
        }
        fragmentMyplanRevampBinding10.tipsSubtitleTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = this.binding;
        if (fragmentMyplanRevampBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding11 = null;
        }
        fragmentMyplanRevampBinding11.editTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding12 = this.binding;
        if (fragmentMyplanRevampBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding12 = null;
        }
        fragmentMyplanRevampBinding12.cancelTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding13 = this.binding;
        if (fragmentMyplanRevampBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding13 = null;
        }
        fragmentMyplanRevampBinding13.showAllTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding14 = this.binding;
        if (fragmentMyplanRevampBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding14 = null;
        }
        fragmentMyplanRevampBinding14.doneTv.setText("");
        refreshCreatePlanBtn(isUserLoggedIn());
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        parkHoursUtils.clearParkHourTime(contextRequireContext);
        String string2 = SharedPreferenceUtility.getString(requireContext(), PLAN_ID, "");
        if (!TextUtils.isEmpty(string2)) {
            Intrinsics.checkNotNull(string2);
            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) HAS_LOGIN_TAG, false, 2, (Object) null)) {
                SharedPreferenceUtility.putString(getContext(), PLAN_ID, StringsKt.replace$default(string2, HAS_LOGIN_TAG, "", false, 4, (Object) null));
            }
        }
        clearPlanIdAndDate();
        MyPlanRevampAdapter myPlanRevampAdapter2 = this.adapter;
        if (myPlanRevampAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            myPlanRevampAdapter = myPlanRevampAdapter2;
        }
        myPlanRevampAdapter.resetList();
    }

    private final void requestLayoutScroll(final boolean editMode, final boolean noAnimation) {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.layoutScroll.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                MyPlanRevampFragment.requestLayoutScroll$lambda$48(this.f$0, editMode, noAnimation);
            }
        });
    }

    static /* synthetic */ void requestLayoutScroll$default(MyPlanRevampFragment myPlanRevampFragment, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        myPlanRevampFragment.requestLayoutScroll(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLayoutScroll$lambda$48(final MyPlanRevampFragment myPlanRevampFragment, boolean z, boolean z2) {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(fragmentMyplanRevampBinding.layoutScroll.getHeight(), z ? myPlanRevampFragment.dragViewEditHeight : myPlanRevampFragment.dragViewHeight);
        valueAnimatorOfInt.setDuration(z2 ? 0L : 300L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda31
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MyPlanRevampFragment.requestLayoutScroll$lambda$48$lambda$47$lambda$46(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestLayoutScroll$lambda$48$lambda$47$lambda$46(MyPlanRevampFragment myPlanRevampFragment, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = myPlanRevampFragment.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentMyplanRevampBinding.layoutScroll.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.disney.wdpro.support.views.SlidingUpPanelLayout.LayoutParams");
        SlidingUpPanelLayout.LayoutParams layoutParams2 = (SlidingUpPanelLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = iIntValue;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.layoutScroll.setLayoutParams(layoutParams2);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = myPlanRevampFragment.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding4;
        }
        fragmentMyplanRevampBinding2.layoutScroll.requestLayout();
    }

    private final void schedulePopupWindow(int upsellRequestDelaySeconds) {
        this.countdownTimer.start(LifecycleOwnerKt.getLifecycleScope(this), ((long) upsellRequestDelaySeconds) * 1000, new C03981(null));
    }

    private final void setButtonDisplayStatus(TextView textBtn) {
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        if (!Intrinsics.areEqual(textBtn, fragmentMyplanRevampBinding.editTv)) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
            if (fragmentMyplanRevampBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding3 = null;
            }
            if (Intrinsics.areEqual(textBtn, fragmentMyplanRevampBinding3.cancelTv)) {
                if (SharedPreferenceUtility.getBoolean(requireContext(), EDIT_PLAN_HAS_CHANGE, false)) {
                    showExitEditModePopup();
                    return;
                } else {
                    backToNormalMode(false);
                    return;
                }
            }
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
            if (fragmentMyplanRevampBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding4;
            }
            if (Intrinsics.areEqual(textBtn, fragmentMyplanRevampBinding2.doneTv)) {
                backToNormalMode(SharedPreferenceUtility.getBoolean(getContext(), EDIT_PLAN_HAS_CHANGE, false));
                return;
            }
            return;
        }
        hideUpsellPopWindow();
        closeLeftSlideRefreshItem();
        setEditModeStatus(true);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        if (fragmentMyplanRevampBinding5.slidingLayout.getPanelState() == SlidingUpPanelLayout.PanelState.COLLAPSED) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
            if (fragmentMyplanRevampBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding6 = null;
            }
            fragmentMyplanRevampBinding6.slidingLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED, true);
            requestLayoutScroll(this.editMode, true);
        } else {
            requestLayoutScroll$default(this, this.editMode, false, 2, null);
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding7 = null;
        }
        fragmentMyplanRevampBinding7.editTv.setText("");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
        if (fragmentMyplanRevampBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding8 = null;
        }
        fragmentMyplanRevampBinding8.doneTv.setText(this.doneBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
        if (fragmentMyplanRevampBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding9 = null;
        }
        fragmentMyplanRevampBinding9.cancelTv.setText(this.cancelBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
        if (fragmentMyplanRevampBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding10;
        }
        fragmentMyplanRevampBinding2.slidingLayout.setTouchEnabled(false);
        getMyPlanRevampViewModel().enterEditMode();
    }

    private final void setEditModeStatus(boolean isEditStatus) {
        this.editMode = isEditStatus;
        initMapEntryView(this.plan, isEditStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItemIconLeftMargin(MenuItem item, int marginLeft) {
        item.setIcon(new InsetDrawable((int) TypedValue.applyDimension(1, marginLeft, getResources().getDisplayMetrics()), item.getIcon()) { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.setItemIconLeftMargin.1
            final /* synthetic */ int $iconMarginPx;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(drawable, i, 0, i, 0);
                this.$iconMarginPx = i;
            }

            @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                int intrinsicHeight = getIntrinsicHeight();
                int i = this.$iconMarginPx;
                return intrinsicHeight + i + i;
            }
        });
    }

    private final void setPanelState(boolean isExpand) {
        SharedPreferenceUtility.putBoolean(requireContext(), PANEL_STATE_EXPANDED_KEY, isExpand);
    }

    private final void setTipsWithEarlyTip() {
        String title;
        EarlyEntryTip earlyEntryTip;
        String subTitle;
        EarlyEntryTip earlyEntryTip2;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        TextView textView = fragmentMyplanRevampBinding.editTv;
        Plan plan = this.plan;
        String str = "";
        textView.setText(plan != null ? Intrinsics.areEqual(plan.getEditable(), Boolean.TRUE) : false ? this.editBtnText : "");
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        TextView textView2 = fragmentMyplanRevampBinding3.tipsTitleTv;
        MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage == null || (earlyEntryTip2 = myPlanListPage.getEarlyEntryTip()) == null || (title = earlyEntryTip2.getTitle()) == null) {
            title = "";
        }
        textView2.setText(title);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding4;
        }
        TextView textView3 = fragmentMyplanRevampBinding2.tipsSubtitleTv;
        MyPlanListPage myPlanListPage2 = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage2 != null && (earlyEntryTip = myPlanListPage2.getEarlyEntryTip()) != null && (subTitle = earlyEntryTip.getSubTitle()) != null) {
            str = subTitle;
        }
        textView3.setText(str);
    }

    private final void setTipsWithOpenParkTime() {
        String openPark;
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String openParkHourTime = parkHoursUtils.getOpenParkHourTime(contextRequireContext);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = null;
        if (TextUtils.isEmpty(openParkHourTime)) {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
            if (fragmentMyplanRevampBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding2 = null;
            }
            fragmentMyplanRevampBinding2.tipsTitleTv.setText(requireActivity().getString(R.string.default_park_hours_display));
        } else {
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
            if (fragmentMyplanRevampBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding3 = null;
            }
            fragmentMyplanRevampBinding3.tipsTitleTv.setText(openParkHourTime);
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding = fragmentMyplanRevampBinding4;
        }
        TextView textView = fragmentMyplanRevampBinding.tipsSubtitleTv;
        MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage == null || (openPark = myPlanListPage.getOpenPark()) == null) {
            openPark = "";
        }
        textView.setText(openPark);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
        if (mulanLoadingDialog != null) {
            MulanLoadingDialog mulanLoadingDialog2 = null;
            if (mulanLoadingDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
                mulanLoadingDialog = null;
            }
            if (mulanLoadingDialog.isShowing()) {
                return;
            }
            MulanLoadingDialog mulanLoadingDialog3 = this.dialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.show();
        }
    }

    private final void showDialogAndGetPlanTicketList() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
            return;
        }
        Plan plan = this.plan;
        if (plan != null) {
            if (TextUtils.isEmpty(plan != null ? plan.getPlanDate() : null)) {
                return;
            }
            Plan plan2 = this.plan;
            if (TextUtils.isEmpty(plan2 != null ? plan2.getId() : null)) {
                return;
            }
            showDialog();
            MyPlanEntryPassViewModel myPlanEntryPassViewModel = this.entryPassViewModel;
            if (myPlanEntryPassViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entryPassViewModel");
                myPlanEntryPassViewModel = null;
            }
            Plan plan3 = this.plan;
            String id = plan3 != null ? plan3.getId() : null;
            Intrinsics.checkNotNull(id);
            Plan plan4 = this.plan;
            String planDate = plan4 != null ? plan4.getPlanDate() : null;
            Intrinsics.checkNotNull(planDate);
            myPlanEntryPassViewModel.getPlanTicketList(id, planDate);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private final void showMorePopupMenu(View view) {
        List<PlanItem> planItems;
        List<PremierItem> premierItems;
        List<EarlyEntryItem> earlyEntryItems;
        PopupMenu popupMenu = new PopupMenu(requireContext(), view);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu_with_icons, popupMenu.getMenu());
        if (popupMenu.getMenu() instanceof MenuBuilder) {
            Menu menu = popupMenu.getMenu();
            Intrinsics.checkNotNull(menu, "null cannot be cast to non-null type androidx.appcompat.view.menu.MenuBuilder");
            MenuBuilder menuBuilder = (MenuBuilder) menu;
            menuBuilder.setOptionalIconsVisible(true);
            Iterator it = menuBuilder.getVisibleItems().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                final MenuItemImpl menuItemImpl = (MenuItemImpl) it.next();
                if (menuItemImpl.getItemId() == R.id.all_plan) {
                    menuItemImpl.setTitle(getAcpUtils().getMyPlanListPage().getMenuMore().getHistoryPlan());
                    AllPlanIcon allPlanIcon = getAcpUtils().getNoPlanPageConfig().getAllPlanIcon();
                    if (TextUtils.isEmpty(allPlanIcon != null ? allPlanIcon.getPlanList() : null)) {
                        Intrinsics.checkNotNull(menuItemImpl);
                        setItemIconLeftMargin(menuItemImpl, 8);
                    } else {
                        RequestManager requestManagerWith = Glide.with(this);
                        AllPlanIcon allPlanIcon2 = getAcpUtils().getNoPlanPageConfig().getAllPlanIcon();
                        Intrinsics.checkNotNull(requestManagerWith.load(allPlanIcon2 != null ? allPlanIcon2.getPlanList() : null).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.showMorePopupMenu.1
                            @Override // com.bumptech.glide.request.target.Target
                            public void onLoadCleared(Drawable placeholder) {
                            }

                            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                            public void onLoadFailed(Drawable errorDrawable) {
                                super.onLoadFailed(errorDrawable);
                                MyPlanRevampFragment myPlanRevampFragment = this;
                                MenuItemImpl menuItemImpl2 = menuItemImpl;
                                Intrinsics.checkNotNull(menuItemImpl2);
                                myPlanRevampFragment.setItemIconLeftMargin(menuItemImpl2, 8);
                            }

                            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                                Intrinsics.checkNotNullParameter(resource, "resource");
                                menuItemImpl.setIcon(resource);
                                MyPlanRevampFragment myPlanRevampFragment = this;
                                MenuItemImpl menuItemImpl2 = menuItemImpl;
                                Intrinsics.checkNotNull(menuItemImpl2);
                                myPlanRevampFragment.setItemIconLeftMargin(menuItemImpl2, 8);
                            }

                            @Override // com.bumptech.glide.request.target.Target
                            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                            }
                        }));
                    }
                } else if (menuItemImpl.getItemId() == R.id.edit_plan_info) {
                    menuItemImpl.setTitle(getAcpUtils().getMyPlanListPage().getMenuMore().getEditPlan());
                    Intrinsics.checkNotNull(menuItemImpl);
                    setItemIconLeftMargin(menuItemImpl, 8);
                } else if (menuItemImpl.getItemId() == R.id.only_show_purchased_item) {
                    MyPlanRevampViewModel.ItemControl control = getMyPlanRevampViewModel().getControl();
                    MyPlanRevampViewModel.ItemControl itemControl = MyPlanRevampViewModel.ItemControl.OnlyPurchased;
                    menuItemImpl.setTitle(control != itemControl ? getAcpUtils().getMyPlanListPage().getMenuMore().getOnlyShowPurchaseItems() : getAcpUtils().getMyPlanListPage().getMenuMore().getShowAllItems());
                    menuItemImpl.setIcon(getMyPlanRevampViewModel().getControl() != itemControl ? requireActivity().getDrawable(R.drawable.open_eye) : requireActivity().getDrawable(R.drawable.close_eye));
                    Intrinsics.checkNotNull(menuItemImpl);
                    setItemIconLeftMargin(menuItemImpl, 8);
                }
            }
        }
        Plan plan = this.plan;
        if (plan != null && (((planItems = plan.getPlanItems()) == null || planItems.isEmpty()) && (((premierItems = plan.getPremierItems()) == null || premierItems.isEmpty()) && ((earlyEntryItems = plan.getEarlyEntryItems()) == null || earlyEntryItems.isEmpty())))) {
            popupMenu.getMenu().removeItem(R.id.only_show_purchased_item);
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda47
            @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return MyPlanRevampFragment.showMorePopupMenu$lambda$63(this.f$0, menuItem);
            }
        });
        popupMenu.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final boolean showMorePopupMenu$lambda$63(MyPlanRevampFragment myPlanRevampFragment, MenuItem menuItem) {
        Intrinsics.checkNotNull(menuItem);
        boolean zOnMenuItemClick = myPlanRevampFragment.onMenuItemClick(menuItem);
        SensorsDataAutoTrackHelper.trackMenuItem(menuItem);
        return zOnMenuItemClick;
    }

    private final void showNoPlanLayout(boolean isShow) {
        String createPlanButtonText;
        String chooseTemplateButtonText;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.noPlanLayout.setVisibility(isShow ? 0 : 8);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        fragmentMyplanRevampBinding3.switchMapIv.setVisibility(isShow ? 8 : 0);
        if (isShow) {
            MyPlanTrackingHelper.trackingMyPlanLandingPageViewEvent$default(getMyPlanTrackingHelper(), true, null, 2, null);
            closeUpsellPopWindow();
            NoPlanPageConfig noPlanPageConfig = getAcpUtils().getNoPlanPageConfig();
            if (noPlanPageConfig != null) {
                AllPlanIcon allPlanIcon = getAcpUtils().getNoPlanPageConfig().getAllPlanIcon();
                if (!TextUtils.isEmpty(allPlanIcon != null ? allPlanIcon.getNoPlanPage() : null)) {
                    RequestManager requestManagerWith = Glide.with(requireContext());
                    AllPlanIcon allPlanIcon2 = getAcpUtils().getNoPlanPageConfig().getAllPlanIcon();
                    RequestBuilder requestBuilderPlaceholder = requestManagerWith.load(allPlanIcon2 != null ? allPlanIcon2.getNoPlanPage() : null).error(R.drawable.appointment_record_icon).placeholder(R.drawable.appointment_record_icon);
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
                    if (fragmentMyplanRevampBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMyplanRevampBinding4 = null;
                    }
                    requestBuilderPlaceholder.into(fragmentMyplanRevampBinding4.noPlanLayout.getAllPlanIv());
                }
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
                if (fragmentMyplanRevampBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding5 = null;
                }
                fragmentMyplanRevampBinding5.noPlanLayout.getAllPlanIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MyPlanRevampFragment.showNoPlanLayout$lambda$69$lambda$66(this.f$0, view);
                    }
                });
                if (!TextUtils.isEmpty(noPlanPageConfig.getBackgroundImage())) {
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
                    if (fragmentMyplanRevampBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMyplanRevampBinding6 = null;
                    }
                    fragmentMyplanRevampBinding6.noPlanLayout.loadBackground(noPlanPageConfig.getBackgroundImage());
                }
                MyPlanGengeralConfiguration myPlanGengeralConfiguration = getAcpUtils().getMyPlanGengeralConfiguration();
                final Boolean boolValueOf = myPlanGengeralConfiguration != null ? Boolean.valueOf(myPlanGengeralConfiguration.getNoPlanPageManualChooseButtonIsPrimary()) : null;
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
                if (fragmentMyplanRevampBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding7 = null;
                }
                Button positiveBtn = fragmentMyplanRevampBinding7.noPlanLayout.getPositiveBtn();
                Boolean bool = Boolean.FALSE;
                String str = "";
                if (!Intrinsics.areEqual(boolValueOf, bool) ? (createPlanButtonText = noPlanPageConfig.getCreatePlanButtonText()) == null : (createPlanButtonText = noPlanPageConfig.getChooseTemplateButtonText()) == null) {
                    createPlanButtonText = "";
                }
                positiveBtn.setText(createPlanButtonText);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
                if (fragmentMyplanRevampBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding8 = null;
                }
                TextView neutralTv = fragmentMyplanRevampBinding8.noPlanLayout.getNeutralTv();
                if (!Intrinsics.areEqual(boolValueOf, bool) ? (chooseTemplateButtonText = noPlanPageConfig.getChooseTemplateButtonText()) != null : (chooseTemplateButtonText = noPlanPageConfig.getCreatePlanButtonText()) != null) {
                    str = chooseTemplateButtonText;
                }
                neutralTv.setText(str);
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
                if (fragmentMyplanRevampBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding9 = null;
                }
                fragmentMyplanRevampBinding9.noPlanLayout.loadTopImageOrAnimation(noPlanPageConfig.getTopAreaAnimation(), noPlanPageConfig.getTopAreaImage());
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
                if (fragmentMyplanRevampBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding10 = null;
                }
                fragmentMyplanRevampBinding10.noPlanLayout.loadTitleImage(noPlanPageConfig.getTitleImage());
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = this.binding;
                if (fragmentMyplanRevampBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding11 = null;
                }
                fragmentMyplanRevampBinding11.noPlanLayout.getPositiveBtn().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MyPlanRevampFragment.showNoPlanLayout$lambda$69$lambda$67(this.f$0, boolValueOf, view);
                    }
                });
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding12 = this.binding;
                if (fragmentMyplanRevampBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding12;
                }
                ViewExtensionKt.setDebouncedOnClickListener$default(fragmentMyplanRevampBinding2.noPlanLayout.getNeutralTv(), 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return MyPlanRevampFragment.showNoPlanLayout$lambda$69$lambda$68(this.f$0, boolValueOf);
                    }
                }, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void showNoPlanLayout$lambda$69$lambda$66(MyPlanRevampFragment myPlanRevampFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.navigateToAllPlanPage();
        MyPlanTrackingHelper.trackingMyPlanLandingCTAClickEvent$default(myPlanRevampFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.VALUE_ALL_PLAN_LIST, true, null, false, 12, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void showNoPlanLayout$lambda$69$lambda$67(MyPlanRevampFragment myPlanRevampFragment, Boolean bool, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanRevampFragment.clickNoPlanLayoutPrimaryBtn(bool);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNoPlanLayout$lambda$69$lambda$68(MyPlanRevampFragment myPlanRevampFragment, Boolean bool) {
        myPlanRevampFragment.clickNoPlanLayoutSecondaryBtn(bool);
        return Unit.INSTANCE;
    }

    private final void showReminderFragment() {
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (finderReminderUtil.isNotificationEnabled(contextRequireContext)) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C04021(null), 3, null);
        } else {
            showSettingNotificationDialog();
        }
    }

    private final void showSettingNotificationDialog() {
        String string = requireActivity().getString(com.disney.wdpro.support.R.string.push_notifications_msg);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (this.settingNotificationDialog == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            this.settingNotificationDialog = new MulanStyleDialog.Builder(contextRequireContext).setMulanCancelable(true).setMulanTitle(requireContext().getString(com.disney.wdpro.facilityui.R.string.setting_notification_dialog_title)).setMulanMessage(string).setPositiveButton(requireContext().getString(com.disney.wdpro.facilityui.R.string.setting_notification_dialog_set_btn)).setNegativeButton(requireContext().getString(com.disney.wdpro.facilityui.R.string.setting_notification_dialog_cancel_btn)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.showSettingNotificationDialog.1
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                    MyPlanRevampFragment.this.getMyPlanTrackingHelper().trackingPopupClickEvent("cancel", MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
                    Context contextRequireContext2 = MyPlanRevampFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    finderReminderUtil.navigationToNotificationSettings(contextRequireContext2);
                    MyPlanRevampFragment.this.getMyPlanTrackingHelper().trackingPopupClickEvent(MyPlanTrackingConstants.GO_TO_SETTINGS_CTA_NAME, MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
                }
            });
        }
        MulanStyleDialog.Builder builder = this.settingNotificationDialog;
        if (builder != null) {
            builder.show();
        }
        getMyPlanTrackingHelper().trackingMyPlanPopupViewEvent(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showShareMenuPopWindow() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ACPUtils acpUtils = getAcpUtils();
        ShareEnvironment shareEnvironment = getShareEnvironment();
        OAuthApiClient httpApiClient = getHttpApiClient();
        Plan plan = this.plan;
        viewUtils.showShareMenuPopWindow(fragmentActivityRequireActivity, acpUtils, shareEnvironment, httpApiClient, plan != null ? plan.getId() : null, MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE), new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.showShareMenuPopWindow$lambda$60(this.f$0, (Pair) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.showShareMenuPopWindow$lambda$61(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareMenuPopWindow$lambda$60(MyPlanRevampFragment myPlanRevampFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        myPlanRevampFragment.clearPlanIdAndDate();
        myPlanRevampFragment.getPlanListData();
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = myPlanRevampFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, (String) pair.getFirst(), (MulanBanner.BannerType) pair.getSecond(), false, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showShareMenuPopWindow$lambda$61(MyPlanRevampFragment myPlanRevampFragment, String linkUrl) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        NavigationExecutor navigationExecutor = myPlanRevampFragment.navigator;
        if (navigationExecutor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigator");
            navigationExecutor = null;
        }
        navigationExecutor.navigate(null, myPlanRevampFragment.getMyPlanRevampNavigationEntriesProvider().webNavigationEntry(linkUrl));
        return Unit.INSTANCE;
    }

    private final void showUpsellPopWindow() {
        UpsellPopWindow upsellPopWindow;
        if (this.countdownTimer.isRunning()) {
            PausableCountdownTimer.start$default(this.countdownTimer, LifecycleOwnerKt.getLifecycleScope(this), 0L, new C04041(null), 2, null);
            return;
        }
        if (!this.isUpsellPopWindowHide || (upsellPopWindow = this.upsellPopWindow) == null) {
            return;
        }
        this.isUpsellPopWindowHide = false;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        FrameLayout root = fragmentMyplanRevampBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        int i = this.popVerticalPosition;
        UpsellResponse upsellResponse = this.upsellResponse;
        upsellPopWindow.show(root, i, upsellResponse != null ? upsellResponse.getImageUrl() : null);
        MyPlanTrackingHelper myPlanTrackingHelper = getMyPlanTrackingHelper();
        UpsellResponse upsellResponse2 = this.upsellResponse;
        String analyticId = upsellResponse2 != null ? upsellResponse2.getAnalyticId() : null;
        if (analyticId == null) {
            analyticId = "";
        }
        myPlanTrackingHelper.trackingUpsellViewEvent(MyPlanTrackingConstants.KEY_EVENT_BANNER_VIEW, analyticId);
    }

    private final String truncateText(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        String strSubstring = text.substring(0, maxLen);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring + "…";
    }

    private final void updateItemNumber(Plan plan) {
        String itemQuantityDescription;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = null;
        strReplace$default = null;
        String strReplace$default = null;
        if (this.itemNumber > 0) {
            if (!TextUtils.isEmpty(plan != null ? plan.getItemQuantityDescription() : null)) {
                String str = TextUtils.isEmpty(plan != null ? plan.getName() : null) ? "" : this.comma;
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = this.binding;
                if (fragmentMyplanRevampBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanRevampBinding2 = null;
                }
                MaterialTextView materialTextView = fragmentMyplanRevampBinding2.layoutBg.itemNumberTv;
                if (plan != null && (itemQuantityDescription = plan.getItemQuantityDescription()) != null) {
                    strReplace$default = StringsKt.replace$default(itemQuantityDescription, "%@", String.valueOf(this.itemNumber), false, 4, (Object) null);
                }
                materialTextView.setText(str + strReplace$default);
                return;
            }
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding = fragmentMyplanRevampBinding3;
        }
        fragmentMyplanRevampBinding.layoutBg.itemNumberTv.setText("");
    }

    @Override // com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback
    public void addedCallback(AddedSuccessOrFail type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AddedSuccessOrFail addedSuccessOrFail = AddedSuccessOrFail.Success;
        String addedSuccessfullyToast = type == addedSuccessOrFail ? getAcpUtils().getAddListPageConfig().getAddedSuccessfullyToast() : getAcpUtils().getAddListPageConfig().getItemAlreadyExistsToast();
        MulanBanner.BannerType bannerType = type == addedSuccessOrFail ? MulanBanner.BannerType.SUCCESS : MulanBanner.BannerType.WARNING;
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (addedSuccessfullyToast == null) {
            addedSuccessfullyToast = "";
        }
        ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, addedSuccessfullyToast, bannerType, false, 8, null);
    }

    @Override // com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback
    public void dismiss() {
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityStatusRule getFacilityStatusRule() {
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        if (facilityStatusRule != null) {
            return facilityStatusRule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRule");
        return null;
    }

    public final FacilityUIManager getFacilityUIManager() {
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        if (facilityUIManager != null) {
            return facilityUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUIManager");
        return null;
    }

    public final OAuthApiClient getHttpApiClient() {
        OAuthApiClient oAuthApiClient = this.httpApiClient;
        if (oAuthApiClient != null) {
            return oAuthApiClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpApiClient");
        return null;
    }

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
        return null;
    }

    public final MyPlanRevampViewModel getMyPlanRevampViewModel() {
        MyPlanRevampViewModel myPlanRevampViewModel = this.myPlanRevampViewModel;
        if (myPlanRevampViewModel != null) {
            return myPlanRevampViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampViewModel");
        return null;
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
        return null;
    }

    public final SchedulesAndWaitTimesWrapper getSchedulesAndWaitTimesWrapper() {
        SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper = this.schedulesAndWaitTimesWrapper;
        if (schedulesAndWaitTimesWrapper != null) {
            return schedulesAndWaitTimesWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("schedulesAndWaitTimesWrapper");
        return null;
    }

    public final SchedulesFilter getSchedulesFilter() {
        SchedulesFilter schedulesFilter = this.schedulesFilter;
        if (schedulesFilter != null) {
            return schedulesFilter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("schedulesFilter");
        return null;
    }

    public final ShareEnvironment getShareEnvironment() {
        ShareEnvironment shareEnvironment = this.shareEnvironment;
        if (shareEnvironment != null) {
            return shareEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shareEnvironment");
        return null;
    }

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        return null;
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void loadForDeepLink(String deepLink) {
        if (deepLink == null || deepLink.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03961(deepLink, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = BaseActivity.REQUEST_SIGNIN;
        if (num == null || requestCode != num.intValue() || resultCode != -1) {
            if (requestCode == 10 && resultCode == 11) {
                this.hideLoadingDialog = true;
                return;
            } else {
                if (requestCode == 12 && resultCode == 13) {
                    this.hideLoadingDialog = true;
                    return;
                }
                return;
            }
        }
        refreshLogoutUI();
        refreshCreatePlanBtn(true);
        if (this.fromEntryPass) {
            Plan plan = this.plan;
            if (TextUtils.isEmpty(plan != null ? plan.getId() : null)) {
                getPlanListData();
            } else {
                this.fromEntryPass = false;
                showDialogAndGetPlanTicketList();
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) applicationContext).getMyPlanRevampUIComponent().inject(this);
        setMyPlanRevampViewModel((MyPlanRevampViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanRevampViewModel.class));
        this.entryPassViewModel = (MyPlanEntryPassViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanEntryPassViewModel.class);
        getLifecycle().addObserver(getMyPlanRevampViewModel());
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) componentActivityRequireActivity;
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        parkHoursUtils.clearParkHourTime(contextRequireContext);
        SharedPreferenceUtility.putBoolean(getContext(), EDIT_PLAN_HAS_CHANGE, false);
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.comma = languageChangeManager.isSimpleChinese(contextRequireContext2) ? "，" : ", ";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        String coupon;
        String backgroundImage;
        String string4;
        String string5;
        String string6;
        String string7;
        MenuMore menuMore;
        MenuMore menuMore2;
        String moreIcon;
        CreatePlanBtnText createPlanBtnText;
        CreatePlanBtnText createPlanBtnText2;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = FragmentMyplanRevampBinding.inflate(inflater, container, false);
        initLoadingDialog();
        initSlidingLayoutHeight();
        initShareButton();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding2 = null;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        AppCompatTextView dateTv = fragmentMyplanRevampBinding.layoutBg.dateTv;
        Intrinsics.checkNotNullExpressionValue(dateTv, "dateTv");
        ViewExtensionKt.setDebouncedOnClickListener$default(dateTv, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanRevampFragment.onCreateView$lambda$0(this.f$0);
            }
        }, 1, null);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding3 = this.binding;
        if (fragmentMyplanRevampBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding3 = null;
        }
        AppCompatImageButton downArrowBtn = fragmentMyplanRevampBinding3.layoutBg.downArrowBtn;
        Intrinsics.checkNotNullExpressionValue(downArrowBtn, "downArrowBtn");
        ViewExtensionKt.setDebouncedOnClickListener$default(downArrowBtn, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanRevampFragment.onCreateView$lambda$1(this.f$0);
            }
        }, 1, null);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding4 = this.binding;
        if (fragmentMyplanRevampBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding4 = null;
        }
        MaterialTextView itemNumberTv = fragmentMyplanRevampBinding4.layoutBg.itemNumberTv;
        Intrinsics.checkNotNullExpressionValue(itemNumberTv, "itemNumberTv");
        ViewExtensionKt.setDebouncedOnClickListener$default(itemNumberTv, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda39
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanRevampFragment.onCreateView$lambda$2(this.f$0);
            }
        }, 1, null);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding5 = this.binding;
        if (fragmentMyplanRevampBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding5 = null;
        }
        MaterialTextView planNameTv = fragmentMyplanRevampBinding5.layoutBg.planNameTv;
        Intrinsics.checkNotNullExpressionValue(planNameTv, "planNameTv");
        ViewExtensionKt.setDebouncedOnClickListener$default(planNameTv, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanRevampFragment.onCreateView$lambda$3(this.f$0);
            }
        }, 1, null);
        EmptyPage emptyPage = getAcpUtils().getEmptyPage();
        if (emptyPage == null || (createPlanBtnText2 = emptyPage.getCreatePlanBtnText()) == null || (string = createPlanBtnText2.getLoggin()) == null) {
            string = getString(R.string.create_plan_login);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        this.loginBtnText = string;
        EmptyPage emptyPage2 = getAcpUtils().getEmptyPage();
        if (emptyPage2 == null || (createPlanBtnText = emptyPage2.getCreatePlanBtnText()) == null || (string2 = createPlanBtnText.getUnlogin()) == null) {
            string2 = getString(R.string.create_plan_unlogin);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        this.unloginBtnText = string2;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding6 = this.binding;
        if (fragmentMyplanRevampBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding6 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanRevampBinding6.layoutBg.myEntryPassTv;
        EntryPassPage entryPassPage = getAcpUtils().getEntryPassPage();
        if (entryPassPage == null || (string3 = entryPassPage.getMyEntryPass()) == null) {
            string3 = getString(R.string.entry_park_license);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        materialTextView.setText(string3);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding7 = this.binding;
        if (fragmentMyplanRevampBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding7 = null;
        }
        fragmentMyplanRevampBinding7.layoutBg.myEntryPassTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$4(this.f$0, view);
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding8 = this.binding;
        if (fragmentMyplanRevampBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding8 = null;
        }
        MaterialTextView materialTextView2 = fragmentMyplanRevampBinding8.layoutBg.myCouponEntryTv;
        MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
        String str = "";
        if (myPlanListPage == null || (coupon = myPlanListPage.getCoupon()) == null) {
            coupon = "";
        }
        materialTextView2.setText(coupon);
        MyPlanListPage myPlanListPage2 = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage2 == null || (backgroundImage = myPlanListPage2.getBackgroundImage()) == null) {
            backgroundImage = "";
        }
        if (!TextUtils.isEmpty(backgroundImage)) {
            Glide.with(requireContext()).asBitmap().load(backgroundImage).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.onCreateView.6
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Drawable errorDrawable) {
                }

                public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(MyPlanRevampFragment.this.getResources(), bitmap);
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = MyPlanRevampFragment.this.binding;
                    if (fragmentMyplanRevampBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMyplanRevampBinding9 = null;
                    }
                    fragmentMyplanRevampBinding9.flBg.setBackground(bitmapDrawable);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding9 = this.binding;
        if (fragmentMyplanRevampBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding9 = null;
        }
        fragmentMyplanRevampBinding9.slidingLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.onCreateView.7
            @Override // com.disney.wdpro.support.views.SlidingUpPanelLayout.PanelSlideListener
            public void onPanelSlide(View panel, float slideOffset) {
            }

            @Override // com.disney.wdpro.support.views.SlidingUpPanelLayout.PanelSlideListener
            public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
                MyPlanRevampAdapter myPlanRevampAdapter = MyPlanRevampFragment.this.adapter;
                FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = null;
                if (myPlanRevampAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    myPlanRevampAdapter = null;
                }
                myPlanRevampAdapter.setSlidingLayoutPanelState(newState);
                if (previousState == SlidingUpPanelLayout.PanelState.DRAGGING && newState == SlidingUpPanelLayout.PanelState.COLLAPSED) {
                    FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = MyPlanRevampFragment.this.binding;
                    if (fragmentMyplanRevampBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMyplanRevampBinding10 = fragmentMyplanRevampBinding11;
                    }
                    if (fragmentMyplanRevampBinding10.layoutBg.joyDynamicIv.getVisibility() != 0 || TextUtils.isEmpty(MyPlanRevampFragment.this.dynamicJoyUrl)) {
                        return;
                    }
                    MyPlanRevampFragment.this.playJoyAnimation();
                }
            }
        });
        MyPlanListPage myPlanListPage3 = getAcpUtils().getMyPlanListPage();
        if (myPlanListPage3 != null && (moreIcon = myPlanListPage3.getMoreIcon()) != null) {
            str = moreIcon;
        }
        if (!TextUtils.isEmpty(str)) {
            RequestBuilder<Drawable> requestBuilderLoad = Glide.with(requireContext()).load(str);
            FragmentMyplanRevampBinding fragmentMyplanRevampBinding10 = this.binding;
            if (fragmentMyplanRevampBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanRevampBinding10 = null;
            }
            requestBuilderLoad.into(fragmentMyplanRevampBinding10.layoutBg.moreBtn);
        }
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding11 = this.binding;
        if (fragmentMyplanRevampBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding11 = null;
        }
        fragmentMyplanRevampBinding11.layoutBg.moreBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$5(this.f$0, view);
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding12 = this.binding;
        if (fragmentMyplanRevampBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding12 = null;
        }
        fragmentMyplanRevampBinding12.layoutBg.createPlanBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$6(this.f$0, view);
            }
        });
        MyPlanListPage myPlanListPage4 = getAcpUtils().getMyPlanListPage();
        if (TextUtils.isEmpty(myPlanListPage4 != null ? myPlanListPage4.getEdit() : null)) {
            string4 = getString(R.string.edit);
        } else {
            MyPlanListPage myPlanListPage5 = getAcpUtils().getMyPlanListPage();
            string4 = myPlanListPage5 != null ? myPlanListPage5.getEdit() : null;
        }
        this.editBtnText = string4;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding13 = this.binding;
        if (fragmentMyplanRevampBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding13 = null;
        }
        fragmentMyplanRevampBinding13.editTv.setText(this.editBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding14 = this.binding;
        if (fragmentMyplanRevampBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding14 = null;
        }
        fragmentMyplanRevampBinding14.editTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda44
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$7(this.f$0, view);
            }
        });
        MyPlanListPage myPlanListPage6 = getAcpUtils().getMyPlanListPage();
        if (TextUtils.isEmpty((myPlanListPage6 == null || (menuMore2 = myPlanListPage6.getMenuMore()) == null) ? null : menuMore2.getShowAllBtnText())) {
            string5 = getString(R.string.show_all);
        } else {
            MyPlanListPage myPlanListPage7 = getAcpUtils().getMyPlanListPage();
            string5 = (myPlanListPage7 == null || (menuMore = myPlanListPage7.getMenuMore()) == null) ? null : menuMore.getShowAllBtnText();
        }
        this.showAllBtnText = string5;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding15 = this.binding;
        if (fragmentMyplanRevampBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding15 = null;
        }
        fragmentMyplanRevampBinding15.showAllTv.setText(this.showAllBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding16 = this.binding;
        if (fragmentMyplanRevampBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding16 = null;
        }
        fragmentMyplanRevampBinding16.showAllTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$8(this.f$0, view);
            }
        });
        MyPlanListPage myPlanListPage8 = getAcpUtils().getMyPlanListPage();
        if (TextUtils.isEmpty(myPlanListPage8 != null ? myPlanListPage8.getCancel() : null)) {
            string6 = getString(R.string.cancel);
        } else {
            MyPlanListPage myPlanListPage9 = getAcpUtils().getMyPlanListPage();
            string6 = myPlanListPage9 != null ? myPlanListPage9.getCancel() : null;
        }
        this.cancelBtnText = string6;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding17 = this.binding;
        if (fragmentMyplanRevampBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding17 = null;
        }
        fragmentMyplanRevampBinding17.cancelTv.setText(this.cancelBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding18 = this.binding;
        if (fragmentMyplanRevampBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding18 = null;
        }
        fragmentMyplanRevampBinding18.cancelTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda46
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$9(this.f$0, view);
            }
        });
        MyPlanListPage myPlanListPage10 = getAcpUtils().getMyPlanListPage();
        if (TextUtils.isEmpty(myPlanListPage10 != null ? myPlanListPage10.getDone() : null)) {
            string7 = getString(R.string.done);
        } else {
            MyPlanListPage myPlanListPage11 = getAcpUtils().getMyPlanListPage();
            string7 = myPlanListPage11 != null ? myPlanListPage11.getDone() : null;
        }
        this.doneBtnText = string7;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding19 = this.binding;
        if (fragmentMyplanRevampBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding19 = null;
        }
        fragmentMyplanRevampBinding19.doneTv.setText(this.doneBtnText);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding20 = this.binding;
        if (fragmentMyplanRevampBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding20 = null;
        }
        fragmentMyplanRevampBinding20.doneTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda34
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$10(this.f$0, view);
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding21 = this.binding;
        if (fragmentMyplanRevampBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding21 = null;
        }
        fragmentMyplanRevampBinding21.layoutBg.reminderTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda35
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$11(this.f$0, view);
            }
        });
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding22 = this.binding;
        if (fragmentMyplanRevampBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding22 = null;
        }
        fragmentMyplanRevampBinding22.layoutBg.myCouponEntryTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda36
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampFragment.onCreateView$lambda$12(this.f$0, view);
            }
        });
        ArrayList arrayList = new ArrayList();
        SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper = getSchedulesAndWaitTimesWrapper();
        FacilityStatusRule facilityStatusRule = getFacilityStatusRule();
        FacilityUIManager facilityUIManager = getFacilityUIManager();
        SchedulesFilter schedulesFilter = getSchedulesFilter();
        Time time = getTime();
        ACPUtils acpUtils = getAcpUtils();
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanRevampFragment.onCreateView$lambda$13(this.f$0, (RecyclerView.ViewHolder) obj);
            }
        };
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding23 = this.binding;
        if (fragmentMyplanRevampBinding23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding23 = null;
        }
        SlidingUpPanelLayout slidingLayout = fragmentMyplanRevampBinding23.slidingLayout;
        Intrinsics.checkNotNullExpressionValue(slidingLayout, "slidingLayout");
        MyPlanTrackingHelper myPlanTrackingHelper = getMyPlanTrackingHelper();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new MyPlanRevampAdapter(arrayList, schedulesAndWaitTimesWrapper, facilityStatusRule, facilityUIManager, schedulesFilter, time, acpUtils, function1, slidingLayout, myPlanTrackingHelper, contextRequireContext);
        this.layoutManager = new GridLayoutManager(getContext(), 1);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding24 = this.binding;
        if (fragmentMyplanRevampBinding24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding24 = null;
        }
        SlideRecyclerView slideRecyclerView = fragmentMyplanRevampBinding24.recyclerView;
        GridLayoutManager gridLayoutManager = this.layoutManager;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            gridLayoutManager = null;
        }
        slideRecyclerView.setLayoutManager(gridLayoutManager);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding25 = this.binding;
        if (fragmentMyplanRevampBinding25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding25 = null;
        }
        SlideRecyclerView slideRecyclerView2 = fragmentMyplanRevampBinding25.recyclerView;
        MyPlanRevampAdapter myPlanRevampAdapter = this.adapter;
        if (myPlanRevampAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanRevampAdapter = null;
        }
        slideRecyclerView2.setAdapter(myPlanRevampAdapter);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding26 = this.binding;
        if (fragmentMyplanRevampBinding26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding26 = null;
        }
        fragmentMyplanRevampBinding26.recyclerView.setItemAnimator(new DefaultItemAnimator());
        MyPlanRevampAdapter myPlanRevampAdapter2 = this.adapter;
        if (myPlanRevampAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myPlanRevampAdapter2 = null;
        }
        myPlanRevampAdapter2.setOnClickListener(new MyPlanRevampAdapter.OnClickLister() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.onCreateView.17
            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onAddButtonClick(boolean isEmptyPlanList) {
                MyPlanRevampFragment myPlanRevampFragment = MyPlanRevampFragment.this;
                myPlanRevampFragment.navigatorToAddMyPlanListActivity(myPlanRevampFragment.plan, isEmptyPlanList, true);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onCheckInClick(PlanItem planItem, int position) {
                String preArrivalCheckInToast;
                Intrinsics.checkNotNullParameter(planItem, "planItem");
                MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(MyPlanRevampFragment.this.getMyPlanTrackingHelper(), MyPlanTrackingConstants.MYPLAN_CHECK_CTA_NAME, Boolean.FALSE, MyPlanRevampFragment.this.getPlanWindow(), null, planItem.getFacilityId(), false, 40, null);
                Plan plan = MyPlanRevampFragment.this.plan;
                String str2 = "";
                if (plan != null ? Intrinsics.areEqual(plan.getOnDay(), Boolean.TRUE) : false) {
                    MyPlanRevampFragment.this.checkInPosition = position;
                    MyPlanRevampViewModel myPlanRevampViewModel = MyPlanRevampFragment.this.getMyPlanRevampViewModel();
                    Plan plan2 = MyPlanRevampFragment.this.plan;
                    Intrinsics.checkNotNull(plan2);
                    String cardId = planItem.getCardId();
                    myPlanRevampViewModel.postPlanCheckIn(plan2, cardId != null ? cardId : "");
                    return;
                }
                MyPlanRevampFragment.this.dismissCheckInToastBanner();
                DensityUtils densityUtils = DensityUtils.INSTANCE;
                ComponentActivity componentActivityRequireActivity = MyPlanRevampFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
                ViewUtils viewUtils = ViewUtils.INSTANCE;
                int iDipToPx = densityUtils.dipToPx(componentActivityRequireActivity, viewUtils.getMarginTabbarBottom());
                MyPlanRevampFragment myPlanRevampFragment = MyPlanRevampFragment.this;
                MyPlanListPage myPlanListPage12 = myPlanRevampFragment.getAcpUtils().getMyPlanListPage();
                if (myPlanListPage12 != null && (preArrivalCheckInToast = myPlanListPage12.getPreArrivalCheckInToast()) != null) {
                    str2 = preArrivalCheckInToast;
                }
                myPlanRevampFragment.checkInToastBanner = MulanBanner.from(str2, MyPlanRevampFragment.CHECKIN_BANNER_TAG, MyPlanRevampFragment.this.requireActivity()).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTime(viewUtils.getBannerAutoCancelLongTime()).cancelable().withBannerPositionY(iDipToPx).build();
                MulanBannerFragment mulanBannerFragment = MyPlanRevampFragment.this.checkInToastBanner;
                Intrinsics.checkNotNull(mulanBannerFragment);
                mulanBannerFragment.showAllowingStateLoss(MyPlanRevampFragment.this.requireActivity().getSupportFragmentManager(), MyPlanRevampFragment.CHECKIN_BANNER_TAG);
            }

            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onDSPItemClick() {
                CommonConfiguration commonConfiguration;
                if (MyPlanRevampFragment.this.editMode) {
                    return;
                }
                MyPlanRevampFragment myPlanRevampFragment = MyPlanRevampFragment.this;
                Plan plan = myPlanRevampFragment.plan;
                String landingPageLinkForDSP = (plan == null || (commonConfiguration = plan.getCommonConfiguration()) == null) ? null : commonConfiguration.getLandingPageLinkForDSP();
                Intrinsics.checkNotNull(landingPageLinkForDSP);
                myPlanRevampFragment.navigateToWebPage(landingPageLinkForDSP);
            }

            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onItemClick(PlanItem planItem, int position) {
                Intrinsics.checkNotNullParameter(planItem, "planItem");
                if (MyPlanRevampFragment.this.editMode) {
                    return;
                }
                MyPlanRevampFragment.this.handleListItemClickEvent(planItem);
            }

            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onItemRemove(int position) {
                MyPlanRevampFragment.this.removePosition = position;
                MyPlanRevampFragment.this.getMyPlanRevampViewModel().deleteItem(position);
            }

            @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.OnClickLister
            public void onTemplateButtonClick() {
                MyPlanRevampFragment myPlanRevampFragment = MyPlanRevampFragment.this;
                Plan plan = myPlanRevampFragment.plan;
                String id = plan != null ? plan.getId() : null;
                if (id == null) {
                    id = "";
                }
                myPlanRevampFragment.navigateToTemplateListPage(id, MyPlanRevampFragment.this.getPlanWindow(), true);
            }
        });
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.onCreateView.18
            private RecyclerView.ViewHolder dragViewHolder;
            private boolean isDragging;
            private float originalHeight;
            private float originalWidth;
            private int startPosition;

            {
                super(3, 0);
                this.startPosition = -1;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
                this.isDragging = false;
                MyPlanRevampFragment.this.getMyPlanRevampViewModel().moveItemDone(this.startPosition, viewHolder.getAdapterPosition());
                this.startPosition = -1;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (actionState == 2) {
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    if (!this.isDragging) {
                        this.originalWidth = itemView.getWidth();
                        this.originalHeight = itemView.getHeight();
                        this.isDragging = true;
                    }
                    itemView.setScaleX(0.9f);
                    itemView.setScaleY(0.9f);
                }
                super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                if (this.startPosition == -1) {
                    this.startPosition = viewHolder.getAdapterPosition();
                }
                MyPlanRevampAdapter myPlanRevampAdapter3 = MyPlanRevampFragment.this.adapter;
                MyPlanRevampAdapter myPlanRevampAdapter4 = null;
                if (myPlanRevampAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    myPlanRevampAdapter3 = null;
                }
                if (adapterPosition >= myPlanRevampAdapter3.getItemCount() - 1) {
                    return false;
                }
                MyPlanRevampAdapter myPlanRevampAdapter5 = MyPlanRevampFragment.this.adapter;
                if (myPlanRevampAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    myPlanRevampAdapter5 = null;
                }
                if (adapterPosition2 >= myPlanRevampAdapter5.getItemCount() - 1) {
                    return false;
                }
                MyPlanRevampAdapter myPlanRevampAdapter6 = MyPlanRevampFragment.this.adapter;
                if (myPlanRevampAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    myPlanRevampAdapter4 = myPlanRevampAdapter6;
                }
                myPlanRevampAdapter4.moveItem(adapterPosition, adapterPosition2);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
                BaseItemHolder baseItemHolder;
                super.onSelectedChanged(viewHolder, actionState);
                if (viewHolder != null) {
                    this.dragViewHolder = viewHolder;
                }
                if (this.startPosition == -1) {
                    Integer numValueOf = viewHolder != null ? Integer.valueOf(viewHolder.getAdapterPosition()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    this.startPosition = numValueOf.intValue();
                }
                if (actionState == 0) {
                    RecyclerView.ViewHolder viewHolder2 = this.dragViewHolder;
                    baseItemHolder = viewHolder2 instanceof BaseItemHolder ? (BaseItemHolder) viewHolder2 : null;
                    if (baseItemHolder != null) {
                        baseItemHolder.showSortViews();
                        return;
                    }
                    return;
                }
                if (actionState != 2) {
                    return;
                }
                baseItemHolder = viewHolder instanceof BaseItemHolder ? (BaseItemHolder) viewHolder : null;
                if (baseItemHolder != null) {
                    baseItemHolder.hideSortViews();
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        });
        this.itemMoveHelper = itemTouchHelper;
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding27 = this.binding;
        if (fragmentMyplanRevampBinding27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding27 = null;
        }
        itemTouchHelper.attachToRecyclerView(fragmentMyplanRevampBinding27.recyclerView);
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding28 = this.binding;
        if (fragmentMyplanRevampBinding28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanRevampBinding2 = fragmentMyplanRevampBinding28;
        }
        FrameLayout root = fragmentMyplanRevampBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.countdownTimer.reset();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        this.hidden = hidden;
        if (hidden) {
            closeUpsellPopWindow();
        }
        if (!hidden) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
                showNoPlanLayout(true);
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
                return;
            }
        }
        if (!isUserLoggedIn()) {
            refreshLogoutUI();
            showNoPlanLayout(true);
        } else if (!hidden) {
            if (!SharedPreferenceUtility.getBoolean(requireContext(), EDIT_PLAN_HAS_CHANGE, false) && this.editMode) {
                backToNormalMode(false);
                return;
            }
            getPlanListData();
        }
        refreshCreatePlanBtn(isUserLoggedIn());
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        setPanelState(true);
        this.hideLoadingDialog = false;
        Plan plan = this.plan;
        if (TextUtils.isEmpty(plan != null ? plan.getId() : null)) {
            return;
        }
        Context contextRequireContext = requireContext();
        Plan plan2 = this.plan;
        String id = plan2 != null ? plan2.getId() : null;
        SharedPreferenceUtility.putString(contextRequireContext, PLAN_ID, id + hasLoginTag());
        Context contextRequireContext2 = requireContext();
        Plan plan3 = this.plan;
        SharedPreferenceUtility.putBoolean(contextRequireContext2, IS_PLAN_ONDAY, plan3 != null ? Intrinsics.areEqual(plan3.getOnDay(), Boolean.TRUE) : false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Dialog dialog;
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        boolean zIsUserLoggedIn = isUserLoggedIn();
        if (!zIsUserLoggedIn) {
            refreshLogoutUI();
            showNoPlanLayout(true);
            Dialog dialog2 = this.tipDialog;
            if (dialog2 != null && dialog2.isShowing() && (dialog = this.tipDialog) != null) {
                dialog.dismiss();
            }
        } else if (!this.hidden && !this.editMode && !this.hideLoadingDialog) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (!viewUtils.isNotConnectNetwork(contextRequireContext)) {
                getPlanListData();
            } else if (this.hideLoadingDialog) {
                this.hideLoadingDialog = false;
            }
        } else if (this.hideLoadingDialog) {
            this.hideLoadingDialog = false;
        }
        refreshCreatePlanBtn(zIsUserLoggedIn);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeLiveData();
        boolean zIsPanelStateExpanded = isPanelStateExpanded();
        FragmentMyplanRevampBinding fragmentMyplanRevampBinding = this.binding;
        if (fragmentMyplanRevampBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanRevampBinding = null;
        }
        fragmentMyplanRevampBinding.slidingLayout.setPanelState(zIsPanelStateExpanded ? SlidingUpPanelLayout.PanelState.EXPANDED : SlidingUpPanelLayout.PanelState.COLLAPSED);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            showNoPlanLayout(true);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setFacilityStatusRule(FacilityStatusRule facilityStatusRule) {
        Intrinsics.checkNotNullParameter(facilityStatusRule, "<set-?>");
        this.facilityStatusRule = facilityStatusRule;
    }

    public final void setFacilityUIManager(FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "<set-?>");
        this.facilityUIManager = facilityUIManager;
    }

    public final void setHttpApiClient(OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "<set-?>");
        this.httpApiClient = oAuthApiClient;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanRevampViewModel(MyPlanRevampViewModel myPlanRevampViewModel) {
        Intrinsics.checkNotNullParameter(myPlanRevampViewModel, "<set-?>");
        this.myPlanRevampViewModel = myPlanRevampViewModel;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setOnPopupButtonClickListener(OnPopupButtonClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListener = listener;
    }

    public final void setSchedulesAndWaitTimesWrapper(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "<set-?>");
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    public final void setSchedulesFilter(SchedulesFilter schedulesFilter) {
        Intrinsics.checkNotNullParameter(schedulesFilter, "<set-?>");
        this.schedulesFilter = schedulesFilter;
    }

    public final void setShareEnvironment(ShareEnvironment shareEnvironment) {
        Intrinsics.checkNotNullParameter(shareEnvironment, "<set-?>");
        this.shareEnvironment = shareEnvironment;
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    public final void showExitEditModePopup() {
        EditPage editPage = getAcpUtils().getEditPage();
        KindReminderToCancelEditing kindReminderToCancelEditing = editPage != null ? editPage.getKindReminderToCancelEditing() : null;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new MulanStyleDialog.Builder(contextRequireContext).setMulanTitle(kindReminderToCancelEditing != null ? kindReminderToCancelEditing.getTitle() : null).setMulanMessage(kindReminderToCancelEditing != null ? kindReminderToCancelEditing.getMessage() : null).setMulanHeightScale(0.4f).setMulanCancelable(false).setPositiveButton(kindReminderToCancelEditing != null ? kindReminderToCancelEditing.getConfirm() : null).setMulanCancelText(kindReminderToCancelEditing != null ? kindReminderToCancelEditing.getCancel() : null).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanRevampFragment.showExitEditModePopup.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
                MyPlanRevampFragment.this.shouldRevertItems = true;
                MyPlanRevampFragment.this.backToNormalMode(false);
                OnPopupButtonClickListener onPopupButtonClickListener = MyPlanRevampFragment.this.clickListener;
                if (onPopupButtonClickListener != null) {
                    onPopupButtonClickListener.onConfirmExitButtonClick();
                }
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
            }
        }).show();
    }
}
