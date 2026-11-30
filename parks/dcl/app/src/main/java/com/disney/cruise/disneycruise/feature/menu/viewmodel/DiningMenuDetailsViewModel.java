package com.disney.cruise.disneycruise.feature.menu.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetails;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetailsModel;
import com.disney.cruise.disneycruise.feature.menu.model.MenuDetailsViewState;
import com.disney.cruise.disneycruise.feature.menu.model.MenuTypeModel;
import com.disney.cruise.disneycruise.manager.DiningMenuDataProvider;
import com.disney.cruise.disneycruise.model.DiningMenu;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: compiled from: DiningMenuDetailsViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0000¢\u0006\u0002\b\u0010J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0000¢\u0006\u0002\b\u0014J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u001cJ*\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!J$\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010%\u001a\u0004\u0018\u00010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "menuDetails", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetails;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetails;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", ErrorBundle.DETAIL_ENTRY, "Landroidx/lifecycle/MediatorLiveData;", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetailsViewState;", "getDetailsLiveData", "Landroidx/lifecycle/LiveData;", "getDetailsLiveData$disney_dcl_release", "menuType", "Landroidx/lifecycle/MutableLiveData;", "getMenuType", "getMenuType$disney_dcl_release", "planListMediator", "Lcom/disney/cruise/disneycruise/model/Plan;", "getPlanListMediator", "()Landroidx/lifecycle/MediatorLiveData;", "onStart", "", "loadMenuType", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadInformation", "", "menuScheduleId", "menuGroupIdList", "", "getPlansData", "venueTimeId", "eventName", "currentShipDate", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiningMenuDetailsViewModel extends ViewModel implements CoroutineScope {
    private final MediatorLiveData<MenuDetailsViewState> details;
    private MenuDetails menuDetails;
    private final MutableLiveData<MenuDetailsViewState> menuType;
    private final MediatorLiveData<Plan> planListMediator;

    public DiningMenuDetailsViewModel(MenuDetails menuDetails) {
        Intrinsics.checkNotNullParameter(menuDetails, "menuDetails");
        this.menuDetails = menuDetails;
        this.details = new MediatorLiveData<>();
        this.menuType = new MutableLiveData<>();
        this.planListMediator = new MediatorLiveData<>();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain();
    }

    public final LiveData<MenuDetailsViewState> getDetailsLiveData$disney_dcl_release() {
        return this.details;
    }

    public final LiveData<MenuDetailsViewState> getMenuType$disney_dcl_release() {
        return this.menuType;
    }

    public final MediatorLiveData<Plan> getPlanListMediator() {
        return this.planListMediator;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel$onStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiningMenuDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel$onStart$1", f = "DiningMenuDetailsViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    static final class C11561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11561(Continuation<? super C11561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningMenuDetailsViewModel.this.new C11561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DiningMenuDetailsViewModel diningMenuDetailsViewModel = DiningMenuDetailsViewModel.this;
                this.label = 1;
                if (diningMenuDetailsViewModel.loadMenuType(this) == coroutine_suspended) {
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

    public final void onStart() {
        List<String> menuTypes = this.menuDetails.getMenuTypes();
        if (menuTypes != null && !menuTypes.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11561(null), 3, null);
        } else {
            loadInformation(this.menuDetails.getMenuType(), this.menuDetails.getScheduleId(), this.menuDetails.getMenuTypes());
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel$loadMenuType$2, reason: invalid class name */
    /* JADX INFO: compiled from: DiningMenuDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel$loadMenuType$2", f = "DiningMenuDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDiningMenuDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningMenuDetailsViewModel.kt\ncom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuDetailsViewModel$loadMenuType$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiningMenuDetailsViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MenuTypeModel menuTypeModel;
            Object next;
            String id;
            String str;
            Object next2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List<Menu> all = DCLDatabaseManager.getInstance().getFrontDB().menuDao().getAll();
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                DiningMenuDetailsViewModel diningMenuDetailsViewModel = DiningMenuDetailsViewModel.this;
                Iterator<T> it = all.iterator();
                do {
                    menuTypeModel = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Menu menu = (Menu) next;
                    id = menu.getId();
                    List<String> menuTypes = diningMenuDetailsViewModel.menuDetails.getMenuTypes();
                    if (menuTypes != null) {
                        Iterator<T> it2 = menuTypes.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (!Intrinsics.areEqual(menu.getId(), (String) next2));
                        str = (String) next2;
                    } else {
                        str = null;
                    }
                } while (!Intrinsics.areEqual(id, str));
                Menu menu2 = (Menu) next;
                MutableLiveData mutableLiveData = DiningMenuDetailsViewModel.this.menuType;
                if (menu2 != null) {
                    String displayName = menu2.getDisplayName();
                    Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                    String type = menu2.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    menuTypeModel = new MenuTypeModel(displayName, type);
                }
                mutableLiveData.postValue(menuTypeModel);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadMenuType(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void loadInformation(String menuType, String menuScheduleId, List<String> menuGroupIdList) {
        new DiningMenuDataProvider(menuType, menuScheduleId, menuGroupIdList).executeTransaction(new DatabaseCallback<DiningMenu>() { // from class: com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel.loadInformation.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(DiningMenu data) {
                Intrinsics.checkNotNullParameter(data, "data");
                DiningMenuDetailsViewModel.this.details.postValue(new MenuDetailsModel(data));
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                if (e != null) {
                    e.printStackTrace();
                }
            }
        });
    }

    public final void getPlansData(String venueTimeId, String eventName, String currentShipDate) {
        final LiveData<Plan> byVenueIdLiveData = DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getByVenueIdLiveData(venueTimeId, eventName, currentShipDate);
        this.planListMediator.addSource(byVenueIdLiveData, new DiningMenuDetailsViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.feature.menu.viewmodel.DiningMenuDetailsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DiningMenuDetailsViewModel.getPlansData$lambda$0(this.f$0, byVenueIdLiveData, (Plan) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPlansData$lambda$0(DiningMenuDetailsViewModel diningMenuDetailsViewModel, LiveData liveData, Plan plan) {
        diningMenuDetailsViewModel.planListMediator.setValue((Plan) liveData.getValue());
        Plan plan2 = (Plan) liveData.getValue();
        String venueNameOrTitle = plan2 != null ? plan2.getVenueNameOrTitle() : null;
        Plan plan3 = (Plan) liveData.getValue();
        String str = plan3 != null ? plan3.scheduleId : null;
        Plan plan4 = (Plan) liveData.getValue();
        diningMenuDetailsViewModel.menuDetails = new MenuDetails(venueNameOrTitle, str, plan4 != null ? plan4.getMenuIds() : null);
        diningMenuDetailsViewModel.onStart();
        return Unit.INSTANCE;
    }
}
