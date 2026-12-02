package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import D8.ReservationScreen;
import U7.C1908E0;
import U7.C1911O0;
import U7.C1913Y0;
import U7.C1952v;
import U7.q1;
import U7.r1;
import Y8.H;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import w7.U;
import x7.P2;

/* JADX INFO: compiled from: NehopsHotelReservationDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/r;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/f;", "Ljp/tokyodisneyresort/portalapp/ui/reservationdetails/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "m", "()V", "LP7/e;", "reservation", "k", "(LP7/e;)V", "Lx7/P2;", "Lx7/P2;", "binding", "Ljava/util/Date;", "n", "Ljava/util/Date;", "useDate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class r extends f implements t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final P2 binding;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Date useDate;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ r b;
        final /* synthetic */ SmartKeyRealmObject c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.reservationdetails.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0156a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0156a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public a(View view, r rVar, SmartKeyRealmObject smartKeyRealmObject) {
            this.a = view;
            this.b = rVar;
            this.c = smartKeyRealmObject;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0156a(this.a, this)));
            U gaTracker = this.b.getGaTracker();
            NehopsHotelReservation reservation = ((ReservationScreen) this.b.getReservationStoreWrapper().getStore().b()).getReservation();
            NehopsHotelReservation nehopsHotelReservation = reservation instanceof NehopsHotelReservation ? reservation : null;
            gaTracker.X0("nehops", nehopsHotelReservation != null ? nehopsHotelReservation.an() : null);
            r rVar = this.b;
            OnlineCheckInActivity.Companion companion = OnlineCheckInActivity.INSTANCE;
            Context context = rVar.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(rVar, companion.a(context, this.c.getId(), this.b.useDate), 1201);
        }
    }

    public /* synthetic */ r(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(r rVar, SmartKeyRealmObject smartKeyRealmObject) {
        if (smartKeyRealmObject != null) {
            Button buttonSmartKey = rVar.binding.z;
            C1346t.e(buttonSmartKey, "buttonSmartKey");
            buttonSmartKey.setVisibility(C1913Y0.F(smartKeyRealmObject) ? 0 : 8);
            Button buttonSmartKey2 = rVar.binding.z;
            C1346t.e(buttonSmartKey2, "buttonSmartKey");
            buttonSmartKey2.setOnClickListener(new a(buttonSmartKey2, rVar, smartKeyRealmObject));
            LinearLayout menuButtonContainer = rVar.binding.C;
            C1346t.e(menuButtonContainer, "menuButtonContainer");
            r1.b(menuButtonContainer);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x(r rVar, H h) {
        P7.e reservation = ((ReservationScreen) rVar.getReservationStoreWrapper().getStore().b()).getReservation();
        if (reservation != null) {
            p066w8.q.g(rVar.getReservationDispatcher(), new Ka.a[]{rVar.getReservationActionCreator().d(reservation.getId())}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void k(P7.e reservation) {
        C1346t.f(reservation, "reservation");
        NehopsHotelReservation nehopsHotelReservation = (NehopsHotelReservation) reservation;
        this.useDate = nehopsHotelReservation.ln();
        HotelSpot hotelSpotGn = nehopsHotelReservation.gn();
        if (hotelSpotGn != null) {
            this.binding.D.setSponsor(hotelSpotGn.od());
            FacilityDetailTopView facilityDetailTopView = this.binding.D;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            facilityDetailTopView.setLocationArea(C1952v.h(hotelSpotGn, context));
        } else {
            getFacilityDetailTopView().setLocationArea(getContext().getString(R.string.label_area_other));
        }
        this.binding.D.setName(nehopsHotelReservation.en());
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(nehopsHotelReservation) ? 0 : 8);
        Button buttonReservation = this.binding.y;
        C1346t.e(buttonReservation, "buttonReservation");
        z(this, buttonReservation, nehopsHotelReservation);
        LinearLayout menuButtonContainer = this.binding.C;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        r1.b(menuButtonContainer);
        NehopsHotelRoom nehopsHotelRoomFn = nehopsHotelReservation.fn();
        if (nehopsHotelRoomFn != null) {
            String strAn = nehopsHotelRoomFn.an();
            if (strAn != null) {
                if (strAn.length() <= 0) {
                    strAn = null;
                }
                if (strAn != null) {
                    LinearLayout linearLayout = this.binding.B;
                    Context context2 = getContext();
                    C1346t.e(context2, "getContext(...)");
                    linearLayout.addView(new ReservationExplanationItemView(context2, R.string.label_reservation_detail_hotel_room_name, strAn));
                }
            }
            String strBn = nehopsHotelRoomFn.bn();
            if (strBn.length() <= 0) {
                strBn = null;
            }
            if (strBn != null) {
                LinearLayout linearLayout2 = this.binding.B;
                Context context3 = getContext();
                C1346t.e(context3, "getContext(...)");
                linearLayout2.addView(new ReservationExplanationItemView(context3, R.string.label_reservation_detail_hotel_representative, strBn));
            }
        }
        LinearLayout explanationItem = this.binding.B;
        C1346t.e(explanationItem, "explanationItem");
        e(nehopsHotelReservation, explanationItem);
        LinearLayout linearLayout3 = this.binding.B;
        Context context4 = getContext();
        C1346t.e(context4, "getContext(...)");
        linearLayout3.addView(new ReservationExplanationItemView(context4, R.string.label_reservation_detail_restaurant_number_people, getContext().getString(R.string.label_reservation_detail_nehops_hotel_guest_number, Integer.valueOf(nehopsHotelReservation.mn()))));
        String strZm = nehopsHotelReservation.Zm();
        if (strZm != null) {
            String str = strZm.length() > 0 ? strZm : null;
            if (str != null) {
                LinearLayout linearLayout4 = this.binding.B;
                Context context5 = getContext();
                C1346t.e(context5, "getContext(...)");
                linearLayout4.addView(new ReservationExplanationItemView(context5, R.string.label_reservation_detail_nehops_hotel_agency, str));
            }
        }
        O7.v vVarCn = nehopsHotelReservation.cn();
        if (vVarCn != null) {
            p066w8.q.g(getReservationDispatcher(), new Ka.a[]{getReservationActionCreator().e(C1911O0.H(nehopsHotelReservation), vVarCn, nehopsHotelReservation.ln())}, null, null, 6, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.reservationdetails.f
    public void m() {
        super.m();
        ic.b compositeSubscription = getCompositeSubscription();
        Tb.c<R> cVarF = getReservationStoreWrapper().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return r.v(this.a, (SmartKeyRealmObject) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.o
            @Override // Xb.b
            public final void a(Object obj) {
                r.w(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(compositeSubscription, hVarV);
        ic.b compositeSubscription2 = getCompositeSubscription();
        Tb.c cVarF2 = X8.a.a.a(H.class).f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return r.x(this.a, (H) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.reservationdetails.q
            @Override // Xb.b
            public final void a(Object obj) {
                r.y(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(compositeSubscription2, hVarV2);
    }

    public void z(View view, Button button, P7.e eVar) {
        t.a.a(this, view, button, eVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_reservation_nehops_hotel_detail, this, true);
    }
}
