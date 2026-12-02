package jp.tokyodisneyresort.portalapp.ui.filter;

import D8.C0313o;
import I8.q0;
import O7.N;
import Tb.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p020h9.n;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.h;
import p066w8.q;
import p070x8.D0;
import p079za.G;
import p079za.k;
import p079za.l;
import w7.d;
import x7.A;

/* JADX INFO: compiled from: FilterActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00104\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Lx7/A;", "F", "Lx7/A;", "binding", "Lh9/n;", "G", "Lh9/n;", "adapter", "Lic/b;", "H", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "O4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)V", "storeWrapper", "Lx8/D0;", "J", "Lx8/D0;", "L4", "()Lx8/D0;", "setActionCreator", "(Lx8/D0;)V", "actionCreator", "Lw8/q;", "LD8/o;", "V", "Lw8/q;", "M4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "LO7/N;", "W", "Lza/k;", "N4", "()LO7/N;", "parkType", "Lta/h;", "X", "P4", "()Lta/h;", "tab", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FilterActivity extends q0 {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private A binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private n adapter;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @a
    public FilterStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @a
    public D0 actionCreator;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @a
    public q<C0313o> asyncDispatcher;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k parkType = l.a(new Ka.a() { // from class: h9.c
        @Override // Ka.a
        public final Object invoke() {
            return FilterActivity.W4(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k tab = l.a(new Ka.a() { // from class: h9.d
        @Override // Ka.a
        public final Object invoke() {
            return FilterActivity.X4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LO7/N;", "parkType", "Lta/h;", "tab", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LO7/N;Lta/h;)Landroid/content/Intent;", "", "KEY_PARK_TYPE", "Ljava/lang/String;", "KEY_TAB", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, N parkType, h tab) {
            C1346t.f(context, "context");
            C1346t.f(parkType, "parkType");
            C1346t.f(tab, "tab");
            Intent intent = new Intent(context, (Class<?>) FilterActivity.class);
            intent.putExtra("key_park_type", (Serializable) parkType);
            intent.putExtra("key_tab", tab);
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
            n nVar = FilterActivity.this.adapter;
            if (nVar == null) {
                C1346t.w("adapter");
                nVar = null;
            }
            FacilityFilterPredicator facilityFilterPredicatorU = nVar.u();
            q.g(FilterActivity.this.M4(), new Ka.a[]{FilterActivity.this.L4().p(facilityFilterPredicatorU), FilterActivity.this.L4().l()}, null, null, 6, null);
            FilterActivity.this.setResult(-1, new Intent());
            FilterActivity.this.X2().r0(FilterActivity.this.P4(), facilityFilterPredicatorU);
            FilterActivity.this.finish();
        }
    }

    private final N N4() {
        return (N) this.parkType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h P4() {
        return (h) this.tab.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q4(FilterActivity filterActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.clear) {
            return false;
        }
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C1346t.w("adapter");
            nVar = null;
        }
        nVar.q();
        q.g(filterActivity.M4(), new Ka.a[]{filterActivity.L4().f()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(FilterActivity filterActivity) {
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C1346t.w("adapter");
            nVar = null;
        }
        q.g(filterActivity.M4(), new Ka.a[]{filterActivity.L4().p(nVar.u())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(FilterActivity filterActivity, List list) {
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C1346t.w("adapter");
            nVar = null;
        }
        C1346t.c(list);
        nVar.E(list, ((C0313o) filterActivity.O4().getStore().b()).getFilterPredicators().c(filterActivity.P4()));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G U4(FilterActivity filterActivity, Integer num) {
        A a = filterActivity.binding;
        A a2 = null;
        if (a == null) {
            C1346t.w("binding");
            a = null;
        }
        a.y.setEnabled(num == null || num.intValue() != 0);
        int i = (num != null && num.intValue() == 0) ? R.string.label_no_result : R.string.label_ok;
        A a3 = filterActivity.binding;
        if (a3 == null) {
            C1346t.w("binding");
        } else {
            a2 = a3;
        }
        a2.y.setText(filterActivity.getString(i));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final N W4(FilterActivity filterActivity) {
        N serializableExtra = filterActivity.getIntent().getSerializableExtra("key_park_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.ParkType");
        return serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final h X4(FilterActivity filterActivity) {
        Serializable serializableExtra = filterActivity.getIntent().getSerializableExtra("key_tab");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.Tab");
        return (h) serializableExtra;
    }

    public final D0 L4() {
        D0 d0 = this.actionCreator;
        if (d0 != null) {
            return d0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<C0313o> M4() {
        q<C0313o> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final FilterStoreWrapper O4() {
        FilterStoreWrapper filterStoreWrapper = this.storeWrapper;
        if (filterStoreWrapper != null) {
            return filterStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        A a = this.binding;
        if (a == null) {
            C1346t.w("binding");
            a = null;
        }
        return a.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        q.g(M4(), new Ka.a[]{L4().n()}, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = A.D(getLayoutInflater());
        y7.a.a.a(this).j(this);
        ViewDataBinding viewDataBinding = this.binding;
        n nVar = null;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        setContentView(viewDataBinding.o());
        this.adapter = new n(this);
        A a = this.binding;
        if (a == null) {
            C1346t.w("binding");
            a = null;
        }
        RecyclerView recyclerView = a.x;
        n nVar2 = this.adapter;
        if (nVar2 == null) {
            C1346t.w("adapter");
            nVar2 = null;
        }
        recyclerView.setAdapter(nVar2);
        A a2 = this.binding;
        if (a2 == null) {
            C1346t.w("binding");
            a2 = null;
        }
        OlcToolbar olcToolbar = a2.z;
        olcToolbar.getMenu().clear();
        olcToolbar.x(R.menu.toolbar_clear_button_right);
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: h9.i
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return FilterActivity.Q4(this.a, menuItem);
            }
        });
        A a3 = this.binding;
        if (a3 == null) {
            C1346t.w("binding");
            a3 = null;
        }
        Button okButton = a3.y;
        C1346t.e(okButton, "okButton");
        okButton.setOnClickListener(new b());
        n nVar3 = this.adapter;
        if (nVar3 == null) {
            C1346t.w("adapter");
        } else {
            nVar = nVar3;
        }
        nVar.B(new Ka.a() { // from class: h9.j
            @Override // Ka.a
            public final Object invoke() {
                return FilterActivity.R4(this.a);
            }
        });
        q.g(M4(), new Ka.a[]{L4().j(N4(), P4())}, null, null, 6, null);
        X2().q0(P4());
        d.a.m(this, P4());
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        c<R> cVarF = O4().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: h9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FilterActivity.S4(this.a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: h9.f
            @Override // Xb.b
            public final void a(Object obj) {
                FilterActivity.T4(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        if (bVar2 == null) {
            C1346t.w("compositeSubscription");
            bVar2 = null;
        }
        c<R> cVarF2 = O4().getStore().h.f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: h9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FilterActivity.U4(this.a, (Integer) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: h9.h
            @Override // Xb.b
            public final void a(Object obj) {
                FilterActivity.V4(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }
}
