package com.go.disney.disneycruise.sdui.view;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template434;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template44PageScreenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", "", "<init>", "()V", "Loading", "Success", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Error;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Loading;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Success;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class Template44PageScreenState {
    public /* synthetic */ Template44PageScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Template44PageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Loading;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Loading extends Template44PageScreenState {
        private final List<RecyclerViewType> sections;

        /* JADX WARN: Illegal instructions before constructor call */
        public Loading() {
            List list = null;
            this(list, 1, list);
        }

        public /* synthetic */ Loading(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list);
        }

        public final List<RecyclerViewType> getSections() {
            return this.sections;
        }

        public Loading(List<? extends RecyclerViewType> list) {
            super(null);
            this.sections = list;
        }
    }

    private Template44PageScreenState() {
    }

    /* JADX INFO: compiled from: Template44PageScreenState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Success;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "navigationButton", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "dismissAnalytics", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;)V", "getSections", "()Ljava/util/List;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "getNavigationButton", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template434;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "getDismissAnalytics", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Success extends Template44PageScreenState {
        private final Template415 dismissAnalytics;
        private final Template210 header;
        private final Template434 navigationButton;
        private final List<RecyclerViewType> sections;
        private final Template415 stateAnalytics;

        public final List<RecyclerViewType> getSections() {
            return this.sections;
        }

        public final Template210 getHeader() {
            return this.header;
        }

        public final Template434 getNavigationButton() {
            return this.navigationButton;
        }

        public final Template415 getStateAnalytics() {
            return this.stateAnalytics;
        }

        public final Template415 getDismissAnalytics() {
            return this.dismissAnalytics;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<? extends RecyclerViewType> list, Template210 template210, Template434 template434, Template415 template415, Template415 template416) {
            super(null);
            Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
            this.sections = list;
            this.header = template210;
            this.navigationButton = template434;
            this.stateAnalytics = template415;
            this.dismissAnalytics = template416;
        }
    }

    /* JADX INFO: compiled from: Template44PageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState$Error;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageScreenState;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Error extends Template44PageScreenState {
        private final List<RecyclerViewType> sections;

        /* JADX WARN: Illegal instructions before constructor call */
        public Error() {
            List list = null;
            this(list, 1, list);
        }

        public /* synthetic */ Error(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list);
        }

        public final List<RecyclerViewType> getSections() {
            return this.sections;
        }

        public Error(List<? extends RecyclerViewType> list) {
            super(null);
            this.sections = list;
        }
    }
}
