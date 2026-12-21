package com.go.disney.disneycruise.sdui.view;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template45PageScreenState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", "", "<init>", "()V", "Loading", "Success", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Error;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Loading;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Success;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class Template45PageScreenState {
    public /* synthetic */ Template45PageScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Template45PageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Loading;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Loading extends Template45PageScreenState {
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

    private Template45PageScreenState() {
    }

    /* JADX INFO: compiled from: Template45PageScreenState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Success;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "title", "theme", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTheme", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Success extends Template45PageScreenState {
        private final List<RecyclerViewType> sections;
        private final String theme;
        private final String title;

        public final List<RecyclerViewType> getSections() {
            return this.sections;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<? extends RecyclerViewType> list, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(list, OnBoardMetricsAnalyticsConstants.SECTIONS);
            this.sections = list;
            this.title = str;
            this.theme = str2;
        }
    }

    /* JADX INFO: compiled from: Template45PageScreenState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState$Error;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", OnBoardMetricsAnalyticsConstants.SECTIONS, "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Error extends Template45PageScreenState {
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
