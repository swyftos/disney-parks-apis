package com.disney.cruise.disneycruise.feature.futurecruise.viewstate;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VacationPlanningDeskViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState;", "", "<init>", "()V", "Success", "Failure", "Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState$Failure;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState$Success;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class VacationPlanningDeskViewState {
    public /* synthetic */ VacationPlanningDeskViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: VacationPlanningDeskViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState$Success;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Success extends VacationPlanningDeskViewState {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    private VacationPlanningDeskViewState() {
    }

    /* JADX INFO: compiled from: VacationPlanningDeskViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState$Failure;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/viewstate/VacationPlanningDeskViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Failure extends VacationPlanningDeskViewState {
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }
    }
}
