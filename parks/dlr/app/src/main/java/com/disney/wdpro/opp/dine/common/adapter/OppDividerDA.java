package com.disney.wdpro.opp.dine.common.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.adapter.a;
import com.disney.wdpro.opp.dine.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/adapter/OppDividerDA;", "Lcom/disney/wdpro/fnb/commons/adapter/a;", "", "layout", "<init>", "(I)V", "getLayoutId", "()I", "I", "getLayout", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppDividerDA extends a {

    @JvmField
    @NotNull
    public static final a.a ORDER_DETAIL;

    @JvmField
    @NotNull
    public static final a.a ORDER_DETAIL_RFP;
    public static final int VIEW_TYPE = 14000;

    @JvmField
    @NotNull
    public static final a.a WHITE_16_DP;
    private final int layout;
    public static final int $stable = a.$stable;

    @JvmField
    @NotNull
    public static final a.a SINGLE_ITEM = new a.a() { // from class: com.disney.wdpro.opp.dine.common.adapter.OppDividerDA$Companion$SINGLE_ITEM$1
        public int getViewType() {
            return OppDividerDA.VIEW_TYPE;
        }
    };

    static {
        final int i = R.dimen.margin_normal;
        final int i2 = R.color.white;
        WHITE_16_DP = new a.a(i, i2) { // from class: com.disney.wdpro.opp.dine.common.adapter.OppDividerDA$Companion$WHITE_16_DP$1
            public int getViewType() {
                return OppDividerDA.VIEW_TYPE;
            }
        };
        final int i3 = R.dimen.margin_normal;
        final int i4 = R.color.opp_dine_order_detail_cart_background;
        ORDER_DETAIL = new a.a(i3, i4) { // from class: com.disney.wdpro.opp.dine.common.adapter.OppDividerDA$Companion$ORDER_DETAIL$1
            public int getViewType() {
                return OppDividerDA.VIEW_TYPE;
            }
        };
        final int i5 = R.dimen.margin_normal;
        final int i6 = R.color.opp_dine_order_detail_ready_for_pick_up_expanded_items_background_at_20_percent;
        ORDER_DETAIL_RFP = new a.a(i5, i6) { // from class: com.disney.wdpro.opp.dine.common.adapter.OppDividerDA$Companion$ORDER_DETAIL_RFP$1
            public int getViewType() {
                return OppDividerDA.VIEW_TYPE;
            }
        };
    }

    public OppDividerDA() {
        this(0, 1, null);
    }

    public final int getLayout() {
        return this.layout;
    }

    public int getLayoutId() {
        return this.layout;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public OppDividerDA(int i) {
        this.layout = i;
    }

    public /* synthetic */ OppDividerDA(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i);
    }
}
