package com.disney.wdpro.facilityui.adapters;

import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/NavigationSelectListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "onNavigationItemClick", "Lkotlin/Function1;", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "", "onRefresh", "Lkotlin/Function0;", "<init>", "(Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "layoutStyle", "Lcom/disney/wdpro/facilityui/adapters/NavigationLayoutStyle;", "getLayoutStyle", "()Lcom/disney/wdpro/facilityui/adapters/NavigationLayoutStyle;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSelectListAdapter extends NavigationAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationSelectListAdapter(NavigationViewModel navigationViewModel, Function1 onNavigationItemClick, Function0 onRefresh) {
        super(navigationViewModel, onNavigationItemClick, onRefresh, null);
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(onNavigationItemClick, "onNavigationItemClick");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
    }

    public /* synthetic */ NavigationSelectListAdapter(NavigationViewModel navigationViewModel, Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationViewModel, function1, (i & 4) != 0 ? new Function0() { // from class: com.disney.wdpro.facilityui.adapters.NavigationSelectListAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    @Override // com.disney.wdpro.facilityui.adapters.NavigationAdapter
    public NavigationLayoutStyle getLayoutStyle() {
        return NavigationLayoutStyle.SelectList;
    }
}
