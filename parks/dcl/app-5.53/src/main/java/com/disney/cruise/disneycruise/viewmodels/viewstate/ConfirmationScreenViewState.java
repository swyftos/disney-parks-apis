package com.disney.cruise.disneycruise.viewmodels.viewstate;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "", "<init>", "()V", "PreVoyageState", "InVoyageState", "LoadingState", "ThanksForConnectingState", "ThanksForConnectingVoyageUnrolledState", "ThanksForConnectingErrorState", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$InVoyageState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$LoadingState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$PreVoyageState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingErrorState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingVoyageUnrolledState;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ConfirmationScreenViewState {
    public /* synthetic */ ConfirmationScreenViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$PreVoyageState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class PreVoyageState extends ConfirmationScreenViewState {
        public static final PreVoyageState INSTANCE = new PreVoyageState();

        private PreVoyageState() {
            super(null);
        }
    }

    private ConfirmationScreenViewState() {
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$InVoyageState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class InVoyageState extends ConfirmationScreenViewState {
        public static final InVoyageState INSTANCE = new InVoyageState();

        private InVoyageState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$LoadingState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoadingState extends ConfirmationScreenViewState {
        public static final LoadingState INSTANCE = new LoadingState();

        private LoadingState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ThanksForConnectingState extends ConfirmationScreenViewState {
        public static final ThanksForConnectingState INSTANCE = new ThanksForConnectingState();

        private ThanksForConnectingState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingVoyageUnrolledState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ThanksForConnectingVoyageUnrolledState extends ConfirmationScreenViewState {
        public static final ThanksForConnectingVoyageUnrolledState INSTANCE = new ThanksForConnectingVoyageUnrolledState();

        private ThanksForConnectingVoyageUnrolledState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConfirmationScreenViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState$ThanksForConnectingErrorState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ThanksForConnectingErrorState extends ConfirmationScreenViewState {
        public static final ThanksForConnectingErrorState INSTANCE = new ThanksForConnectingErrorState();

        private ThanksForConnectingErrorState() {
            super(null);
        }
    }
}
