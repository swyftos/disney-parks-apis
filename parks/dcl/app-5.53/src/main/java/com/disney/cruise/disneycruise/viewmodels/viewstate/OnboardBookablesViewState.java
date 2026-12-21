package com.disney.cruise.disneycruise.viewmodels.viewstate;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnboardBookablesViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState;", "", "<init>", "()V", "ShowErrorBanner", "LoadURL", "LoadSDUI", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$LoadSDUI;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$LoadURL;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$ShowErrorBanner;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class OnboardBookablesViewState {
    public /* synthetic */ OnboardBookablesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: OnboardBookablesViewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$ShowErrorBanner;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState;", "isTimeOutError", "", "<init>", "(Z)V", "()Z", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ShowErrorBanner extends OnboardBookablesViewState {
        private final boolean isTimeOutError;

        public ShowErrorBanner(boolean z) {
            super(null);
            this.isTimeOutError = z;
        }

        /* JADX INFO: renamed from: isTimeOutError, reason: from getter */
        public final boolean getIsTimeOutError() {
            return this.isTimeOutError;
        }
    }

    private OnboardBookablesViewState() {
    }

    /* JADX INFO: compiled from: OnboardBookablesViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$LoadURL;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoadURL extends OnboardBookablesViewState {
        public static final LoadURL INSTANCE = new LoadURL();

        private LoadURL() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OnboardBookablesViewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState$LoadSDUI;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnboardBookablesViewState;", "json", "", "<init>", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoadSDUI extends OnboardBookablesViewState {
        private final String json;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadSDUI(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "json");
            this.json = str;
        }

        public final String getJson() {
            return this.json;
        }
    }
}
