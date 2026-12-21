package jp.tokyodisneyresort.portalapp.ui.filter;

import C8.C0756o;
import H8.p0;
import L7.N;
import Tb.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p089g9.FacilityFilterPredicator;
import p089g9.n;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p246sa.h;
import p256t7.A;
import p283v8.r;
import p296w8.H0;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: FilterActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00104\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity;", "LH8/p0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Lt7/A;", "E", "Lt7/A;", "binding", "Lg9/n;", "F", "Lg9/n;", "adapter", "Lic/b;", "G", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "M4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)V", "storeWrapper", "Lw8/H0;", "I", "Lw8/H0;", "J4", "()Lw8/H0;", "setActionCreator", "(Lw8/H0;)V", "actionCreator", "Lv8/r;", "LC8/o;", "J", "Lv8/r;", "K4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "LL7/N;", "V", "Lza/k;", "L4", "()LL7/N;", "parkType", "Lsa/h;", "W", "N4", "()Lsa/h;", "tab", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilterActivity extends p0 {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private A binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private n adapter;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @a
    public FilterStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @a
    public H0 actionCreator;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @a
    public r<C0756o> asyncDispatcher;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k parkType = l.a(new Ka.a() { // from class: g9.c
        @Override // Ka.a
        public final Object invoke() {
            return FilterActivity.U4(this.f33739a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k tab = l.a(new Ka.a() { // from class: g9.d
        @Override // Ka.a
        public final Object invoke() {
            return FilterActivity.V4(this.f33740a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/filter/FilterActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LL7/N;", "parkType", "Lsa/h;", "tab", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LL7/N;Lsa/h;)Landroid/content/Intent;", "", "KEY_PARK_TYPE", "Ljava/lang/String;", "KEY_TAB", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, N parkType, h tab) {
            C4448t.f(context, "context");
            C4448t.f(parkType, "parkType");
            C4448t.f(tab, "tab");
            Intent intent = new Intent(context, (Class<?>) FilterActivity.class);
            intent.putExtra("key_park_type", parkType);
            intent.putExtra("key_tab", tab);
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
            n nVar = FilterActivity.this.adapter;
            if (nVar == null) {
                C4448t.w("adapter");
                nVar = null;
            }
            FacilityFilterPredicator facilityFilterPredicatorU = nVar.u();
            r.g(FilterActivity.this.K4(), new Ka.a[]{FilterActivity.this.J4().p(facilityFilterPredicatorU), FilterActivity.this.J4().l()}, null, null, 6, null);
            FilterActivity.this.setResult(-1, new Intent());
            FilterActivity.this.W2().r0(FilterActivity.this.N4(), facilityFilterPredicatorU);
            FilterActivity.this.finish();
        }
    }

    private final N L4() {
        return (N) this.parkType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h N4() {
        return (h) this.tab.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O4(FilterActivity filterActivity, MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.clear) {
            return false;
        }
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C4448t.w("adapter");
            nVar = null;
        }
        nVar.q();
        r.g(filterActivity.K4(), new Ka.a[]{filterActivity.J4().f()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(FilterActivity filterActivity) {
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C4448t.w("adapter");
            nVar = null;
        }
        r.g(filterActivity.K4(), new Ka.a[]{filterActivity.J4().p(nVar.u())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(FilterActivity filterActivity, List list) {
        n nVar = filterActivity.adapter;
        if (nVar == null) {
            C4448t.w("adapter");
            nVar = null;
        }
        C4448t.c(list);
        nVar.E(list, filterActivity.M4().getStore().b().getFilterPredicators().c(filterActivity.N4()));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(FilterActivity filterActivity, Integer num) {
        A a10 = filterActivity.binding;
        A a11 = null;
        if (a10 == null) {
            C4448t.w("binding");
            a10 = null;
        }
        a10.f51900y.setEnabled(num == null || num.intValue() != 0);
        int i10 = (num != null && num.intValue() == 0) ? R$string.label_no_result : R$string.label_ok;
        A a12 = filterActivity.binding;
        if (a12 == null) {
            C4448t.w("binding");
        } else {
            a11 = a12;
        }
        a11.f51900y.setText(filterActivity.getString(i10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T4(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N U4(FilterActivity filterActivity) {
        Serializable serializableExtra = filterActivity.getIntent().getSerializableExtra("key_park_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.ParkType");
        return (N) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h V4(FilterActivity filterActivity) {
        Serializable serializableExtra = filterActivity.getIntent().getSerializableExtra("key_tab");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.types.Tab");
        return (h) serializableExtra;
    }

    public final H0 J4() {
        H0 h10 = this.actionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<C0756o> K4() {
        r<C0756o> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final FilterStoreWrapper M4() {
        FilterStoreWrapper filterStoreWrapper = this.storeWrapper;
        if (filterStoreWrapper != null) {
            return filterStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        A a10 = this.binding;
        if (a10 == null) {
            C4448t.w("binding");
            a10 = null;
        }
        return a10.f51898w;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        r.g(K4(), new Ka.a[]{J4().n()}, null, null, 6, null);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.binding = A.D(getLayoutInflater());
        p269u7.a.INSTANCE.a(this).i(this);
        A a10 = this.binding;
        n nVar = null;
        if (a10 == null) {
            C4448t.w("binding");
            a10 = null;
        }
        setContentView(a10.o());
        this.adapter = new n(this);
        A a11 = this.binding;
        if (a11 == null) {
            C4448t.w("binding");
            a11 = null;
        }
        RecyclerView recyclerView = a11.f51899x;
        n nVar2 = this.adapter;
        if (nVar2 == null) {
            C4448t.w("adapter");
            nVar2 = null;
        }
        recyclerView.setAdapter(nVar2);
        A a12 = this.binding;
        if (a12 == null) {
            C4448t.w("binding");
            a12 = null;
        }
        OlcToolbar olcToolbar = a12.f51901z;
        olcToolbar.getMenu().clear();
        olcToolbar.x(R$menu.toolbar_clear_button_right);
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: g9.i
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return FilterActivity.O4(this.f33745a, menuItem);
            }
        });
        A a13 = this.binding;
        if (a13 == null) {
            C4448t.w("binding");
            a13 = null;
        }
        Button okButton = a13.f51900y;
        C4448t.e(okButton, "okButton");
        okButton.setOnClickListener(new b());
        n nVar3 = this.adapter;
        if (nVar3 == null) {
            C4448t.w("adapter");
        } else {
            nVar = nVar3;
        }
        nVar.B(new Ka.a() { // from class: g9.j
            @Override // Ka.a
            public final Object invoke() {
                return FilterActivity.P4(this.f33746a);
            }
        });
        r.g(K4(), new Ka.a[]{J4().j(L4(), N4())}, null, null, 6, null);
        W2().q0(N4());
        C4877d.f51552a.m(this, N4());
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        c<R> cVarF = M4().getStore().f1306c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: g9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FilterActivity.Q4(this.f33741a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: g9.f
            @Override // Xb.b
            public final void a(Object obj) {
                FilterActivity.R4(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        c<R> cVarF2 = M4().getStore().f1311h.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: g9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FilterActivity.S4(this.f33743a, (Integer) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: g9.h
            @Override // Xb.b
            public final void a(Object obj) {
                FilterActivity.T4(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        y4();
    }
}
