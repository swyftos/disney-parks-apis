package com.disney.wdpro.facilityui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/MyLocationViewHolder;", "Lcom/disney/wdpro/facilityui/adapters/ViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "content", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "Lcom/google/android/material/textview/MaterialTextView;", "refresh", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "myLocationData", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$MyLocationData;", "onItemClick", "Lkotlin/Function1;", "onRefresh", "Lkotlin/Function0;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyLocationViewHolder extends ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MaterialTextView content;
    private final MaterialTextView refresh;
    private final View root;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/MyLocationViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/facilityui/adapters/MyLocationViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutId", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyLocationViewHolder from(ViewGroup parent, int layoutId) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new MyLocationViewHolder(viewInflate, null);
        }
    }

    private MyLocationViewHolder(View view) {
        super(view, null);
        this.root = view;
        this.content = (MaterialTextView) view.findViewById(R.id.myPositionName);
        this.refresh = (MaterialTextView) view.findViewById(R.id.myPositionRefresh);
    }

    public /* synthetic */ MyLocationViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bind$lambda$0(Function1 function1, NavigationRecycleViewData.MyLocationData myLocationData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        function1.invoke(myLocationData);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bind$lambda$1(Function0 function0, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        function0.mo3339invoke();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void bind(final NavigationRecycleViewData.MyLocationData myLocationData, final Function1 onItemClick, final Function0 onRefresh) {
        Intrinsics.checkNotNullParameter(myLocationData, "myLocationData");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.MyLocationViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyLocationViewHolder.bind$lambda$0(onItemClick, myLocationData, view);
            }
        });
        if (myLocationData.isInPark()) {
            this.refresh.setVisibility(4);
            String string = this.root.getContext().getString(R.string.navigation_map_location_my_location);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.content.setText(string);
            return;
        }
        this.refresh.setVisibility(0);
        this.content.setText(this.root.getContext().getString(R.string.navigation_select_not_in_park));
        this.content.setTextColor(this.root.getContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_gray_forty));
        this.refresh.setText(this.root.getContext().getString(R.string.navigation_refresh_location));
        this.refresh.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.MyLocationViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyLocationViewHolder.bind$lambda$1(onRefresh, view);
            }
        });
    }
}
