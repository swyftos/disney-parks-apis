package com.disney.commerce.hkdlcommercelib.features.custom.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceExpandableSectionBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSection;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSectionType;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionAdapter;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSection;", C4Constants.LogDomain.DEFAULT, "isExpanded", "Lcom/disney/wdpro/commons/d;", "activity", "<init>", "(ZLcom/disney/wdpro/commons/d;)V", "Z", "Lcom/disney/wdpro/commons/d;", "getActivity", "()Lcom/disney/wdpro/commons/d;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCustomDetailSectionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomDetailSectionAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1869#2,2:84\n*S KotlinDebug\n*F\n+ 1 CustomDetailSectionAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/custom/detail/CustomDetailSectionAdapter\n*L\n39#1:84,2\n*E\n"})
public class CustomDetailSectionAdapter extends HKDLBaseAdapter<DPADetailSection> {
    public static final int $stable = 8;
    private final com.disney.wdpro.commons.d activity;
    private final boolean isExpanded;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DPADetailSectionType.values().length];
            try {
                iArr[DPADetailSectionType.PACKAGE_INCLUDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DPADetailSectionType.SHOWTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DPADetailSectionType.IMPORTANT_DETAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DPADetailSectionType.HOW_TO_USE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DPADetailSectionType.ADDITIONAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DPADetailSectionType.TERMS_AND_CONDITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CustomDetailSectionAdapter(final boolean z, final com.disney.wdpro.commons.d dVar) {
        super(false, null, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.a
            public final Object invoke(Object obj, Object obj2) {
                return CustomDetailSectionAdapter._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.custom.detail.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CustomDetailSectionAdapter._init_$lambda$1(dVar, z, (HKDLViewHolder) obj, (DPADetailSection) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        this.isExpanded = z;
        this.activity = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        CommerceExpandableSectionBinding commerceExpandableSectionBindingInflate = CommerceExpandableSectionBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceExpandableSectionBindingInflate, "inflate(...)");
        return commerceExpandableSectionBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$1(com.disney.wdpro.commons.d dVar, boolean z, HKDLViewHolder hKDLViewHolder, DPADetailSection dPADetailSection, int i) throws NoWhenBranchMatchedException {
        AutomationID automationID;
        AutomationID automationID2;
        AutomationID automationID3;
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(dPADetailSection, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.databinding.CommerceExpandableSectionBinding");
        CommerceExpandableSectionBinding commerceExpandableSectionBinding = (CommerceExpandableSectionBinding) binding;
        RecyclerView recyclerView = commerceExpandableSectionBinding.recyclerView;
        CustomDetailSectionItemAdapter customDetailSectionItemAdapter = new CustomDetailSectionItemAdapter(dVar);
        customDetailSectionItemAdapter.submit(dPADetailSection.getItems());
        recyclerView.setAdapter(customDetailSectionItemAdapter);
        if (dPADetailSection.isAlwaysExpanded()) {
            z = true;
        }
        LinearLayout linearLayout = commerceExpandableSectionBinding.loCollapsed;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "loCollapsed");
        ViewKt.visibleGone(linearLayout, !z);
        View view = commerceExpandableSectionBinding.vSeparatorSmall;
        Intrinsics.checkNotNullExpressionValue(view, "vSeparatorSmall");
        ViewKt.visibleGone(view, (z || i == 0) ? false : true);
        LinearLayout linearLayout2 = commerceExpandableSectionBinding.loExpanded;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "loExpanded");
        ViewKt.visibleGone(linearLayout2, z);
        View view2 = commerceExpandableSectionBinding.vSeparatorLarge;
        Intrinsics.checkNotNullExpressionValue(view2, "vSeparatorLarge");
        ViewKt.visibleGone(view2, z && i != 0);
        for (Pair pair : CollectionsKt.listOf(new Pair[]{TuplesKt.to(commerceExpandableSectionBinding.tvCollapsedTitle, dPADetailSection.getTitle()), TuplesKt.to(commerceExpandableSectionBinding.tvExpandedTitle, dPADetailSection.getTitle()), TuplesKt.to(commerceExpandableSectionBinding.tvDescription, dPADetailSection.getContent()), TuplesKt.to(commerceExpandableSectionBinding.tvRemarks, dPADetailSection.getRemarks())})) {
            Object objComponent1 = pair.component1();
            Intrinsics.checkNotNullExpressionValue(objComponent1, "component1(...)");
            TextView textView = (TextView) objComponent1;
            String str = (String) pair.component2();
            textView.setText(str);
            ViewKt.visibleGone(textView, str != null);
        }
        LinearLayout linearLayout3 = commerceExpandableSectionBinding.loCollapsed;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "loCollapsed");
        DPADetailSectionType type = dPADetailSection.getType();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        switch (iArr[type.ordinal()]) {
            case 1:
                automationID = AutomationID.DPA_LABEL_PACKAGE_INCLUDES_TITLE;
                break;
            case 2:
                automationID = AutomationID.DPA_BUTTON_SHOW_TIME;
                break;
            case 3:
                automationID = AutomationID.DPA_BUTTON_IMPORTANT_DETAILS;
                break;
            case 4:
                automationID = AutomationID.DPA_BUTTON_HOW_TO_USE;
                break;
            case 5:
                automationID = AutomationID.DPA_BUTTON_CANCELLATION_POLICY;
                break;
            case 6:
                automationID = AutomationID.DPA_BUTTON_TERMS_CONDITIONS;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ViewXKt.setContentDesc$default(linearLayout3, automationID, null, 2, null);
        TextView textView2 = commerceExpandableSectionBinding.tvExpandedTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvExpandedTitle");
        switch (iArr[dPADetailSection.getType().ordinal()]) {
            case 1:
                automationID2 = AutomationID.DPA_LABEL_TITLE;
                break;
            case 2:
                automationID2 = AutomationID.DPA_LABEL_TITLE;
                break;
            case 3:
                automationID2 = AutomationID.DPA_LABEL_IMPORTANT_DETAIL_TITLE;
                break;
            case 4:
                automationID2 = AutomationID.DPA_LABEL_HOW_TO_USE_TITLE;
                break;
            case 5:
                automationID2 = dPADetailSection.isTNC() ? AutomationID.DPA_LABEL_TNC_TITLE : AutomationID.DPA_LABEL_CANCELLATION_POLICY_TITLE;
                break;
            case 6:
                automationID2 = AutomationID.DPA_LABEL_TNC_TITLE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ViewXKt.setContentDesc$default(textView2, automationID2, null, 2, null);
        TextView textView3 = commerceExpandableSectionBinding.tvDescription;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvDescription");
        switch (iArr[dPADetailSection.getType().ordinal()]) {
            case 1:
                automationID3 = AutomationID.DPA_LABEL_PACKAGE_INCLUDES_DESCRIPTION;
                break;
            case 2:
                automationID3 = AutomationID.DPA_LABEL_DESCRIPTION;
                break;
            case 3:
                automationID3 = AutomationID.DPA_LABEL_IMPORTANT_DETAIL_DESCRIPTION;
                break;
            case 4:
                automationID3 = AutomationID.DPA_LABEL_HOW_TO_USE_DESCRIPTION;
                break;
            case 5:
                automationID3 = dPADetailSection.isTNC() ? AutomationID.DPA_LABEL_TNC_DESCRIPTION : AutomationID.DPA_LABEL_CANCELLATION_POLICY_DESCRIPTION;
                break;
            case 6:
                automationID3 = AutomationID.DPA_LABEL_TNC_DESCRIPTION;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ViewXKt.setContentDesc$default(textView3, automationID3, null, 2, null);
        TextView textView4 = commerceExpandableSectionBinding.tvRemarks;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvRemarks");
        ViewXKt.setContentDesc$default(textView4, AutomationID.DPA_LABEL_TIPS, null, 2, null);
        return Unit.INSTANCE;
    }

    public final com.disney.wdpro.commons.d getActivity() {
        return this.activity;
    }

    public /* synthetic */ CustomDetailSectionAdapter(boolean z, com.disney.wdpro.commons.d dVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : dVar);
    }
}
