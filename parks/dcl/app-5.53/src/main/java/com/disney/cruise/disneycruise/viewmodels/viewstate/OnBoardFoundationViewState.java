package com.disney.cruise.disneycruise.viewmodels.viewstate;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.common.model.Analytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "", "<init>", "()V", "DashboardTabState", "ExploreTabState", "MyPlansTabState", "MoreTabState", "TabBarState", "AddPlansTabState", "LinkReservation", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$AddPlansTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$DashboardTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$ExploreTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$LinkReservation;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$MoreTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$MyPlansTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$TabBarState;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class OnBoardFoundationViewState {
    public /* synthetic */ OnBoardFoundationViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$DashboardTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DashboardTabState extends OnBoardFoundationViewState {
        public static final DashboardTabState INSTANCE = new DashboardTabState();

        private DashboardTabState() {
            super(null);
        }
    }

    private OnBoardFoundationViewState() {
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$ExploreTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ExploreTabState extends OnBoardFoundationViewState {
        public static final ExploreTabState INSTANCE = new ExploreTabState();

        private ExploreTabState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$MyPlansTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MyPlansTabState extends OnBoardFoundationViewState {
        public static final MyPlansTabState INSTANCE = new MyPlansTabState();

        private MyPlansTabState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$MoreTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MoreTabState extends OnBoardFoundationViewState {
        public static final MoreTabState INSTANCE = new MoreTabState();

        private MoreTabState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$TabBarState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "showAddPlansTab", "", "<init>", "(Z)V", "getShowAddPlansTab", "()Z", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class TabBarState extends OnBoardFoundationViewState {
        private final boolean showAddPlansTab;

        public TabBarState(boolean z) {
            super(null);
            this.showAddPlansTab = z;
        }

        public final boolean getShowAddPlansTab() {
            return this.showAddPlansTab;
        }
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$AddPlansTabState;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "previousTabId", "", "actionItems", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lkotlin/collections/ArrayList;", "closeButtonAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(ILjava/util/ArrayList;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getPreviousTabId", "()I", "getActionItems", "()Ljava/util/ArrayList;", "getCloseButtonAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class AddPlansTabState extends OnBoardFoundationViewState {
        private final ArrayList<ActionItem> actionItems;
        private final Analytics closeButtonAnalytics;
        private final int previousTabId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddPlansTabState(int i, ArrayList<ActionItem> arrayList, Analytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(arrayList, "actionItems");
            this.previousTabId = i;
            this.actionItems = arrayList;
            this.closeButtonAnalytics = analytics;
        }

        public /* synthetic */ AddPlansTabState(int i, ArrayList arrayList, Analytics analytics, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? new ArrayList() : arrayList, (i2 & 4) != 0 ? null : analytics);
        }

        public final ArrayList<ActionItem> getActionItems() {
            return this.actionItems;
        }

        public final Analytics getCloseButtonAnalytics() {
            return this.closeButtonAnalytics;
        }

        public final int getPreviousTabId() {
            return this.previousTabId;
        }
    }

    /* JADX INFO: compiled from: OnBoardFoundationViewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState$LinkReservation;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/OnBoardFoundationViewState;", "tabValue", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "<init>", "(Lcom/go/disney/disneycruise/app/navigation/TabValue;)V", "getTabValue", "()Lcom/go/disney/disneycruise/app/navigation/TabValue;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LinkReservation extends OnBoardFoundationViewState {
        private final TabValue tabValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkReservation(TabValue tabValue) {
            super(null);
            Intrinsics.checkNotNullParameter(tabValue, "tabValue");
            this.tabValue = tabValue;
        }

        public final TabValue getTabValue() {
            return this.tabValue;
        }
    }
}
