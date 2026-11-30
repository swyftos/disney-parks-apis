package vz;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001,B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u001b8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020\u001b8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lvz/d;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Lxz/a;", "copyModel", "", "i", "(Lxz/a;)V", "Lxz/b;", "item", "j", "(Lxz/b;)V", "k", "Lvz/d$a;", "listener", "g", "(Lxz/b;Lvz/d$a;)V", "Landroid/view/View;", "card", "Landroid/view/View;", "l", "()Landroid/view/View;", "Landroid/widget/TextView;", "cardHeaderIcon", "Landroid/widget/TextView;", "cardHeaderText", "name", "getName", "()Landroid/widget/TextView;", "location", "getLocation", "primaryStatus", "secondaryStatus", "", "facilityLocationFormat", "Ljava/lang/String;", "Landroid/graphics/Typeface;", "avenirRoman", "Landroid/graphics/Typeface;", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class d extends RecyclerView.f0 {
    private final Typeface avenirRoman;
    private final View card;
    private final TextView cardHeaderIcon;
    private final TextView cardHeaderText;
    private final String facilityLocationFormat;
    private final TextView location;
    private final TextView name;

    @JvmField
    protected final TextView primaryStatus;

    @JvmField
    protected final TextView secondaryStatus;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lvz/d$a;", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "", "Z0", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/g;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void Z0(com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.card = viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_cutlery);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cardHeaderIcon = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.order_list_card_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cardHeaderText = (TextView) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.name = (TextView) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.location = (TextView) viewFindViewById5;
        View viewFindViewById6 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_status_primary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.primaryStatus = (TextView) viewFindViewById6;
        View viewFindViewById7 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_my_orders_status_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.secondaryStatus = (TextView) viewFindViewById7;
        String string = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_facility_location_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.facilityLocationFormat = string;
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(typefaceD, "getTWDCFontLightTypeface(...)");
        this.avenirRoman = typefaceD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(a aVar, xz.b bVar, View view) {
        aVar.Z0(bVar.getOppOrder());
    }

    private final void i(xz.a copyModel) {
    }

    private final void j(xz.b item) {
        this.name.setText(item.getName());
        TextView textView = this.location;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), this.facilityLocationFormat, Arrays.copyOf(new Object[]{item.getLocationParkResort(), item.getLocationLandArea()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
    }

    private final void k(xz.b item) {
        int state = item.getState();
        if (state == 1) {
            item.f();
            if (item.m()) {
                ViewExtKt.f(this.primaryStatus);
                ViewExtKt.f(this.secondaryStatus);
                return;
            } else {
                ViewExtKt.f(this.primaryStatus);
                ViewExtKt.g(this.secondaryStatus);
                this.secondaryStatus.setText(item.getSecondaryStatus());
                return;
            }
        }
        if (v00.j.b(state)) {
            TextView textView = this.primaryStatus;
            textView.setTextAppearance(textView.getContext(), rx.k.sb_B2N);
            this.primaryStatus.setTypeface(this.avenirRoman);
        }
        ViewExtKt.g(this.primaryStatus);
        ViewExtKt.g(this.secondaryStatus);
        this.primaryStatus.setText(item.getPrimaryStatus());
        this.secondaryStatus.setText(item.getSecondaryStatus());
    }

    public final void g(final xz.b item, final a listener) {
        Intrinsics.checkNotNullParameter(item, "item");
        j(item);
        k(item);
        item.g();
        i(null);
        if (listener != null) {
            ((RecyclerView.f0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: vz.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.h(listener, item, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final View getCard() {
        return this.card;
    }
}
