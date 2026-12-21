package jp.tokyodisneyresort.portalapp.ui.fastpass;

import C8.C0748g;
import H8.p0;
import K8.Z;
import L7.C0;
import L7.EnumC1451l;
import Tb.h;
import X8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$menu;
import jp.tokyodisneyresort.portalapp.R$plurals;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.di.modules.O1;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p037c9.C2474w;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5074u;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.C5528i0;
import p311xa.C5742s;
import p311xa.s1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: FastPassCancelActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 F2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R.\u0010-\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010;\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010>\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00108\u001a\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassCancelActivity;", "LH8/p0;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "selectedTickets", "tickets", "Lza/G;", "T4", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "b5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;)V", "storeWrapper", "Lw8/i0;", "F", "Lw8/i0;", "W4", "()Lw8/i0;", "setActionCreator", "(Lw8/i0;)V", "actionCreator", "Lv8/r;", "LC8/g;", "G", "Lv8/r;", "X4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "H", "Lic/b;", "compositeSubscription", "Lc9/w;", "I", "Lc9/w;", "adapter", "", "J", "Lza/k;", "Y4", "()Ljava/lang/String;", "entitlementId", "V", "a5", "standardType", "LL7/l;", "W", "Z4", "()LL7/l;", "facilityCategory", "", "X", "Z", "isPriorityPass", "Lt7/u;", "Y", "Lt7/u;", "binding", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPassCancelActivity extends p0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Pa.e f44041i0 = new Pa.e(1, 100);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public FastPassCancelScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public C5528i0 actionCreator;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public r<C0748g> asyncDispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private C2474w adapter;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: c9.b
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.U4(this.f23207a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k standardType = l.a(new Ka.a() { // from class: c9.l
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.r5(this.f23225a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k facilityCategory = l.a(new Ka.a() { // from class: c9.m
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.V4(this.f23226a);
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private boolean isPriorityPass;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private AbstractC5074u binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassCancelActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "analyticsName", "standardType", "LL7/l;", "facilityCategory", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/l;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "LPa/e;", "VALID_TICKET_SIZE_RANGE", "LPa/e;", "KEY_CANCELED_ENTITLEMENTS", "KEY_CANCEL_ANALYTICS_NAME", "KEY_CANCEL_STANDARD_TYPE_VALUE", "KEY_CANCEL_FACILITY_CATEGORY", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, String str2, String str3, EnumC1451l enumC1451l, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                enumC1451l = null;
            }
            return companion.a(context, str, str2, str3, enumC1451l);
        }

        public final Intent a(Context context, String entitlementId, String analyticsName, String standardType, EnumC1451l facilityCategory) {
            C4448t.f(context, "context");
            C4448t.f(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) FastPassCancelActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            intent.putExtra("key_cancel_analytics_name", analyticsName);
            intent.putExtra("key_cancel_standard_type_value", standardType);
            intent.putExtra("key_cancel_facility_category", facilityCategory);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassCancelActivity f44053b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44054a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f44055b;

            public a(View view, b bVar) {
                this.f44054a = view;
                this.f44055b = bVar;
            }

            public final void a(Long l10) {
                this.f44054a.setOnClickListener(this.f44055b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, FastPassCancelActivity fastPassCancelActivity) {
            this.f44052a = view;
            this.f44053b = fastPassCancelActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44052a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44052a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44052a, this)));
            Z zB = Z.INSTANCE.b(this.f44053b.new c());
            zB.p(this.f44053b.new d());
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
        }
    }

    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements Ka.l<Z.a, G> {
        c() {
        }

        public final void a(Z.a build) {
            C4448t.f(build, "$this$build");
            build.f(FastPassCancelActivity.this.getString(FastPassCancelActivity.this.isPriorityPass ? R$string.label_priority_pass_cancel_dialog : R$string.label_fastpass_cancel_description));
            build.c(true);
            String string = FastPassCancelActivity.this.getString(R$string.label_ticket_cancel_confirm);
            C4448t.e(string, "getString(...)");
            build.a(string, Z.b.TERTIARY);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Z.a aVar) {
            a(aVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements Ka.l<String, G> {
        d() {
        }

        public final void a(String it) {
            C4448t.f(it, "it");
            r.g(FastPassCancelActivity.this.X4(), new Ka.a[]{FastPassCancelActivity.this.isPriorityPass ? FastPassCancelActivity.this.W4().h(FastPassCancelActivity.this.b5().getStore().b().e()) : FastPassCancelActivity.this.W4().j(FastPassCancelActivity.this.b5().getStore().b().e())}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(String str) {
            a(str);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassCancelActivity.this.finish();
        }
    }

    private final void T4(List<? extends FastPassStandardEntitlementV2> selectedTickets, List<? extends FastPassStandardEntitlementV2> tickets) {
        AbstractC5074u abstractC5074u = this.binding;
        AbstractC5074u abstractC5074u2 = null;
        if (abstractC5074u == null) {
            C4448t.w("binding");
            abstractC5074u = null;
        }
        abstractC5074u.f54132A.getMenu().clear();
        ArrayList arrayList = new ArrayList();
        for (Object obj : tickets) {
            if (((FastPassStandardEntitlementV2) obj).Fn()) {
                arrayList.add(obj);
            }
        }
        int i10 = selectedTickets.size() == arrayList.size() ? R$menu.toolbar_deselect_all_right : R$menu.toolbar_select_all_right;
        AbstractC5074u abstractC5074u3 = this.binding;
        if (abstractC5074u3 == null) {
            C4448t.w("binding");
            abstractC5074u3 = null;
        }
        abstractC5074u3.f54132A.x(i10);
        if (selectedTickets.isEmpty()) {
            AbstractC5074u abstractC5074u4 = this.binding;
            if (abstractC5074u4 == null) {
                C4448t.w("binding");
                abstractC5074u4 = null;
            }
            abstractC5074u4.f54135y.setText(getString(R$string.label_select_ticket_submit_empty));
        } else {
            int size = selectedTickets.size();
            String quantityString = getResources().getQuantityString(R$plurals.label_select_ticket_submit, size, Integer.valueOf(size));
            C4448t.e(quantityString, "getQuantityString(...)");
            AbstractC5074u abstractC5074u5 = this.binding;
            if (abstractC5074u5 == null) {
                C4448t.w("binding");
                abstractC5074u5 = null;
            }
            abstractC5074u5.f54135y.setText(quantityString);
        }
        AbstractC5074u abstractC5074u6 = this.binding;
        if (abstractC5074u6 == null) {
            C4448t.w("binding");
        } else {
            abstractC5074u2 = abstractC5074u6;
        }
        TextView textView = abstractC5074u2.f54135y;
        Pa.e eVar = f44041i0;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = selectedTickets.size();
        boolean z10 = false;
        if (first <= size2 && size2 <= last) {
            z10 = true;
        }
        textView.setEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String U4(FastPassCancelActivity fastPassCancelActivity) {
        return fastPassCancelActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC1451l V4(FastPassCancelActivity fastPassCancelActivity) {
        Serializable serializableExtra = fastPassCancelActivity.getIntent().getSerializableExtra("key_cancel_facility_category");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FacilityCategory");
        return (EnumC1451l) serializableExtra;
    }

    private final String Y4() {
        return (String) this.entitlementId.getValue();
    }

    private final EnumC1451l Z4() {
        return (EnumC1451l) this.facilityCategory.getValue();
    }

    private final String a5() {
        return (String) this.standardType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c5(FastPassCancelActivity fastPassCancelActivity, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R$id.select_all) {
            r.g(fastPassCancelActivity.X4(), new Ka.a[]{fastPassCancelActivity.W4().r()}, null, null, 6, null);
            return true;
        }
        if (itemId != R$id.deselect_all) {
            return false;
        }
        r.g(fastPassCancelActivity.X4(), new Ka.a[]{fastPassCancelActivity.W4().n()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(FastPassCancelActivity fastPassCancelActivity, FastPassStandardEntitlementV2 it) {
        C4448t.f(it, "it");
        r.g(fastPassCancelActivity.X4(), new Ka.a[]{fastPassCancelActivity.W4().t(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(FastPassCancelActivity fastPassCancelActivity, List list) {
        C2474w c2474w = fastPassCancelActivity.adapter;
        AbstractC5074u abstractC5074u = null;
        if (c2474w == null) {
            C4448t.w("adapter");
            c2474w = null;
        }
        c2474w.t(list);
        C4448t.c(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FastPassStandardEntitlementV2) obj).Fn()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC5074u abstractC5074u2 = fastPassCancelActivity.binding;
            if (abstractC5074u2 == null) {
                C4448t.w("binding");
            } else {
                abstractC5074u = abstractC5074u2;
            }
            abstractC5074u.f54132A.getMenu().clear();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(FastPassCancelActivity fastPassCancelActivity, List list) {
        C4448t.c(list);
        fastPassCancelActivity.T4(list, fastPassCancelActivity.b5().getStore().b().f());
        C2474w c2474w = fastPassCancelActivity.adapter;
        if (c2474w == null) {
            C4448t.w("adapter");
            c2474w = null;
        }
        c2474w.s(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(FastPassCancelActivity fastPassCancelActivity, List list) {
        Intent intent = fastPassCancelActivity.getIntent();
        C4448t.c(list);
        intent.putExtra("key_canceled_entitlements", (String[]) list.toArray(new String[0]));
        fastPassCancelActivity.setResult(-1, fastPassCancelActivity.getIntent());
        if (fastPassCancelActivity.isPriorityPass) {
            U.x1(fastPassCancelActivity.W2(), "PriorityPass_Cancel", null, 2, null);
            fastPassCancelActivity.W2().s1(fastPassCancelActivity.getIntent().getStringExtra("key_cancel_analytics_name"));
        } else {
            U.x1(fastPassCancelActivity.W2(), "StandbyPass_Cancel", null, 2, null);
            fastPassCancelActivity.W2().A1(fastPassCancelActivity.getIntent().getStringExtra("key_cancel_analytics_name"));
        }
        fastPassCancelActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(FastPassCancelActivity fastPassCancelActivity, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            fastPassCancelActivity.v4(fastPassCancelActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            fastPassCancelActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(FastPassCancelActivity fastPassCancelActivity, A8.a aVar) {
        fastPassCancelActivity.q();
        r.g(fastPassCancelActivity.X4(), new Ka.a[]{fastPassCancelActivity.W4().l()}, null, null, 6, null);
        if (C5742s.I(aVar.getError()) || C5742s.G0(aVar.getError()) || C5742s.Y0(aVar.getError())) {
            Z.INSTANCE.d(C5742s.h(aVar.getError(), fastPassCancelActivity, false, null, 6, null)).L(fastPassCancelActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Throwable error = aVar.getError();
            Ka.a aVar2 = new Ka.a() { // from class: c9.j
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassCancelActivity.p5();
                }
            };
            Ka.a aVar3 = new Ka.a() { // from class: c9.k
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassCancelActivity.q5();
                }
            };
            N n10 = N.DIALOG;
            String string = fastPassCancelActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(fastPassCancelActivity, error, aVar2, aVar3, n10, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r5(FastPassCancelActivity fastPassCancelActivity) {
        return fastPassCancelActivity.getIntent().getStringExtra("key_cancel_standard_type_value");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5074u abstractC5074u = this.binding;
        if (abstractC5074u == null) {
            C4448t.w("binding");
            abstractC5074u = null;
        }
        return abstractC5074u.o();
    }

    public final C5528i0 W4() {
        C5528i0 c5528i0 = this.actionCreator;
        if (c5528i0 != null) {
            return c5528i0;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<C0748g> X4() {
        r<C0748g> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final FastPassCancelScreenStoreWrapper b5() {
        FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper = this.storeWrapper;
        if (fastPassCancelScreenStoreWrapper != null) {
            return fastPassCancelScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p269u7.a.INSTANCE.a(this).b(new O1()).a(this);
        setContentView(R$layout.activity_fastpass_cancel);
        this.isPriorityPass = C4448t.a(a5(), C0.PRIORITY_PASS.getValue());
        AbstractC5074u abstractC5074u = (AbstractC5074u) f.g(this, R$layout.activity_fastpass_cancel);
        this.binding = abstractC5074u;
        if (abstractC5074u == null) {
            C4448t.w("binding");
            abstractC5074u = null;
        }
        OlcToolbar olcToolbar = abstractC5074u.f54132A;
        olcToolbar.x(R$menu.toolbar_select_all_right);
        C4448t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new e());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: c9.h
            @Override // androidx.appcompat.widget.Toolbar.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return FastPassCancelActivity.c5(this.f23217a, menuItem);
            }
        });
        AbstractC5074u abstractC5074u2 = this.binding;
        if (abstractC5074u2 == null) {
            C4448t.w("binding");
            abstractC5074u2 = null;
        }
        TextView submit = abstractC5074u2.f54135y;
        C4448t.e(submit, "submit");
        submit.setOnClickListener(new b(submit, this));
        C2474w c2474w = new C2474w(this);
        c2474w.r(new Ka.l() { // from class: c9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.d5(this.f23218a, (FastPassStandardEntitlementV2) obj);
            }
        });
        this.adapter = c2474w;
        AbstractC5074u abstractC5074u3 = this.binding;
        if (abstractC5074u3 == null) {
            C4448t.w("binding");
            abstractC5074u3 = null;
        }
        RecyclerView recyclerView = abstractC5074u3.f54136z;
        C2474w c2474w2 = this.adapter;
        if (c2474w2 == null) {
            C4448t.w("adapter");
            c2474w2 = null;
        }
        recyclerView.setAdapter(c2474w2);
        String strY4 = Y4();
        if (strY4 != null) {
            r.g(X4(), new Ka.a[]{W4().p(strY4)}, null, null, 6, null);
        }
        if (!this.isPriorityPass) {
            EnumC4875b enumC4875b = Z4() != EnumC1451l.ATTRACTION ? EnumC4875b.STANDBY_PASS_CANCEL : EnumC4875b.STANDBY_PASS_ATTRACTION_TICKET_CANCEL;
            U.x1(W2(), "StandbyPass_StandbyPassCancelSelect", null, 2, null);
            C4877d.f51552a.k(this, enumC4875b);
            return;
        }
        AbstractC5074u abstractC5074u4 = this.binding;
        if (abstractC5074u4 == null) {
            C4448t.w("binding");
            abstractC5074u4 = null;
        }
        abstractC5074u4.f54132A.setTitle(getString(R$string.label_priority_pass_cancel_title));
        AbstractC5074u abstractC5074u5 = this.binding;
        if (abstractC5074u5 == null) {
            C4448t.w("binding");
            abstractC5074u5 = null;
        }
        abstractC5074u5.f54134x.setText(getString(R$string.label_priority_pass_cancel_description));
        U.x1(W2(), "PriorityPass_PriorityPassCancelSelect", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.PRIORITY_PASS_CANCEL);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        y4();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = b5().getStore().f1262c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: c9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.e5(this.f23227a, (List) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: c9.q
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.f5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = b5().getStore().f1263d.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: c9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.g5(this.f23231a, (List) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: c9.s
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.h5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C4448t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = b5().getStore().f1264e.f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: c9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.i5(this.f23233a, (List) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: c9.c
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.j5(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C4448t.w("compositeSubscription");
            bVar5 = null;
        }
        Tb.c<R> cVarF4 = b5().getStore().f1261b.f(new E0());
        final Ka.l lVar4 = new Ka.l() { // from class: c9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.k5(this.f23211a, (RequestStatus) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: c9.e
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.l5(lVar4, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C4448t.w("compositeSubscription");
        } else {
            bVar3 = bVar6;
        }
        hc.a<A8.a<C0748g>> aVar = b5().getStore().f1265f;
        final Ka.l lVar5 = new Ka.l() { // from class: c9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.m5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF5 = aVar.k(new Xb.d() { // from class: c9.g
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassCancelActivity.n5(lVar5, obj);
            }
        }).f(new E0());
        final Ka.l lVar6 = new Ka.l() { // from class: c9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.o5(this.f23228a, (A8.a) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: c9.p
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.y3(lVar6, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
    }
}
