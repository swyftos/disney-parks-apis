package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1952v;
import U7.V0;
import U7.d1;
import U7.q1;
import U7.r1;
import Y8.ShowBeforeLoginDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import x7.h3;

/* JADX INFO: compiled from: ShopDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/z0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSnapPhoto", "(Landroid/content/Context;Z)V", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "operating", "Landroid/view/View;", "V", "(Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;)Landroid/view/View;", "LP7/a;", "facilityInfo", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/h3;", "z", "Lx7/h3;", "binding", "A", "Z", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "B", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "getShop", "()Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "setShop", "(Ljp/tokyodisneyresort/portalapp/domain/data/Shop;)V", "shop", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "C", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "getCategoryType", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "setCategoryType", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "categoryType", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class z0 extends AbstractC1127u {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isSnapPhoto;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Shop shop;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private h3 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ z0 b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.z0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0103a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0103a(View view, a aVar) {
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

        public a(View view, z0 z0Var) {
            this.a = view;
            this.b = z0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new C0103a(this.a, this)));
            this.b.getOnMapButtonClickListener().invoke();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ z0 b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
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

        public b(View view, z0 z0Var) {
            this.a = view;
            this.b = z0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getStandbyPassClickListener().invoke(this.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ z0 b;
        final /* synthetic */ O7.y0 c;
        final /* synthetic */ P7.a d;

        public c(boolean z, z0 z0Var, O7.y0 y0Var, P7.a aVar) {
            this.a = z;
            this.b = z0Var;
            this.c = y0Var;
            this.d = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.a) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1009));
                return;
            }
            z0 z0Var = this.b;
            Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
            Context context = z0Var.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(z0Var, Tvc2WebViewActivity.Companion.b(companion, context, this.c, null, this.d.dn(), 4, null), 1000);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.categoryType = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i;
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_shop_detail, this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View T(z0 z0Var, ShopConditionOperatingV5 it) {
        C1346t.f(it, "it");
        return AbstractC1127u.x(z0Var, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(it.fn(), it.Zm(), it.gn(), V0.z(it, false, 1, null) ? R.color.b4 : R.color.g3), it.bn(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View U(z0 z0Var, ShopConditionOperatingV5 it) {
        C1346t.f(it, "it");
        return z0Var.V(it);
    }

    private final View V(ShopConditionOperatingV5 operating) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateFn = operating.fn();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateFn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, V0.g(operating, context), operating.gn(), V0.z(operating, false, 1, null) ? R.color.b4 : R.color.g3);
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

    public final Shop getShop() {
        Shop shop = this.shop;
        if (shop != null) {
            return shop;
        }
        C1346t.w("shop");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void setCategoryType(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        this.categoryType = bVar;
    }

    public final void setShop(Shop shop) {
        C1346t.f(shop, "<set-?>");
        this.shop = shop;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0134  */
    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        boolean z;
        boolean z2;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        Shop shop = (Shop) facilityInfo;
        setShop(shop);
        boolean zM = C1952v.m(getShop(), openState);
        Shop shop2 = getShop();
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strD = V0.d(shop2, context);
        if (strD.length() <= 0) {
            strD = null;
        }
        if (strD != null) {
            LinearLayout linearLayout = this.binding.B;
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            linearLayout.addView(new L8.F(context2, R.string.label_details_shop_categories_and_items, strD));
        }
        Shop shop3 = getShop();
        LinearLayout explanationItem = this.binding.B;
        C1346t.e(explanationItem, "explanationItem");
        s(shop3, explanationItem);
        Shop shop4 = getShop();
        LinearLayout explanationItem2 = this.binding.B;
        C1346t.e(explanationItem2, "explanationItem");
        r(shop4, explanationItem2);
        Shop shop5 = getShop();
        TextView notesText = this.binding.F;
        C1346t.e(notesText, "notesText");
        O(shop5, notesText);
        TextView textStatus = this.binding.L;
        C1346t.e(textStatus, "textStatus");
        Shop shop6 = getShop();
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        int i = R.dimen.size_18_dp;
        d1.j(textStatus, V0.o(shop6, context3, zM, null, i, i, i, 4, null));
        boolean zA = openState.a(getShop().K6());
        List<ShopConditionOperatingV5> listJ = V0.j(getShop(), zM);
        if (listJ != null && listJ.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = listJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((ShopConditionOperatingV5) it.next()).an() != O7.L.c) {
                z = true;
                break;
            }
        }
        this.binding.D.setDividerDrawable((zA || z) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp));
        if (zA) {
            LinearLayout layoutTimeOpen = this.binding.D;
            C1346t.e(layoutTimeOpen, "layoutTimeOpen");
        } else {
            LinearLayout layoutTimeOpen2 = this.binding.D;
            C1346t.e(layoutTimeOpen2, "layoutTimeOpen");
        }
        TextView textAllNightDay = this.binding.J;
        C1346t.e(textAllNightDay, "textAllNightDay");
        if (zA) {
            LinearLayout layoutTimeOpen3 = this.binding.D;
            C1346t.e(layoutTimeOpen3, "layoutTimeOpen");
            z2 = r1.a(layoutTimeOpen3);
        }
        textAllNightDay.setVisibility(z2 ? 0 : 8);
        LinearLayout layoutTimeOpen4 = this.binding.D;
        C1346t.e(layoutTimeOpen4, "layoutTimeOpen");
        LinearLayout layoutTimeOpen5 = this.binding.D;
        C1346t.e(layoutTimeOpen5, "layoutTimeOpen");
        layoutTimeOpen4.setVisibility(r1.a(layoutTimeOpen5) ? 0 : 8);
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(getShop()) ? 0 : 8);
        Button buttonMap2 = this.binding.x;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new a(buttonMap2, this));
        if (this.isSnapPhoto) {
            this.binding.I.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_photo_spot_03, 0, 0, 0);
            Shop shop7 = getShop();
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            String strT = V0.t(shop7, context4, zM);
            TextView textAdvanceReservation = this.binding.I;
            C1346t.e(textAdvanceReservation, "textAdvanceReservation");
            d1.j(textAdvanceReservation, strT);
        } else {
            Button buttonReservation = this.binding.y;
            C1346t.e(buttonReservation, "buttonReservation");
            buttonReservation.setVisibility(V0.c(getShop()) ? 0 : 8);
            if (!getShop().pn() || getShop().nn()) {
                TextView textAdvanceReservation2 = this.binding.I;
                C1346t.e(textAdvanceReservation2, "textAdvanceReservation");
                textAdvanceReservation2.setVisibility(getShop().nn() ? 0 : 8);
            } else {
                this.binding.I.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_32_sbp_orange, 0, 0, 0);
                TextView textView = this.binding.I;
                Shop shop8 = getShop();
                Context context5 = getContext();
                C1346t.e(context5, "getContext(...)");
                textView.setText(V0.v(shop8, context5, zM));
                TextView textAdvanceReservation3 = this.binding.I;
                C1346t.e(textAdvanceReservation3, "textAdvanceReservation");
                textAdvanceReservation3.setVisibility(0);
            }
            Button buttonStandbyPass = this.binding.z;
            C1346t.e(buttonStandbyPass, "buttonStandbyPass");
            buttonStandbyPass.setVisibility(getShop().pn() ? 0 : 8);
            Button buttonStandbyPass2 = this.binding.z;
            C1346t.e(buttonStandbyPass2, "buttonStandbyPass");
            buttonStandbyPass2.setOnClickListener(new b(buttonStandbyPass2, this));
        }
        LinearLayout menuButtonContainer = this.binding.E;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.E;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        O7.y0 y0VarS = V0.s(getShop());
        if (y0VarS != null) {
            Button buttonReservation2 = this.binding.y;
            C1346t.e(buttonReservation2, "buttonReservation");
            buttonReservation2.setOnClickListener(new c(isLoggedIn, this, y0VarS, facilityInfo));
        }
        LinearLayout operatingStatusLayout = this.binding.G;
        C1346t.e(operatingStatusLayout, "operatingStatusLayout");
        LinearLayout operatingStatusLayout2 = this.binding.G;
        C1346t.e(operatingStatusLayout2, "operatingStatusLayout");
        operatingStatusLayout.setVisibility(r1.a(operatingStatusLayout2) ? 0 : 8);
        LinearLayout overviewLayout = this.binding.H;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.H;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        getGaTracker().Y("Facility_Detail_Shop_", shop.Zm());
        w7.d dVar = w7.d.a;
        Context context6 = getContext();
        C1346t.e(context6, "getContext(...)");
        dVar.l(context6, w7.b.J, shop.a4());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z0(Context context, boolean z) {
        this(context, null, 0);
        C1346t.f(context, "context");
        this.isSnapPhoto = z;
    }
}
