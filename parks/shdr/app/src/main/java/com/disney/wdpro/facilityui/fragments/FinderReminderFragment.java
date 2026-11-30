package com.disney.wdpro.facilityui.fragments;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.databinding.FragmentFinderReminderBinding;
import com.disney.wdpro.facilityui.fragments.detail.FacilityReminderAdapter;
import com.disney.wdpro.facilityui.fragments.detail.analytics.FinderDetailAnalyticsHelper;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.facilityui.model.jpushModel.JPushCreateReminderScheduleBody;
import com.disney.wdpro.facilityui.model.jpushModel.JPushDeleteReminderScheduleBody;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderReminder;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J&\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u0012\u0010F\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u001a\u0010G\u001a\u00020=2\u0006\u0010H\u001a\u00020A2\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\b\u0010I\u001a\u00020=H\u0002J\b\u0010J\u001a\u00020=H\u0016J\b\u0010K\u001a\u00020=H\u0016J\b\u0010L\u001a\u00020=H\u0016J\u0016\u0010M\u001a\u00020=2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020(0$H\u0016J\u0010\u0010O\u001a\u00020=2\u0006\u0010P\u001a\u00020QH\u0016J\b\u0010R\u001a\u00020=H\u0002J,\u0010S\u001a\u00020=2\u0006\u00104\u001a\u0002052\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020%0$J\u0012\u0010U\u001a\u00020=2\b\u0010V\u001a\u0004\u0018\u00010WH\u0007J\u0012\u0010X\u001a\u00020=2\b\u0010V\u001a\u0004\u0018\u00010YH\u0007J\b\u0010Z\u001a\u00020=H\u0002J\u0016\u0010[\u001a\u00020=2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020(0$H\u0002J\u0010\u0010]\u001a\u00020=2\u0006\u0010^\u001a\u00020_H\u0002J\u0016\u0010)\u001a\u00020=2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020(0$H\u0002J\b\u0010a\u001a\u00020=H\u0002J\u0016\u0010b\u001a\u00020c2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020(0$H\u0002J\u0010\u0010d\u001a\u00020(2\u0006\u0010e\u001a\u00020(H\u0002J\b\u0010f\u001a\u00020_H\u0002J\u0018\u0010g\u001a\u00020=2\u0006\u0010h\u001a\u00020(2\u0006\u0010i\u001a\u00020jH\u0002J\b\u0010k\u001a\u00020=H\u0002J\b\u0010l\u001a\u00020=H\u0002J\b\u0010m\u001a\u00020(H\u0002J\u001a\u0010n\u001a\u00020(2\u0006\u0010o\u001a\u00020(2\b\b\u0001\u0010p\u001a\u00020qH\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/FinderReminderFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FacilityReminderAdapterListener;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "finderReminderCallManager", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;", "getFinderReminderCallManager", "()Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;", "setFinderReminderCallManager", "(Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;)V", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "setBus", "(Lcom/squareup/otto/StickyEventBus;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "reminderTimes", "", "Lcom/disney/wdpro/facilityui/model/FinderDetailShowTimeItem;", "cacheScheduleIds", "", "", "cacheReminderTimes", "facilityId", "facilityName", "isRegistered", "", "isNeedReceiveDsp", "isTheaterShows", "isOnlyDeleteReminderTimeCall", "isModifyReminder", "cacheReminderState", "Lcom/disney/wdpro/facilityui/model/ReminderState;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "finderDetailAnalyticsHelper", "Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailAnalyticsHelper;", "reminderAdapter", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter;", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentFinderReminderBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onActivityCreated", "onViewCreated", "view", "initCacheReminderState", "onStart", "onResume", "onPause", "updateSubmitButtonStatus", "remindTimes", "showReminderTimeToast", "toastType", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FinderReminderToastType;", "initListener", "setShowTimes", "showTimes", "onCreateJPushReminderScheduleEvent", "event", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$CreateJPushReminderScheduleEvent;", "onDeleteJPushReminderScheduleEvent", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$DeleteJPushReminderScheduleEvent;", "handleSaveReminder", "callCreateReminderScheduleApi", "selectTimes", "updateSelectionTimes", "reminderScopeMinutes", "", "scheduleIds", "clearCacheReminderTimes", "buildJPushCreateReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody;", "buildReminderTimeStr", "selectTime", "getReminderSpanMinute", "showReminderToast", "title", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "checkSelectedStates", "analyticsCreateReminderSuccess", "buildCreateReminderSuccessToastCopy", "buildAcpConfigCopy", "configCopy", "defaultResId", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderReminderFragment extends DialogFragment implements FacilityReminderAdapter.FacilityReminderAdapterListener {

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AnalyticsHelper analyticsHelper;

    @Inject
    public StickyEventBus bus;
    private ReminderState cacheReminderState;
    private FinderDetailAnalyticsHelper finderDetailAnalyticsHelper;
    private FinderItem finderItem;

    @Inject
    public FinderReminderCallManager finderReminderCallManager;
    private boolean isModifyReminder;
    private boolean isNeedReceiveDsp;
    private boolean isOnlyDeleteReminderTimeCall;
    private boolean isRegistered;
    private boolean isTheaterShows;
    private FacilityReminderAdapter reminderAdapter;

    @Inject
    public Time time;
    private FragmentFinderReminderBinding viewBinding;
    private List<? extends FinderDetailShowTimeItem> reminderTimes = CollectionsKt.emptyList();
    private List<String> cacheScheduleIds = new ArrayList();
    private List<String> cacheReminderTimes = new ArrayList();
    private String facilityId = "";
    private String facilityName = "";

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FacilityReminderAdapter.FinderReminderToastType.values().length];
            try {
                iArr[FacilityReminderAdapter.FinderReminderToastType.OUT_TIME_TOAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacilityReminderAdapter.FinderReminderToastType.SCOPE_TIME_TOAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacilityReminderAdapter.FinderReminderToastType.ERROR_TOAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void analyticsCreateReminderSuccess() {
        FinderDetailAnalyticsHelper.SettingReminderToastCode settingReminderToastCode = this.isModifyReminder ? FinderDetailAnalyticsHelper.SettingReminderToastCode.EDIT_TIME_REMINDER_SUCCESSFULLY : FinderDetailAnalyticsHelper.SettingReminderToastCode.SET_TIME_REMINDER_SUCCESSFULLY;
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper;
        if (finderDetailAnalyticsHelper != null) {
            finderDetailAnalyticsHelper.analyticsSettingReminderAlertViewEvent(this.finderItem, settingReminderToastCode);
        }
    }

    private final String buildAcpConfigCopy(String configCopy, int defaultResId) {
        if (!TextUtils.isEmpty(configCopy)) {
            return configCopy;
        }
        String string = requireContext().getString(defaultResId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String buildCreateReminderSuccessToastCopy() {
        if (this.isModifyReminder) {
            return buildAcpConfigCopy(getAcpUtils().getFinderReminderNotification().getModifyReminderSuccess(), R.string.finder_set_reminder_update_succsee);
        }
        return buildAcpConfigCopy(this.isNeedReceiveDsp ? getAcpUtils().getFinderReminderNotification().getSetReminderSuccessWithDSP() : getAcpUtils().getFinderReminderNotification().getSetReminderSuccessWithoutDSP(), this.isNeedReceiveDsp ? R.string.finder_set_reminder_success : R.string.finder_set_reminder_success_no_dsp);
    }

    private final JPushCreateReminderScheduleBody buildJPushCreateReminderScheduleBody(List<String> selectTimes) {
        String string = SharedPreferenceUtility.getString(requireContext(), JPushConstant.REG_ID, "");
        ArrayList arrayList = new ArrayList();
        String str = FinderReminderUtil.DEEPLINK_FINDER_DETAIL_HOST + this.facilityId;
        int size = selectTimes.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new JPushCreateReminderScheduleBody.NotificationPushItem(this.isNeedReceiveDsp ? getAcpUtils().getFinderReminderNotification().getReminderMessageWithDSPTitle() : getAcpUtils().getFinderReminderNotification().getReminderMessageWithoutDSPTitle(), FinderReminderUtil.INSTANCE.buildReminderNotificationMsg(this.isNeedReceiveDsp, getAcpUtils().getFinderReminderNotification(), this.facilityName, selectTimes.get(i)), buildReminderTimeStr(selectTimes.get(i))));
        }
        Intrinsics.checkNotNull(string);
        return new JPushCreateReminderScheduleBody(string, str, arrayList);
    }

    private final String buildReminderTimeStr(String selectTime) {
        String str = getTime().getServiceDateFormatter().format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return FinderReminderUtil.INSTANCE.formatReminderTime(str + " " + selectTime + ":00", getReminderSpanMinute());
    }

    private final void cacheReminderTimes(List<String> scheduleIds) {
        List<ReminderState.ReminderItem> reminders;
        List<ReminderState.ReminderItem> reminders2;
        List<ReminderState.ReminderItem> reminders3;
        List<String> list = scheduleIds;
        if (list.isEmpty()) {
            return;
        }
        this.cacheReminderTimes.clear();
        List<String> list2 = this.cacheReminderTimes;
        FacilityReminderAdapter facilityReminderAdapter = this.reminderAdapter;
        Object obj = null;
        if (facilityReminderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter = null;
        }
        list2.addAll(facilityReminderAdapter.getSelectTimes());
        this.cacheScheduleIds.clear();
        this.cacheScheduleIds.addAll(list);
        String str = this.facilityId;
        Date date = new Date();
        String str2 = this.facilityName;
        boolean z = this.isNeedReceiveDsp;
        FacilityReminderAdapter facilityReminderAdapter2 = this.reminderAdapter;
        if (facilityReminderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter2 = null;
        }
        ReminderState.ReminderItem reminderItem = new ReminderState.ReminderItem(str, date, str2, z, facilityReminderAdapter2.getSelectTimes(), scheduleIds);
        ReminderState reminderState = this.cacheReminderState;
        if (reminderState != null && (reminders3 = reminderState.getReminders()) != null) {
            for (Object obj2 : reminders3) {
                if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj2).getFacilityId(), this.facilityId)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (ReminderState.ReminderItem) obj;
        }
        ReminderState reminderState2 = this.cacheReminderState;
        if (reminderState2 != null && (reminders2 = reminderState2.getReminders()) != null) {
            TypeIntrinsics.asMutableCollection(reminders2).remove(obj);
        }
        ReminderState reminderState3 = this.cacheReminderState;
        if (reminderState3 != null && (reminders = reminderState3.getReminders()) != null) {
            reminders.add(reminderItem);
        }
        SharedPreferenceUtility.putObject(requireContext(), FinderReminderUtil.INSTANCE.reminderStateKey(getTime()), this.cacheReminderState, ReminderState.class);
    }

    private final void callCreateReminderScheduleApi(List<String> selectTimes) {
        if (selectTimes.isEmpty()) {
            return;
        }
        getFinderReminderCallManager().createJPushReminderScheduleApi(buildJPushCreateReminderScheduleBody(selectTimes));
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper;
        if (finderDetailAnalyticsHelper != null) {
            finderDetailAnalyticsHelper.analyticsSettingReminderSaveEvent(this.finderItem, selectTimes);
        }
    }

    private final void checkSelectedStates() {
        if (this.reminderTimes.isEmpty()) {
            return;
        }
        List<? extends FinderDetailShowTimeItem> list = this.reminderTimes;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String timeText = ((FinderDetailShowTimeItem) it.next()).getTimeText();
            if (timeText != null) {
                arrayList.add(timeText);
            }
        }
        List<String> listFindCommonTime = FinderReminderUtil.INSTANCE.findCommonTime(this.cacheReminderTimes, CollectionsKt.toMutableList((Collection) arrayList));
        FacilityReminderAdapter facilityReminderAdapter = this.reminderAdapter;
        FacilityReminderAdapter facilityReminderAdapter2 = null;
        if (facilityReminderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter = null;
        }
        Intrinsics.checkNotNull(listFindCommonTime, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        facilityReminderAdapter.setSelectTimes(TypeIntrinsics.asMutableList(listFindCommonTime));
        FacilityReminderAdapter facilityReminderAdapter3 = this.reminderAdapter;
        if (facilityReminderAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
        } else {
            facilityReminderAdapter2 = facilityReminderAdapter3;
        }
        facilityReminderAdapter2.notifyDataSetChanged();
        updateSubmitButtonStatus(listFindCommonTime);
    }

    private final void clearCacheReminderTimes() {
        List<ReminderState.ReminderItem> reminders;
        List<ReminderState.ReminderItem> reminders2;
        ReminderState reminderState = this.cacheReminderState;
        Object obj = null;
        if (reminderState != null && (reminders2 = reminderState.getReminders()) != null) {
            for (Object obj2 : reminders2) {
                if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj2).getFacilityId(), this.facilityId)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (ReminderState.ReminderItem) obj;
        }
        ReminderState reminderState2 = this.cacheReminderState;
        if (reminderState2 != null && (reminders = reminderState2.getReminders()) != null) {
            TypeIntrinsics.asMutableCollection(reminders).remove(obj);
        }
        SharedPreferenceUtility.putObject(requireContext(), FinderReminderUtil.INSTANCE.reminderStateKey(getTime()), this.cacheReminderState, ReminderState.class);
    }

    private final long getReminderSpanMinute() {
        boolean z = this.isTheaterShows;
        String reminderSpan = getAcpUtils().getFinderReminder().getReminderSpan();
        return z ? Long.parseLong(reminderSpan) + 11 : Long.parseLong(reminderSpan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    public final void handleSaveReminder() {
        boolean z;
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        FacilityReminderAdapter facilityReminderAdapter = this.reminderAdapter;
        FacilityReminderAdapter facilityReminderAdapter2 = null;
        if (facilityReminderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter = null;
        }
        if (finderReminderUtil.isTimeOut(facilityReminderAdapter.getSelectTimes())) {
            updateSelectionTimes(getReminderSpanMinute());
            showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType.OUT_TIME_TOAST);
            return;
        }
        if (this.isTheaterShows) {
            FacilityReminderAdapter facilityReminderAdapter3 = this.reminderAdapter;
            if (facilityReminderAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
                facilityReminderAdapter3 = null;
            }
            if (finderReminderUtil.checkTimeScope(facilityReminderAdapter3.getSelectTimes(), 11L)) {
                updateSelectionTimes(getReminderSpanMinute());
                showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType.OUT_TIME_TOAST);
                return;
            }
        }
        FacilityReminderAdapter facilityReminderAdapter4 = this.reminderAdapter;
        if (facilityReminderAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter4 = null;
        }
        if (finderReminderUtil.checkTimeScope(facilityReminderAdapter4.getSelectTimes(), getReminderSpanMinute())) {
            updateSelectionTimes(getReminderSpanMinute());
            showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType.SCOPE_TIME_TOAST);
            return;
        }
        FacilityReminderAdapter facilityReminderAdapter5 = this.reminderAdapter;
        if (facilityReminderAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter5 = null;
        }
        if (facilityReminderAdapter5.getSelectTimes().size() <= 0 || this.cacheReminderTimes.size() <= 0) {
            z = false;
        } else {
            FacilityReminderAdapter facilityReminderAdapter6 = this.reminderAdapter;
            if (facilityReminderAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
                facilityReminderAdapter6 = null;
            }
            if (facilityReminderAdapter6.getSelectTimes().containsAll(this.cacheReminderTimes)) {
                z = false;
            } else {
                z = true;
            }
        }
        this.isModifyReminder = z;
        if (this.cacheScheduleIds.isEmpty()) {
            FacilityReminderAdapter facilityReminderAdapter7 = this.reminderAdapter;
            if (facilityReminderAdapter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            } else {
                facilityReminderAdapter2 = facilityReminderAdapter7;
            }
            callCreateReminderScheduleApi(facilityReminderAdapter2.getSelectTimes());
            return;
        }
        FacilityReminderAdapter facilityReminderAdapter8 = this.reminderAdapter;
        if (facilityReminderAdapter8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
        } else {
            facilityReminderAdapter2 = facilityReminderAdapter8;
        }
        if (facilityReminderAdapter2.getSelectTimes().isEmpty()) {
            this.isOnlyDeleteReminderTimeCall = true;
        }
        getFinderReminderCallManager().deleteJPushReminderScheduleApi(new JPushDeleteReminderScheduleBody(this.cacheScheduleIds));
    }

    private final void initCacheReminderState() {
        Object obj = null;
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(requireContext(), FinderReminderUtil.INSTANCE.reminderStateKey(getTime()), null, ReminderState.class);
        this.cacheReminderState = reminderState;
        if (reminderState == null) {
            this.cacheReminderState = new ReminderState(null, 1, null);
            return;
        }
        Intrinsics.checkNotNull(reminderState);
        if (CollectionsUtils.isNullOrEmpty(reminderState.getReminders())) {
            return;
        }
        ReminderState reminderState2 = this.cacheReminderState;
        Intrinsics.checkNotNull(reminderState2);
        for (Object obj2 : reminderState2.getReminders()) {
            if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj2).getFacilityId(), this.facilityId)) {
                obj = obj2;
                break;
            }
        }
        ReminderState.ReminderItem reminderItem = (ReminderState.ReminderItem) obj;
        if (reminderItem != null && !CollectionsUtils.isNullOrEmpty(reminderItem.getShowTimes())) {
            this.cacheReminderTimes.addAll(reminderItem.getShowTimes());
        }
        if (reminderItem == null || CollectionsUtils.isNullOrEmpty(reminderItem.getJPushScheduleIds())) {
            return;
        }
        this.cacheScheduleIds.addAll(reminderItem.getJPushScheduleIds());
    }

    private final void initListener() {
        FinderReminder finderReminder = getAcpUtils().getFinderReminder();
        FacilityReminderAdapter facilityReminderAdapter = null;
        if (finderReminder != null) {
            FragmentFinderReminderBinding fragmentFinderReminderBinding = this.viewBinding;
            if (fragmentFinderReminderBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFinderReminderBinding = null;
            }
            fragmentFinderReminderBinding.reminderTitle.setText(finderReminder.getReminderTitle());
            FragmentFinderReminderBinding fragmentFinderReminderBinding2 = this.viewBinding;
            if (fragmentFinderReminderBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFinderReminderBinding2 = null;
            }
            fragmentFinderReminderBinding2.reminderTip.setText(FinderReminderUtil.INSTANCE.buildFinderReminderDialogHintMsg(finderReminder.getReminderTip(), String.valueOf(getReminderSpanMinute())));
            FragmentFinderReminderBinding fragmentFinderReminderBinding3 = this.viewBinding;
            if (fragmentFinderReminderBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentFinderReminderBinding3 = null;
            }
            fragmentFinderReminderBinding3.setReminder.setText(finderReminder.getReminderSave());
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int i = R.layout.finder_reminder_item;
        long reminderSpanMinute = getReminderSpanMinute();
        boolean z = this.isTheaterShows;
        List<? extends FinderDetailShowTimeItem> list = this.reminderTimes;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem>");
        FacilityReminderAdapter facilityReminderAdapter2 = new FacilityReminderAdapter(contextRequireContext, i, reminderSpanMinute, z, TypeIntrinsics.asMutableList(list));
        this.reminderAdapter = facilityReminderAdapter2;
        facilityReminderAdapter2.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.FinderReminderFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinderReminderFragment.initListener$lambda$2(((Integer) obj).intValue());
            }
        });
        FacilityReminderAdapter facilityReminderAdapter3 = this.reminderAdapter;
        if (facilityReminderAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter3 = null;
        }
        facilityReminderAdapter3.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.FinderReminderFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FinderReminderFragment.initListener$lambda$3(((Integer) obj).intValue()));
            }
        });
        FacilityReminderAdapter facilityReminderAdapter4 = this.reminderAdapter;
        if (facilityReminderAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter4 = null;
        }
        facilityReminderAdapter4.setFacilityReminderAdapterListener(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        FragmentFinderReminderBinding fragmentFinderReminderBinding4 = this.viewBinding;
        if (fragmentFinderReminderBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderReminderBinding4 = null;
        }
        fragmentFinderReminderBinding4.reminderList.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView = fragmentFinderReminderBinding4.reminderList;
        FacilityReminderAdapter facilityReminderAdapter5 = this.reminderAdapter;
        if (facilityReminderAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
        } else {
            facilityReminderAdapter = facilityReminderAdapter5;
        }
        recyclerView.setAdapter(facilityReminderAdapter);
        checkSelectedStates();
        fragmentFinderReminderBinding4.reminderClose.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderReminderFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderReminderFragment.initListener$lambda$5$lambda$4(this.f$0, view);
            }
        });
        fragmentFinderReminderBinding4.setReminder.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FinderReminderFragment$initListener$4$2
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                this.this$0.handleSaveReminder();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$2(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initListener$lambda$3(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initListener$lambda$5$lambda$4(FinderReminderFragment finderReminderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderReminderFragment.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void showReminderToast(String title, MulanBanner.BannerType bannerType) {
        MulanBanner.from(title, getActivity()).setBannerType(bannerType).setAutoCancelTime(3000).withMessageMultiLine().show();
    }

    private final void updateSelectionTimes(long reminderScopeMinutes) {
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        FacilityReminderAdapter facilityReminderAdapter = this.reminderAdapter;
        FacilityReminderAdapter facilityReminderAdapter2 = null;
        if (facilityReminderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter = null;
        }
        List<String> effectiveReminderTimes = finderReminderUtil.getEffectiveReminderTimes(facilityReminderAdapter.getSelectTimes(), reminderScopeMinutes);
        FacilityReminderAdapter facilityReminderAdapter3 = this.reminderAdapter;
        if (facilityReminderAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter3 = null;
        }
        facilityReminderAdapter3.getSelectTimes().clear();
        FacilityReminderAdapter facilityReminderAdapter4 = this.reminderAdapter;
        if (facilityReminderAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter4 = null;
        }
        facilityReminderAdapter4.getSelectTimes().addAll(effectiveReminderTimes);
        FacilityReminderAdapter facilityReminderAdapter5 = this.reminderAdapter;
        if (facilityReminderAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
            facilityReminderAdapter5 = null;
        }
        updateSubmitButtonStatus(facilityReminderAdapter5.getSelectTimes());
        FacilityReminderAdapter facilityReminderAdapter6 = this.reminderAdapter;
        if (facilityReminderAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
        } else {
            facilityReminderAdapter2 = facilityReminderAdapter6;
        }
        facilityReminderAdapter2.notifyDataSetChanged();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final StickyEventBus getBus() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FinderReminderCallManager getFinderReminderCallManager() {
        FinderReminderCallManager finderReminderCallManager = this.finderReminderCallManager;
        if (finderReminderCallManager != null) {
            return finderReminderCallManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderReminderCallManager");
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Window window2;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
        this.finderDetailAnalyticsHelper = new FinderDetailAnalyticsHelper(getAnalyticsHelper(), FinderDetailAnalyticsHelper.FinderPageCode.FINDER_DETAIL_PAGE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
    }

    @Subscribe
    public final void onCreateJPushReminderScheduleEvent(FinderReminderCallManager.CreateJPushReminderScheduleEvent event) {
        if (event == null || !event.isSuccess() || event.getPayload() == null || event.getPayload().getScheduleIds().isEmpty()) {
            showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType.ERROR_TOAST);
        } else {
            cacheReminderTimes(event.getPayload().getScheduleIds());
            showReminderToast(buildCreateReminderSuccessToastCopy(), MulanBanner.BannerType.SUCCESS);
            analyticsCreateReminderSuccess();
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Window window2;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        FragmentFinderReminderBinding fragmentFinderReminderBinding = null;
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.windowAnimations = R.style.bottomFilter_animation;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        FragmentFinderReminderBinding fragmentFinderReminderBindingInflate = FragmentFinderReminderBinding.inflate(inflater);
        this.viewBinding = fragmentFinderReminderBindingInflate;
        if (fragmentFinderReminderBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFinderReminderBinding = fragmentFinderReminderBindingInflate;
        }
        ConstraintLayout root = fragmentFinderReminderBinding.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Subscribe
    public final void onDeleteJPushReminderScheduleEvent(FinderReminderCallManager.DeleteJPushReminderScheduleEvent event) {
        if (event == null || !event.isSuccess() || event.getPayload() == null) {
            showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType.ERROR_TOAST);
            dismiss();
            return;
        }
        if (!this.isOnlyDeleteReminderTimeCall) {
            FacilityReminderAdapter facilityReminderAdapter = this.reminderAdapter;
            if (facilityReminderAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reminderAdapter");
                facilityReminderAdapter = null;
            }
            callCreateReminderScheduleApi(facilityReminderAdapter.getSelectTimes());
            return;
        }
        this.isOnlyDeleteReminderTimeCall = false;
        clearCacheReminderTimes();
        showReminderToast(buildAcpConfigCopy(getAcpUtils().getFinderReminderNotification().getModifyReminderSuccess(), R.string.finder_set_reminder_update_succsee), MulanBanner.BannerType.SUCCESS);
        FinderDetailAnalyticsHelper finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper;
        if (finderDetailAnalyticsHelper != null) {
            finderDetailAnalyticsHelper.analyticsSettingReminderAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.SettingReminderToastCode.EDIT_TIME_REMINDER_SUCCESSFULLY);
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onPause() {
        super.onPause();
        if (this.isRegistered) {
            getBus().unregister(this);
            this.isRegistered = false;
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentPause(this);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (!this.isRegistered) {
            getBus().register(this);
            this.isRegistered = true;
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        finderReminderUtil.clearNotExpiredReminderTime(contextRequireContext, getTime(), this.facilityId, getReminderSpanMinute());
        initCacheReminderState();
        initListener();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setBus(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final void setFinderReminderCallManager(FinderReminderCallManager finderReminderCallManager) {
        Intrinsics.checkNotNullParameter(finderReminderCallManager, "<set-?>");
        this.finderReminderCallManager = finderReminderCallManager;
    }

    public final void setShowTimes(FinderItem finderItem, boolean isNeedReceiveDsp, boolean isTheaterShows, List<? extends FinderDetailShowTimeItem> showTimes) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(showTimes, "showTimes");
        this.finderItem = finderItem;
        this.isNeedReceiveDsp = isNeedReceiveDsp;
        this.isTheaterShows = isTheaterShows;
        this.facilityId = finderItem.getId();
        this.facilityName = finderItem.getName();
        this.reminderTimes = showTimes;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityReminderAdapter.FacilityReminderAdapterListener
    public void showReminderTimeToast(FacilityReminderAdapter.FinderReminderToastType toastType) {
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        int i = WhenMappings.$EnumSwitchMapping$0[toastType.ordinal()];
        if (i == 1) {
            showReminderToast(buildAcpConfigCopy(getAcpUtils().getFinderReminderNotification().getShowTimeExpired(), R.string.finder_set_reminder_out_time), MulanBanner.BannerType.WARNING);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            showReminderToast(buildAcpConfigCopy(getAcpUtils().getFinderReminderNotification().getSetReminderFailed(), R.string.finder_set_reminder_faild), MulanBanner.BannerType.WARNING);
        } else {
            showReminderToast(buildAcpConfigCopy(getAcpUtils().getFinderReminderNotification().getShowTimeWillStart(), R.string.finder_set_reminder_scope_time), MulanBanner.BannerType.WARNING);
            FinderDetailAnalyticsHelper finderDetailAnalyticsHelper = this.finderDetailAnalyticsHelper;
            if (finderDetailAnalyticsHelper != null) {
                finderDetailAnalyticsHelper.analyticsSettingReminderAlertViewEvent(this.finderItem, FinderDetailAnalyticsHelper.SettingReminderToastCode.SHOW_IS_GOING_TO_BEGIN);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.FacilityReminderAdapter.FacilityReminderAdapterListener
    public void updateSubmitButtonStatus(List<String> remindTimes) {
        Intrinsics.checkNotNullParameter(remindTimes, "remindTimes");
        FragmentFinderReminderBinding fragmentFinderReminderBinding = this.viewBinding;
        if (fragmentFinderReminderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFinderReminderBinding = null;
        }
        fragmentFinderReminderBinding.setReminder.setEnabled((this.cacheReminderTimes.isEmpty() && remindTimes.isEmpty()) ? false : true);
    }
}
