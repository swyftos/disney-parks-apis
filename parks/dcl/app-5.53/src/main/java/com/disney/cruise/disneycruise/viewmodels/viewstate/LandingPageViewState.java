package com.disney.cruise.disneycruise.viewmodels.viewstate;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LandingPageViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "", "<init>", "()V", "CancelState", "AtHomeSuccessState", "LoadingState", "ErrorState", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$AtHomeSuccessState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$CancelState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$ErrorState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$LoadingState;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class LandingPageViewState {
    public /* synthetic */ LandingPageViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: LandingPageViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$CancelState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CancelState extends LandingPageViewState {
        public static final CancelState INSTANCE = new CancelState();

        private CancelState() {
            super(null);
        }
    }

    private LandingPageViewState() {
    }

    /* JADX INFO: compiled from: LandingPageViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$AtHomeSuccessState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AtHomeSuccessState extends LandingPageViewState {
        public static final AtHomeSuccessState INSTANCE = new AtHomeSuccessState();

        private AtHomeSuccessState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LandingPageViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$LoadingState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoadingState extends LandingPageViewState {
        public static final LoadingState INSTANCE = new LoadingState();

        private LoadingState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LandingPageViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState$ErrorState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ErrorState extends LandingPageViewState {
        public static final ErrorState INSTANCE = new ErrorState();

        private ErrorState() {
            super(null);
        }
    }
}
