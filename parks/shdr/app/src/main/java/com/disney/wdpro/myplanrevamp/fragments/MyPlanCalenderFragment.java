package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity;
import com.disney.wdpro.myplanrevamp.activities.AddedSuccessOrFail;
import com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.FragmentMyplanCalenderBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.CalendarData;
import com.disney.wdpro.myplanrevamp.model.ChangePlanData;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateDataResponse;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateResponse;
import com.disney.wdpro.myplanrevamp.model.CreateMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanCalendarResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanChangeDateData;
import com.disney.wdpro.myplanrevamp.model.MyPlanChangeDateResponse;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.page_param.AddMyPlanListParam;
import com.disney.wdpro.myplanrevamp.page_param.EntryAddMyPlanListType;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCalenderViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.BottomButton;
import com.disney.wdpro.support.acp.model.CalendarPage;
import com.disney.wdpro.support.acp.model.CalendarTitle;
import com.disney.wdpro.support.acp.model.CopiedTwoDayPlanTemplateReminder;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EditPlanDateConfig;
import com.disney.wdpro.support.acp.model.MyPlanTemplateConfiguration;
import com.disney.wdpro.support.acp.model.WarmTipsForAlreadyHavePlan;
import com.disney.wdpro.support.calendar.mulan_calender.bean.CalendarDateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.CalendarDateList;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.constant.CalenderConst;
import com.disney.wdpro.support.calendar.mulan_calender.view.CalendarView;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001gB]\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\t\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J$\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010N2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u001a\u0010O\u001a\u00020F2\u0006\u0010P\u001a\u00020J2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010Q\u001a\u00020\u0004H\u0016J\b\u0010R\u001a\u00020FH\u0002J\b\u0010S\u001a\u00020FH\u0002J\b\u0010T\u001a\u00020FH\u0002J\b\u0010U\u001a\u00020FH\u0002J\b\u0010V\u001a\u00020FH\u0002J$\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010Y\u001a\u00020FH\u0002J\u0012\u0010Z\u001a\u00020F2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002J\u001e\u0010[\u001a\u00020C2\u0006\u0010\u0010\u001a\u00020\u00042\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u001e\u0010]\u001a\u00020C2\u0006\u0010\u0010\u001a\u00020\u00042\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010^\u001a\u00020F2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010_\u001a\u00020FH\u0002J\b\u0010`\u001a\u00020FH\u0002J\b\u0010a\u001a\u00020FH\u0002J\b\u0010b\u001a\u00020FH\u0016J\b\u0010c\u001a\u00020FH\u0002J\u0010\u0010d\u001a\u00020F2\u0006\u0010e\u001a\u00020fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010D¨\u0006h"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCalenderFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;", "planDate", "", "entryFrom", "planId", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "startDate", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "endDate", ParkHoursFragment.KEY_SELECTED_DATE, "calendarList", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateInfo;", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/FragmentMyplanCalenderBinding;", "calendarData", "Lcom/disney/wdpro/myplanrevamp/model/CalendarData;", "dialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "myPlanCalenderViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCalenderViewModel;", "navigator", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "isTokenExpired", "", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "handleChangeDate", "changeDate", "copyTemplatePlan", "observeLiveData", "navigatorToMyPlanPage", "updateDescriptions", "dateList", "setPageDate", "navigatorToAddMyPlanListActivity", "currentDateHasPlan", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "getNextDateHasPlan", "updateNewPlanData", "initLoadingDialog", "showDialog", "dismissDialog", "dismiss", "finishAndSetResult", "addedCallback", "type", "Lcom/disney/wdpro/myplanrevamp/activities/AddedSuccessOrFail;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCalenderFragment extends BaseFragment implements MyPlanCalenderDismissCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ENTRY_FROM_TYPE_EDIT_PLAY_INFO = "edit_play_info_page";
    public static final String ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE = "myplan_page_date";
    public static final String ENTRY_FROM_TYPE_TEMPLATE_DETAIL = "template_detail_page";
    public static final int REQUEST_CALENDER_CODE = 10;
    public static final int RESULT_CALENDER_CLOSE_CODE = 11;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AuthenticationManager authenticationManager;
    private FragmentMyplanCalenderBinding binding;
    private CalendarData calendarData;
    private List<CalendarDateInfo> calendarList;
    private MulanLoadingDialog dialog;
    private DateInfo endDate;
    private final String entryFrom;
    private final ArrayList<String> firstDayItems;
    private MyPlanCalenderViewModel myPlanCalenderViewModel;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private NavigationExecutor navigator;
    private final String planDate;
    private final String planId;
    private final ArrayList<String> secondDayItems;
    private DateInfo selectedDate;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private DateInfo startDate;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00122\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCalenderFragment$Companion;", "", "<init>", "()V", "ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE", "", "ENTRY_FROM_TYPE_EDIT_PLAY_INFO", "ENTRY_FROM_TYPE_TEMPLATE_DETAIL", "REQUEST_CALENDER_CODE", "", "RESULT_CALENDER_CLOSE_CODE", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanCalenderFragment;", "planDate", "entryFrom", "planId", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MyPlanCalenderFragment newInstance$default(Companion companion, String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "";
            }
            if ((i & 2) != 0) {
                str2 = "";
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            if ((i & 8) != 0) {
                arrayList = new ArrayList();
            }
            if ((i & 16) != 0) {
                arrayList2 = new ArrayList();
            }
            return companion.newInstance(str, str2, str3, arrayList, arrayList2);
        }

        public final MyPlanCalenderFragment newInstance(String planDate, String entryFrom, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems) {
            Intrinsics.checkNotNullParameter(planDate, "planDate");
            Intrinsics.checkNotNullParameter(entryFrom, "entryFrom");
            Intrinsics.checkNotNullParameter(planId, "planId");
            return new MyPlanCalenderFragment(planDate, entryFrom, planId, firstDayItems, secondDayItems, null);
        }
    }

    private MyPlanCalenderFragment(String str, String str2, String str3, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.planDate = str;
        this.entryFrom = str2;
        this.planId = str3;
        this.firstDayItems = arrayList;
        this.secondDayItems = arrayList2;
        this.calendarList = CollectionsKt.emptyList();
    }

    /* synthetic */ MyPlanCalenderFragment(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? new ArrayList() : arrayList, (i & 16) != 0 ? new ArrayList() : arrayList2);
    }

    public /* synthetic */ MyPlanCalenderFragment(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeDate() {
        showDialog();
        MyPlanCalenderViewModel myPlanCalenderViewModel = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel = null;
        }
        String str = this.planId;
        DateInfo dateInfo = this.selectedDate;
        Intrinsics.checkNotNull(dateInfo);
        myPlanCalenderViewModel.changeDate(str, dateInfo.format());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void copyTemplatePlan() {
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
            return;
        }
        MyPlanCalenderViewModel myPlanCalenderViewModel = null;
        if (!getAuthenticationManager().isUserAuthenticated() || isTokenExpired()) {
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            MyPlanTemplateConfiguration myPlanTemplateConfiguration = getAcpUtils().getMyPlanTemplateConfiguration();
            String copyTemplateFailedToast = myPlanTemplateConfiguration != null ? myPlanTemplateConfiguration.getCopyTemplateFailedToast() : null;
            viewUtils.showToast(fragmentActivityRequireActivity2, new ToastCopyCase(copyTemplateFailedToast == null ? "" : copyTemplateFailedToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
            return;
        }
        MyPlanCalenderViewModel myPlanCalenderViewModel2 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
        } else {
            myPlanCalenderViewModel = myPlanCalenderViewModel2;
        }
        DateInfo dateInfo = this.selectedDate;
        Intrinsics.checkNotNull(dateInfo);
        myPlanCalenderViewModel.copyTemplate(dateInfo.format(), "", this.firstDayItems, this.secondDayItems);
    }

    private final boolean currentDateHasPlan(String selectedDate, List<CalendarDateInfo> list) {
        Object next;
        Boolean hasPlan;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CalendarDateInfo) next).getDate(), selectedDate));
        CalendarDateInfo calendarDateInfo = (CalendarDateInfo) next;
        if (calendarDateInfo == null || (hasPlan = calendarDateInfo.getHasPlan()) == null) {
            return false;
        }
        return hasPlan.booleanValue();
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

    private final void finishAndSetResult() {
        requireActivity().setResult(11);
        requireActivity().finish();
    }

    private final boolean getNextDateHasPlan(String selectedDate, List<CalendarDateInfo> dateList) {
        Boolean hasPlan;
        Iterator<CalendarDateInfo> it = dateList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getDate(), selectedDate)) {
                break;
            }
            i++;
        }
        if (i == -1 || i >= dateList.size() - 1 || (hasPlan = dateList.get(i + 1).getHasPlan()) == null) {
            return false;
        }
        return hasPlan.booleanValue();
    }

    private final void handleChangeDate() {
        EditPlanDateConfig editPlanDateConfig;
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan;
        EditPlanDateConfig editPlanDateConfig2;
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan2;
        EditPlanDateConfig editPlanDateConfig3;
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan3;
        EditPlanDateConfig editPlanDateConfig4;
        WarmTipsForAlreadyHavePlan warmTipsForAlreadyHavePlan4;
        DateInfo dateInfo = this.selectedDate;
        Intrinsics.checkNotNull(dateInfo);
        if (Intrinsics.areEqual(dateInfo.format(), this.planDate)) {
            requireActivity().setResult(101);
            requireActivity().finish();
            return;
        }
        DateInfo dateInfo2 = this.selectedDate;
        Intrinsics.checkNotNull(dateInfo2);
        if (!currentDateHasPlan(dateInfo2.format(), this.calendarList)) {
            changeDate();
            return;
        }
        EditPage editPage = getAcpUtils().getEditPage();
        String cancelBtnText = null;
        String title = (editPage == null || (editPlanDateConfig4 = editPage.getEditPlanDateConfig()) == null || (warmTipsForAlreadyHavePlan4 = editPlanDateConfig4.getWarmTipsForAlreadyHavePlan()) == null) ? null : warmTipsForAlreadyHavePlan4.getTitle();
        EditPage editPage2 = getAcpUtils().getEditPage();
        String content = (editPage2 == null || (editPlanDateConfig3 = editPage2.getEditPlanDateConfig()) == null || (warmTipsForAlreadyHavePlan3 = editPlanDateConfig3.getWarmTipsForAlreadyHavePlan()) == null) ? null : warmTipsForAlreadyHavePlan3.getContent();
        EditPage editPage3 = getAcpUtils().getEditPage();
        String confirmBtnText = (editPage3 == null || (editPlanDateConfig2 = editPage3.getEditPlanDateConfig()) == null || (warmTipsForAlreadyHavePlan2 = editPlanDateConfig2.getWarmTipsForAlreadyHavePlan()) == null) ? null : warmTipsForAlreadyHavePlan2.getConfirmBtnText();
        EditPage editPage4 = getAcpUtils().getEditPage();
        if (editPage4 != null && (editPlanDateConfig = editPage4.getEditPlanDateConfig()) != null && (warmTipsForAlreadyHavePlan = editPlanDateConfig.getWarmTipsForAlreadyHavePlan()) != null) {
            cancelBtnText = warmTipsForAlreadyHavePlan.getCancelBtnText();
        }
        DialogCopyCase dialogCopyCase = new DialogCopyCase(title, content, confirmBtnText, cancelBtnText);
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewUtils.showDialog(contextRequireContext, dialogCopyCase, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment.handleChangeDate.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                MyPlanCalenderFragment.this.changeDate();
            }
        });
    }

    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(getContext(), R.style.MulanLoadingDialog);
        this.dialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.dialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.dismissDialog();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.dialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
        } else {
            mulanLoadingDialog3 = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
    }

    private final boolean isTokenExpired() {
        HybridLoginManager companion = HybridLoginManager.INSTANCE.getInstance();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return companion.isNativeTokenExpire(contextRequireContext, getAuthenticationManager());
    }

    private final void navigatorToAddMyPlanListActivity(DateInfo selectedDate) {
        if (selectedDate == null) {
            return;
        }
        AddMyPlanListParam addMyPlanListParam = new AddMyPlanListParam(EntryAddMyPlanListType.CREATE, selectedDate.format());
        AddMyPlanListActivity.Companion companion = AddMyPlanListActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(companion.createIntent(contextRequireContext, addMyPlanListParam, this)).withAnimations(new SlidingFromRightAnimation())).clearTop().build();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
        ((BaseActivity) fragmentActivityRequireActivity).navigate("", intentNavigationEntryBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToMyPlanPage() {
        try {
            NavigationExecutor navigationExecutor = this.navigator;
            if (navigationExecutor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigator");
                navigationExecutor = null;
            }
            navigationExecutor.navigate(null, getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(MyPlanConstants.MYPLAN_PAGE_DEEPLINK));
            requireActivity().finish();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void observeLiveData() {
        MyPlanCalenderViewModel myPlanCalenderViewModel = this.myPlanCalenderViewModel;
        MyPlanCalenderViewModel myPlanCalenderViewModel2 = null;
        if (myPlanCalenderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel = null;
        }
        myPlanCalenderViewModel.getCalendar().observe(getViewLifecycleOwner(), new MyPlanCalenderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCalenderFragment.observeLiveData$lambda$7(this.f$0, (MyPlanCalendarResponse) obj);
            }
        }));
        MyPlanCalenderViewModel myPlanCalenderViewModel3 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel3 = null;
        }
        myPlanCalenderViewModel3.getCreateMyPlan().observe(getViewLifecycleOwner(), new MyPlanCalenderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCalenderFragment.observeLiveData$lambda$8(this.f$0, (CreateMyPlanResponse) obj);
            }
        }));
        MyPlanCalenderViewModel myPlanCalenderViewModel4 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel4 = null;
        }
        myPlanCalenderViewModel4.getChangeDateMyPlan().observe(getViewLifecycleOwner(), new MyPlanCalenderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCalenderFragment.observeLiveData$lambda$10(this.f$0, (MyPlanChangeDateResponse) obj);
            }
        }));
        MyPlanCalenderViewModel myPlanCalenderViewModel5 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel5 = null;
        }
        myPlanCalenderViewModel5.getShowToast().observe(getViewLifecycleOwner(), new MyPlanCalenderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCalenderFragment.observeLiveData$lambda$11(this.f$0, (ToastCopyCase) obj);
            }
        }));
        MyPlanCalenderViewModel myPlanCalenderViewModel6 = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
        } else {
            myPlanCalenderViewModel2 = myPlanCalenderViewModel6;
        }
        myPlanCalenderViewModel2.getCopyTemplateMyPlan().observe(getViewLifecycleOwner(), new MyPlanCalenderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanCalenderFragment.observeLiveData$lambda$12(this.f$0, (CopyTemplateResponse) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    public static final Unit observeLiveData$lambda$10(final MyPlanCalenderFragment myPlanCalenderFragment, MyPlanChangeDateResponse myPlanChangeDateResponse) {
        String planId;
        String planDate;
        String name;
        String planDateText;
        String planId2;
        String planDate2;
        myPlanCalenderFragment.dismissDialog();
        String code = myPlanChangeDateResponse.getCode();
        if (code == null) {
            Intent intent = new Intent();
            intent.putExtra(EditPlanInfoActivity.ERROR_CODE_CHANGE_DATE_KEY, myPlanChangeDateResponse.getCode());
            myPlanCalenderFragment.requireActivity().setResult(100, intent);
            myPlanCalenderFragment.requireActivity().finish();
        } else {
            int iHashCode = code.hashCode();
            if (iHashCode != -121152040) {
                if (iHashCode != -91599427) {
                    if (iHashCode == 48 && code.equals("0")) {
                        MutableLiveData changePlanData = myPlanCalenderFragment.getSharedViewModel().getChangePlanData();
                        MyPlanChangeDateData data = myPlanChangeDateResponse.getData();
                        if (data == null || (planId = data.getPlanId()) == null) {
                            planId = "";
                        }
                        MyPlanChangeDateData data2 = myPlanChangeDateResponse.getData();
                        if (data2 == null || (planDate = data2.getPlanDate()) == null) {
                            planDate = "";
                        }
                        MyPlanChangeDateData data3 = myPlanChangeDateResponse.getData();
                        if (data3 == null || (name = data3.getName()) == null) {
                            name = "";
                        }
                        MyPlanChangeDateData data4 = myPlanChangeDateResponse.getData();
                        if (data4 == null || (planDateText = data4.getPlanDateText()) == null) {
                            planDateText = "";
                        }
                        MyPlanChangeDateData data5 = myPlanChangeDateResponse.getData();
                        Boolean boolValueOf = data5 != null ? Boolean.valueOf(data5.getCanChangeDate()) : null;
                        MyPlanChangeDateData data6 = myPlanChangeDateResponse.getData();
                        changePlanData.setValue(new ChangePlanData(planId, planDate, name, planDateText, boolValueOf, data6 != null ? Boolean.valueOf(data6.getCanDeletePlan()) : null));
                        MutableLiveData newPlanData = myPlanCalenderFragment.getSharedViewModel().getNewPlanData();
                        MyPlanChangeDateData data7 = myPlanChangeDateResponse.getData();
                        if (data7 == null || (planId2 = data7.getPlanId()) == null) {
                            planId2 = "";
                        }
                        MyPlanChangeDateData data8 = myPlanChangeDateResponse.getData();
                        if (data8 == null || (planDate2 = data8.getPlanDate()) == null) {
                            planDate2 = "";
                        }
                        newPlanData.setValue(new NewPlanData(planId2, planDate2, ""));
                        myPlanCalenderFragment.requireActivity().finish();
                    }
                } else if (code.equals("0602B0003")) {
                    ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
                    Context contextRequireContext = myPlanCalenderFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    errorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext, myPlanCalenderFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$observeLiveData$3$1
                        @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
                        public void clickPositiveButton() {
                            this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                            this.this$0.navigatorToMyPlanPage();
                        }
                    });
                }
                Intent intent2 = new Intent();
                intent2.putExtra(EditPlanInfoActivity.ERROR_CODE_CHANGE_DATE_KEY, myPlanChangeDateResponse.getCode());
                myPlanCalenderFragment.requireActivity().setResult(100, intent2);
                myPlanCalenderFragment.requireActivity().finish();
            } else if (code.equals(ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE)) {
                ErrorCodeCallBackUtils errorCodeCallBackUtils2 = ErrorCodeCallBackUtils.INSTANCE;
                Context contextRequireContext2 = myPlanCalenderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                errorCodeCallBackUtils2.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext2, myPlanCalenderFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$observeLiveData$3$1
                    @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
                    public void clickPositiveButton() {
                        this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                        this.this$0.navigatorToMyPlanPage();
                    }
                });
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra(EditPlanInfoActivity.ERROR_CODE_CHANGE_DATE_KEY, myPlanChangeDateResponse.getCode());
                myPlanCalenderFragment.requireActivity().setResult(100, intent3);
                myPlanCalenderFragment.requireActivity().finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$11(MyPlanCalenderFragment myPlanCalenderFragment, ToastCopyCase toastCopyCase) {
        if (toastCopyCase == null) {
            return Unit.INSTANCE;
        }
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = myPlanCalenderFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        viewUtils.showToast(fragmentActivityRequireActivity, toastCopyCase);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$12(MyPlanCalenderFragment myPlanCalenderFragment, CopyTemplateResponse copyTemplateResponse) {
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder;
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder2;
        CopiedTwoDayPlanTemplateReminder copiedTwoDayPlanTemplateReminder3;
        String code = copyTemplateResponse.getCode();
        String copyTemplateFailedToast = null;
        if (Intrinsics.areEqual(code, "0")) {
            CopyTemplateDataResponse data = copyTemplateResponse.getData();
            if (data != null ? Intrinsics.areEqual(data.getTwoDayPlan(), Boolean.TRUE) : false) {
                MutableLiveData showCopyTemplateDialog = myPlanCalenderFragment.getSharedViewModel().getShowCopyTemplateDialog();
                MyPlanTemplateConfiguration myPlanTemplateConfiguration = myPlanCalenderFragment.getAcpUtils().getMyPlanTemplateConfiguration();
                String title = (myPlanTemplateConfiguration == null || (copiedTwoDayPlanTemplateReminder3 = myPlanTemplateConfiguration.getCopiedTwoDayPlanTemplateReminder()) == null) ? null : copiedTwoDayPlanTemplateReminder3.getTitle();
                MyPlanTemplateConfiguration myPlanTemplateConfiguration2 = myPlanCalenderFragment.getAcpUtils().getMyPlanTemplateConfiguration();
                String message = (myPlanTemplateConfiguration2 == null || (copiedTwoDayPlanTemplateReminder2 = myPlanTemplateConfiguration2.getCopiedTwoDayPlanTemplateReminder()) == null) ? null : copiedTwoDayPlanTemplateReminder2.getMessage();
                MyPlanTemplateConfiguration myPlanTemplateConfiguration3 = myPlanCalenderFragment.getAcpUtils().getMyPlanTemplateConfiguration();
                if (myPlanTemplateConfiguration3 != null && (copiedTwoDayPlanTemplateReminder = myPlanTemplateConfiguration3.getCopiedTwoDayPlanTemplateReminder()) != null) {
                    copyTemplateFailedToast = copiedTwoDayPlanTemplateReminder.getConfirm();
                }
                showCopyTemplateDialog.setValue(new DialogCopyCase(title, message, copyTemplateFailedToast, null, 8, null));
            } else {
                myPlanCalenderFragment.getSharedViewModel().getShowCopyTemplateToast().setValue("0");
            }
            myPlanCalenderFragment.navigatorToMyPlanPage();
        } else if (Intrinsics.areEqual(code, ErrorCodeMessageUtils.COPY_TEMPLATE_PLAN_EXCEED_MAX_LIMIT_CODE)) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanCalenderFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            MyPlanTemplateConfiguration myPlanTemplateConfiguration4 = myPlanCalenderFragment.getAcpUtils().getMyPlanTemplateConfiguration();
            copyTemplateFailedToast = myPlanTemplateConfiguration4 != null ? myPlanTemplateConfiguration4.getAddLimitToast() : null;
            viewUtils.showToast(fragmentActivityRequireActivity, new ToastCopyCase(copyTemplateFailedToast == null ? "" : copyTemplateFailedToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
        } else {
            ViewUtils viewUtils2 = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity2 = myPlanCalenderFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            MyPlanTemplateConfiguration myPlanTemplateConfiguration5 = myPlanCalenderFragment.getAcpUtils().getMyPlanTemplateConfiguration();
            copyTemplateFailedToast = myPlanTemplateConfiguration5 != null ? myPlanTemplateConfiguration5.getCopyTemplateFailedToast() : null;
            viewUtils2.showToast(fragmentActivityRequireActivity2, new ToastCopyCase(copyTemplateFailedToast == null ? "" : copyTemplateFailedToast, MulanBanner.BannerType.ERROR, false, false, 12, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$7(MyPlanCalenderFragment myPlanCalenderFragment, MyPlanCalendarResponse myPlanCalendarResponse) {
        myPlanCalenderFragment.dismissDialog();
        if (myPlanCalendarResponse == null || myPlanCalendarResponse.getData() == null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanCalenderFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        } else {
            CalendarData data = myPlanCalendarResponse.getData();
            myPlanCalenderFragment.calendarData = data;
            DateInfo dateInfoFromString = null;
            if (data == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calendarData");
                data = null;
            }
            List<CalendarDateInfo> dateList = data.getDateList();
            myPlanCalenderFragment.calendarList = dateList;
            SharedPreferenceUtility.putObject(myPlanCalenderFragment.requireContext(), CalenderConst.SERVICE_DATE_LIST, myPlanCalenderFragment.updateDescriptions(dateList, myPlanCalenderFragment.planDate), CalendarDateList.class);
            SharedPreferenceUtility.putString(myPlanCalenderFragment.requireContext(), CalenderConst.SERVICE_TODAY_DATE, myPlanCalendarResponse.getData().getToday());
            String beginDate = myPlanCalendarResponse.getData().getBeginDate();
            myPlanCalenderFragment.startDate = beginDate != null ? new DateInfo(0, 0, 0, 7, null).fromString(beginDate) : null;
            String endDate = myPlanCalendarResponse.getData().getEndDate();
            myPlanCalenderFragment.endDate = endDate != null ? new DateInfo(0, 0, 0, 7, null).fromString(endDate) : null;
            if (Intrinsics.areEqual(myPlanCalenderFragment.entryFrom, ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE) || Intrinsics.areEqual(myPlanCalenderFragment.entryFrom, ENTRY_FROM_TYPE_EDIT_PLAY_INFO)) {
                dateInfoFromString = new DateInfo(0, 0, 0, 7, null).fromString(myPlanCalenderFragment.planDate);
            } else {
                String today = myPlanCalendarResponse.getData().getToday();
                if (today != null) {
                    dateInfoFromString = new DateInfo(0, 0, 0, 7, null).fromString(today);
                }
            }
            myPlanCalenderFragment.selectedDate = dateInfoFromString;
            myPlanCalenderFragment.setPageDate();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    public static final Unit observeLiveData$lambda$8(final MyPlanCalenderFragment myPlanCalenderFragment, CreateMyPlanResponse createMyPlanResponse) {
        CalendarPage calendarPage;
        String createPlanFailedToast;
        myPlanCalenderFragment.dismissDialog();
        String code = createMyPlanResponse.getCode();
        if (code == null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = myPlanCalenderFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            calendarPage = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
            if (calendarPage != null || (createPlanFailedToast = calendarPage.getCreatePlanFailedToast()) == null) {
                createPlanFailedToast = "";
            }
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, createPlanFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
        } else {
            int iHashCode = code.hashCode();
            if (iHashCode != -121152040) {
                if (iHashCode != -91599427) {
                    if (iHashCode == 48 && code.equals("0")) {
                        if (!TextUtils.isEmpty(createMyPlanResponse.getData())) {
                            myPlanCalenderFragment.updateNewPlanData(createMyPlanResponse.getData());
                            myPlanCalenderFragment.requireActivity().finish();
                        }
                    }
                } else if (code.equals("0602B0003")) {
                    ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
                    Context contextRequireContext = myPlanCalenderFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    errorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext, myPlanCalenderFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$observeLiveData$2$1
                        @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
                        public void clickPositiveButton() {
                            this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                            this.this$0.requireActivity().finish();
                        }
                    });
                }
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity2 = myPlanCalenderFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                calendarPage = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
                if (calendarPage != null) {
                    createPlanFailedToast = "";
                } else {
                    createPlanFailedToast = "";
                }
                ViewUtils.showToast$default(viewUtils2, fragmentActivityRequireActivity2, createPlanFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
            } else if (code.equals(ErrorCodeMessageUtils.PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE)) {
                ErrorCodeCallBackUtils errorCodeCallBackUtils2 = ErrorCodeCallBackUtils.INSTANCE;
                Context contextRequireContext2 = myPlanCalenderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                errorCodeCallBackUtils2.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext2, myPlanCalenderFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$observeLiveData$2$1
                    @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
                    public void clickPositiveButton() {
                        this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                        this.this$0.requireActivity().finish();
                    }
                });
            } else {
                ViewUtils viewUtils3 = ViewUtils.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity3 = myPlanCalenderFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                calendarPage = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
                if (calendarPage != null) {
                    createPlanFailedToast = "";
                } else {
                    createPlanFailedToast = "";
                }
                ViewUtils.showToast$default(viewUtils3, fragmentActivityRequireActivity3, createPlanFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$0(MyPlanCalenderFragment myPlanCalenderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanCalenderFragment.finishAndSetResult();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onCreateView$lambda$1(MyPlanCalenderFragment myPlanCalenderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanCalenderFragment.finishAndSetResult();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(MyPlanCalenderFragment myPlanCalenderFragment, CalendarView calendarView, DateInfo dateInfo) {
        BottomButton bottomButton;
        BottomButton bottomButton2;
        BottomButton bottomButton3;
        BottomButton bottomButton4;
        BottomButton bottomButton5;
        Intrinsics.checkNotNullParameter(calendarView, "<unused var>");
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        myPlanCalenderFragment.selectedDate = dateInfo;
        Intrinsics.checkNotNull(dateInfo);
        String str = dateInfo.format();
        if (TextUtils.isEmpty(str) || myPlanCalenderFragment.calendarList.isEmpty()) {
            return Unit.INSTANCE;
        }
        String createPlan = null;
        if (Intrinsics.areEqual(myPlanCalenderFragment.entryFrom, ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE)) {
            if (myPlanCalenderFragment.currentDateHasPlan(str, myPlanCalenderFragment.calendarList)) {
                FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding = myPlanCalenderFragment.binding;
                if (fragmentMyplanCalenderBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanCalenderBinding = null;
                }
                MaterialButton materialButton = fragmentMyplanCalenderBinding.bottomButton;
                CalendarPage calendarPage = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
                if (calendarPage != null && (bottomButton5 = calendarPage.getBottomButton()) != null) {
                    createPlan = bottomButton5.getCheckPlan();
                }
                materialButton.setText(createPlan);
            } else {
                FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding2 = myPlanCalenderFragment.binding;
                if (fragmentMyplanCalenderBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMyplanCalenderBinding2 = null;
                }
                MaterialButton materialButton2 = fragmentMyplanCalenderBinding2.bottomButton;
                CalendarPage calendarPage2 = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
                if (calendarPage2 != null && (bottomButton4 = calendarPage2.getBottomButton()) != null) {
                    createPlan = bottomButton4.getSwitchToBlankDay();
                }
                materialButton2.setText(createPlan);
            }
        } else if (Intrinsics.areEqual(myPlanCalenderFragment.entryFrom, ENTRY_FROM_TYPE_EDIT_PLAY_INFO)) {
            FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding3 = myPlanCalenderFragment.binding;
            if (fragmentMyplanCalenderBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanCalenderBinding3 = null;
            }
            MaterialButton materialButton3 = fragmentMyplanCalenderBinding3.bottomButton;
            CalendarPage calendarPage3 = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
            if (calendarPage3 != null && (bottomButton3 = calendarPage3.getBottomButton()) != null) {
                createPlan = bottomButton3.getEditPlanDate();
            }
            materialButton3.setText(createPlan);
        } else if (Intrinsics.areEqual(myPlanCalenderFragment.entryFrom, ENTRY_FROM_TYPE_TEMPLATE_DETAIL)) {
            FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding4 = myPlanCalenderFragment.binding;
            if (fragmentMyplanCalenderBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanCalenderBinding4 = null;
            }
            MaterialButton materialButton4 = fragmentMyplanCalenderBinding4.bottomButton;
            CalendarPage calendarPage4 = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
            if (calendarPage4 != null && (bottomButton2 = calendarPage4.getBottomButton()) != null) {
                createPlan = bottomButton2.getCopyTemplate();
            }
            materialButton4.setText(createPlan);
        } else {
            FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding5 = myPlanCalenderFragment.binding;
            if (fragmentMyplanCalenderBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanCalenderBinding5 = null;
            }
            MaterialButton materialButton5 = fragmentMyplanCalenderBinding5.bottomButton;
            CalendarPage calendarPage5 = myPlanCalenderFragment.getAcpUtils().getCalendarPage();
            if (calendarPage5 != null && (bottomButton = calendarPage5.getBottomButton()) != null) {
                createPlan = bottomButton.getCreatePlan();
            }
            materialButton5.setText(createPlan);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010a, code lost:
    
        if (r6.getNextDateHasPlan(r0.format(), r6.calendarList) != false) goto L53;
     */
    @com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onCreateView$lambda$3(final com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment r6, android.view.View r7) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment.onCreateView$lambda$3(com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment, android.view.View):void");
    }

    private final void setPageDate() {
        int iIntValue;
        int iIntValue2;
        DateInfo dateInfoFromString;
        try {
            FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding = this.binding;
            FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding2 = null;
            if (fragmentMyplanCalenderBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMyplanCalenderBinding = null;
            }
            CalendarView calendarView = fragmentMyplanCalenderBinding.calendarView;
            DateInfo dateInfo = this.startDate;
            Intrinsics.checkNotNull(dateInfo);
            long jTimeInMillis = dateInfo.timeInMillis();
            DateInfo dateInfo2 = this.endDate;
            Intrinsics.checkNotNull(dateInfo2);
            long jTimeInMillis2 = dateInfo2.timeInMillis();
            DateInfo dateInfo3 = this.selectedDate;
            Intrinsics.checkNotNull(dateInfo3);
            calendarView.setDateRange(jTimeInMillis, jTimeInMillis2, dateInfo3.timeInMillis());
            CalendarData calendarData = this.calendarData;
            if (calendarData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calendarData");
                calendarData = null;
            }
            String today = calendarData.getToday();
            Integer numValueOf = (today == null || (dateInfoFromString = new DateInfo(0, 0, 0, 7, null).fromString(today)) == null) ? null : Integer.valueOf(dateInfoFromString.getMonth());
            if (numValueOf == null || numValueOf.intValue() <= 0) {
                return;
            }
            DateInfo dateInfo4 = this.selectedDate;
            if ((dateInfo4 != null ? Integer.valueOf(dateInfo4.getMonth()) : null) != null) {
                DateInfo dateInfo5 = this.selectedDate;
                Integer numValueOf2 = dateInfo5 != null ? Integer.valueOf(dateInfo5.getMonth()) : null;
                Intrinsics.checkNotNull(numValueOf2);
                if (numValueOf2.intValue() > 0) {
                    DateInfo dateInfo6 = this.selectedDate;
                    Integer numValueOf3 = dateInfo6 != null ? Integer.valueOf(dateInfo6.getMonth()) : null;
                    Intrinsics.checkNotNull(numValueOf3);
                    if (numValueOf3.intValue() < numValueOf.intValue()) {
                        DateInfo dateInfo7 = this.selectedDate;
                        Integer numValueOf4 = dateInfo7 != null ? Integer.valueOf(dateInfo7.getMonth()) : null;
                        Intrinsics.checkNotNull(numValueOf4);
                        iIntValue = numValueOf4.intValue() + 12;
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        DateInfo dateInfo8 = this.selectedDate;
                        Integer numValueOf5 = dateInfo8 != null ? Integer.valueOf(dateInfo8.getMonth()) : null;
                        Intrinsics.checkNotNull(numValueOf5);
                        iIntValue = numValueOf5.intValue();
                        iIntValue2 = numValueOf.intValue();
                    }
                    int i = iIntValue - iIntValue2;
                    FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding3 = this.binding;
                    if (fragmentMyplanCalenderBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMyplanCalenderBinding2 = fragmentMyplanCalenderBinding3;
                    }
                    fragmentMyplanCalenderBinding2.calendarView.setPageSelected(i);
                }
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.dialog;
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

    private final List<CalendarDateInfo> updateDescriptions(List<CalendarDateInfo> dateList, String planDate) {
        List<CalendarDateInfo> list = dateList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CalendarDateInfo calendarDateInfo : list) {
            arrayList.add(CalendarDateInfo.copy$default(calendarDateInfo, null, null, (Intrinsics.areEqual(calendarDateInfo.getDate(), planDate) && Intrinsics.areEqual(calendarDateInfo.getHasPlan(), Boolean.TRUE)) ? getAcpUtils().getCalendarPage().getCurrentPlan() : (Intrinsics.areEqual(calendarDateInfo.getDate(), planDate) || !Intrinsics.areEqual(calendarDateInfo.getHasPlan(), Boolean.TRUE)) ? "" : getAcpUtils().getCalendarPage().getHavePlan(), 3, null));
        }
        return arrayList;
    }

    private final void updateNewPlanData(String planId) {
        MutableLiveData newPlanData = getSharedViewModel().getNewPlanData();
        DateInfo dateInfo = this.selectedDate;
        Intrinsics.checkNotNull(dateInfo);
        newPlanData.setValue(new NewPlanData(planId, dateInfo.format(), !TextUtils.isEmpty(planId) ? MyPlanConstants.SHOW_SUCCESS_TOAST : ""));
    }

    @Override // com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback
    public void addedCallback(AddedSuccessOrFail type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback
    public void dismiss() {
        requireActivity().finish();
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

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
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

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) applicationContext).getMyPlanRevampUIComponent().inject(this);
        this.myPlanCalenderViewModel = (MyPlanCalenderViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanCalenderViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        MyPlanCalenderViewModel myPlanCalenderViewModel = this.myPlanCalenderViewModel;
        if (myPlanCalenderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
            myPlanCalenderViewModel = null;
        }
        lifecycle.addObserver(myPlanCalenderViewModel);
        ComponentActivity componentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = (NavigationExecutor) componentActivityRequireActivity;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CalendarTitle calendarTitle;
        String createPlan;
        CalendarTitle calendarTitle2;
        CalendarTitle calendarTitle3;
        BottomButton bottomButton;
        String createPlan2;
        BottomButton bottomButton2;
        BottomButton bottomButton3;
        BottomButton bottomButton4;
        CalendarTitle calendarTitle4;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = FragmentMyplanCalenderBinding.inflate(inflater, container, false);
        initLoadingDialog();
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding = this.binding;
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding2 = null;
        if (fragmentMyplanCalenderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding = null;
        }
        fragmentMyplanCalenderBinding.outsideView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCalenderFragment.onCreateView$lambda$0(this.f$0, view);
            }
        });
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding3 = this.binding;
        if (fragmentMyplanCalenderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding3 = null;
        }
        fragmentMyplanCalenderBinding3.imgClose.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCalenderFragment.onCreateView$lambda$1(this.f$0, view);
            }
        });
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding4 = this.binding;
        if (fragmentMyplanCalenderBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding4 = null;
        }
        MaterialTextView materialTextView = fragmentMyplanCalenderBinding4.titleTv;
        if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE)) {
            CalendarPage calendarPage = getAcpUtils().getCalendarPage();
            if (calendarPage == null || (calendarTitle4 = calendarPage.getCalendarTitle()) == null) {
                createPlan = null;
            } else {
                createPlan = calendarTitle4.getCheckPlan();
            }
        } else if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_EDIT_PLAY_INFO)) {
            CalendarPage calendarPage2 = getAcpUtils().getCalendarPage();
            if (calendarPage2 == null || (calendarTitle3 = calendarPage2.getCalendarTitle()) == null) {
                createPlan = null;
            } else {
                createPlan = calendarTitle3.getEditPlanDate();
            }
        } else if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_TEMPLATE_DETAIL)) {
            CalendarPage calendarPage3 = getAcpUtils().getCalendarPage();
            if (calendarPage3 == null || (calendarTitle2 = calendarPage3.getCalendarTitle()) == null) {
                createPlan = null;
            } else {
                createPlan = calendarTitle2.getCopyTemplate();
            }
        } else {
            CalendarPage calendarPage4 = getAcpUtils().getCalendarPage();
            if (calendarPage4 == null || (calendarTitle = calendarPage4.getCalendarTitle()) == null) {
                createPlan = null;
            } else {
                createPlan = calendarTitle.getCreatePlan();
            }
        }
        materialTextView.setText(createPlan);
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding5 = this.binding;
        if (fragmentMyplanCalenderBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding5 = null;
        }
        fragmentMyplanCalenderBinding5.calendarView.setOnSingleDateSelectedListener(new Function2() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyPlanCalenderFragment.onCreateView$lambda$2(this.f$0, (CalendarView) obj, (DateInfo) obj2);
            }
        });
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding6 = this.binding;
        if (fragmentMyplanCalenderBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding6 = null;
        }
        MaterialTextView materialTextView2 = fragmentMyplanCalenderBinding6.todayTv;
        CalendarPage calendarPage5 = getAcpUtils().getCalendarPage();
        materialTextView2.setText(calendarPage5 != null ? calendarPage5.getToday() : null);
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding7 = this.binding;
        if (fragmentMyplanCalenderBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding7 = null;
        }
        MaterialButton materialButton = fragmentMyplanCalenderBinding7.bottomButton;
        if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_MYPLAN_PAGE_DATE)) {
            CalendarPage calendarPage6 = getAcpUtils().getCalendarPage();
            if (calendarPage6 == null || (bottomButton4 = calendarPage6.getBottomButton()) == null) {
                createPlan2 = null;
            } else {
                createPlan2 = bottomButton4.getCheckPlan();
            }
        } else if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_EDIT_PLAY_INFO)) {
            CalendarPage calendarPage7 = getAcpUtils().getCalendarPage();
            if (calendarPage7 == null || (bottomButton3 = calendarPage7.getBottomButton()) == null) {
                createPlan2 = null;
            } else {
                createPlan2 = bottomButton3.getEditPlanDate();
            }
        } else if (Intrinsics.areEqual(this.entryFrom, ENTRY_FROM_TYPE_TEMPLATE_DETAIL)) {
            CalendarPage calendarPage8 = getAcpUtils().getCalendarPage();
            if (calendarPage8 == null || (bottomButton2 = calendarPage8.getBottomButton()) == null) {
                createPlan2 = null;
            } else {
                createPlan2 = bottomButton2.getCopyTemplate();
            }
        } else {
            CalendarPage calendarPage9 = getAcpUtils().getCalendarPage();
            if (calendarPage9 == null || (bottomButton = calendarPage9.getBottomButton()) == null) {
                createPlan2 = null;
            } else {
                createPlan2 = bottomButton.getCreatePlan();
            }
        }
        materialButton.setText(createPlan2);
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding8 = this.binding;
        if (fragmentMyplanCalenderBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMyplanCalenderBinding8 = null;
        }
        fragmentMyplanCalenderBinding8.bottomButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCalenderFragment.onCreateView$lambda$3(this.f$0, view);
            }
        });
        FragmentMyplanCalenderBinding fragmentMyplanCalenderBinding9 = this.binding;
        if (fragmentMyplanCalenderBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMyplanCalenderBinding2 = fragmentMyplanCalenderBinding9;
        }
        LinearLayout root = fragmentMyplanCalenderBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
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
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (viewUtils.isNotConnectNetwork(contextRequireContext)) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            ViewUtils.showNotNetworkToast$default(viewUtils, fragmentActivityRequireActivity, MulanBanner.BannerType.ERROR, false, 0.0f, 12, null);
        } else {
            MyPlanCalenderViewModel myPlanCalenderViewModel = this.myPlanCalenderViewModel;
            if (myPlanCalenderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("myPlanCalenderViewModel");
                myPlanCalenderViewModel = null;
            }
            myPlanCalenderViewModel.m2552getCalendar();
        }
        observeLiveData();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
