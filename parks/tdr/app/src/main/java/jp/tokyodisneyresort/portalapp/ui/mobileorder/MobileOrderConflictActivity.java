package jp.tokyodisneyresort.portalapp.ui.mobileorder;

import I8.q0;
import Ka.l;
import P7.e;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1960z0;
import U7.q1;
import W8.Q;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.B;
import androidx.activity.D;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.m;
import b8.b;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.N1;
import p079za.G;
import x7.g;

/* JADX INFO: compiled from: MobileOrderConflictActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderConflictActivity;", "LI8/q0;", "<init>", "()V", "", "result", "Lza/G;", "J4", "(I)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lx7/g;", "F", "Lx7/g;", "binding", "Lw8/d;", "G", "Lw8/d;", "H4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "I4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderConflictScreenStore;)V", "store", "Lx8/N1;", "I", "Lx8/N1;", "G4", "()Lx8/N1;", "setActionCreate", "(Lx8/N1;)V", "actionCreate", "J", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MobileOrderConflictActivity extends q0 {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private g binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public MobileOrderConflictScreenStore store;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public N1 actionCreate;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MobileOrderConflictActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderConflictActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "orderId", "facilityCode", "Ljava/util/Date;", "hourFrom", "hourTo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)Landroid/content/Intent;", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_ORDER_START_DATE", "KEY_ORDER_END_DATE", "KEY_ORDER_ID", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String orderId, String facilityCode, Date hourFrom, Date hourTo) {
            C1346t.f(context, "context");
            C1346t.f(orderId, "orderId");
            C1346t.f(facilityCode, "facilityCode");
            C1346t.f(hourFrom, "hourFrom");
            C1346t.f(hourTo, "hourTo");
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
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MobileOrderConflictActivity.this.J4(0);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ MobileOrderConflictActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, MobileOrderConflictActivity mobileOrderConflictActivity) {
            this.a = view;
            this.b = mobileOrderConflictActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.J4(-1);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(C1911O0.Q((e) t), C1911O0.Q((e) t2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void J4(int result) {
        setResult(result);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K4(MobileOrderConflictActivity mobileOrderConflictActivity, Restaurant restaurant) {
        if (restaurant != null) {
            g gVar = mobileOrderConflictActivity.binding;
            g gVar2 = null;
            if (gVar == null) {
                C1346t.w("binding");
                gVar = null;
            }
            gVar.w.w.J(restaurant.mh(), restaurant.K6(), restaurant.id());
            g gVar3 = mobileOrderConflictActivity.binding;
            if (gVar3 == null) {
                C1346t.w("binding");
            } else {
                gVar2 = gVar3;
            }
            gVar2.w.x.setText(restaurant.getName());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G L4(final MobileOrderConflictActivity mobileOrderConflictActivity, b8.b it) {
        String strA;
        C1346t.f(it, "it");
        Date dateB = it.b();
        String str = "";
        if (dateB != null) {
            String string = mobileOrderConflictActivity.getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateB, string);
            if (strA == null) {
                strA = "";
            }
        } else {
            strA = "";
        }
        Date dateC = it.c();
        if (dateC != null) {
            String string2 = mobileOrderConflictActivity.getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            String strA2 = M.a(dateC, string2);
            if (strA2 != null) {
                str = strA2;
            }
        }
        String string3 = mobileOrderConflictActivity.getString(R.string.label_mobile_order_time_format, strA, str);
        C1346t.e(string3, "getString(...)");
        CharSequence string4 = mobileOrderConflictActivity.getString(R.string.label_mobile_order_use_time, string3);
        C1346t.e(string4, "getString(...)");
        g gVar = mobileOrderConflictActivity.binding;
        g gVar2 = null;
        if (gVar == null) {
            C1346t.w("binding");
            gVar = null;
        }
        gVar.w.E.setText(string4);
        g gVar3 = mobileOrderConflictActivity.binding;
        if (gVar3 == null) {
            C1346t.w("binding");
            gVar3 = null;
        }
        TextView useTimeCaption = gVar3.w.F;
        C1346t.e(useTimeCaption, "useTimeCaption");
        useTimeCaption.setVisibility(8);
        g gVar4 = mobileOrderConflictActivity.binding;
        if (gVar4 == null) {
            C1346t.w("binding");
            gVar4 = null;
        }
        gVar4.w.C.setText(mobileOrderConflictActivity.getString(R.string.label_mobile_order_conflict_selected_facility));
        g gVar5 = mobileOrderConflictActivity.binding;
        if (gVar5 == null) {
            C1346t.w("binding");
            gVar5 = null;
        }
        gVar5.w.z.removeAllViews();
        List listT0 = C1321q.T0(it.a(), new d());
        g gVar6 = mobileOrderConflictActivity.binding;
        if (gVar6 == null) {
            C1346t.w("binding");
        } else {
            gVar2 = gVar6;
        }
        LinearLayout reservationListContainer = gVar2.w.z;
        C1346t.e(reservationListContainer, "reservationListContainer");
        C1939o0.A(listT0, reservationListContainer, new l() { // from class: x9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.M4(this.a, (e) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Q M4(MobileOrderConflictActivity mobileOrderConflictActivity, e it) {
        C1346t.f(it, "it");
        Q q = new Q(mobileOrderConflictActivity, null, 0, 6, null);
        q.setReservationData(it);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N4(MobileOrderConflictActivity mobileOrderConflictActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        mobileOrderConflictActivity.J4(0);
        return G.a;
    }

    public final N1 G4() {
        N1 n1 = this.actionCreate;
        if (n1 != null) {
            return n1;
        }
        C1346t.w("actionCreate");
        return null;
    }

    public final p066w8.d H4() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final MobileOrderConflictScreenStore I4() {
        MobileOrderConflictScreenStore mobileOrderConflictScreenStore = this.store;
        if (mobileOrderConflictScreenStore != null) {
            return mobileOrderConflictScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.d(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        g gVarG = f.g(this, R.layout.activity_content_conflict);
        this.binding = gVarG;
        g gVar = null;
        if (gVarG == null) {
            C1346t.w("binding");
            gVarG = null;
        }
        gVarG.y.setNavigationIcon(b0.f.f(getResources(), R.drawable.icon_close_03, (Resources.Theme) null));
        U7.a.e(this);
        String stringExtra = getIntent().getStringExtra("key_facility_code");
        Serializable serializableExtra = getIntent().getSerializableExtra("key_order_start_date");
        Date date = serializableExtra instanceof Date ? (Date) serializableExtra : null;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key_order_end_date");
        Date date2 = serializableExtra2 instanceof Date ? (Date) serializableExtra2 : null;
        String stringExtra2 = getIntent().getStringExtra("key_order_id");
        p066w8.d dVarH4 = H4();
        ActionCreate actionCreateC = G4().c(stringExtra);
        N1 n1G4 = G4();
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        p066w8.d.c(dVarH4, new ActionCreate[]{actionCreateC, n1G4.d(stringExtra2, stringExtra, date, date2)}, null, null, 6, null);
        g gVar2 = this.binding;
        if (gVar2 == null) {
            C1346t.w("binding");
            gVar2 = null;
        }
        OlcToolbar toolbar = gVar2.y;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new b());
        g gVar3 = this.binding;
        if (gVar3 == null) {
            C1346t.w("binding");
        } else {
            gVar = gVar3;
        }
        TextView nextStepText = gVar.x;
        C1346t.e(nextStepText, "nextStepText");
        nextStepText.setOnClickListener(new c(nextStepText, this));
        C1960z0.z(I4().F(), this, new l() { // from class: x9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.K4(this.a, (Restaurant) obj);
            }
        });
        C1960z0.z(I4().E(), this, new l() { // from class: x9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.L4(this.a, (b) obj);
            }
        });
        D.b(getOnBackPressedDispatcher(), (m) null, false, new l() { // from class: x9.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return MobileOrderConflictActivity.N4(this.a, (B) obj);
            }
        }, 3, (Object) null);
        w7.d.a.k(this, w7.b.i2);
    }
}
