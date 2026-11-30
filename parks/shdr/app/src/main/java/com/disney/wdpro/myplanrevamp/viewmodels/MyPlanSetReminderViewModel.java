package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.facilityui.model.jpushModel.JPushCreateReminderScheduleBody;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderReminderNotification;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020)H\u0007J\u0016\u0010+\u001a\u00020)2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u0016\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020\u0014J\u0006\u00104\u001a\u00020)J\u0016\u0010\u001f\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0012\u00105\u001a\u00020)2\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u00106\u001a\u00020)2\u0006\u00107\u001a\u000208H\u0007J \u00109\u001a\u00020)2\b\u00103\u001a\u0004\u0018\u00010\u00142\f\u0010:\u001a\b\u0012\u0004\u0012\u00020/0\u0013H\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u00103\u001a\u00020\u0014H\u0002J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020/0\u00132\u0006\u00103\u001a\u00020\u0014H\u0002J\u0018\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020\u001eH\u0002J,\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020/0\u00132\f\u0010E\u001a\b\u0012\u0004\u0012\u00020/0\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSetReminderViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "time", "Lcom/disney/wdpro/commons/Time;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "reminderCallManager", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/commons/Time;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "_planReminderList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "planReminderList", "Landroidx/lifecycle/LiveData;", "getPlanReminderList", "()Landroidx/lifecycle/LiveData;", "_showToast", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "getShowToast", "_updateSetReminderBtnStatus", "", "updateSetReminderBtnStatus", "getUpdateSetReminderBtnStatus", "_isSetReminderSuccess", "isSetReminderSuccess", "reminderApiRetryLimit", "", "currentSubmitReminderModel", "submitReminderList", "", "onCleared", "", "onCreate", "refreshPlanReminderList", "reminderList", "showReminderToast", "message", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "updateReminderList", "myPlanReminderModel", "handleSaveReminder", "callSettingReminderService", "onCreateJPushReminderScheduleEvent", "event", "Lcom/disney/wdpro/facilityui/manager/FinderReminderCallManager$CreateJPushReminderScheduleEvent;", "saveSetSuccessReminder", "jPushScheduleIds", "buildJPushCreateReminderScheduleBody", "Lcom/disney/wdpro/facilityui/model/jpushModel/JPushCreateReminderScheduleBody;", "getSelectTimes", "buildReminderTimeStr", "selectTime", "isTheaterShows", "cacheReminderTimes", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "selectTimes", "scheduleIds", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSetReminderViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _isSetReminderSuccess;
    private final MutableLiveData _planReminderList;
    private final MutableLiveData _showToast;
    private final MutableLiveData _updateSetReminderBtnStatus;
    private final ACPUtils acpUtils;
    private final Context context;
    private MyPlanReminderModel currentSubmitReminderModel;
    private final StickyEventBus eventBus;
    private final LiveData isSetReminderSuccess;
    private final MyPlanTrackingHelper myPlanTrackingHelper;
    private final LiveData planReminderList;
    private int reminderApiRetryLimit;
    private final FinderReminderCallManager reminderCallManager;
    private final LiveData showToast;
    private final List<MyPlanReminderModel> submitReminderList;
    private final Time time;
    private final LiveData updateSetReminderBtnStatus;

    @Inject
    public MyPlanSetReminderViewModel(Context context, ACPUtils acpUtils, Time time, StickyEventBus eventBus, FinderReminderCallManager reminderCallManager, MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(reminderCallManager, "reminderCallManager");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        this.context = context;
        this.acpUtils = acpUtils;
        this.time = time;
        this.eventBus = eventBus;
        this.reminderCallManager = reminderCallManager;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._planReminderList = mutableLiveData;
        this.planReminderList = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showToast = mutableLiveData2;
        this.showToast = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._updateSetReminderBtnStatus = mutableLiveData3;
        this.updateSetReminderBtnStatus = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._isSetReminderSuccess = mutableLiveData4;
        this.isSetReminderSuccess = mutableLiveData4;
        this.submitReminderList = new ArrayList();
        eventBus.register(this);
    }

    private final JPushCreateReminderScheduleBody buildJPushCreateReminderScheduleBody(MyPlanReminderModel myPlanReminderModel) {
        String string = SharedPreferenceUtility.getString(this.context, JPushConstant.REG_ID, "");
        ArrayList arrayList = new ArrayList();
        String str = FinderReminderUtil.DEEPLINK_FINDER_DETAIL_HOST + myPlanReminderModel.getFacilityId();
        List<String> selectTimes = getSelectTimes(myPlanReminderModel);
        int size = selectTimes.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new JPushCreateReminderScheduleBody.NotificationPushItem(this.acpUtils.getFinderReminderNotification().getReminderMessageWithoutDSPTitle(), FinderReminderUtil.INSTANCE.buildReminderNotificationMsg(false, this.acpUtils.getFinderReminderNotification(), myPlanReminderModel.getFinderItem().getName(), selectTimes.get(i)), buildReminderTimeStr(selectTimes.get(i), myPlanReminderModel.isTheaterShow())));
        }
        Intrinsics.checkNotNull(string);
        return new JPushCreateReminderScheduleBody(string, str, arrayList);
    }

    private final String buildReminderTimeStr(String selectTime, boolean isTheaterShows) {
        String str = this.time.getServiceDateFormatter().format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return FinderReminderUtil.INSTANCE.formatReminderTime(str + " " + selectTime + ":00", MyPlanFacilityAdapterUtils.INSTANCE.getReminderSpanMinute(this.acpUtils, isTheaterShows));
    }

    private final void cacheReminderTimes(FinderItem finderItem, List<String> selectTimes, List<String> scheduleIds) {
        if (scheduleIds.isEmpty()) {
            return;
        }
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Date date = new Date();
        String name = finderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ReminderState.ReminderItem reminderItem = new ReminderState.ReminderItem(id, date, name, false, selectTimes, scheduleIds);
        ReminderState cacheReminderState = MyPlanFacilityAdapterUtils.INSTANCE.getCacheReminderState(this.context, this.time);
        for (Object obj : cacheReminderState.getReminders()) {
            if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj).getFacilityId(), finderItem.getId())) {
                TypeIntrinsics.asMutableCollection(cacheReminderState.getReminders()).remove((ReminderState.ReminderItem) obj);
                cacheReminderState.getReminders().add(reminderItem);
                SharedPreferenceUtility.putObject(this.context, FinderReminderUtil.INSTANCE.reminderStateKey(this.time), cacheReminderState, ReminderState.class);
            }
        }
        obj = null;
        TypeIntrinsics.asMutableCollection(cacheReminderState.getReminders()).remove((ReminderState.ReminderItem) obj);
        cacheReminderState.getReminders().add(reminderItem);
        SharedPreferenceUtility.putObject(this.context, FinderReminderUtil.INSTANCE.reminderStateKey(this.time), cacheReminderState, ReminderState.class);
    }

    private final void callSettingReminderService(MyPlanReminderModel myPlanReminderModel) {
        if (myPlanReminderModel == null) {
            return;
        }
        JPushCreateReminderScheduleBody jPushCreateReminderScheduleBodyBuildJPushCreateReminderScheduleBody = buildJPushCreateReminderScheduleBody(myPlanReminderModel);
        this.currentSubmitReminderModel = myPlanReminderModel;
        this.reminderCallManager.createJPushReminderScheduleApi(jPushCreateReminderScheduleBodyBuildJPushCreateReminderScheduleBody);
    }

    private final List<String> getSelectTimes(MyPlanReminderModel myPlanReminderModel) {
        List<String> showTimes;
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.TRUE) && !myPlanReminderModel.getSelectTimes().isEmpty()) {
            arrayList.addAll(myPlanReminderModel.getSelectTimes());
            return arrayList;
        }
        if (Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.FALSE) && (showTimes = myPlanReminderModel.getShowTimes()) != null && !showTimes.isEmpty()) {
            arrayList.addAll(myPlanReminderModel.getShowTimes());
        }
        return arrayList;
    }

    private final void saveSetSuccessReminder(MyPlanReminderModel myPlanReminderModel, List<String> jPushScheduleIds) {
        if (myPlanReminderModel == null) {
            return;
        }
        cacheReminderTimes(myPlanReminderModel.getFinderItem(), getSelectTimes(myPlanReminderModel), jPushScheduleIds);
    }

    private final void updateSetReminderBtnStatus(List<MyPlanReminderModel> reminderList) {
        List<String> selectTimes;
        List<String> showTimes;
        List<MyPlanReminderModel> list = reminderList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MyPlanReminderModel myPlanReminderModel = (MyPlanReminderModel) obj;
            if (Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.FALSE) && (showTimes = myPlanReminderModel.getShowTimes()) != null && !showTimes.isEmpty()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            this._updateSetReminderBtnStatus.setValue(Boolean.TRUE);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            MyPlanReminderModel myPlanReminderModel2 = (MyPlanReminderModel) obj2;
            if (Intrinsics.areEqual(myPlanReminderModel2.isWishItem(), Boolean.TRUE) && (selectTimes = myPlanReminderModel2.getSelectTimes()) != null && !selectTimes.isEmpty()) {
                arrayList2.add(obj2);
            }
        }
        this._updateSetReminderBtnStatus.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
    }

    public final LiveData getPlanReminderList() {
        return this.planReminderList;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    public final LiveData getUpdateSetReminderBtnStatus() {
        return this.updateSetReminderBtnStatus;
    }

    public final void handleSaveReminder() {
        ArrayList arrayList;
        boolean z;
        List<String> showTimes;
        this.myPlanTrackingHelper.trackingPopupClickEvent(MyPlanTrackingConstants.SET_CTA_NAME, MyPlanTrackingConstants.SET_REMINDER_POPUP_NAME);
        List<MyPlanReminderModel> list = (List) this._planReminderList.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (MyPlanReminderModel myPlanReminderModel : list) {
                CollectionsKt.addAll(arrayList, (!Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.TRUE) || myPlanReminderModel.getSelectTimes().isEmpty()) ? (!Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.FALSE) || (showTimes = myPlanReminderModel.getShowTimes()) == null || showTimes.isEmpty()) ? CollectionsKt.emptyList() : CollectionsKt.listOf(myPlanReminderModel) : CollectionsKt.listOf(myPlanReminderModel));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        boolean z2 = true;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    MyPlanReminderModel myPlanReminderModel2 = (MyPlanReminderModel) it.next();
                    if ((Intrinsics.areEqual(myPlanReminderModel2.isWishItem(), Boolean.TRUE) && FinderReminderUtil.INSTANCE.isTimeOut(myPlanReminderModel2.getSelectTimes())) || (Intrinsics.areEqual(myPlanReminderModel2.isWishItem(), Boolean.FALSE) && FinderReminderUtil.INSTANCE.isTimeOut(myPlanReminderModel2.getShowTimes()))) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        if (arrayList != null && arrayList.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            MyPlanReminderModel myPlanReminderModel3 = (MyPlanReminderModel) it2.next();
            if (Intrinsics.areEqual(myPlanReminderModel3.isWishItem(), Boolean.TRUE) && FinderReminderUtil.INSTANCE.checkTimeScope(myPlanReminderModel3.getSelectTimes(), MyPlanFacilityAdapterUtils.INSTANCE.getReminderSpanMinute(this.acpUtils, myPlanReminderModel3.isTheaterShow()))) {
                break;
            }
            if (Intrinsics.areEqual(myPlanReminderModel3.isWishItem(), Boolean.FALSE)) {
                FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
                List<String> showTimes2 = myPlanReminderModel3.getShowTimes();
                if (showTimes2 == null) {
                    showTimes2 = CollectionsKt.emptyList();
                }
                if (finderReminderUtil.checkTimeScope(showTimes2, MyPlanFacilityAdapterUtils.INSTANCE.getReminderSpanMinute(this.acpUtils, myPlanReminderModel3.isTheaterShow()))) {
                    break;
                }
            }
        }
        if (z || z2) {
            MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
            Context context = this.context;
            FinderReminderNotification finderReminderNotification = this.acpUtils.getFinderReminderNotification();
            showReminderToast(myPlanFacilityAdapterUtils.buildReminderToastCopy(context, z ? finderReminderNotification.getShowTimeExpired() : finderReminderNotification.getShowTimeWillStart(), z ? R.string.finder_set_reminder_out_time : R.string.finder_set_reminder_scope_time), MulanBanner.BannerType.WARNING);
            return;
        }
        this.submitReminderList.clear();
        this.submitReminderList.addAll(arrayList);
        this.reminderApiRetryLimit = 0;
        callSettingReminderService((MyPlanReminderModel) arrayList.get(0));
    }

    /* JADX INFO: renamed from: isSetReminderSuccess, reason: from getter */
    public final LiveData getIsSetReminderSuccess() {
        return this.isSetReminderSuccess;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this._showToast.setValue(null);
        this._isSetReminderSuccess.setValue(Boolean.FALSE);
        this.myPlanTrackingHelper.trackingMyPlanPopupViewEvent(MyPlanTrackingConstants.SET_REMINDER_POPUP_NAME);
    }

    @Subscribe
    public final void onCreateJPushReminderScheduleEvent(FinderReminderCallManager.CreateJPushReminderScheduleEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.reminderApiRetryLimit + 1;
        this.reminderApiRetryLimit = i;
        if (i < this.submitReminderList.size()) {
            if (event.isSuccess() && event.getPayload() != null && !event.getPayload().getScheduleIds().isEmpty()) {
                saveSetSuccessReminder(this.currentSubmitReminderModel, event.getPayload().getScheduleIds());
            }
            callSettingReminderService(this.submitReminderList.get(this.reminderApiRetryLimit));
            return;
        }
        if (this.reminderApiRetryLimit == this.submitReminderList.size()) {
            if (!event.isSuccess() || event.getPayload() == null || event.getPayload().getScheduleIds().isEmpty()) {
                showReminderToast(MyPlanFacilityAdapterUtils.INSTANCE.buildReminderToastCopy(this.context, this.acpUtils.getMyPlanShowTimeReminderConfig().getSetFailedToast(), R.string.finder_set_reminder_faild), MulanBanner.BannerType.WARNING);
                return;
            }
            saveSetSuccessReminder(this.currentSubmitReminderModel, event.getPayload().getScheduleIds());
            showReminderToast(MyPlanFacilityAdapterUtils.INSTANCE.buildReminderToastCopy(this.context, this.acpUtils.getMyPlanShowTimeReminderConfig().getSetSuccessfulToast(), R.string.finder_set_reminder_success_no_dsp), MulanBanner.BannerType.SUCCESS);
            this._isSetReminderSuccess.setValue(Boolean.TRUE);
        }
    }

    public final void refreshPlanReminderList(List<MyPlanReminderModel> reminderList) {
        if (reminderList != null) {
            boolean z = false;
            boolean z2 = false;
            for (MyPlanReminderModel myPlanReminderModel : reminderList) {
                if (!z && Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.TRUE)) {
                    myPlanReminderModel.setShowTip(true);
                    z = true;
                } else if (z2 || !Intrinsics.areEqual(myPlanReminderModel.isWishItem(), Boolean.FALSE)) {
                    myPlanReminderModel.setShowTip(false);
                } else {
                    myPlanReminderModel.setShowTip(true);
                    z2 = true;
                }
            }
        }
        this._planReminderList.setValue(reminderList);
        List<MyPlanReminderModel> list = reminderList;
        if (list == null || list.isEmpty()) {
            return;
        }
        updateSetReminderBtnStatus(reminderList);
    }

    public final void showReminderToast(String message, MulanBanner.BannerType bannerType) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this._showToast.setValue(new ToastCopyCase(message, bannerType, false, false, 12, null));
    }

    public final void updateReminderList(MyPlanReminderModel myPlanReminderModel) {
        Intrinsics.checkNotNullParameter(myPlanReminderModel, "myPlanReminderModel");
        List listEmptyList = (List) this._planReminderList.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<MyPlanReminderModel> mutableList = CollectionsKt.toMutableList((Collection) listEmptyList);
        Iterator<MyPlanReminderModel> it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getFacilityId(), myPlanReminderModel.getFacilityId())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            mutableList.set(i, myPlanReminderModel);
            refreshPlanReminderList(mutableList);
            updateSetReminderBtnStatus(mutableList);
        }
    }
}
