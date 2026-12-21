package com.disney.cruise.disneycruise.feature.menu.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListItem;
import com.disney.cruise.disneycruise.feature.menu.model.MenuListViewState;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DiningMenuListViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J\u0014\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0004J$\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u00052\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0005J\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00040\u0014R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006("}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModel;", "Landroidx/lifecycle/ViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "menuList", "", "", "repository", "Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Ljava/util/List;Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "_menus", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState;", "menus", "Landroidx/lifecycle/LiveData;", "getMenus", "()Landroidx/lifecycle/LiveData;", "mealPeriodType", "mealPeriod", "planListMediator", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/disney/cruise/disneycruise/model/Plan;", "getPlanListMediator", "()Landroidx/lifecycle/MediatorLiveData;", "initWinePackage", "", "loadMenus", "allMenuList", "Lcom/disney/cruise/disneycruise/model/Menu;", "getPlansData", "venueTimeId", "eventName", "currentShipDate", "getAllMenu", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDiningMenuListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningMenuListViewModel.kt\ncom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1863#2:81\n1863#2,2:82\n1864#2:84\n*S KotlinDebug\n*F\n+ 1 DiningMenuListViewModel.kt\ncom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModel\n*L\n46#1:81\n48#1:82,2\n46#1:84\n*E\n"})
public final class DiningMenuListViewModel extends ViewModel implements CoroutineScope {
    private final MutableLiveData<MenuListViewState> _menus;
    private AppMetricsHelper appMetricsHelper;
    private String mealPeriod;
    private String mealPeriodType;
    private List<String> menuList;
    private final MediatorLiveData<Plan> planListMediator;
    private DiningMenuListRepository repository;

    public DiningMenuListViewModel(List<String> list, DiningMenuListRepository diningMenuListRepository, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(diningMenuListRepository, "repository");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.menuList = list;
        this.repository = diningMenuListRepository;
        this.appMetricsHelper = appMetricsHelper;
        this._menus = new MutableLiveData<>();
        this.planListMediator = new MediatorLiveData<>();
    }

    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain();
    }

    public final LiveData<MenuListViewState> getMenus() {
        return this._menus;
    }

    public final MediatorLiveData<Plan> getPlanListMediator() {
        return this.planListMediator;
    }

    public final void initWinePackage(String mealPeriodType, String mealPeriod) {
        Intrinsics.checkNotNullParameter(mealPeriodType, "mealPeriodType");
        this.mealPeriodType = mealPeriodType;
        this.mealPeriod = mealPeriod;
    }

    public final void loadMenus(List<? extends Menu> allMenuList) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(allMenuList, "allMenuList");
        try {
            ArrayList arrayList = new ArrayList();
            List<String> list = this.menuList;
            if (list != null) {
                for (String str3 : list) {
                    for (Menu menu : allMenuList) {
                        if (Intrinsics.areEqual(menu.getId(), str3)) {
                            String displayName = menu.getDisplayName();
                            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                            String type = menu.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            arrayList.add(new MenuListItem(displayName, type, menu.getId()));
                            break;
                        }
                    }
                }
            }
            String str4 = this.mealPeriodType;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mealPeriodType");
                str4 = null;
            }
            if (StringsKt.equals(str4, "DINNER", true) && !StringsKt.equals("REMY", this.mealPeriod, true) && !StringsKt.equals("ENCHANTÉ", this.mealPeriod, true)) {
                String str5 = this.mealPeriodType;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mealPeriodType");
                    str = null;
                } else {
                    str = str5;
                }
                String str6 = this.mealPeriodType;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mealPeriodType");
                    str2 = null;
                } else {
                    str2 = str6;
                }
                arrayList.add(new MenuListItem(str, str2, null, 4, null));
            }
            this._menus.postValue(new MenuListViewState.MenuListModel(arrayList));
        } catch (Exception e) {
            this.appMetricsHelper.recordHandledException(e);
        }
    }

    public final void getPlansData(String venueTimeId, String eventName, String currentShipDate) {
        final LiveData<Plan> byVenueIdLiveData = DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getByVenueIdLiveData(venueTimeId, eventName, currentShipDate);
        this.planListMediator.addSource(byVenueIdLiveData, new DiningMenuListViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuListViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DiningMenuListViewModel.getPlansData$lambda$3(this.f$0, byVenueIdLiveData, (Plan) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPlansData$lambda$3(DiningMenuListViewModel diningMenuListViewModel, LiveData liveData, Plan plan) {
        ScheduleTime scheduleTime;
        diningMenuListViewModel.menuList = (plan == null || (scheduleTime = plan.getScheduleTime()) == null) ? null : scheduleTime.getMenus();
        diningMenuListViewModel.getAllMenu();
        diningMenuListViewModel.planListMediator.setValue(liveData.getValue());
        return Unit.INSTANCE;
    }

    public final LiveData<List<Menu>> getAllMenu() {
        return this.repository.getAllMenu();
    }
}
