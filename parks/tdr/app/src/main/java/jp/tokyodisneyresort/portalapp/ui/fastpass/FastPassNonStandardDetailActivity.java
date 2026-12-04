package jp.tokyodisneyresort.portalapp.ui.fastpass;

import D8.FastPassNonStandardDetailScreen;
import D8.LocationState;
import I8.q0;
import O7.N;
import O7.p;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1946s;
import U7.C1959z;
import U7.d1;
import U7.o;
import U7.r1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.Y1;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.C0662a;
import p008d9.C0684x;
import p008d9.i0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p066w8.u;
import p070x8.C1854x0;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.y;

/* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010;\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassNonStandardDetailActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "Y4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;)V", "storeWrapper", "Lx8/x0;", "G", "Lx8/x0;", "V4", "()Lx8/x0;", "setActionCreator", "(Lx8/x0;)V", "actionCreator", "Lw8/q;", "LD8/m;", "H", "Lw8/q;", "W4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "I", "Lic/b;", "compositeSubscription", "Lx7/y;", "J", "Lx7/y;", "binding", "", "V", "Lza/k;", "X4", "()Ljava/lang/String;", "entitlementId", "Lta/n;", "W", "Z4", "()Lta/n;", "transitionType", "X", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FastPassNonStandardDetailActivity extends q0 {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public FastPassNonStandardDetailScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public C1854x0 actionCreator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public q<FastPassNonStandardDetailScreen> asyncDispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private y binding;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: d9.P
        @Override // Ka.a
        public final Object invoke() {
            return FastPassNonStandardDetailActivity.U4(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: d9.Y
        @Override // Ka.a
        public final Object invoke() {
            return FastPassNonStandardDetailActivity.n5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassNonStandardDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lta/n;", "transitionType", "b", "(Landroid/content/Context;Ljava/lang/String;Lta/n;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_RESULT_ENTITLEMENT_ID", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, String entitlementId) {
            C1346t.f(context, "context");
            C1346t.f(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) FastPassNonStandardDetailActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            return intent;
        }

        public final Intent b(Context context, String entitlementId, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(entitlementId, "entitlementId");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) FastPassNonStandardDetailActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p.n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p.o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p.p.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p.q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[p.s.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
            int[] iArr2 = new int[N.values().length];
            try {
                iArr2[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassNonStandardDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ o a;
        final /* synthetic */ FastPassNonStandardDetailActivity b;

        public d(o oVar, FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            this.a = oVar;
            this.b = fastPassNonStandardDetailActivity;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.a.b() != p.q) {
                C1346t.c(this.a);
                if (C1959z.j(this.a)) {
                    androidx.appcompat.app.c cVar = this.b;
                    FastPassInfoActivity.Companion companion = FastPassInfoActivity.INSTANCE;
                    C1346t.c(this.a);
                    cVar.startActivity(companion.a(cVar, this.a));
                    return;
                }
                C0684x c0684x = C0684x.a;
                androidx.appcompat.app.c cVar2 = this.b;
                C1346t.c(this.a);
                c0684x.a(cVar2, this.a);
                return;
            }
            List listPe = this.a.Pe();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPe) {
                if (((FastPassNonStandardEntitlementV3) obj).P8() == O7.q.b) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((FastPassNonStandardEntitlementV3) it.next()).rl());
            }
            if (!arrayList2.isEmpty()) {
                String strX4 = this.b.X4();
                if (strX4 != null) {
                    q.g(this.b.W4(), new Ka.a[]{this.b.V4().h(strX4, arrayList2)}, u.FULL_SCREEN, null, 4, null);
                    return;
                }
                return;
            }
            C1346t.c(this.a);
            if (C1959z.j(this.a)) {
                androidx.appcompat.app.c cVar3 = this.b;
                FastPassInfoActivity.Companion companion2 = FastPassInfoActivity.INSTANCE;
                C1346t.c(this.a);
                cVar3.startActivity(companion2.a(cVar3, this.a));
                return;
            }
            C0684x c0684x2 = C0684x.a;
            androidx.appcompat.app.c cVar4 = this.b;
            C1346t.c(this.a);
            c0684x2.a(cVar4, this.a);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ o a;
        final /* synthetic */ FastPassNonStandardDetailActivity b;

        public e(o oVar, FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            this.a = oVar;
            this.b = fastPassNonStandardDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strE = this.a.e();
            if (strE != null) {
                androidx.appcompat.app.c cVar = this.b;
                cVar.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, cVar, strE, false, null, 12, null));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            y yVar = FastPassNonStandardDetailActivity.this.binding;
            y yVar2 = null;
            if (yVar == null) {
                C1346t.w("binding");
                yVar = null;
            }
            if (yVar.O.g()) {
                y yVar3 = FastPassNonStandardDetailActivity.this.binding;
                if (yVar3 == null) {
                    C1346t.w("binding");
                    yVar3 = null;
                }
                yVar3.M.setImageResource(R.drawable.icon_accordion_01);
                y yVar4 = FastPassNonStandardDetailActivity.this.binding;
                if (yVar4 == null) {
                    C1346t.w("binding");
                } else {
                    yVar2 = yVar4;
                }
                yVar2.O.c();
                return;
            }
            y yVar5 = FastPassNonStandardDetailActivity.this.binding;
            if (yVar5 == null) {
                C1346t.w("binding");
                yVar5 = null;
            }
            yVar5.M.setImageResource(R.drawable.icon_accordion_02);
            y yVar6 = FastPassNonStandardDetailActivity.this.binding;
            if (yVar6 == null) {
                C1346t.w("binding");
            } else {
                yVar2 = yVar6;
            }
            yVar2.O.e();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            y yVar = FastPassNonStandardDetailActivity.this.binding;
            y yVar2 = null;
            if (yVar == null) {
                C1346t.w("binding");
                yVar = null;
            }
            if (yVar.T.g()) {
                y yVar3 = FastPassNonStandardDetailActivity.this.binding;
                if (yVar3 == null) {
                    C1346t.w("binding");
                    yVar3 = null;
                }
                yVar3.R.setImageResource(R.drawable.icon_accordion_01);
                y yVar4 = FastPassNonStandardDetailActivity.this.binding;
                if (yVar4 == null) {
                    C1346t.w("binding");
                } else {
                    yVar2 = yVar4;
                }
                yVar2.T.c();
                return;
            }
            y yVar5 = FastPassNonStandardDetailActivity.this.binding;
            if (yVar5 == null) {
                C1346t.w("binding");
                yVar5 = null;
            }
            yVar5.R.setImageResource(R.drawable.icon_accordion_02);
            y yVar6 = FastPassNonStandardDetailActivity.this.binding;
            if (yVar6 == null) {
                C1346t.w("binding");
            } else {
                yVar2 = yVar6;
            }
            yVar2.T.e();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((FastPassNonStandardEntitlementV3) t).eh(), ((FastPassNonStandardEntitlementV3) t2).eh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String U4(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
        return fastPassNonStandardDetailActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String X4() {
        return (String) this.entitlementId.getValue();
    }

    private final n Z4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G a5(final FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, final o oVar) {
        int i;
        String string;
        String str;
        String string2;
        String str2;
        y yVar = fastPassNonStandardDetailActivity.binding;
        y yVar2 = null;
        if (yVar == null) {
            C1346t.w("binding");
            yVar = null;
        }
        Button buttonFastpass = yVar.z;
        C1346t.e(buttonFastpass, "buttonFastpass");
        C1346t.c(oVar);
        buttonFastpass.setVisibility(!C1911O0.w(oVar) && !C1959z.y(oVar) ? 0 : 8);
        y yVar3 = fastPassNonStandardDetailActivity.binding;
        if (yVar3 == null) {
            C1346t.w("binding");
            yVar3 = null;
        }
        LinearLayout menuButtonContainer = yVar3.I;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        y yVar4 = fastPassNonStandardDetailActivity.binding;
        if (yVar4 == null) {
            C1346t.w("binding");
            yVar4 = null;
        }
        LinearLayout menuButtonContainer2 = yVar4.I;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        y yVar5 = fastPassNonStandardDetailActivity.binding;
        if (yVar5 == null) {
            C1346t.w("binding");
            yVar5 = null;
        }
        Button buttonFastpass2 = yVar5.z;
        C1346t.e(buttonFastpass2, "buttonFastpass");
        buttonFastpass2.setOnClickListener(new d(oVar, fastPassNonStandardDetailActivity));
        y yVar6 = fastPassNonStandardDetailActivity.binding;
        if (yVar6 == null) {
            C1346t.w("binding");
            yVar6 = null;
        }
        Button buttonRefund = yVar6.A;
        C1346t.e(buttonRefund, "buttonRefund");
        buttonRefund.setVisibility(C1959z.w(oVar) && C1959z.j(oVar) ? 0 : 8);
        y yVar7 = fastPassNonStandardDetailActivity.binding;
        if (yVar7 == null) {
            C1346t.w("binding");
            yVar7 = null;
        }
        Button buttonRefund2 = yVar7.A;
        C1346t.e(buttonRefund2, "buttonRefund");
        buttonRefund2.setOnClickListener(new e(oVar, fastPassNonStandardDetailActivity));
        p pVarB = oVar.b();
        switch (pVarB == null ? -1 : b.a[pVarB.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.drawable.img_ticket_detail_priority_today;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
                i = R.drawable.img_ticket_detail_dpa_priority_today;
                break;
            case 4:
                i = R.drawable.img_ticket_detail_priority_after;
                break;
            case 5:
            case 6:
                i = R.drawable.img_ticket_detail_dpa_priority_after;
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i = R.drawable.img_ticket_detail_dpa_priority_todays_refund;
                break;
            default:
                i = R.drawable.icon_attraction_01;
                break;
        }
        y yVar8 = fastPassNonStandardDetailActivity.binding;
        if (yVar8 == null) {
            C1346t.w("binding");
            yVar8 = null;
        }
        yVar8.G.setImageResource(i);
        y yVar9 = fastPassNonStandardDetailActivity.binding;
        if (yVar9 == null) {
            C1346t.w("binding");
            yVar9 = null;
        }
        TextView caution = yVar9.B;
        C1346t.e(caution, "caution");
        caution.setVisibility(8);
        p pVarB2 = oVar.b();
        switch (pVarB2 == null ? -1 : b.a[pVarB2.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_today_fast_pass);
                str = string;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_today_premier_access);
                str = string;
                break;
            case 3:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_today_premier_access_and_refund);
                str = string;
                break;
            case 4:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_future_fast_pass);
                str = string;
                break;
            case 5:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_future_premier_access);
                str = string;
                break;
            case 6:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_future_premier_access_and_refund);
                str = string;
                break;
            case 7:
            case 8:
            case 11:
                str = null;
                break;
            case 9:
            case 10:
                string = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_detail_how_to_use_multiexp);
                str = string;
                break;
            default:
                string = "";
                str = string;
                break;
        }
        y yVar10 = fastPassNonStandardDetailActivity.binding;
        if (yVar10 == null) {
            C1346t.w("binding");
            yVar10 = null;
        }
        ReservationExplanationItemView.e(yVar10.F, R.string.label_fastpass_nonstandard_detail_how_to_use_title, str, false, 4, null);
        p pVarB3 = oVar.b();
        switch (pVarB3 == null ? -1 : b.a[pVarB3.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 9:
            case 10:
                string2 = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_expiration_date_today);
                str2 = string2;
                break;
            case 4:
            case 5:
            case 6:
                string2 = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_expiration_date_future);
                str2 = string2;
                break;
            case 7:
                string2 = fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_nonstandard_expiration_date_refund);
                str2 = string2;
                break;
            case 8:
            default:
                str2 = null;
                break;
        }
        y yVar11 = fastPassNonStandardDetailActivity.binding;
        if (yVar11 == null) {
            C1346t.w("binding");
            yVar11 = null;
        }
        ReservationExplanationItemView expirationDate = yVar11.E;
        C1346t.e(expirationDate, "expirationDate");
        expirationDate.setVisibility(oVar.b() != p.p && oVar.b() != p.s ? 0 : 8);
        y yVar12 = fastPassNonStandardDetailActivity.binding;
        if (yVar12 == null) {
            C1346t.w("binding");
            yVar12 = null;
        }
        ReservationExplanationItemView expirationDate2 = yVar12.E;
        C1346t.e(expirationDate2, "expirationDate");
        if (expirationDate2.getVisibility() == 0) {
            y yVar13 = fastPassNonStandardDetailActivity.binding;
            if (yVar13 == null) {
                C1346t.w("binding");
                yVar13 = null;
            }
            ReservationExplanationItemView.f(yVar13.E, str2, C1959z.g(oVar, fastPassNonStandardDetailActivity), false, 4, null);
        }
        y yVar14 = fastPassNonStandardDetailActivity.binding;
        if (yVar14 == null) {
            C1346t.w("binding");
            yVar14 = null;
        }
        yVar14.Z.setText(C1959z.r(oVar, fastPassNonStandardDetailActivity));
        y yVar15 = fastPassNonStandardDetailActivity.binding;
        if (yVar15 == null) {
            C1346t.w("binding");
            yVar15 = null;
        }
        TextView description = yVar15.D;
        C1346t.e(description, "description");
        d1.j(description, oVar.c4());
        y yVar16 = fastPassNonStandardDetailActivity.binding;
        if (yVar16 == null) {
            C1346t.w("binding");
            yVar16 = null;
        }
        ReservationExplanationItemView.e(yVar16.X, R.string.label_fastpass_use_ticket_num_title, fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_use_ticket_num, Integer.valueOf(oVar.Pe().size())), false, 4, null);
        y yVar17 = fastPassNonStandardDetailActivity.binding;
        if (yVar17 == null) {
            C1346t.w("binding");
            yVar17 = null;
        }
        yVar17.Y.removeAllViews();
        List listT0 = C1321q.T0(oVar.Pe(), new h());
        y yVar18 = fastPassNonStandardDetailActivity.binding;
        if (yVar18 == null) {
            C1346t.w("binding");
            yVar18 = null;
        }
        LinearLayout ticketsContainer = yVar18.Y;
        C1346t.e(ticketsContainer, "ticketsContainer");
        C1939o0.A(listT0, ticketsContainer, new Ka.l() { // from class: d9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.b5(this.a, oVar, (FastPassNonStandardEntitlementV3) obj);
            }
        });
        y yVar19 = fastPassNonStandardDetailActivity.binding;
        if (yVar19 == null) {
            C1346t.w("binding");
            yVar19 = null;
        }
        TextView attractionListLabel = yVar19.x;
        C1346t.e(attractionListLabel, "attractionListLabel");
        attractionListLabel.setVisibility(!C1959z.y(oVar) ? 0 : 8);
        y yVar20 = fastPassNonStandardDetailActivity.binding;
        if (yVar20 == null) {
            C1346t.w("binding");
            yVar20 = null;
        }
        View attractionListDivider = yVar20.w;
        C1346t.e(attractionListDivider, "attractionListDivider");
        y yVar21 = fastPassNonStandardDetailActivity.binding;
        if (yVar21 == null) {
            C1346t.w("binding");
            yVar21 = null;
        }
        TextView attractionListLabel2 = yVar21.x;
        C1346t.e(attractionListLabel2, "attractionListLabel");
        attractionListDivider.setVisibility(attractionListLabel2.getVisibility() == 0 ? 0 : 8);
        y yVar22 = fastPassNonStandardDetailActivity.binding;
        if (yVar22 == null) {
            C1346t.w("binding");
            yVar22 = null;
        }
        yVar22.N.removeAllViews();
        y yVar23 = fastPassNonStandardDetailActivity.binding;
        if (yVar23 == null) {
            C1346t.w("binding");
            yVar23 = null;
        }
        yVar23.S.removeAllViews();
        List listA = oVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((P7.a) obj).K6() == N.b) {
                arrayList.add(obj);
            }
        }
        List listA2 = oVar.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA2) {
            if (((P7.a) obj2).K6() == N.c) {
                arrayList2.add(obj2);
            }
        }
        y yVar24 = fastPassNonStandardDetailActivity.binding;
        if (yVar24 == null) {
            C1346t.w("binding");
            yVar24 = null;
        }
        ConstraintLayout tdlAttractionsContainer = yVar24.L;
        C1346t.e(tdlAttractionsContainer, "tdlAttractionsContainer");
        tdlAttractionsContainer.setVisibility(!arrayList.isEmpty() && !C1959z.y(oVar) ? 0 : 8);
        y yVar25 = fastPassNonStandardDetailActivity.binding;
        if (yVar25 == null) {
            C1346t.w("binding");
            yVar25 = null;
        }
        ConstraintLayout tdsAttractionsContainer = yVar25.Q;
        C1346t.e(tdsAttractionsContainer, "tdsAttractionsContainer");
        tdsAttractionsContainer.setVisibility(!arrayList2.isEmpty() && !C1959z.y(oVar) ? 0 : 8);
        N parkType = ((LocationState) fastPassNonStandardDetailActivity.Y2().getStore().b()).getParkType();
        int i2 = parkType != null ? b.b[parkType.ordinal()] : -1;
        if (i2 != 1) {
            if (i2 == 2) {
                y yVar26 = fastPassNonStandardDetailActivity.binding;
                if (yVar26 == null) {
                    C1346t.w("binding");
                    yVar26 = null;
                }
                yVar26.M.setImageResource(R.drawable.icon_accordion_02);
                y yVar27 = fastPassNonStandardDetailActivity.binding;
                if (yVar27 == null) {
                    C1346t.w("binding");
                    yVar27 = null;
                }
                yVar27.T.e();
            }
            G g2 = G.a;
        } else {
            y yVar28 = fastPassNonStandardDetailActivity.binding;
            if (yVar28 == null) {
                C1346t.w("binding");
                yVar28 = null;
            }
            yVar28.M.setImageResource(R.drawable.icon_accordion_02);
            y yVar29 = fastPassNonStandardDetailActivity.binding;
            if (yVar29 == null) {
                C1346t.w("binding");
                yVar29 = null;
            }
            yVar29.O.e();
            G g3 = G.a;
        }
        y yVar30 = fastPassNonStandardDetailActivity.binding;
        if (yVar30 == null) {
            C1346t.w("binding");
            yVar30 = null;
        }
        LinearLayout tdlAttractionsList = yVar30.N;
        C1346t.e(tdlAttractionsList, "tdlAttractionsList");
        C1939o0.A(arrayList, tdlAttractionsList, new Ka.l() { // from class: d9.U
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return FastPassNonStandardDetailActivity.c5(this.a, (P7.a) obj3);
            }
        });
        y yVar31 = fastPassNonStandardDetailActivity.binding;
        if (yVar31 == null) {
            C1346t.w("binding");
            yVar31 = null;
        }
        LinearLayout tdsAttractionsList = yVar31.S;
        C1346t.e(tdsAttractionsList, "tdsAttractionsList");
        C1939o0.A(arrayList2, tdsAttractionsList, new Ka.l() { // from class: d9.V
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return FastPassNonStandardDetailActivity.d5(this.a, (P7.a) obj3);
            }
        });
        y yVar32 = fastPassNonStandardDetailActivity.binding;
        if (yVar32 == null) {
            C1346t.w("binding");
            yVar32 = null;
        }
        TextView tdlAttractionsTitle = yVar32.P;
        C1346t.e(tdlAttractionsTitle, "tdlAttractionsTitle");
        tdlAttractionsTitle.setOnClickListener(fastPassNonStandardDetailActivity.new f());
        y yVar33 = fastPassNonStandardDetailActivity.binding;
        if (yVar33 == null) {
            C1346t.w("binding");
            yVar33 = null;
        }
        TextView tdsAttractionsTitle = yVar33.U;
        C1346t.e(tdsAttractionsTitle, "tdsAttractionsTitle");
        tdsAttractionsTitle.setOnClickListener(fastPassNonStandardDetailActivity.new g());
        y yVar34 = fastPassNonStandardDetailActivity.binding;
        if (yVar34 == null) {
            C1346t.w("binding");
        } else {
            yVar2 = yVar34;
        }
        FrameLayout container = yVar2.C;
        C1346t.e(container, "container");
        container.setVisibility(0);
        w7.d.a.k(fastPassNonStandardDetailActivity, C1959z.y(oVar) ? w7.b.d1 : w7.b.a1);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 b5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, o oVar, FastPassNonStandardEntitlementV3 it) {
        boolean z;
        C1346t.f(it, "it");
        i0 i0Var = new i0(fastPassNonStandardDetailActivity, null, 0, 6, null);
        if (oVar.b() == p.b || oVar.b() == p.k || oVar.b() == p.m || oVar.b() == p.l || oVar.b() == p.n || oVar.b() == p.c || oVar.b() == p.q || oVar.b() == p.r) {
            z = it.fn() > 1;
        }
        i0Var.setNeedRedemption(z);
        i0Var.setFastPassNonStandardEntitlement(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C0662a c5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, P7.a it) {
        C1346t.f(it, "it");
        C0662a c0662a = new C0662a(fastPassNonStandardDetailActivity, null, 0, 6, null);
        c0662a.setFacilityBase(it);
        return c0662a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C0662a d5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, P7.a it) {
        C1346t.f(it, "it");
        C0662a c0662a = new C0662a(fastPassNonStandardDetailActivity, null, 0, 6, null);
        c0662a.setFacilityBase(it);
        return c0662a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, RequestStatus requestStatus) {
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            fastPassNonStandardDetailActivity.x4(fastPassNonStandardDetailActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            fastPassNonStandardDetailActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G i5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, B8.a aVar) {
        fastPassNonStandardDetailActivity.o();
        q.g(fastPassNonStandardDetailActivity.W4(), new Ka.a[]{fastPassNonStandardDetailActivity.V4().d()}, null, null, 6, null);
        String string = C1946s.K(aVar.getError()) ? fastPassNonStandardDetailActivity.getString(R.string.label_fastpass_update_reason_failed) : "";
        C1346t.c(string);
        K.s(fastPassNonStandardDetailActivity, aVar.getError(), new Ka.a() { // from class: d9.W
            @Override // Ka.a
            public final Object invoke() {
                return FastPassNonStandardDetailActivity.j5();
            }
        }, new Ka.a() { // from class: d9.X
            @Override // Ka.a
            public final Object invoke() {
                return FastPassNonStandardDetailActivity.k5();
            }
        }, L.DIALOG, string, false, 64, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G l5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, String str) {
        if (str != null) {
            fastPassNonStandardDetailActivity.getIntent().putExtra("key_offered_entitlement_id_nonstandard_detail", str);
            fastPassNonStandardDetailActivity.setResult(-1, fastPassNonStandardDetailActivity.getIntent());
            fastPassNonStandardDetailActivity.finish();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n n5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
        Serializable serializableExtra = fastPassNonStandardDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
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

    public final C1854x0 V4() {
        C1854x0 c1854x0 = this.actionCreator;
        if (c1854x0 != null) {
            return c1854x0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<FastPassNonStandardDetailScreen> W4() {
        q<FastPassNonStandardDetailScreen> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final FastPassNonStandardDetailScreenStoreWrapper Y4() {
        FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper = this.storeWrapper;
        if (fastPassNonStandardDetailScreenStoreWrapper != null) {
            return fastPassNonStandardDetailScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarZ4 = Z4();
        if (nVarZ4 != null) {
            nVarZ4.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        y7.a.a.a(this).i(new Y1()).a(this);
        y yVarG = androidx.databinding.f.g(this, R.layout.activity_fastpass_nonstandard_detail);
        this.binding = yVarG;
        y yVar = null;
        if (yVarG == null) {
            C1346t.w("binding");
            yVarG = null;
        }
        FrameLayout container = yVarG.C;
        C1346t.e(container, "container");
        container.setVisibility(8);
        y yVar2 = this.binding;
        if (yVar2 == null) {
            C1346t.w("binding");
        } else {
            yVar = yVar2;
        }
        ImageButton buttonBack = yVar.y;
        C1346t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new c());
        String strX4 = X4();
        if (strX4 != null) {
            q.g(W4(), new Ka.a[]{V4().f(strX4)}, null, null, 6, null);
        }
        X2().w1("StandbyPass_MultiExperienceTicketDetail");
        n nVarZ4 = Z4();
        if (nVarZ4 != null) {
            nVarZ4.c(this);
        }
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
        Tb.c<R> cVarF = Y4().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: d9.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.a5(this.a, (o) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: d9.a0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.w3(lVar, obj);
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
        Tb.c<R> cVarF2 = Y4().getStore().b.f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: d9.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.e5(this.a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: d9.c0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.f5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
            bVar4 = null;
        }
        hc.a<B8.a<FastPassNonStandardDetailScreen>> aVar = Y4().getStore().e;
        final Ka.l lVar3 = new Ka.l() { // from class: d9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.g5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new Xb.d() { // from class: d9.e0
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassNonStandardDetailActivity.h5(lVar3, obj);
            }
        }).f(new C0());
        final Ka.l lVar4 = new Ka.l() { // from class: d9.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.i5(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: d9.g0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.D3(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar3 = bVar5;
        }
        Tb.c<R> cVarF4 = Y4().getStore().g.f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: d9.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.l5(this.a, (String) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: d9.S
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.m5(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }
}
