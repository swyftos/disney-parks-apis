package com.disney.wdpro.recommender.ui.park_time;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryDefaultParkHoursData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtilsKt;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.SelectParkContainerBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003:\u0004HIJGB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\r*\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006K"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "trackChangeParkCTA", "()V", "", "hoursColor", "Landroid/graphics/drawable/Drawable;", "getAdditionalHoursBackground", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "ensureFacilityIdFormat", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;)V", "position", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "getItemCount", "()I", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Companion", "SelectParkActions", "SelectParkViewType", "SelectParkViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectParkAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectParkAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
public final class SelectParkAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements com.disney.wdpro.commons.adapter.c<SelectParkViewHolder, SelectParkViewType> {
    public static final int SELECT_PARK_VIEW_TYPE = 10053;

    @NotNull
    private final Context context;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;

    @Inject
    public RecommenderThemer themer;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0019\u001a\u00020\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$Companion;", "", "<init>", "()V", "", "Lcom/disney/wdpro/facility/model/Schedule;", "schedulesList", "", "facilityId", "Ljava/text/SimpleDateFormat;", "outputFormatter", "Ljava/util/HashMap;", "hoursMapper", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleType", "hourTypeLabel", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "Lcom/disney/wdpro/commons/x;", "time", "", "updateParkHours", "(Ljava/util/List;Ljava/lang/String;Ljava/text/SimpleDateFormat;Ljava/util/HashMap;Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/config/LiveConfigurations;Ljava/util/Date;Lcom/disney/wdpro/commons/x;)V", "", "SELECT_PARK_VIEW_TYPE", "I", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectParkAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectParkAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,259:1\n774#2:260\n865#2,2:261\n295#2,2:263\n295#2,2:265\n*S KotlinDebug\n*F\n+ 1 SelectParkAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$Companion\n*L\n221#1:260\n221#1:261,2\n227#1:263,2\n245#1:265,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:51:0x0123  */
        public final void updateParkHours(@NotNull List<Schedule> schedulesList, @NotNull String facilityId, @NotNull SimpleDateFormat outputFormatter, @NotNull HashMap<String, String> hoursMapper, @NotNull Schedule.ScheduleType scheduleType, @NotNull String hourTypeLabel, @NotNull RecommenderThemer themer, @NotNull LiveConfigurations liveConfigurations, @NotNull Date date, @NotNull x time) {
            Object next;
            String parkHoppingStartTime;
            Intrinsics.checkNotNullParameter(schedulesList, "schedulesList");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(outputFormatter, "outputFormatter");
            Intrinsics.checkNotNullParameter(hoursMapper, "hoursMapper");
            Intrinsics.checkNotNullParameter(scheduleType, "scheduleType");
            Intrinsics.checkNotNullParameter(hourTypeLabel, "hourTypeLabel");
            Intrinsics.checkNotNullParameter(themer, "themer");
            Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
            Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
            Intrinsics.checkNotNullParameter(time, "time");
            int parkDaysToShow = liveConfigurations.getParkDaysToShow();
            ArrayList arrayList = new ArrayList();
            for (Object obj : schedulesList) {
                if (Intrinsics.areEqual(((Schedule) obj).getFacilityId(), facilityId)) {
                    arrayList.add(obj);
                }
            }
            Date dateW = time.w();
            Intrinsics.checkNotNullExpressionValue(dateW, "getNowTrimed(...)");
            boolean z = DateTimeUtilsKt.daysToDate(dateW, date) > parkDaysToShow || arrayList.isEmpty();
            String parkHoppingEndTime = null;
            Object obj2 = null;
            parkHoppingEndTime = null;
            if (((scheduleType != Schedule.ScheduleType.OPERATING && scheduleType != Schedule.ScheduleType.PARK_HOPPING) || !z) && !arrayList.isEmpty()) {
                for (Object obj3 : arrayList) {
                    Schedule schedule = (Schedule) obj3;
                    if (schedule.getType() == scheduleType && Intrinsics.areEqual(schedule.getFacilityId(), facilityId)) {
                        obj2 = obj3;
                        break;
                    }
                }
                Schedule schedule2 = (Schedule) obj2;
                if (schedule2 != null) {
                    hoursMapper.put(hourTypeLabel, themer.getString(MerlinStringType.ParkTimeFormattedHoursDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.START_TIME, outputFormatter.format(new Date(schedule2.getStartDate()))), TuplesKt.to(RecommenderServiceConstants.END_TIME, outputFormatter.format(new Date(schedule2.getEndDate())))})));
                    return;
                }
                return;
            }
            List parkHeaders = themer.getParkHeaders();
            if (parkHeaders != null) {
                Iterator it = parkHeaders.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default(facilityId, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
                ParkHeaderData parkHeaderData = (ParkHeaderData) next;
                if (parkHeaderData != null) {
                    Schedule.ScheduleType scheduleType2 = Schedule.ScheduleType.OPERATING;
                    if (scheduleType == scheduleType2) {
                        ItineraryDefaultParkHoursData defaultParkHours = themer.getDefaultParkHours(parkHeaderData.getFacilityId());
                        if (defaultParkHours != null) {
                            parkHoppingStartTime = defaultParkHours.getParkHoursStartTime();
                        } else {
                            parkHoppingStartTime = null;
                        }
                    } else {
                        ItineraryDefaultParkHoursData defaultParkHours2 = themer.getDefaultParkHours(parkHeaderData.getFacilityId());
                        if (defaultParkHours2 != null) {
                            parkHoppingStartTime = defaultParkHours2.getParkHoppingStartTime();
                        } else {
                            parkHoppingStartTime = null;
                        }
                    }
                    if (scheduleType == scheduleType2) {
                        ItineraryDefaultParkHoursData defaultParkHours3 = themer.getDefaultParkHours(parkHeaderData.getFacilityId());
                        if (defaultParkHours3 != null) {
                            parkHoppingEndTime = defaultParkHours3.getParkHoursEndTime();
                        }
                    } else {
                        ItineraryDefaultParkHoursData defaultParkHours4 = themer.getDefaultParkHours(parkHeaderData.getFacilityId());
                        if (defaultParkHours4 != null) {
                            parkHoppingEndTime = defaultParkHours4.getParkHoppingEndTime();
                        }
                    }
                    if (parkHoppingStartTime == null || StringsKt.isBlank(parkHoppingStartTime) || parkHoppingEndTime == null || StringsKt.isBlank(parkHoppingEndTime)) {
                        return;
                    }
                    if (!arrayList.isEmpty() || (arrayList.isEmpty() && scheduleType == scheduleType2)) {
                        hoursMapper.put(hourTypeLabel, parkHoppingStartTime + " - " + parkHoppingEndTime);
                    }
                }
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "", "onSelectParkClicked", "", "holder", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;", "launchParkSelector", "currentParkHeaderData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface SelectParkActions {
        void launchParkSelector(@Nullable ParkHeaderData currentParkHeaderData);

        void onSelectParkClicked(@NotNull SelectParkViewHolder holder, @NotNull SelectParkViewType item);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/SelectParkContainerBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/SelectParkContainerBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/SelectParkContainerBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectParkViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final SelectParkContainerBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectParkViewHolder(@NotNull SelectParkContainerBinding selectParkContainerBinding) {
            Intrinsics.checkNotNullParameter(selectParkContainerBinding, "binding");
            LinearLayout root = selectParkContainerBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = selectParkContainerBinding;
        }

        @NotNull
        public final SelectParkContainerBinding getBinding() {
            return this.binding;
        }
    }

    public SelectParkAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final String ensureFacilityIdFormat(String str) {
        if (StringsKt.endsWith$default(str, ";entityType=theme-park", false, 2, (Object) null)) {
            return str;
        }
        return str + ";entityType=theme-park";
    }

    private final Drawable getAdditionalHoursBackground(Context context, String hoursColor) {
        Drawable drawable = androidx.core.content.a.getDrawable(context, R.drawable.rounded_bottom_left_corner);
        int color = Color.parseColor(hoursColor);
        if (drawable == null) {
            return null;
        }
        Drawable drawableR = n4.a.r(drawable);
        Intrinsics.checkNotNullExpressionValue(drawableR, "wrap(...)");
        n4.a.n(drawableR, color);
        return drawableR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$2(SelectParkViewType selectParkViewType, SelectParkViewHolder selectParkViewHolder, View view) {
        selectParkViewType.getListener().onSelectParkClicked(selectParkViewHolder, selectParkViewType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$3(SelectParkViewType selectParkViewType, SelectParkAdapter selectParkAdapter, View view) {
        selectParkViewType.getListener().launchParkSelector(selectParkViewType.getParkHeaderData());
        selectParkAdapter.trackChangeParkCTA();
    }

    private final void trackChangeParkCTA() {
        RecommenderEntryPoint recommenderEntryPoint;
        r rVar = this.context;
        r rVar2 = rVar instanceof r ? rVar : null;
        if (rVar2 == null || (recommenderEntryPoint = (RecommenderEntryPoint) v1.f(rVar2, getViewModelFactory()).a(OldOnboardingViewModel.class).onboardingFlowEntryPoint$recommender_lib_release().getValue()) == null || recommenderEntryPoint != RecommenderEntryPoint.Onboarding_ParkHopper) {
            return;
        }
        getSelectParkAnalytics().trackParkHoppingChangePark();
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public int getItemCount() {
        return 1;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
        return null;
    }

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectParkContainerBinding selectParkContainerBindingInflate = SelectParkContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectParkContainerBindingInflate, "inflate(...)");
        return new SelectParkViewHolder(selectParkContainerBindingInflate);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "parkHeaderData", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "listener", "Ljava/util/HashMap;", "", "displayHours", "", "selected", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;Ljava/util/HashMap;Z)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "getParkHeaderData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "getListener", "()Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "setListener", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;)V", "Ljava/util/HashMap;", "getDisplayHours", "()Ljava/util/HashMap;", "setDisplayHours", "(Ljava/util/HashMap;)V", "Z", "getSelected", "()Z", "setSelected", "(Z)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectParkViewType implements g {
        public static final int $stable = 8;

        @NotNull
        private HashMap<String, String> displayHours;

        @NotNull
        private SelectParkActions listener;

        @NotNull
        private final ParkHeaderData parkHeaderData;
        private boolean selected;

        public SelectParkViewType(@NotNull ParkHeaderData parkHeaderData, @NotNull SelectParkActions selectParkActions, @NotNull HashMap<String, String> map, boolean z) {
            Intrinsics.checkNotNullParameter(parkHeaderData, "parkHeaderData");
            Intrinsics.checkNotNullParameter(selectParkActions, "listener");
            Intrinsics.checkNotNullParameter(map, "displayHours");
            this.parkHeaderData = parkHeaderData;
            this.listener = selectParkActions;
            this.displayHours = map;
            this.selected = z;
        }

        @NotNull
        public final HashMap<String, String> getDisplayHours() {
            return this.displayHours;
        }

        @NotNull
        public final SelectParkActions getListener() {
            return this.listener;
        }

        @NotNull
        public final ParkHeaderData getParkHeaderData() {
            return this.parkHeaderData;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public int getViewType() {
            return SelectParkAdapter.SELECT_PARK_VIEW_TYPE;
        }

        public final void setDisplayHours(@NotNull HashMap<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.displayHours = map;
        }

        public final void setListener(@NotNull SelectParkActions selectParkActions) {
            Intrinsics.checkNotNullParameter(selectParkActions, "<set-?>");
            this.listener = selectParkActions;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public /* synthetic */ SelectParkViewType(ParkHeaderData parkHeaderData, SelectParkActions selectParkActions, HashMap map, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(parkHeaderData, selectParkActions, map, (i & 8) != 0 ? false : z);
        }
    }

    public void onBindViewHolder(@NotNull final SelectParkViewHolder holder, @NotNull final SelectParkViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        SelectParkContainerBinding binding = holder.getBinding();
        Facility facility = getFacilityManager().getFacility(ensureFacilityIdFormat(item.getParkHeaderData().getFacilityId()));
        String parkName = item.getParkHeaderData().getParkName();
        String locationIcon = item.getParkHeaderData().getLocationIcon();
        PicassoUtils picassoUtils = getPicassoUtils();
        String imageUrl = getThemer().getImageUrl(locationIcon);
        ImageView imageView = binding.parkImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "parkImage");
        picassoUtils.loadCircularImage(imageUrl, imageView, null);
        String string = ((RecyclerView.g0) holder).itemView.getContext().getString(R.string.accessibility_time_separator);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextView textView = binding.parkName;
        if (StringsKt.isBlank(parkName)) {
            parkName = facility != null ? facility.getName() : null;
        }
        textView.setText(parkName);
        String str = item.getDisplayHours().get("parkHours");
        if (str == null) {
            str = "";
        }
        String str2 = str;
        binding.parkTime.setText(str2);
        binding.parkTime.setContentDescription(StringsKt.replace$default(str2, ScanAndGoConstantsKt.DASH_SEPARATOR, string, false, 4, (Object) null));
        Context context = binding.additionalHours.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        binding.additionalHours.setBackground(getAdditionalHoursBackground(context, item.getParkHeaderData().getHoursColor()));
        binding.additionalHours.setVisibility(8);
        binding.parkHopperHoursText.setVisibility(8);
        binding.extraMagicHoursText.setVisibility(8);
        binding.changeParkCta.setText(getThemer().getString(MerlinStringType.ParkTimeChangeParkCta));
        String str3 = item.getDisplayHours().get("extraMagicHours");
        if (str3 != null && !StringsKt.isBlank(str3)) {
            binding.additionalHours.setVisibility(0);
            binding.extraMagicHoursText.setVisibility(0);
            RecommenderThemer themer = getThemer();
            MerlinStringType merlinStringType = MerlinStringType.ParkTimeExtraMagicHoursDescription;
            String str4 = item.getDisplayHours().get("extraMagicHours");
            Intrinsics.checkNotNull(str4);
            String string2 = themer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to("formattedHoursDescription", str4)));
            binding.extraMagicHoursText.setText(string2);
            binding.extraMagicHoursText.setContentDescription(StringsKt.replace$default(string2, ScanAndGoConstantsKt.DASH_SEPARATOR, string, false, 4, (Object) null));
        }
        if (item.getSelected()) {
            binding.parkName.setFocusable(true);
            TextView textView2 = binding.parkName;
            textView2.setContentDescription(textView2.getText());
            binding.parkTime.setFocusable(true);
            binding.parkTime.setContentDescription(getThemer().getString(MerlinStringType.ParkTimeAccessibilityParkHours, MapsKt.mapOf(TuplesKt.to("text", binding.parkTime.getText()))));
            binding.changeParkCta.setVisibility(0);
            binding.changeParkCta.setContentDescription(getThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", binding.changeParkCta.getText()))));
        } else {
            binding.parkName.setFocusable(false);
            binding.parkTime.setFocusable(false);
            binding.selectParkItem.setFocusable(true);
            binding.changeParkCta.setVisibility(8);
            String string3 = binding.parkTime.getText().toString();
            ConstraintLayout constraintLayout = binding.selectParkItem;
            RecommenderThemer themer2 = getThemer();
            MerlinStringType merlinStringType2 = MerlinStringType.CommonAccessibilityButton;
            CharSequence text = binding.parkName.getText();
            com.disney.wdpro.support.util.b.z(constraintLayout, new String[]{themer2.getString(merlinStringType2, MapsKt.mapOf(TuplesKt.to("text", ((Object) text) + " " + StringsKt.replace$default(string3, ScanAndGoConstantsKt.DASH_SEPARATOR, string, false, 4, (Object) null))))});
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.park_time.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectParkAdapter.onBindViewHolder$lambda$0$2(item, holder, view);
                }
            });
        }
        binding.changeParkCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.park_time.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectParkAdapter.onBindViewHolder$lambda$0$3(item, this, view);
            }
        });
    }

    @NotNull
    public SelectParkViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectParkContainerBinding selectParkContainerBindingInflate = SelectParkContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectParkContainerBindingInflate, "inflate(...)");
        return new SelectParkViewHolder(selectParkContainerBindingInflate);
    }
}
