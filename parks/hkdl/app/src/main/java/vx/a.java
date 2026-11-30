package vx;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lvx/a;", "Lru/a;", "", "layout", "<init>", "(I)V", "c", "()I", "I", "getLayout", "Companion", "e", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a extends ru.a {
    private final int layout;
    public static final int $stable = ru.a.$stable;

    @JvmField
    public static final ru.a.a SINGLE_ITEM = new c();

    @JvmField
    public static final ru.a.a WHITE_16_DP = new d(rx.c.margin_normal, rx.b.white);

    @JvmField
    public static final ru.a.a ORDER_DETAIL = new C0081a(rx.c.margin_normal, rx.b.opp_dine_order_detail_cart_background);

    @JvmField
    public static final ru.a.a ORDER_DETAIL_RFP = new b(rx.c.margin_normal, rx.b.opp_dine_order_detail_ready_for_pick_up_expanded_items_background_at_20_percent);

    /* JADX INFO: renamed from: vx.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vx/a$a", "Lru/a$a;", "", "getViewType", "()I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class C0081a extends ru.a.a {
        C0081a(int i, int i2) {
            super(i, i2);
        }

        public int getViewType() {
            return 14000;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vx/a$b", "Lru/a$a;", "", "getViewType", "()I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ru.a.a {
        b(int i, int i2) {
            super(i, i2);
        }

        public int getViewType() {
            return 14000;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vx/a$c", "Lru/a$a;", "", "getViewType", "()I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ru.a.a {
        c() {
            super(0, 0, 3, (DefaultConstructorMarker) null);
        }

        public int getViewType() {
            return 14000;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vx/a$d", "Lru/a$a;", "", "getViewType", "()I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d extends ru.a.a {
        d(int i, int i2) {
            super(i, i2);
        }

        public int getViewType() {
            return 14000;
        }
    }

    public a(int i) {
        this.layout = i;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLayout() {
        return this.layout;
    }

    public /* synthetic */ a(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i);
    }
}
