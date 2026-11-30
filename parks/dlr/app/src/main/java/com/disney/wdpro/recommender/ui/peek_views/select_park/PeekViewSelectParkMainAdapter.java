package com.disney.wdpro.recommender.ui.peek_views.select_park;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001cJ\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0019H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00106\u001a\u00020\b2\u0006\u0010(\u001a\u0002032\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107R$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00108R$\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR&\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bT\u0010\u0018\u001a\u0004\bR\u0010SR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "", "clickListener", "Lcom/disney/wdpro/recommender/ui/peek_views/select_park/SelectedReporter;", "selectedReporter", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "ensureFacilityIdFormat", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Date;", "selectedDate", "selectedParkId", "", "shouldReport", "updateAvailableParks", "(Ljava/util/Date;Ljava/lang/String;Z)V", "dataSetChanged", "()V", "", "position", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "currentParkHeaderData", "launchParkSelector", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;)V", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;", ScanAndGoApiPathConstants.PATH_ITEM, "onSelectParkClicked", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;)V", "Lkotlin/jvm/functions/Function1;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "parkHoppingHoursUseCase", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "getParkHoppingHoursUseCase", "()Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "setParkHoppingHoursUseCase", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Ljava/lang/String;", "getSelectedParkId", "()Ljava/lang/String;", "setSelectedParkId", "(Ljava/lang/String;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewSelectParkMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewSelectParkMainAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1056#2:165\n1869#2:166\n1870#2:168\n1#3:167\n*S KotlinDebug\n*F\n+ 1 PeekViewSelectParkMainAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter\n*L\n62#1:165\n62#1:166\n62#1:168\n*E\n"})
public final class PeekViewSelectParkMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements SelectParkAdapter.SelectParkActions {
    public static final int $stable = 8;

    @Nullable
    private Function1<? super String, Unit> clickListener;

    @NotNull
    private final m1<Object> delegateAdapters;

    @NotNull
    private final List<g> items;

    @Inject
    public RecommenderParkHoppingHoursUseCase parkHoppingHoursUseCase;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private String selectedParkId;

    @Nullable
    private Function1<? super SelectedReporter, Unit> selectedReporter;

    @Inject
    public x time;

    public PeekViewSelectParkMainAdapter(@NotNull Context context, @Nullable Function1<? super String, Unit> function1, @Nullable Function1<? super SelectedReporter, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.clickListener = function1;
        this.selectedReporter = function2;
        this.items = new ArrayList();
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        this.selectedParkId = "";
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        m1Var.k(SelectParkAdapter.SELECT_PARK_VIEW_TYPE, new SelectParkAdapter(context));
    }

    private final String ensureFacilityIdFormat(String str) {
        if (StringsKt.endsWith$default(str, ";entityType=theme-park", false, 2, (Object) null)) {
            return str;
        }
        return str + ";entityType=theme-park";
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    public static /* synthetic */ void updateAvailableParks$default(PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter, Date date, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            date = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        peekViewSelectParkMainAdapter.updateAvailableParks(date, str, z);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<g> getItems() {
        return this.items;
    }

    @NotNull
    public final RecommenderParkHoppingHoursUseCase getParkHoppingHoursUseCase() {
        RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase = this.parkHoppingHoursUseCase;
        if (recommenderParkHoppingHoursUseCase != null) {
            return recommenderParkHoppingHoursUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkHoppingHoursUseCase");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final String getSelectedParkId() {
        return this.selectedParkId;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter.SelectParkActions
    public void launchParkSelector(@Nullable ParkHeaderData currentParkHeaderData) {
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter.SelectParkActions
    public void onSelectParkClicked(@NotNull SelectParkAdapter.SelectParkViewHolder holder, @NotNull SelectParkAdapter.SelectParkViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        int size = this.items.size();
        for (int i = 0; i < size; i++) {
            if (this.items.get(i).getViewType() == 10053 && Intrinsics.areEqual(item, this.items.get(i))) {
                Function1<? super String, Unit> function1 = this.clickListener;
                if (function1 != null) {
                    function1.invoke(item.getParkHeaderData().getFacilityId());
                }
                Function1<? super SelectedReporter, Unit> function2 = this.selectedReporter;
                if (function2 != null) {
                    String parkName = item.getParkHeaderData().getParkName();
                    String facilityId = item.getParkHeaderData().getFacilityId();
                    String str = item.getDisplayHours().get("parkHours");
                    if (str == null) {
                        str = "";
                    }
                    String str2 = item.getDisplayHours().get("parkHopper");
                    function2.invoke(new SelectedReporter(parkName, facilityId, str, str2 != null ? str2 : "", item.getParkHeaderData().getLocationIcon()));
                }
            }
        }
    }

    public final void setParkHoppingHoursUseCase(@NotNull RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase) {
        Intrinsics.checkNotNullParameter(recommenderParkHoppingHoursUseCase, "<set-?>");
        this.parkHoppingHoursUseCase = recommenderParkHoppingHoursUseCase;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setSelectedParkId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedParkId = str;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void updateAvailableParks(@Nullable Date selectedDate, @Nullable String selectedParkId, boolean shouldReport) {
        List<ParkHeaderData> listSortedWith;
        Function1<? super SelectedReporter, Unit> function1;
        if (selectedDate == null) {
            selectedDate = getTime().w();
            Intrinsics.checkNotNullExpressionValue(selectedDate, "getNowTrimed(...)");
        }
        Date date = selectedDate;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, getTime().r());
        simpleDateFormat.setTimeZone(getTime().F());
        List parkHeaders = getRecommenderThemer().getParkHeaders();
        if (parkHeaders == null || (listSortedWith = CollectionsKt.sortedWith(parkHeaders, new Comparator() { // from class: com.disney.wdpro.recommender.ui.peek_views.select_park.PeekViewSelectParkMainAdapter$updateAvailableParks$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ParkHeaderData) t).getPriority()), Integer.valueOf(((ParkHeaderData) t2).getPriority()));
            }
        })) == null) {
            return;
        }
        for (ParkHeaderData parkHeaderData : listSortedWith) {
            HashMap map = new HashMap();
            RecommenderParkHoppingHoursUseCase.invoke$default(getParkHoppingHoursUseCase(), ensureFacilityIdFormat(parkHeaderData.getFacilityId()), simpleDateFormat, map, date, (List) null, 16, (Object) null);
            SelectParkAdapter.SelectParkViewType selectParkViewType = new SelectParkAdapter.SelectParkViewType(parkHeaderData, this, map, false);
            this.items.add(selectParkViewType);
            if (selectedParkId != null && Intrinsics.areEqual(selectedParkId, parkHeaderData.getFacilityId()) && shouldReport && (function1 = this.selectedReporter) != null) {
                String parkName = parkHeaderData.getParkName();
                String facilityId = parkHeaderData.getFacilityId();
                String str = selectParkViewType.getDisplayHours().get("parkHours");
                if (str == null) {
                    str = "";
                }
                String str2 = selectParkViewType.getDisplayHours().get("parkHopper");
                function1.invoke(new SelectedReporter(parkName, facilityId, str, str2 == null ? "" : str2, parkHeaderData.getLocationIcon()));
            }
        }
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((c) objE).onBindViewHolder(holder, gVar);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }

    public /* synthetic */ PeekViewSelectParkMainAdapter(Context context, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : function1, (i & 4) != 0 ? null : function2);
    }
}
