package com.disney.wdpro.facilityui.adapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewDataKt;
import com.disney.wdpro.facilityui.model.ViewTypeWrapper;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "Lcom/disney/wdpro/facilityui/adapters/ViewHolder;", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "onNavigationItemClick", "Lkotlin/Function1;", "", "onRefresh", "Lkotlin/Function0;", "<init>", "(Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "layoutStyle", "Lcom/disney/wdpro/facilityui/adapters/NavigationLayoutStyle;", "getLayoutStyle", "()Lcom/disney/wdpro/facilityui/adapters/NavigationLayoutStyle;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemViewType", "Lcom/disney/wdpro/facilityui/adapters/NavigationSelectAdapter;", "Lcom/disney/wdpro/facilityui/adapters/NavigationSelectListAdapter;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NavigationAdapter extends ListAdapter {
    private final NavigationViewModel navigationViewModel;
    private final Function1 onNavigationItemClick;
    private final Function0 onRefresh;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewTypeWrapper.values().length];
            try {
                iArr[ViewTypeWrapper.MyLocationViewType.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewTypeWrapper.FacilityViewType.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewTypeWrapper.SuggestionDataViewType.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private NavigationAdapter(NavigationViewModel navigationViewModel, Function1 function1, Function0 function0) {
        super(SelectListDataDiffCallback.INSTANCE);
        this.navigationViewModel = navigationViewModel;
        this.onNavigationItemClick = function1;
        this.onRefresh = function0;
    }

    public /* synthetic */ NavigationAdapter(NavigationViewModel navigationViewModel, Function1 function1, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationViewModel, function1, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(NavigationAdapter navigationAdapter, NavigationRecycleViewData.MyLocationData myLocationData, NavigationRecycleViewData.MyLocationData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        navigationAdapter.onNavigationItemClick.invoke(myLocationData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$1(NavigationAdapter navigationAdapter, NavigationRecycleViewData.FacilityData facilityData, NavigationRecycleViewData.FacilityData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        navigationAdapter.onNavigationItemClick.invoke(facilityData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2(NavigationAdapter navigationAdapter, NavigationRecycleViewData.SuggestionData suggestionData, NavigationRecycleViewData.SuggestionData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        navigationAdapter.onNavigationItemClick.invoke(suggestionData);
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ((NavigationRecycleViewData) getCurrentList().get(position)).getViewTypeWrapper().getValue();
    }

    public abstract NavigationLayoutStyle getLayoutStyle();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((ViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setTag(R.id.navigation_list_item_tag, Integer.valueOf(position));
        if (holder instanceof MyLocationViewHolder) {
            Object obj = getCurrentList().get(position);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.NavigationRecycleViewData.MyLocationData");
            final NavigationRecycleViewData.MyLocationData myLocationData = (NavigationRecycleViewData.MyLocationData) obj;
            ((MyLocationViewHolder) holder).bind(myLocationData, new Function1() { // from class: com.disney.wdpro.facilityui.adapters.NavigationAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NavigationAdapter.onBindViewHolder$lambda$0(this.f$0, myLocationData, (NavigationRecycleViewData.MyLocationData) obj2);
                }
            }, this.onRefresh);
            return;
        }
        if (holder instanceof FacilityViewHolder) {
            Object obj2 = getCurrentList().get(position);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.NavigationRecycleViewData.FacilityData");
            final NavigationRecycleViewData.FacilityData facilityData = (NavigationRecycleViewData.FacilityData) obj2;
            ((FacilityViewHolder) holder).bind(facilityData, new Function1() { // from class: com.disney.wdpro.facilityui.adapters.NavigationAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return NavigationAdapter.onBindViewHolder$lambda$1(this.f$0, facilityData, (NavigationRecycleViewData.FacilityData) obj3);
                }
            });
            return;
        }
        if (!(holder instanceof SuggestionViewHolder)) {
            throw new NoWhenBranchMatchedException();
        }
        Object obj3 = getCurrentList().get(position);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.NavigationRecycleViewData.SuggestionData");
        final NavigationRecycleViewData.SuggestionData suggestionData = (NavigationRecycleViewData.SuggestionData) obj3;
        ((SuggestionViewHolder) holder).bind(suggestionData, new Function1() { // from class: com.disney.wdpro.facilityui.adapters.NavigationAdapter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return NavigationAdapter.onBindViewHolder$lambda$2(this.f$0, suggestionData, (NavigationRecycleViewData.SuggestionData) obj4);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = WhenMappings.$EnumSwitchMapping$0[NavigationRecycleViewDataKt.toViewTypeWrapper(viewType).ordinal()];
        if (i == 1) {
            return MyLocationViewHolder.INSTANCE.from(parent, getLayoutStyle().getMyLocationStyle());
        }
        if (i == 2) {
            return FacilityViewHolder.INSTANCE.from(this.navigationViewModel, parent, getLayoutStyle().getFacilityStyle());
        }
        if (i == 3) {
            return SuggestionViewHolder.INSTANCE.from(parent, getLayoutStyle().getSuggestionStyle());
        }
        throw new NoWhenBranchMatchedException();
    }
}
