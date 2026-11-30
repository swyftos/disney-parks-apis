package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSourceImplKt;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomRequestContent;
import com.disney.wdpro.eservices_ui.olci.domain.repository.RoomRequestRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.RoomRequestState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "roomRequestRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;)V", "", "", "getBaseList", "()Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/RoomRequestState;", "getCurrentState", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/RoomRequestState;", "", "fetchRoomRequestLabels", "()V", "primaryOption", "updatePrimaryOption", "(Ljava/lang/String;)V", "secondaryOption", "updateSecondaryOption", "", "isChecked", "updateRoomOverLocation", "(Z)V", "Lkotlin/Function0;", "onSaveSuccess", "onSaveRoomRequests", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/RoomRequestRepository;", "Lzm0/d0;", "_roomRequestState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "roomRequestState", "Lkotlinx/coroutines/flow/StateFlow;", "getRoomRequestState", "()Lkotlinx/coroutines/flow/StateFlow;", "rawOptions", "Ljava/util/List;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomRequestViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomRequestViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n295#2,2:157\n774#2:159\n865#2,2:160\n295#2,2:167\n774#2:169\n865#2,2:170\n230#3,5:162\n230#3,5:172\n230#3,5:177\n230#3,5:182\n1#4:187\n*S KotlinDebug\n*F\n+ 1 RoomRequestViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel\n*L\n87#1:157,2\n91#1:159\n91#1:160,2\n111#1:167,2\n116#1:169\n116#1:170,2\n100#1:162,5\n125#1:172,5\n135#1:177,5\n144#1:182,5\n*E\n"})
public final class RoomRequestViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<RoomRequestState> _roomRequestState;

    @NotNull
    private List<String> rawOptions;

    @NotNull
    private final RoomRequestRepository roomRequestRepository;

    @NotNull
    private final StateFlow<RoomRequestState> roomRequestState;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.RoomRequestViewModel$fetchRoomRequestLabels$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.RoomRequestViewModel$fetchRoomRequestLabels$1", f = "RoomRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRoomRequestViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomRequestViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel$fetchRoomRequestLabels$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n230#2,5:157\n230#2,3:166\n233#2,2:170\n230#2,5:172\n1563#3:162\n1634#3,3:163\n1#4:169\n*S KotlinDebug\n*F\n+ 1 RoomRequestViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/RoomRequestViewModel$fetchRoomRequestLabels$1\n*L\n43#1:157,5\n61#1:166,3\n61#1:170,2\n75#1:172,5\n52#1:162\n52#1:163,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RoomRequestViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object obj2;
            Object value2;
            RoomRequestContent roomRequestContent;
            List listEmptyList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d0 d0Var = RoomRequestViewModel.this._roomRequestState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, RoomRequestState.copy$default((RoomRequestState) value, true, false, false, null, null, false, null, null, null, 510, null)));
            Object objMo186fetchRoomRequestContentd1pmJ48 = RoomRequestViewModel.this.roomRequestRepository.mo186fetchRoomRequestContentd1pmJ48();
            RoomRequestViewModel roomRequestViewModel = RoomRequestViewModel.this;
            if (!Result.isSuccess-impl(objMo186fetchRoomRequestContentd1pmJ48) || (roomRequestContent = (RoomRequestContent) objMo186fetchRoomRequestContentd1pmJ48) == null) {
                obj2 = objMo186fetchRoomRequestContentd1pmJ48;
            } else {
                List<AccommodationProfile> listAccommodationPreferences = roomRequestContent.getListAccommodationPreferences();
                if (listAccommodationPreferences != null) {
                    List<AccommodationProfile> list = listAccommodationPreferences;
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String description = ((AccommodationProfile) it.next()).getDescription();
                        if (description == null) {
                            description = "";
                        }
                        listEmptyList.add(description);
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (roomRequestViewModel.rawOptions.isEmpty()) {
                    roomRequestViewModel.rawOptions = listEmptyList;
                }
                Map<String, AccommodationProfile> guestRoomRequestSelections = roomRequestViewModel.roomRequestRepository.getGuestRoomRequestSelections();
                d0 d0Var2 = roomRequestViewModel._roomRequestState;
                while (true) {
                    Object value3 = d0Var2.getValue();
                    d0 d0Var3 = d0Var2;
                    RoomRequestState roomRequestState = (RoomRequestState) value3;
                    List baseList = roomRequestViewModel.getBaseList();
                    List baseList2 = roomRequestViewModel.getBaseList();
                    AccommodationProfile accommodationProfile = guestRoomRequestSelections.get(CheckInLocalDataSourceImplKt.FIRST_SELECTION);
                    AccommodationProfile accommodationProfile2 = guestRoomRequestSelections.get(CheckInLocalDataSourceImplKt.SECOND_SELECTION);
                    AccommodationProfile accommodationProfile3 = guestRoomRequestSelections.get("TOPRR");
                    Boolean boolBoxBoolean = accommodationProfile3 != null ? Boxing.boxBoolean(accommodationProfile3.getIsSelected()) : null;
                    Boolean bool = boolBoxBoolean != null ? boolBoxBoolean : null;
                    obj2 = objMo186fetchRoomRequestContentd1pmJ48;
                    RoomRequestViewModel roomRequestViewModel2 = roomRequestViewModel;
                    if (d0Var3.b(value3, RoomRequestState.copy$default(roomRequestState, false, false, false, accommodationProfile, accommodationProfile2, bool != null ? bool.booleanValue() : false, roomRequestContent, baseList, baseList2, 6, null))) {
                        break;
                    }
                    d0Var2 = d0Var3;
                    roomRequestViewModel = roomRequestViewModel2;
                    objMo186fetchRoomRequestContentd1pmJ48 = obj2;
                }
            }
            RoomRequestViewModel roomRequestViewModel3 = RoomRequestViewModel.this;
            if (Result.exceptionOrNull-impl(obj2) != null) {
                d0 d0Var4 = roomRequestViewModel3._roomRequestState;
                do {
                    value2 = d0Var4.getValue();
                } while (!d0Var4.b(value2, RoomRequestState.copy$default((RoomRequestState) value2, false, true, false, null, null, false, null, null, null, 508, null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RoomRequestViewModel(@NotNull RoomRequestRepository roomRequestRepository) {
        Intrinsics.checkNotNullParameter(roomRequestRepository, "roomRequestRepository");
        this.roomRequestRepository = roomRequestRepository;
        d0<RoomRequestState> d0VarA = s0.a(new RoomRequestState(false, false, false, null, null, false, null, null, null, 511, null));
        this._roomRequestState = d0VarA;
        this.roomRequestState = d0VarA;
        this.rawOptions = CollectionsKt.emptyList();
        fetchRoomRequestLabels();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getBaseList() {
        return CollectionsKt.plus(CollectionsKt.listOf(AccommodationProfile.NONE), this.rawOptions);
    }

    private final RoomRequestState getCurrentState() {
        return (RoomRequestState) this._roomRequestState.getValue();
    }

    public final void fetchRoomRequestLabels() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final StateFlow<RoomRequestState> getRoomRequestState() {
        return this.roomRequestState;
    }

    public final void onSaveRoomRequests(@NotNull Function0<Unit> onSaveSuccess) {
        Object value;
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        if (((RoomRequestState) this.roomRequestState.getValue()).isClickEnabled()) {
            d0<RoomRequestState> d0Var = this._roomRequestState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, RoomRequestState.copy$default((RoomRequestState) value, false, false, false, null, null, false, null, null, null, 507, null)));
            RoomRequestRepository roomRequestRepository = this.roomRequestRepository;
            AccommodationProfile primaryOptionSelected = ((RoomRequestState) this.roomRequestState.getValue()).getPrimaryOptionSelected();
            if (Intrinsics.areEqual(primaryOptionSelected != null ? primaryOptionSelected.getDescription() : null, AccommodationProfile.NONE)) {
                primaryOptionSelected = null;
            }
            AccommodationProfile secondaryOptionSelected = ((RoomRequestState) this.roomRequestState.getValue()).getSecondaryOptionSelected();
            roomRequestRepository.saveRoomRequests(primaryOptionSelected, Intrinsics.areEqual(secondaryOptionSelected != null ? secondaryOptionSelected.getDescription() : null, AccommodationProfile.NONE) ? null : secondaryOptionSelected, ((RoomRequestState) this.roomRequestState.getValue()).getRoomReadyOverLocationCheck());
            onSaveSuccess.invoke();
        }
    }

    public final void updatePrimaryOption(@NotNull String primaryOption) {
        AccommodationProfile accommodationProfile;
        List baseList;
        Object value;
        List<AccommodationProfile> listAccommodationPreferences;
        Object next;
        Intrinsics.checkNotNullParameter(primaryOption, "primaryOption");
        RoomRequestContent roomRequestContent = ((RoomRequestState) this.roomRequestState.getValue()).getRoomRequestContent();
        if (roomRequestContent == null || (listAccommodationPreferences = roomRequestContent.getListAccommodationPreferences()) == null) {
            accommodationProfile = null;
        } else {
            Iterator<T> it = listAccommodationPreferences.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String description = ((AccommodationProfile) next).getDescription();
                if (description != null && StringsKt.equals(description, primaryOption, true)) {
                    break;
                }
            }
            accommodationProfile = (AccommodationProfile) next;
        }
        if (Intrinsics.areEqual(primaryOption, AccommodationProfile.NONE)) {
            baseList = getBaseList();
        } else {
            List<String> baseList2 = getBaseList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : baseList2) {
                if (!Intrinsics.areEqual((String) obj, primaryOption)) {
                    arrayList.add(obj);
                }
            }
            baseList = arrayList;
        }
        AccommodationProfile secondaryOptionSelected = getCurrentState().getSecondaryOptionSelected();
        AccommodationProfile secondaryOptionSelected2 = StringsKt.equals(secondaryOptionSelected != null ? secondaryOptionSelected.getDescription() : null, accommodationProfile != null ? accommodationProfile.getDescription() : null, true) ? null : getCurrentState().getSecondaryOptionSelected();
        d0<RoomRequestState> d0Var = this._roomRequestState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, RoomRequestState.copy$default((RoomRequestState) value, false, false, false, accommodationProfile == null ? RoomRequestViewModelKt.DEFAULT_OPTION : accommodationProfile, secondaryOptionSelected2, false, null, null, baseList, 231, null)));
    }

    public final void updateRoomOverLocation(boolean isChecked) {
        d0<RoomRequestState> d0Var = this._roomRequestState;
        while (true) {
            Object value = d0Var.getValue();
            boolean z = isChecked;
            if (d0Var.b(value, RoomRequestState.copy$default((RoomRequestState) value, false, false, false, null, null, z, null, null, null, 479, null))) {
                return;
            } else {
                isChecked = z;
            }
        }
    }

    public final void updateSecondaryOption(@NotNull String secondaryOption) {
        AccommodationProfile accommodationProfile;
        List baseList;
        Object value;
        List<AccommodationProfile> listAccommodationPreferences;
        Object next;
        Intrinsics.checkNotNullParameter(secondaryOption, "secondaryOption");
        RoomRequestContent roomRequestContent = ((RoomRequestState) this.roomRequestState.getValue()).getRoomRequestContent();
        if (roomRequestContent == null || (listAccommodationPreferences = roomRequestContent.getListAccommodationPreferences()) == null) {
            accommodationProfile = null;
        } else {
            Iterator<T> it = listAccommodationPreferences.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String description = ((AccommodationProfile) next).getDescription();
                if (description != null && StringsKt.equals(description, secondaryOption, true)) {
                    break;
                }
            }
            accommodationProfile = (AccommodationProfile) next;
        }
        if (Intrinsics.areEqual(secondaryOption, AccommodationProfile.NONE)) {
            baseList = getBaseList();
        } else {
            List<String> baseList2 = getBaseList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : baseList2) {
                if (!Intrinsics.areEqual((String) obj, secondaryOption)) {
                    arrayList.add(obj);
                }
            }
            baseList = arrayList;
        }
        AccommodationProfile primaryOptionSelected = getCurrentState().getPrimaryOptionSelected();
        AccommodationProfile primaryOptionSelected2 = StringsKt.equals(primaryOptionSelected != null ? primaryOptionSelected.getDescription() : null, accommodationProfile != null ? accommodationProfile.getDescription() : null, true) ? null : getCurrentState().getPrimaryOptionSelected();
        d0<RoomRequestState> d0Var = this._roomRequestState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, RoomRequestState.copy$default((RoomRequestState) value, false, false, false, primaryOptionSelected2, accommodationProfile == null ? RoomRequestViewModelKt.DEFAULT_OPTION : accommodationProfile, false, null, baseList, null, 359, null)));
    }
}
