package vz;

import android.content.Context;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.common.base.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lvz/a;", "Lcom/disney/wdpro/commons/adapter/a;", "Lvz/d;", "Lxz/b;", "<init>", "()V", "vh", "recyclerModel", "", "b", "(Lvz/d;Lxz/b;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements com.disney.wdpro.commons.adapter.a<d, xz.b> {
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed  */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(d vh, xz.b recyclerModel) {
        String mainButtonCtaDisplayText;
        String strA;
        String mainButtonCtaDisplayText2;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        Context context = ((RecyclerView.f0) vh).itemView.getContext();
        com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder = recyclerModel.getOppOrder();
        k70.d dVar = new k70.d(context);
        dVar.a(rx.j.opp_dine_my_orders_card_mobile_title);
        if ((oppOrder != null ? Integer.valueOf(oppOrder.c()) : null) != null && !v00.h.e(oppOrder.c()) && !recyclerModel.getIsFromDashboard()) {
            dVar.l(recyclerModel.getDateWithFormat());
        }
        if (oppOrder != null) {
            oppOrder.b();
        }
        dVar.l(recyclerModel.getName()).l(recyclerModel.getLocationParkResort()).l(recyclerModel.getLocationLandArea());
        if (oppOrder == null || oppOrder.c() != 3) {
            dVar.l(recyclerModel.getPrimaryStatus());
            dVar.l(recyclerModel.getSecondaryStatus());
        } else {
            dVar.l(context.getString(rx.j.opp_dine_accessibility_order_number_format, v00.j.a(oppOrder))).a(rx.j.opp_dine_accessibility_ready_for_pickup).l(oppOrder.d());
        }
        if (recyclerModel.getShowMainButton()) {
            Button button = (Button) ((RecyclerView.f0) vh).itemView.findViewById(rx.f.opp_dine_my_orders_card_main_button);
            recyclerModel.f();
            int state = recyclerModel.getState();
            if (state == 2 && (mainButtonCtaDisplayText2 = recyclerModel.getMainButtonCtaDisplayText()) != null && mainButtonCtaDisplayText2.length() != 0) {
                mainButtonCtaDisplayText = recyclerModel.getMainButtonCtaDisplayText();
                if (!v.b(mainButtonCtaDisplayText)) {
                    button.setContentDescription(mainButtonCtaDisplayText);
                } else if (recyclerModel.getOppOrder() != null) {
                    strA = recyclerModel.getOppOrder().a();
                    Intrinsics.checkNotNullExpressionValue(strA, "getCallToActionText(...)");
                    if (!v.b(strA.toString())) {
                        button.setContentDescription(strA);
                    }
                }
            } else if (state == 2 || state == 3) {
                button.setContentDescription(context.getString(rx.j.opp_dine_order_view_order_details_text));
            } else {
                recyclerModel.m();
                mainButtonCtaDisplayText = recyclerModel.getMainButtonCtaDisplayText();
                if (!v.b(mainButtonCtaDisplayText)) {
                    button.setContentDescription(mainButtonCtaDisplayText);
                } else if (recyclerModel.getOppOrder() != null) {
                    strA = recyclerModel.getOppOrder().a();
                    Intrinsics.checkNotNullExpressionValue(strA, "getCallToActionText(...)");
                    if (!v.b(strA.toString())) {
                        button.setContentDescription(strA);
                    }
                }
            }
        }
        dVar.a(rx.j.opp_dine_accessibility_order_card_hint);
        vh.getCard().setContentDescription(dVar.toString());
    }
}
