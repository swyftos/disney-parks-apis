package jp.tokyodisneyresort.portalapp.ui.fastpass;

import D8.C0305g;
import I8.q0;
import L8.Y;
import O7.C0;
import Tb.h;
import U7.C1946s;
import U7.q1;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.M1;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.C0683w;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p070x8.C1723e0;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.u;

/* JADX INFO: compiled from: FastPassCancelActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 K2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R.\u0010-\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010;\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010>\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00108\u001a\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010I¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassCancelActivity;", "LI8/q0;", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "selectedTickets", "tickets", "Lza/G;", "V4", "(Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "d5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassCancelScreenStoreWrapper;)V", "storeWrapper", "Lx8/e0;", "G", "Lx8/e0;", "Y4", "()Lx8/e0;", "setActionCreator", "(Lx8/e0;)V", "actionCreator", "Lw8/q;", "LD8/g;", "H", "Lw8/q;", "Z4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "I", "Lic/b;", "compositeSubscription", "Ld9/w;", "J", "Ld9/w;", "adapter", "", "V", "Lza/k;", "a5", "()Ljava/lang/String;", "entitlementId", "W", "c5", "standardType", "LO7/l;", "X", "b5", "()LO7/l;", "facilityCategory", "", "Y", "Z", "isPriorityPass", "Lx7/u;", "Lx7/u;", "binding", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FastPassCancelActivity extends q0 {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Pa.e j0 = new Pa.e(1, 100);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public FastPassCancelScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public C1723e0 actionCreator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public q<C0305g> asyncDispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private C0683w adapter;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: d9.b
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.W4(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k standardType = l.a(new Ka.a() { // from class: d9.l
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.u5(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k facilityCategory = l.a(new Ka.a() { // from class: d9.m
        @Override // Ka.a
        public final Object invoke() {
            return FastPassCancelActivity.X4(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private boolean isPriorityPass;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private u binding;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassCancelActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "analyticsName", "standardType", "LO7/l;", "facilityCategory", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/l;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "LPa/e;", "VALID_TICKET_SIZE_RANGE", "LPa/e;", "KEY_CANCELED_ENTITLEMENTS", "KEY_CANCEL_ANALYTICS_NAME", "KEY_CANCEL_STANDARD_TYPE_VALUE", "KEY_CANCEL_FACILITY_CATEGORY", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, String str2, String str3, O7.l lVar, int i, Object obj) {
            if ((i & 16) != 0) {
                lVar = null;
            }
            return companion.a(context, str, str2, str3, lVar);
        }

        public final Intent a(Context context, String entitlementId, String analyticsName, String standardType, O7.l facilityCategory) {
            C1346t.f(context, "context");
            C1346t.f(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) FastPassCancelActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            intent.putExtra("key_cancel_analytics_name", analyticsName);
            intent.putExtra("key_cancel_standard_type_value", standardType);
            intent.putExtra("key_cancel_facility_category", (Serializable) facilityCategory);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ FastPassCancelActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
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
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, FastPassCancelActivity fastPassCancelActivity) {
            this.a = view;
            this.b = fastPassCancelActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            Y yB = Y.INSTANCE.b(this.b.new c());
            yB.o(this.b.new d());
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
        }
    }

    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements Ka.l<Y.a, G> {
        c() {
        }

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
        public final void a(Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(FastPassCancelActivity.this.getString(FastPassCancelActivity.this.isPriorityPass ? R.string.label_priority_pass_cancel_dialog : R.string.label_fastpass_cancel_description));
            build.c(true);
            String string = FastPassCancelActivity.this.getString(R.string.label_ticket_cancel_confirm);
            C1346t.e(string, "getString(...)");
            build.a(string, Y.b.TERTIARY);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Y.a aVar) {
            a(aVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: FastPassCancelActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements Ka.l<String, G> {
        d() {
        }

        public final void a(String it) {
            C1346t.f(it, "it");
            q.g(FastPassCancelActivity.this.Z4(), new Ka.a[]{FastPassCancelActivity.this.isPriorityPass ? FastPassCancelActivity.this.Y4().h(((C0305g) FastPassCancelActivity.this.d5().getStore().b()).e()) : FastPassCancelActivity.this.Y4().j(((C0305g) FastPassCancelActivity.this.d5().getStore().b()).e())}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(String str) {
            a(str);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassCancelActivity.this.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V4(List<? extends FastPassStandardEntitlementV2> selectedTickets, List<? extends FastPassStandardEntitlementV2> tickets) {
        u uVar = this.binding;
        u uVar2 = null;
        if (uVar == null) {
            C1346t.w("binding");
            uVar = null;
        }
        uVar.A.getMenu().clear();
        ArrayList arrayList = new ArrayList();
        for (Object obj : tickets) {
            if (((FastPassStandardEntitlementV2) obj).Zm()) {
                arrayList.add(obj);
            }
        }
        int i = selectedTickets.size() == arrayList.size() ? R.menu.toolbar_deselect_all_right : R.menu.toolbar_select_all_right;
        u uVar3 = this.binding;
        if (uVar3 == null) {
            C1346t.w("binding");
            uVar3 = null;
        }
        uVar3.A.x(i);
        if (selectedTickets.isEmpty()) {
            u uVar4 = this.binding;
            if (uVar4 == null) {
                C1346t.w("binding");
                uVar4 = null;
            }
            uVar4.y.setText(getString(R.string.label_select_ticket_submit_empty));
        } else {
            int size = selectedTickets.size();
            String quantityString = getResources().getQuantityString(R.plurals.label_select_ticket_submit, size, Integer.valueOf(size));
            C1346t.e(quantityString, "getQuantityString(...)");
            u uVar5 = this.binding;
            if (uVar5 == null) {
                C1346t.w("binding");
                uVar5 = null;
            }
            uVar5.y.setText(quantityString);
        }
        u uVar6 = this.binding;
        if (uVar6 == null) {
            C1346t.w("binding");
        } else {
            uVar2 = uVar6;
        }
        TextView textView = uVar2.y;
        Pa.e eVar = j0;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int size2 = selectedTickets.size();
        boolean z = false;
        if (first <= size2 && size2 <= last) {
            z = true;
        }
        textView.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String W4(FastPassCancelActivity fastPassCancelActivity) {
        return fastPassCancelActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final O7.l X4(FastPassCancelActivity fastPassCancelActivity) {
        O7.l serializableExtra = fastPassCancelActivity.getIntent().getSerializableExtra("key_cancel_facility_category");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FacilityCategory");
        return serializableExtra;
    }

    private final String a5() {
        return (String) this.entitlementId.getValue();
    }

    private final O7.l b5() {
        return (O7.l) this.facilityCategory.getValue();
    }

    private final String c5() {
        return (String) this.standardType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e5(FastPassCancelActivity fastPassCancelActivity, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.select_all) {
            q.g(fastPassCancelActivity.Z4(), new Ka.a[]{fastPassCancelActivity.Y4().r()}, null, null, 6, null);
            return true;
        }
        if (itemId != R.id.deselect_all) {
            return false;
        }
        q.g(fastPassCancelActivity.Z4(), new Ka.a[]{fastPassCancelActivity.Y4().n()}, null, null, 6, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(FastPassCancelActivity fastPassCancelActivity, FastPassStandardEntitlementV2 it) {
        C1346t.f(it, "it");
        q.g(fastPassCancelActivity.Z4(), new Ka.a[]{fastPassCancelActivity.Y4().t(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(FastPassCancelActivity fastPassCancelActivity, List list) {
        C0683w c0683w = fastPassCancelActivity.adapter;
        u uVar = null;
        if (c0683w == null) {
            C1346t.w("adapter");
            c0683w = null;
        }
        c0683w.t(list);
        C1346t.c(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((FastPassStandardEntitlementV2) obj).Zm()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            u uVar2 = fastPassCancelActivity.binding;
            if (uVar2 == null) {
                C1346t.w("binding");
            } else {
                uVar = uVar2;
            }
            uVar.A.getMenu().clear();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(FastPassCancelActivity fastPassCancelActivity, List list) {
        C1346t.c(list);
        fastPassCancelActivity.V4(list, ((C0305g) fastPassCancelActivity.d5().getStore().b()).f());
        C0683w c0683w = fastPassCancelActivity.adapter;
        if (c0683w == null) {
            C1346t.w("adapter");
            c0683w = null;
        }
        c0683w.s(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G k5(FastPassCancelActivity fastPassCancelActivity, List list) {
        Intent intent = fastPassCancelActivity.getIntent();
        C1346t.c(list);
        intent.putExtra("key_canceled_entitlements", (String[]) list.toArray(new String[0]));
        fastPassCancelActivity.setResult(-1, fastPassCancelActivity.getIntent());
        if (fastPassCancelActivity.isPriorityPass) {
            fastPassCancelActivity.X2().w1("PriorityPass_Cancel");
            fastPassCancelActivity.X2().s1(fastPassCancelActivity.getIntent().getStringExtra("key_cancel_analytics_name"));
        } else {
            fastPassCancelActivity.X2().w1("StandbyPass_Cancel");
            fastPassCancelActivity.X2().z1(fastPassCancelActivity.getIntent().getStringExtra("key_cancel_analytics_name"));
        }
        fastPassCancelActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(FastPassCancelActivity fastPassCancelActivity, RequestStatus requestStatus) {
        s progress = requestStatus.getProgress();
        p066w8.u displayType = requestStatus.getDisplayType();
        p066w8.u uVar = p066w8.u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            fastPassCancelActivity.x4(fastPassCancelActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            fastPassCancelActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G q5(FastPassCancelActivity fastPassCancelActivity, B8.a aVar) {
        fastPassCancelActivity.o();
        q.g(fastPassCancelActivity.Z4(), new Ka.a[]{fastPassCancelActivity.Y4().l()}, null, null, 6, null);
        if (C1946s.J(aVar.getError()) || C1946s.H0(aVar.getError()) || C1946s.Z0(aVar.getError())) {
            Y.INSTANCE.d(C1946s.h(aVar.getError(), fastPassCancelActivity, false, null, 6, null)).N(fastPassCancelActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else {
            Throwable error = aVar.getError();
            Ka.a aVar2 = new Ka.a() { // from class: d9.j
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassCancelActivity.r5();
                }
            };
            Ka.a aVar3 = new Ka.a() { // from class: d9.k
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassCancelActivity.s5();
                }
            };
            L l = L.DIALOG;
            String string = fastPassCancelActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(fastPassCancelActivity, error, aVar2, aVar3, l, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String u5(FastPassCancelActivity fastPassCancelActivity) {
        return fastPassCancelActivity.getIntent().getStringExtra("key_cancel_standard_type_value");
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

    public final C1723e0 Y4() {
        C1723e0 c1723e0 = this.actionCreator;
        if (c1723e0 != null) {
            return c1723e0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<C0305g> Z4() {
        q<C0305g> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final FastPassCancelScreenStoreWrapper d5() {
        FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper = this.storeWrapper;
        if (fastPassCancelScreenStoreWrapper != null) {
            return fastPassCancelScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        y7.a.a.a(this).b(new M1()).a(this);
        setContentView(R.layout.activity_fastpass_cancel);
        this.isPriorityPass = C1346t.a(c5(), C0.b.b());
        u uVarG = f.g(this, R.layout.activity_fastpass_cancel);
        this.binding = uVarG;
        u uVar = null;
        if (uVarG == null) {
            C1346t.w("binding");
            uVarG = null;
        }
        OlcToolbar olcToolbar = uVarG.A;
        olcToolbar.x(R.menu.toolbar_select_all_right);
        C1346t.c(olcToolbar);
        olcToolbar.setNavigationOnClickListener(new e());
        olcToolbar.setOnMenuItemClickListener(new Toolbar.h() { // from class: d9.h
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return FastPassCancelActivity.e5(this.a, menuItem);
            }
        });
        u uVar2 = this.binding;
        if (uVar2 == null) {
            C1346t.w("binding");
            uVar2 = null;
        }
        TextView submit = uVar2.y;
        C1346t.e(submit, "submit");
        submit.setOnClickListener(new b(submit, this));
        C0683w c0683w = new C0683w(this);
        c0683w.r(new Ka.l() { // from class: d9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.f5(this.a, (FastPassStandardEntitlementV2) obj);
            }
        });
        this.adapter = c0683w;
        u uVar3 = this.binding;
        if (uVar3 == null) {
            C1346t.w("binding");
            uVar3 = null;
        }
        RecyclerView recyclerView = uVar3.z;
        C0683w c0683w2 = this.adapter;
        if (c0683w2 == null) {
            C1346t.w("adapter");
            c0683w2 = null;
        }
        recyclerView.setAdapter(c0683w2);
        String strA5 = a5();
        if (strA5 != null) {
            q.g(Z4(), new Ka.a[]{Y4().p(strA5)}, null, null, 6, null);
        }
        if (!this.isPriorityPass) {
            w7.b bVar = b5() != O7.l.b ? w7.b.L1 : w7.b.q2;
            X2().w1("StandbyPass_StandbyPassCancelSelect");
            w7.d.a.k(this, bVar);
            return;
        }
        u uVar4 = this.binding;
        if (uVar4 == null) {
            C1346t.w("binding");
            uVar4 = null;
        }
        uVar4.A.setTitle(getString(R.string.label_priority_pass_cancel_title));
        u uVar5 = this.binding;
        if (uVar5 == null) {
            C1346t.w("binding");
        } else {
            uVar = uVar5;
        }
        uVar.x.setText(getString(R.string.label_priority_pass_cancel_description));
        X2().w1("PriorityPass_PriorityPassCancelSelect");
        w7.d.a.k(this, w7.b.f2);
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        A4();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        y4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = d5().getStore().c.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: d9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.g5(this.a, (List) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: d9.q
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.h5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("compositeSubscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = d5().getStore().d.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar2 = new Ka.l() { // from class: d9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.i5(this.a, (List) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: d9.s
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.j5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = d5().getStore().e.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: d9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.k5(this.a, (List) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: d9.c
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.l5(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C1346t.w("compositeSubscription");
            bVar5 = null;
        }
        Tb.c<R> cVarF4 = d5().getStore().b.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar4 = new Ka.l() { // from class: d9.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.m5(this.a, (RequestStatus) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: d9.e
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.n5(lVar4, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar3 = bVar6;
        }
        hc.a<B8.a<C0305g>> aVar = d5().getStore().f;
        final Ka.l lVar5 = new Ka.l() { // from class: d9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.o5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF5 = aVar.k(new Xb.d() { // from class: d9.g
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassCancelActivity.p5(lVar5, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar6 = new Ka.l() { // from class: d9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassCancelActivity.q5(this.a, (B8.a) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: d9.p
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassCancelActivity.t5(lVar6, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
    }
}
