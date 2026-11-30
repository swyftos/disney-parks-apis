package com.disney.commerce.hkdlcommercelib.features.custom.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemBinding;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.commerce.hkdlcommercelib.models.ui.POIType;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityParkLocationDisplay;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import v80.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomPackageAttractionAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "onClick", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CustomPackageAttractionAdapter extends HKDLBaseAdapter<POIInfo> {
    public static final int $stable = HKDLBaseAdapter.$stable;
    private final Function1<POIInfo, Unit> onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomPackageAttractionAdapter(final Function1<? super POIInfo, Unit> function1) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.g
            public final Object invoke(Object obj, Object obj2) {
                return CustomPackageAttractionAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.h
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CustomPackageAttractionAdapter._init_$lambda$1(function1, (HKDLViewHolder) obj, (POIInfo) obj2, ((Integer) obj3).intValue());
            }
        }, 10, null);
        Intrinsics.checkNotNullParameter(function1, "onClick");
        this.onClick = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommercePackageItemBinding commercePackageItemBindingInflate = CommercePackageItemBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commercePackageItemBindingInflate, "inflate(...)");
        return commercePackageItemBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(final Function1 function1, HKDLViewHolder hKDLViewHolder, final POIInfo pOIInfo, int i) {
        String detailImageUrl;
        String duration;
        FacilityParkLocationDisplay locations;
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(pOIInfo, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemBinding");
        CommercePackageItemBinding commercePackageItemBinding = (CommercePackageItemBinding) binding;
        ImageView imageView = commercePackageItemBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        POIType type = pOIInfo.getType();
        POIType pOIType = POIType.SHOW;
        ViewXKt.setContentDesc(imageView, type == pOIType ? AutomationID.DPA_IMAGE_SHOWS : AutomationID.DPA_IMAGE_RIDES, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
        TextView textView = commercePackageItemBinding.tvLocation;
        Intrinsics.checkNotNullExpressionValue(textView, "tvLocation");
        ViewXKt.setContentDesc(textView, pOIInfo.getType() == pOIType ? AutomationID.DPA_LABEL_SHOWS_LAND : AutomationID.DPA_LABEL_RIDES_LAND, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
        TextView textView2 = commercePackageItemBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvTitle");
        ViewXKt.setContentDesc(textView2, pOIInfo.getType() == pOIType ? AutomationID.DPA_LABEL_SHOWS_NAME : AutomationID.DPA_LABEL_RIDES_NAME, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
        TextView textView3 = commercePackageItemBinding.tvDurations;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvDurations");
        ViewXKt.setContentDesc(textView3, AutomationID.DPA_LABEL_SHOWS_DURATION, MapsKt.mapOf(TuplesKt.to("{index}", String.valueOf(i))));
        Context context = commercePackageItemBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Facility facilityFacilityInfo = pOIInfo.facilityInfo(context);
        String str = null;
        commercePackageItemBinding.tvTitle.setText(facilityFacilityInfo != null ? facilityFacilityInfo.getName() : null);
        commercePackageItemBinding.tvLocation.setText((facilityFacilityInfo == null || (locations = facilityFacilityInfo.getLocations()) == null) ? null : locations.getDetailsFromList());
        if (facilityFacilityInfo == null || (detailImageUrl = facilityFacilityInfo.getDetailImageUrl()) == null) {
            detailImageUrl = C4Constants.LogDomain.DEFAULT;
        }
        ImageView imageView2 = commercePackageItemBinding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
        k.b(detailImageUrl, imageView2, (Integer) null, 4, (Object) null);
        TextView textView4 = commercePackageItemBinding.tvDurations;
        Context context2 = textView4.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strLocalize = ViewKt.localize(context2, "dpa_detail_page_duration");
        if (facilityFacilityInfo != null && (duration = facilityFacilityInfo.getDuration()) != null) {
            str = CoreXKt.readableDuration(duration);
        }
        textView4.setText(StringsKt.replace$default(strLocalize, "{{mins}}", String.valueOf(str), false, 4, (Object) null));
        TextView textView5 = commercePackageItemBinding.tvDurations;
        Intrinsics.checkNotNullExpressionValue(textView5, "tvDurations");
        ViewKt.visibleGone(textView5, pOIInfo.getType() == pOIType);
        commercePackageItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(pOIInfo);
            }
        });
        return Unit.INSTANCE;
    }

    public final Function1<POIInfo, Unit> getOnClick() {
        return this.onClick;
    }
}
