package com.disney.wdpro.my_plans_ui.adapter.accessibility;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.my_plans_ui.viewholder.LineEntitlementItemViewHolder;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.google.common.base.y;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/accessibility/LineEntitlementAccessibilityDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/my_plans_ui/viewholder/LineEntitlementItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UILineEntitlementItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/commons/adapter/g;", "groupAccessibilityProvider", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/support/accessibility/e;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/service/business/DestinationCode;)V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/my_plans_ui/viewholder/LineEntitlementItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UILineEntitlementItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/support/accessibility/e;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/service/business/DestinationCode;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LineEntitlementAccessibilityDelegateAdapter implements a<LineEntitlementItemViewHolder, UILineEntitlementItem> {

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final e<g> groupAccessibilityProvider;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    public LineEntitlementAccessibilityDelegateAdapter(@NotNull x xVar, @NotNull e<g> eVar, @NotNull MyPlansRepository myPlansRepository, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(eVar, "groupAccessibilityProvider");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.groupAccessibilityProvider = eVar;
        this.myPlansRepository = myPlansRepository;
        this.destinationCode = destinationCode;
    }

    public void onBindViewHolderAccessibility(@NotNull LineEntitlementItemViewHolder holder, @NotNull UILineEntitlementItem item) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig lineEntitlementCardConfig = this.myPlansRepository.getLineEntitlementCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        d dVar = new d(context);
        Resources resources = context.getResources();
        if (lineEntitlementCardConfig == null || (string = lineEntitlementCardConfig.getHeader()) == null) {
            string = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        dVar.m(string);
        dVar.m(item.getName());
        dVar.m(item.getPark());
        if (!y.b(item.getLand())) {
            dVar.m(item.getLand());
        }
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        LineEntitlementKind kind = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind, "getKind(...)");
        String string2 = myPlansRepository.getString(context.getString(AdapterUtils.getLineEntitlementDateLabel(kind, this.destinationCode)));
        Intrinsics.checkNotNull(context);
        x xVar = this.time;
        Date startDate = item.getStartDate();
        Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
        Date endDate = item.getEndDate();
        LineEntitlementKind kind2 = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind2, "getKind(...)");
        String lineEntitlementDateValue = AdapterUtils.getLineEntitlementDateValue(context, xVar, startDate, endDate, kind2, this.destinationCode, this.myPlansRepository);
        dVar.m(string2);
        dVar.f(lineEntitlementDateValue);
        MyPlansRepository myPlansRepository2 = this.myPlansRepository;
        LineEntitlementKind kind3 = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind3, "getKind(...)");
        String string3 = myPlansRepository2.getString(context.getString(AdapterUtils.getLineEntitlementCountLabel(kind3)));
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        Intrinsics.checkNotNull(resources);
        String countValue = adapterUtils.getCountValue(resources, item.getGuestNumber());
        dVar.m(string3);
        dVar.f(countValue);
        dVar.m(String.valueOf(this.groupAccessibilityProvider.positionInGroup(item)));
        dVar.f(m.a(context.getString(R.string.cb_accessibility_of_suffix)));
        dVar.f(String.valueOf(this.groupAccessibilityProvider.size(item)));
        dVar.k(R.string.accessibility_button_suffix);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.toString());
    }
}
