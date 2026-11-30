package com.disney.commerce.hkdlcommercelib.features.custom.detail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import au.q;
import au.v;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceDotInstructionBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemsBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceProductInformationSummaryItemBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceTextInstructionBinding;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSectionItem;
import com.disney.commerce.hkdlcommercelib.models.ui.DPAPackageItem;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import com.disney.hkdlcore.databinding.TermsAndConditionsFragmentBinding;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLMultiBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionItemAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLMultiBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionItem;", "Lcom/disney/wdpro/commons/d;", "activity", "<init>", "(Lcom/disney/wdpro/commons/d;)V", "Lcom/disney/wdpro/commons/d;", "getActivity", "()Lcom/disney/wdpro/commons/d;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCustomDetailSectionItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomDetailSectionItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionItemAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,148:1\n216#2,2:149\n216#2,2:151\n*S KotlinDebug\n*F\n+ 1 CustomDetailSectionItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionItemAdapter\n*L\n42#1:149,2\n50#1:151,2\n*E\n"})
public final class CustomDetailSectionItemAdapter extends HKDLMultiBaseAdapter<DPADetailSectionItem> {
    public static final int $stable = 8;
    private final com.disney.wdpro.commons.d activity;

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomDetailSectionItemAdapter() {
        com.disney.wdpro.commons.d dVar = null;
        this(dVar, 1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _init_$lambda$0(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(0, TermsAndConditionsFragmentBinding.inflate(layoutInflater)), TuplesKt.to(1, CommerceDotInstructionBinding.inflate(layoutInflater)), TuplesKt.to(2, CommercePackageItemsBinding.inflate(layoutInflater)), TuplesKt.to(3, CommerceProductInformationSummaryItemBinding.inflate(layoutInflater))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$1(final com.disney.wdpro.commons.d dVar, HKDLViewHolder hKDLViewHolder, DPADetailSectionItem dPADetailSectionItem, int i) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(dPADetailSectionItem, "model");
        if (dPADetailSectionItem instanceof DPADetailSectionItem.NormalText) {
            s9.a binding = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceTextInstructionBinding");
            CommerceTextInstructionBinding commerceTextInstructionBinding = (CommerceTextInstructionBinding) binding;
            DPADetailSectionItem.NormalText normalText = (DPADetailSectionItem.NormalText) dPADetailSectionItem;
            for (Map.Entry entry : MapsKt.mapOf(new Pair[]{TuplesKt.to(commerceTextInstructionBinding.tvTitle, normalText.getText()), TuplesKt.to(commerceTextInstructionBinding.tvContent, normalText.getContent())}).entrySet()) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                TextView textView = (TextView) key;
                textView.setText((String) entry.getValue());
                CharSequence text = textView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                ViewKt.visibleGone(textView, text.length() > 0);
            }
        } else if (dPADetailSectionItem instanceof DPADetailSectionItem.DotText) {
            s9.a binding2 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding2, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceDotInstructionBinding");
            final CommerceDotInstructionBinding commerceDotInstructionBinding = (CommerceDotInstructionBinding) binding2;
            DPADetailSectionItem.DotText dotText = (DPADetailSectionItem.DotText) dPADetailSectionItem;
            SpannableString spannableString = new SpannableString(dotText.getText());
            for (final Map.Entry<String, String> entry2 : dotText.getMap().entrySet()) {
                ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.CustomDetailSectionItemAdapter$2$2$1$clickableSpan$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        commerceDotInstructionBinding.tvDescription.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(entry2.getValue())));
                    }
                };
                Context context = commerceDotInstructionBinding.tvDescription.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ViewXKt.modifyOne(spannableString, ViewKt.localize(context, entry2.getKey()), CollectionsKt.listOf(new Object[]{clickableSpan, new StyleSpan(1)}));
            }
            commerceDotInstructionBinding.tvDescription.setMovementMethod(LinkMovementMethod.getInstance());
            commerceDotInstructionBinding.tvDescription.setText(spannableString);
        } else if (dPADetailSectionItem instanceof DPADetailSectionItem.Package) {
            s9.a binding3 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding3, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemsBinding");
            final CommercePackageItemsBinding commercePackageItemsBinding = (CommercePackageItemsBinding) binding3;
            TextView textView2 = commercePackageItemsBinding.tvTitle;
            DPADetailSectionItem.Package r12 = (DPADetailSectionItem.Package) dPADetailSectionItem;
            DPAPackageItem item = r12.getItem();
            if (item instanceof DPAPackageItem.Attraction) {
                int size = ((DPAPackageItem.Attraction) r12.getItem()).getItems().size();
                Context context2 = ((RecyclerView.f0) hKDLViewHolder).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                str = size + " " + ViewKt.localize(context2, "dpa_detail_page_rides");
            } else {
                if (!(item instanceof DPAPackageItem.Show)) {
                    throw new NoWhenBranchMatchedException();
                }
                int size2 = ((DPAPackageItem.Show) r12.getItem()).getItems().size();
                Context context3 = ((RecyclerView.f0) hKDLViewHolder).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                str = size2 + " " + ViewKt.localize(context3, "dpa_detail_page_shows");
            }
            textView2.setText(str);
            RecyclerView recyclerView = commercePackageItemsBinding.recyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(0, 0, commercePackageItemsBinding.getRoot().getResources().getDimensionPixelSize(j70.d.margin_normal), 0, 11, null));
            RecyclerView recyclerView2 = commercePackageItemsBinding.recyclerView;
            CustomPackageAttractionAdapter customPackageAttractionAdapter = new CustomPackageAttractionAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.e
                public final Object invoke(Object obj) {
                    return CustomDetailSectionItemAdapter._init_$lambda$1$2$0(dVar, commercePackageItemsBinding, (POIInfo) obj);
                }
            });
            customPackageAttractionAdapter.submit(r12.getItem().getItems());
            recyclerView2.setAdapter(customPackageAttractionAdapter);
        } else {
            if (!(dPADetailSectionItem instanceof DPADetailSectionItem.Showtime)) {
                throw new NoWhenBranchMatchedException();
            }
            s9.a binding4 = hKDLViewHolder.getBinding();
            Intrinsics.checkNotNull(binding4, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceProductInformationSummaryItemBinding");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1$2$0(com.disney.wdpro.commons.d dVar, CommercePackageItemsBinding commercePackageItemsBinding, POIInfo pOIInfo) {
        Intrinsics.checkNotNullParameter(pOIInfo, "it");
        if (dVar == null) {
            return Unit.INSTANCE;
        }
        Context context = commercePackageItemsBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        try {
            v vVar = (v) CommerceXKt.asCommerceComponent(context).getFacilityUIManager().f(pOIInfo.getFacilityId()).get();
            FinderDetailsActivity.a aVar = FinderDetailsActivity.Companion;
            Context context2 = commercePackageItemsBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dVar.navigate("facility", new IntentNavigationEntry.b(FinderDetailsActivity.a.c(aVar, context2, vVar, false, (q) null, 0, (String) null, (String) null, (com.disney.wdpro.aligator.d) null, (String) null, (ArrayList) null, (String) null, (String) null, (ArrayList) null, 8184, (Object) null)).m());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    public final com.disney.wdpro.commons.d getActivity() {
        return this.activity;
    }

    public CustomDetailSectionItemAdapter(final com.disney.wdpro.commons.d dVar) {
        super(false, null, null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.c
            public final Object invoke(Object obj) {
                return CustomDetailSectionItemAdapter._init_$lambda$0((LayoutInflater) obj);
            }
        }, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.d
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CustomDetailSectionItemAdapter._init_$lambda$1(dVar, (HKDLViewHolder) obj, (DPADetailSectionItem) obj2, ((Integer) obj3).intValue());
            }
        }, 7, null);
        this.activity = dVar;
    }

    public /* synthetic */ CustomDetailSectionItemAdapter(com.disney.wdpro.commons.d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dVar);
    }
}
