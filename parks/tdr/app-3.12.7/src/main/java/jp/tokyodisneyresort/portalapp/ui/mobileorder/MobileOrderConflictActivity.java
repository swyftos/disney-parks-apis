package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import H8.p0;
import Ka.l;
import M7.e;
import V8.Q;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.f;
import androidx.view.B;
import androidx.view.D;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p009a8.MobileOrderConflictReserveInfo;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p256t7.AbstractC4949g;
import p283v8.ActionCreate;
import p296w8.Y1;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5738p0;
import p311xa.Q0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: MobileOrderConflictActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderConflictActivity;", "LH8/p0;", "<init>", "()V", "", "result", "Lza/G;", "H4", "(I)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lt7/g;", "E", "Lt7/g;", "binding", "Lv8/d;", "F", "Lv8/d;", "F4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "G4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;)V", "store", "Lw8/Y1;", "H", "Lw8/Y1;", "E4", "()Lw8/Y1;", "setActionCreate", "(Lw8/Y1;)V", "actionCreate", "I", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MobileOrderConflictActivity extends p0 {

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4949g binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public MobileOrderConflictScreenStore store;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public Y1 actionCreate;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderConflictActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderConflictActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "orderId", "facilityCode", "Ljava/util/Date;", "hourFrom", "hourTo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Landroid/content/Intent;", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_ORDER_START_DATE", "KEY_ORDER_END_DATE", "KEY_ORDER_ID", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String orderId, String facilityCode, Date hourFrom, Date hourTo) {
            C4448t.f(context, "context");
            C4448t.f(orderId, "orderId");
            C4448t.f(facilityCode, "facilityCode");
            C4448t.f(hourFrom, "hourFrom");
            C4448t.f(hourTo, "hourTo");
            Intent intent = new Intent(context, (Class<?>) MobileOrderConflictActivity.class);
            intent.putExtra("key_order_id", orderId);
            intent.putExtra("key_facility_code", facilityCode);
            intent.putExtra("key_order_start_date", hourFrom);
            intent.putExtra("key_order_end_date", hourTo);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MobileOrderConflictActivity.this.H4(0);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MobileOrderConflictActivity f45306b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45307a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f45308b;

            public a(View view, c cVar) {
                this.f45307a = view;
                this.f45308b = cVar;
            }

            public final void a(Long l10) {
                this.f45307a.setOnClickListener(this.f45308b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public c(View view, MobileOrderConflictActivity mobileOrderConflictActivity) {
            this.f45305a = view;
            this.f45306b = mobileOrderConflictActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45305a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f45305a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45305a, this)));
            this.f45306b.H4(-1);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Q0.Q((e) t10), Q0.Q((e) t11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H4(int result) {
        setResult(result);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I4(MobileOrderConflictActivity mobileOrderConflictActivity, Restaurant restaurant) {
        if (restaurant != null) {
            AbstractC4949g abstractC4949g = mobileOrderConflictActivity.binding;
            AbstractC4949g abstractC4949g2 = null;
            if (abstractC4949g == null) {
                C4448t.w("binding");
                abstractC4949g = null;
            }
            abstractC4949g.f53408w.f54440w.K(restaurant.Hh(), restaurant.getParkType(), restaurant.getSelectedIconRes());
            AbstractC4949g abstractC4949g3 = mobileOrderConflictActivity.binding;
            if (abstractC4949g3 == null) {
                C4448t.w("binding");
            } else {
                abstractC4949g2 = abstractC4949g3;
            }
            abstractC4949g2.f53408w.f54441x.setText(restaurant.getName());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    public static final G J4(final MobileOrderConflictActivity mobileOrderConflictActivity, MobileOrderConflictReserveInfo it) {
        String strA;
        C4448t.f(it, "it");
        Date hourFrom = it.getHourFrom();
        String str = "";
        if (hourFrom != null) {
            String string = mobileOrderConflictActivity.getString(R$string.label_time);
            C4448t.e(string, "getString(...)");
            strA = O.a(hourFrom, string);
            if (strA == null) {
                strA = "";
            }
        } else {
            strA = "";
        }
        Date hourTo = it.getHourTo();
        if (hourTo != null) {
            String string2 = mobileOrderConflictActivity.getString(R$string.label_time);
            C4448t.e(string2, "getString(...)");
            String strA2 = O.a(hourTo, string2);
            if (strA2 != null) {
                str = strA2;
            }
        }
        String string3 = mobileOrderConflictActivity.getString(R$string.label_mobile_order_time_format, strA, str);
        C4448t.e(string3, "getString(...)");
        String string4 = mobileOrderConflictActivity.getString(R$string.label_mobile_order_use_time, string3);
        C4448t.e(string4, "getString(...)");
        AbstractC4949g abstractC4949g = mobileOrderConflictActivity.binding;
        AbstractC4949g abstractC4949g2 = null;
        if (abstractC4949g == null) {
            C4448t.w("binding");
            abstractC4949g = null;
        }
        abstractC4949g.f53408w.f54437E.setText(string4);
        AbstractC4949g abstractC4949g3 = mobileOrderConflictActivity.binding;
        if (abstractC4949g3 == null) {
            C4448t.w("binding");
            abstractC4949g3 = null;
        }
        TextView useTimeCaption = abstractC4949g3.f53408w.f54438F;
        C4448t.e(useTimeCaption, "useTimeCaption");
        useTimeCaption.setVisibility(8);
        AbstractC4949g abstractC4949g4 = mobileOrderConflictActivity.binding;
        if (abstractC4949g4 == null) {
            C4448t.w("binding");
            abstractC4949g4 = null;
        }
        abstractC4949g4.f53408w.f54435C.setText(mobileOrderConflictActivity.getString(R$string.label_mobile_order_conflict_selected_facility));
        AbstractC4949g abstractC4949g5 = mobileOrderConflictActivity.binding;
        if (abstractC4949g5 == null) {
            C4448t.w("binding");
            abstractC4949g5 = null;
        }
        abstractC4949g5.f53408w.f54443z.removeAllViews();
        List listT0 = C4423q.T0(it.a(), new d());
        AbstractC4949g abstractC4949g6 = mobileOrderConflictActivity.binding;
        if (abstractC4949g6 == null) {
            C4448t.w("binding");
        } else {
            abstractC4949g2 = abstractC4949g6;
        }
        LinearLayout reservationListContainer = abstractC4949g2.f53408w.f54443z;
        C4448t.e(reservationListContainer, "reservationListContainer");
        C5738p0.A(listT0, reservationListContainer, new l() { // from class: w9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.K4(this.f59844a, (e) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q K4(MobileOrderConflictActivity mobileOrderConflictActivity, e it) {
        C4448t.f(it, "it");
        Q q10 = new Q(mobileOrderConflictActivity, null, 0, 6, null);
        q10.setReservationData(it);
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L4(MobileOrderConflictActivity mobileOrderConflictActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        mobileOrderConflictActivity.H4(0);
        return G.f62060a;
    }

    public final Y1 E4() {
        Y1 y10 = this.actionCreate;
        if (y10 != null) {
            return y10;
        }
        C4448t.w("actionCreate");
        return null;
    }

    public final p283v8.d F4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final MobileOrderConflictScreenStore G4() {
        MobileOrderConflictScreenStore mobileOrderConflictScreenStore = this.store;
        if (mobileOrderConflictScreenStore != null) {
            return mobileOrderConflictScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC4949g abstractC4949g = this.binding;
        if (abstractC4949g == null) {
            C4448t.w("binding");
            abstractC4949g = null;
        }
        return abstractC4949g.o();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.d(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        AbstractC4949g abstractC4949g = (AbstractC4949g) f.g(this, R$layout.activity_content_conflict);
        this.binding = abstractC4949g;
        AbstractC4949g abstractC4949g2 = null;
        if (abstractC4949g == null) {
            C4448t.w("binding");
            abstractC4949g = null;
        }
        abstractC4949g.f53410y.setNavigationIcon(p001a0.f.f(getResources(), R$drawable.icon_close_03, null));
        C5707a.e(this);
        String stringExtra = getIntent().getStringExtra("key_facility_code");
        Serializable serializableExtra = getIntent().getSerializableExtra("key_order_start_date");
        Date date = serializableExtra instanceof Date ? (Date) serializableExtra : null;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key_order_end_date");
        Date date2 = serializableExtra2 instanceof Date ? (Date) serializableExtra2 : null;
        String stringExtra2 = getIntent().getStringExtra("key_order_id");
        p283v8.d dVarF4 = F4();
        ActionCreate actionCreateC = E4().c(stringExtra);
        Y1 y1E4 = E4();
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        p283v8.d.c(dVarF4, new ActionCreate[]{actionCreateC, y1E4.d(stringExtra2, stringExtra, date, date2)}, null, null, 6, null);
        AbstractC4949g abstractC4949g3 = this.binding;
        if (abstractC4949g3 == null) {
            C4448t.w("binding");
            abstractC4949g3 = null;
        }
        OlcToolbar toolbar = abstractC4949g3.f53410y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        AbstractC4949g abstractC4949g4 = this.binding;
        if (abstractC4949g4 == null) {
            C4448t.w("binding");
        } else {
            abstractC4949g2 = abstractC4949g4;
        }
        TextView nextStepText = abstractC4949g2.f53409x;
        C4448t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        A0.z(G4().F(), this, new l() { // from class: w9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.I4(this.f59838a, (Restaurant) obj);
            }
        });
        A0.z(G4().E(), this, new l() { // from class: w9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.J4(this.f59840a, (MobileOrderConflictReserveInfo) obj);
            }
        });
        D.b(getOnBackPressedDispatcher(), null, false, new l() { // from class: w9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.L4(this.f59842a, (B) obj);
            }
        }, 3, null);
        C4877d.f51552a.k(this, EnumC4875b.MOBILE_ORDER_RESERVE_CONFLICT);
    }
}
