package com.disney.wdpro.eservices_ui.dine_plans.detail.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetailsKt;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Entitlement;
import com.disney.wdpro.eservices_ui.dine_plans.databinding.DinePlansEntitlementSectionBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/views/EntitlementsLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setEntitlements", "", "entitlements", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Entitlement;", "getEntitlementContentDescription", "", "entitlement", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementsLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementsLayout.kt\ncom/disney/wdpro/eservices_ui/dine_plans/detail/views/EntitlementsLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1869#2,2:53\n*S KotlinDebug\n*F\n+ 1 EntitlementsLayout.kt\ncom/disney/wdpro/eservices_ui/dine_plans/detail/views/EntitlementsLayout\n*L\n20#1:53,2\n*E\n"})
public final class EntitlementsLayout extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntitlementsLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getEntitlementContentDescription(Entitlement entitlement) {
        return GlueTextUtilKt.asEServicesGlueTextFormatted(getContext().getString(R.string.dine_plans_entitlement_section_accessibility), new Object[]{entitlement.getCouponDescription(), Integer.valueOf(entitlement.getAvailable()), Integer.valueOf(entitlement.getIssued()), Integer.valueOf(entitlement.getRedeemed())});
    }

    public final void setEntitlements(@Nullable List<? extends Entitlement> entitlements) {
        removeAllViews();
        if (entitlements != null) {
            for (Entitlement entitlement : entitlements) {
                DinePlansEntitlementSectionBinding dinePlansEntitlementSectionBindingInflate = DinePlansEntitlementSectionBinding.inflate(LayoutInflater.from(getContext()), this, false);
                String strAsEServicesGlueTextFormattedAndroid = GlueTextUtilKt.asEServicesGlueTextFormattedAndroid(getContext().getString(R.string.dine_plans_entitlement_issued), new Object[]{Integer.valueOf(entitlement.getIssued())});
                String strAsEServicesGlueTextFormattedAndroid2 = GlueTextUtilKt.asEServicesGlueTextFormattedAndroid(getContext().getString(R.string.dine_plans_entitlement_redeemed), new Object[]{Integer.valueOf(entitlement.getRedeemed())});
                dinePlansEntitlementSectionBindingInflate.entitlementIcon.setText(getContext().getString(DinePlansDetailsKt.getIcon(entitlement.getCouponCode())));
                dinePlansEntitlementSectionBindingInflate.entitlementTitle.setText(entitlement.getCouponDescription());
                dinePlansEntitlementSectionBindingInflate.entitlementIssued.setText(strAsEServicesGlueTextFormattedAndroid);
                dinePlansEntitlementSectionBindingInflate.entitlementRedeemed.setText(strAsEServicesGlueTextFormattedAndroid2);
                dinePlansEntitlementSectionBindingInflate.entitlementAvailable.setText(String.valueOf(entitlement.getAvailable()));
                dinePlansEntitlementSectionBindingInflate.entitlementSection.setContentDescription(getEntitlementContentDescription(entitlement));
                Intrinsics.checkNotNullExpressionValue(dinePlansEntitlementSectionBindingInflate, "let(...)");
                addView(dinePlansEntitlementSectionBindingInflate.getRoot());
            }
        }
    }
}
