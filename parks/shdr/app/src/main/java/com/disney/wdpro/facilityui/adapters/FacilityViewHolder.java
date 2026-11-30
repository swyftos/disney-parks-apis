package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.views.FontTextView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00140\u0018J$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0018\u0010\f\u001a\n \n*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0018\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0018\u0010\u0012\u001a\n \n*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FacilityViewHolder;", "Lcom/disney/wdpro/facilityui/adapters/ViewHolder;", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "root", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;Landroid/view/View;)V", "image", "Landroidx/appcompat/widget/AppCompatImageView;", "kotlin.jvm.PlatformType", "Landroidx/appcompat/widget/AppCompatImageView;", "fontImage", "Lcom/disney/wdpro/support/views/FontTextView;", "Lcom/disney/wdpro/support/views/FontTextView;", "name", "Lcom/google/android/material/textview/MaterialTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "distance", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "facilityData", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData$FacilityData;", "onItemClick", "Lkotlin/Function1;", "bindFacilityName", "nameTextView", "", "keyword", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityViewHolder extends ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MaterialTextView distance;
    private final FontTextView fontImage;
    private final AppCompatImageView image;
    private final MaterialTextView name;
    private final NavigationViewModel navigationViewModel;
    private final View root;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FacilityViewHolder$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/facilityui/adapters/FacilityViewHolder;", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "parent", "Landroid/view/ViewGroup;", "layoutId", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FacilityViewHolder from(NavigationViewModel navigationViewModel, ViewGroup parent, int layoutId) {
            Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new FacilityViewHolder(navigationViewModel, viewInflate, null);
        }
    }

    private FacilityViewHolder(NavigationViewModel navigationViewModel, View view) {
        super(view, null);
        this.navigationViewModel = navigationViewModel;
        this.root = view;
        this.image = (AppCompatImageView) view.findViewById(R.id.facilityImage);
        this.fontImage = (FontTextView) view.findViewById(R.id.facilityFontImage);
        this.name = (MaterialTextView) view.findViewById(R.id.facilityName);
        this.distance = (MaterialTextView) view.findViewById(R.id.facilityDistance);
    }

    public /* synthetic */ FacilityViewHolder(NavigationViewModel navigationViewModel, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationViewModel, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bind$lambda$0(Function1 function1, NavigationRecycleViewData.FacilityData facilityData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        function1.invoke(facilityData);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void bindFacilityName(MaterialTextView nameTextView, String name, String keyword) {
        if (name == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(name);
        if (keyword != null && keyword.length() != 0 && StringsKt.contains((CharSequence) name, (CharSequence) keyword, true)) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) name, keyword, 0, true, 2, (Object) null);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(nameTextView.getContext().getColor(R.color.navigation_blue_color)), iIndexOf$default, keyword.length() + iIndexOf$default, 18);
        }
        nameTextView.setText(spannableStringBuilder);
    }

    public final void bind(final NavigationRecycleViewData.FacilityData facilityData, final Function1 onItemClick) {
        String string;
        Intrinsics.checkNotNullParameter(facilityData, "facilityData");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FacilityViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityViewHolder.bind$lambda$0(onItemClick, facilityData, view);
            }
        });
        FinderItem finderItem = facilityData.getFinderItem();
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        Context context = this.root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AppCompatImageView image = this.image;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        FontTextView fontImage = this.fontImage;
        Intrinsics.checkNotNullExpressionValue(fontImage, "fontImage");
        navigationViewModel.setNavigateListItemImage(context, image, fontImage, finderItem);
        MaterialTextView name = this.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Spanned spannedFromHtml = Html.fromHtml(finderItem != null ? finderItem.getName() : null);
        bindFacilityName(name, spannedFromHtml != null ? spannedFromHtml.toString() : null, facilityData.getKeyword());
        if (facilityData.isInPark()) {
            Double lineDistance = finderItem != null ? finderItem.getLineDistance() : null;
            if (lineDistance != null) {
                string = lineDistance.doubleValue() < 1000.0d ? this.root.getContext().getString(R.string.navigation_from_me_by_meters, Integer.valueOf((int) lineDistance.doubleValue())) : this.root.getContext().getString(R.string.navigation_from_me_by_kilometers, Double.valueOf(lineDistance.doubleValue() / ((double) 1000)));
            } else {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            this.distance.setText(string);
        }
    }
}
