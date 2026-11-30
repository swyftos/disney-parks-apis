package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.body.CreateMyPlanRequestBody;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0010\u001a\u00020\"J\u000e\u0010\u0014\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020$2\u0006\u0010#\u001a\u00020$JN\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u001a\u0010)\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010*j\n\u0012\u0004\u0012\u00020$\u0018\u0001`+2\u001a\u0010,\u001a\u0016\u0012\u0004\u0012\u00020$\u0018\u00010*j\n\u0012\u0004\u0012\u00020$\u0018\u0001`+J\u0010\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00100\u001a\u00020\"2\u0006\u0010.\u001a\u000201H\u0007J\u0010\u00102\u001a\u00020\"2\u0006\u0010.\u001a\u000203H\u0007J\u0010\u00104\u001a\u00020\"2\u0006\u0010.\u001a\u000205H\u0007J\b\u00106\u001a\u00020\"H\u0014J\u0018\u0010 \u001a\u00020\"2\u0006\u00107\u001a\u00020$2\u0006\u00108\u001a\u000209H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011¨\u0006:"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCalenderViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "bus", "Lcom/squareup/otto/StickyEventBus;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;Lcom/squareup/otto/StickyEventBus;)V", "_calendar", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanCalendarResponse;", "calendar", "Landroidx/lifecycle/LiveData;", "getCalendar", "()Landroidx/lifecycle/LiveData;", "_createMyPlan", "Lcom/disney/wdpro/myplanrevamp/model/CreateMyPlanResponse;", "createMyPlan", "getCreateMyPlan", "_changeDateMyPlan", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanChangeDateResponse;", "changeDateMyPlan", "getChangeDateMyPlan", "_copyTemplateMyPlan", "Lcom/disney/wdpro/myplanrevamp/model/CopyTemplateResponse;", "copyTemplateMyPlan", "getCopyTemplateMyPlan", "_showToast", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "showToast", "getShowToast", "", ParkHoursFragment.KEY_SELECTED_DATE, "", "changeDate", "planId", "copyTemplate", "startDate", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "onMyPlanCalendarEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCalendarEvent;", "onCreateMyPlanEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCreateEvent;", "onChangeDateEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanChangeDateEvent;", "onCopyTemplateEvent", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CopyTemplateEvent;", "onCleared", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCalenderViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _calendar;
    private final MutableLiveData _changeDateMyPlan;
    private final MutableLiveData _copyTemplateMyPlan;
    private final MutableLiveData _createMyPlan;
    private final MutableLiveData _showToast;
    private final StickyEventBus bus;
    private final LiveData changeDateMyPlan;
    private final Context context;
    private final LiveData copyTemplateMyPlan;
    private final LiveData createMyPlan;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData showToast;

    @Inject
    public MyPlanCalenderViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.context = context;
        this.myPlanViewAssemble = myPlanViewAssemble;
        this.bus = bus;
        this._calendar = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._createMyPlan = mutableLiveData;
        this.createMyPlan = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._changeDateMyPlan = mutableLiveData2;
        this.changeDateMyPlan = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._copyTemplateMyPlan = mutableLiveData3;
        this.copyTemplateMyPlan = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._showToast = mutableLiveData4;
        this.showToast = mutableLiveData4;
        bus.register(this);
    }

    private final void showToast(String message, MulanBanner.BannerType bannerType) {
        this._showToast.setValue(new ToastCopyCase(message, bannerType, false, false, 12, null));
    }

    public final void changeDate(String planId, String selectedDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        this.myPlanViewAssemble.postPlanChangeDate(planId, selectedDate);
    }

    public final void copyTemplate(String startDate, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.myPlanViewAssemble.copyTemplate(startDate, planId, firstDayItems, secondDayItems);
    }

    public final void createMyPlan(String selectedDate) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        this.myPlanViewAssemble.callCreateMyPlanService(new CreateMyPlanRequestBody(selectedDate, CollectionsKt.emptyList()));
    }

    public final LiveData getCalendar() {
        return this._calendar;
    }

    /* JADX INFO: renamed from: getCalendar, reason: collision with other method in class */
    public final void m2552getCalendar() {
        this.myPlanViewAssemble.getCalendar();
    }

    public final LiveData getChangeDateMyPlan() {
        return this.changeDateMyPlan;
    }

    public final LiveData getCopyTemplateMyPlan() {
        return this.copyTemplateMyPlan;
    }

    public final LiveData getCreateMyPlan() {
        return this.createMyPlan;
    }

    public final LiveData getShowToast() {
        return this.showToast;
    }

    @Subscribe
    public final void onChangeDateEvent(MyPlanViewAssemble.MyPlanChangeDateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._changeDateMyPlan.setValue(event.getPayload());
            return;
        }
        this._changeDateMyPlan.setValue(null);
        String string = this.context.getString(R.string.message_notification_change_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showToast(string, MulanBanner.BannerType.WARNING);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        try {
            this.bus.unregister(this);
        } catch (IllegalArgumentException e) {
            ExceptionHandler.illegalArgument(e).handleException();
        }
    }

    @Subscribe
    public final void onCopyTemplateEvent(MyPlanViewAssemble.CopyTemplateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._copyTemplateMyPlan.setValue(event.getPayload());
            return;
        }
        this._copyTemplateMyPlan.setValue(null);
        String string = this.context.getString(R.string.message_notification_change_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showToast(string, MulanBanner.BannerType.WARNING);
    }

    @Subscribe
    public final void onCreateMyPlanEvent(MyPlanViewAssemble.MyPlanCreateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._createMyPlan.setValue(event.getPayload());
            return;
        }
        this._createMyPlan.setValue(null);
        String string = this.context.getString(R.string.message_notification_change_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showToast(string, MulanBanner.BannerType.WARNING);
    }

    @Subscribe
    public final void onMyPlanCalendarEvent(MyPlanViewAssemble.MyPlanCalendarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            this._calendar.setValue(event.getPayload());
        } else {
            this._calendar.setValue(null);
        }
    }
}
