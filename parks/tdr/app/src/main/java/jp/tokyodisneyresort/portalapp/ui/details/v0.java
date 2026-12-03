package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1952v;
import U7.R0;
import U7.d1;
import U7.q1;
import U7.r1;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantType;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.my.B3;
import jp.tokyodisneyresort.portalapp.ui.main.my.C3;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.InterfaceC1291m;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.Z2;

/* JADX INFO: compiled from: RestaurantDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB/\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R$\u00105\u001a\u0004\u0018\u00010.8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/v0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Ljp/tokyodisneyresort/portalapp/utils/m;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSnapPhoto", "canOrder", "isMobileOrder", "(Landroid/content/Context;ZZZ)V", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "operating", "Landroid/view/View;", "d0", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;)Landroid/view/View;", "LP7/a;", "facilityInfo", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/Z2;", "z", "Lx7/Z2;", "binding", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "getRestaurant", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "setRestaurant", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "restaurant", "B", "Z", "C", "D", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "E", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class v0 extends AbstractC1127u implements InterfaceC1291m {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Restaurant restaurant;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isSnapPhoto;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean canOrder;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean isMobileOrder;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Z2 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0101a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0101a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new C0101a(this.a, this)));
            X8.a.a.b(p071x9.i0.INSTANCE.a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.categoryType = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_restaurant_detail, this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G X(v0 v0Var) {
        String strGn = v0Var.getRestaurant().gn();
        if (strGn != null) {
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context context = v0Var.getContext();
            C1346t.e(context, "getContext(...)");
            q1.v(v0Var, WebViewActivity.Companion.b(companion, context, strGn, true, null, 8, null));
        }
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y(v0 v0Var) {
        v0Var.getStandbyPassClickListener().invoke(v0Var);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Z(v0 v0Var, RestaurantOperatingV5 it) {
        C1346t.f(it, "it");
        return AbstractC1127u.x(v0Var, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(it.fn(), it.Zm(), it.gn(), R0.C(it, false, 1, null) ? R.color.b4 : R.color.g3), it.bn(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View a0(v0 v0Var, RestaurantOperatingV5 it) {
        C1346t.f(it, "it");
        return v0Var.d0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b0(v0 v0Var) {
        v0Var.getMobileOrderClickListener().invoke(v0Var);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G c0(v0 v0Var, boolean z, P7.a aVar) {
        O7.y0 y0VarS = R0.s(v0Var.getRestaurant());
        if (y0VarS != null) {
            if (z) {
                Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
                Context context = v0Var.getContext();
                C1346t.e(context, "getContext(...)");
                q1.w(v0Var, Tvc2WebViewActivity.Companion.b(companion, context, y0VarS, null, ((Restaurant) aVar).dn(), 4, null), 1000);
            } else {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1009));
            }
        }
        return p079za.G.a;
    }

    private final View d0(RestaurantOperatingV5 operating) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateFn = operating.fn();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateFn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, R0.c(operating, context), operating.gn(), R0.C(operating, false, 1, null) ? R.color.b4 : R.color.g3);
        View viewFindViewById = viewInflate.findViewById(R.id.guide_label_text);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.j((TextView) viewFindViewById, operating.bn());
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
        return this.categoryType;
    }

    public final Restaurant getRestaurant() {
        Restaurant restaurant = this.restaurant;
        if (restaurant != null) {
            return restaurant;
        }
        C1346t.w("restaurant");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    public final void setRestaurant(Restaurant restaurant) {
        C1346t.f(restaurant, "<set-?>");
        this.restaurant = restaurant;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03ad  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(final P7.a facilityInfo, final boolean isLoggedIn, boolean isInPark, g8.a openState) {
        boolean z;
        boolean z2;
        String strAn;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        Restaurant restaurant = (Restaurant) facilityInfo;
        setRestaurant(restaurant);
        boolean zM = C1952v.m(getRestaurant(), openState);
        ArrayList arrayList = new ArrayList();
        if (C1908E0.b(getRestaurant())) {
            B3 b3 = new B3();
            b3.g(R.drawable.icon_map_02);
            b3.f(getContext().getString(R.string.label_details_map));
            b3.h(getOnMapButtonClickListener());
            arrayList.add(b3);
        }
        if (!this.isSnapPhoto && getRestaurant().sn() && !this.isMobileOrder) {
            B3 b4 = new B3();
            b4.g(R.drawable.icon_72_sbp_blue);
            b4.f(getContext().getString(R.string.label_details_fast_pass));
            b4.h(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.p0
                @Override // Ka.a
                public final Object invoke() {
                    return v0.Y(this.a);
                }
            });
            arrayList.add(b4);
        }
        if (getRestaurant().hn() && !this.isSnapPhoto && !this.isMobileOrder) {
            B3 b5 = new B3();
            b5.g(R.drawable.icon_72_mo_blue);
            b5.f(getContext().getString(R.string.label_mobile_order));
            b5.h(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.q0
                @Override // Ka.a
                public final Object invoke() {
                    return v0.b0(this.a);
                }
            });
            arrayList.add(b5);
        }
        if (R0.b(getRestaurant()) && !this.isMobileOrder) {
            B3 b6 = new B3();
            b6.g(R.drawable.icon_reserved_01);
            b6.f(getContext().getString(R.string.label_details_reservation));
            b6.h(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.r0
                @Override // Ka.a
                public final Object invoke() {
                    return v0.c0(this.a, isLoggedIn, facilityInfo);
                }
            });
            arrayList.add(b6);
        }
        String strGn = getRestaurant().gn();
        if (strGn != null && (!Ua.s.i0(strGn))) {
            B3 b7 = new B3();
            b7.g(R.drawable.icon_see_menu_01);
            b7.f(getContext().getString(R.string.label_details_menu));
            b7.h(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.s0
                @Override // Ka.a
                public final Object invoke() {
                    return v0.X(this.a);
                }
            });
            arrayList.add(b7);
        }
        OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerView = this.binding.C;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        C3 c3 = new C3(context);
        c3.l(arrayList);
        olcHorizontalMenuRecyclerView.setButtonAdapter(c3);
        RecyclerView menuButtonContainer = this.binding.C;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        menuButtonContainer.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        boolean z3 = this.canOrder && this.isMobileOrder;
        TextView mobileOrderNextText = this.binding.D;
        C1346t.e(mobileOrderNextText, "mobileOrderNextText");
        mobileOrderNextText.setVisibility(z3 ? 0 : 8);
        Space buttonPadding = this.binding.x;
        C1346t.e(buttonPadding, "buttonPadding");
        buttonPadding.setVisibility(z3 ? 0 : 8);
        if (z3) {
            TextView mobileOrderNextText2 = this.binding.D;
            C1346t.e(mobileOrderNextText2, "mobileOrderNextText");
            mobileOrderNextText2.setOnClickListener(new a(mobileOrderNextText2));
        }
        Restaurant restaurant2 = getRestaurant();
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        String strN = R0.n(restaurant2, context2, null, 2, null);
        if (strN.length() <= 0) {
            strN = null;
        }
        if (strN != null) {
            LinearLayout linearLayout = this.binding.z;
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            linearLayout.addView(new L8.F(context3, R.string.label_details_restaurant_menu_title, strN));
        }
        RestaurantType restaurantTypeTn = getRestaurant().tn();
        if (restaurantTypeTn != null && (strAn = restaurantTypeTn.an()) != null) {
            LinearLayout linearLayout2 = this.binding.z;
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            linearLayout2.addView(new L8.F(context4, R.string.label_details_restaurant_service_type, strAn));
        }
        Restaurant restaurant3 = getRestaurant();
        Context context5 = getContext();
        C1346t.e(context5, "getContext(...)");
        List<String> listE = R0.e(restaurant3, context5);
        List<String> list = listE.isEmpty() ? null : listE;
        if (list != null) {
            LinearLayout linearLayout3 = this.binding.z;
            Context context6 = getContext();
            C1346t.e(context6, "getContext(...)");
            linearLayout3.addView(new L8.F(context6, R.string.label_details_restaurant_price, list));
        }
        Restaurant restaurant4 = getRestaurant();
        LinearLayout explanationItem = this.binding.z;
        C1346t.e(explanationItem, "explanationItem");
        s(restaurant4, explanationItem);
        Restaurant restaurant5 = getRestaurant();
        LinearLayout explanationItem2 = this.binding.z;
        C1346t.e(explanationItem2, "explanationItem");
        r(restaurant5, explanationItem2);
        Restaurant restaurant6 = getRestaurant();
        TextView notesText = this.binding.F;
        C1346t.e(notesText, "notesText");
        O(restaurant6, notesText);
        if (getRestaurant().pn() && !getRestaurant().qn()) {
            TextView textAdvanceReservation = this.binding.J;
            C1346t.e(textAdvanceReservation, "textAdvanceReservation");
            d1.i(textAdvanceReservation, R.string.label_details_reception_possible, new Object[0]);
        } else if (!getRestaurant().sn() || getRestaurant().qn()) {
            TextView textAdvanceReservation2 = this.binding.J;
            C1346t.e(textAdvanceReservation2, "textAdvanceReservation");
            textAdvanceReservation2.setVisibility(getRestaurant().qn() ? 0 : 8);
        } else {
            this.binding.J.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
            TextView textView = this.binding.J;
            Restaurant restaurant7 = getRestaurant();
            Context context7 = getContext();
            C1346t.e(context7, "getContext(...)");
            textView.setText(R0.w(restaurant7, context7, zM));
            TextView textAdvanceReservation3 = this.binding.J;
            C1346t.e(textAdvanceReservation3, "textAdvanceReservation");
            textAdvanceReservation3.setVisibility(0);
        }
        TextView textView2 = this.binding.E;
        Restaurant restaurant8 = getRestaurant();
        Context context8 = textView2.getContext();
        C1346t.e(context8, "getContext(...)");
        textView2.setText(R0.p(restaurant8, context8));
        C1346t.c(textView2);
        textView2.setVisibility(R0.t(getRestaurant()) ? 0 : 8);
        Restaurant restaurant9 = getRestaurant();
        Context context9 = getContext();
        C1346t.e(context9, "getContext(...)");
        String strJ = R0.j(restaurant9, context9, zM, null, 4, null);
        TextView textStatusMessage = this.binding.M;
        C1346t.e(textStatusMessage, "textStatusMessage");
        d1.j(textStatusMessage, strJ);
        TextView standByTime = this.binding.H;
        C1346t.e(standByTime, "standByTime");
        Restaurant restaurant10 = getRestaurant();
        Context context10 = getContext();
        C1346t.e(context10, "getContext(...)");
        d1.j(standByTime, R0.v(restaurant10, context10, zM, null, R.dimen.size_22_dp, 4, null));
        boolean zA = openState.a(getRestaurant().K6());
        List<RestaurantOperatingV5> listF = R0.f(getRestaurant(), zM);
        if (listF != null && listF.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = listF.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((RestaurantOperatingV5) it.next()).an() != O7.L.c) {
                z = true;
                break;
            }
        }
        this.binding.B.setDividerDrawable((zA || z) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp));
        if (zA) {
            LinearLayout layoutOpenTime = this.binding.B;
            C1346t.e(layoutOpenTime, "layoutOpenTime");
        } else {
            LinearLayout layoutOpenTime2 = this.binding.B;
            C1346t.e(layoutOpenTime2, "layoutOpenTime");
        }
        TextView textAllNightDay = this.binding.K;
        C1346t.e(textAllNightDay, "textAllNightDay");
        if (zA) {
            LinearLayout layoutOpenTime3 = this.binding.B;
            C1346t.e(layoutOpenTime3, "layoutOpenTime");
            if (r1.a(layoutOpenTime3)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        textAllNightDay.setVisibility(z2 ? 0 : 8);
        LinearLayout layoutOpenTime4 = this.binding.B;
        C1346t.e(layoutOpenTime4, "layoutOpenTime");
        LinearLayout layoutOpenTime5 = this.binding.B;
        C1346t.e(layoutOpenTime5, "layoutOpenTime");
        layoutOpenTime4.setVisibility(r1.a(layoutOpenTime5) ? 0 : 8);
        LinearLayout standByTimeLayout = this.binding.I;
        C1346t.e(standByTimeLayout, "standByTimeLayout");
        LinearLayout standByTimeLayout2 = this.binding.I;
        C1346t.e(standByTimeLayout2, "standByTimeLayout");
        standByTimeLayout.setVisibility(r1.a(standByTimeLayout2) && !this.isMobileOrder ? 0 : 8);
        LinearLayout overviewLayout = this.binding.G;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.G;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        getGaTracker().Y("Facility_Detail_Restaurant_", restaurant.Zm());
        w7.d dVar = w7.d.a;
        Context context11 = getContext();
        C1346t.e(context11, "getContext(...)");
        dVar.l(context11, w7.b.D, restaurant.a4());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v0(Context context, boolean z, boolean z2, boolean z3) {
        this(context, null, 0);
        C1346t.f(context, "context");
        this.isSnapPhoto = z;
        this.canOrder = z2;
        this.isMobileOrder = z3;
    }
}
