package jp.tokyodisneyresort.portalapp.ui.fastpass;

import D8.FastPassDetailScreen;
import D8.User;
import I8.q0;
import L8.e0;
import O7.C0;
import O7.j0;
import O7.p;
import U7.C1908E0;
import U7.C1909J0;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1940p;
import U7.C1959z;
import U7.EnumC1956x;
import U7.c;
import U7.d1;
import U7.o;
import U7.q1;
import U7.r1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.Q1;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.details.InterfaceC1129w;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import jp.tokyodisneyresort.portalapp.utils.Z;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p008d9.C0684x;
import p008d9.i0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p066w8.u;
import p070x8.C1769i0;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.w;

/* JADX INFO: compiled from: FastPassDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0007*\u0001[\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J)\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010C\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b<\u0010=\u0012\u0004\bB\u0010\u0005\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010V\u001a\u0004\u0018\u00010R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010N\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/details/w;", "LL8/e0;", "<init>", "()V", "LU7/c;", "fastPassInfo", "Lza/G;", "T4", "(LU7/c;)V", "c5", "", "LU7/a;", "reservedTickets", "d5", "(Ljava/util/List;)V", "", "X4", "(LU7/c;)Ljava/lang/Boolean;", "autoRidePhotoLink", "u5", "(Ljava/lang/Boolean;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "F", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "a5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;)V", "storeWrapper", "Lx8/i0;", "G", "Lx8/i0;", "V4", "()Lx8/i0;", "setActionCreator", "(Lx8/i0;)V", "actionCreator", "Lw8/q;", "LD8/i;", "H", "Lw8/q;", "W4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "I", "Lic/b;", "subscriptions", "Lx7/w;", "J", "Lx7/w;", "binding", "", "V", "Lza/k;", "Z4", "()Ljava/lang/String;", "entitlementId", "Lta/n;", "W", "b5", "()Lta/n;", "transitionType", "X", "f5", "()Z", "isWon", "jp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h", "Y", "Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h;", "settingsReceiver", "Z", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FastPassDetailActivity extends q0 implements InterfaceC1129w, e0 {

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @a
    public FastPassDetailScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @a
    public C1769i0 actionCreator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @a
    public q<FastPassDetailScreen> asyncDispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private w binding;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: d9.z
        @Override // Ka.a
        public final Object invoke() {
            return FastPassDetailActivity.U4(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: d9.A
        @Override // Ka.a
        public final Object invoke() {
            return FastPassDetailActivity.v5(this.a);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k isWon = l.a(new Ka.a() { // from class: d9.B
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(FastPassDetailActivity.g5(this.a));
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final h settingsReceiver = new h();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "", "isWonEntryRequest", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ZLta/n;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_FASTPASS_CANCELED", "KEY_FASTPASS_REQUEST_CODE", "KEY_WON_ENTRY_REQUEST", "", "REQUEST_CODE_NONE", "I", "REQUEST_CODE_CANCEL", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, boolean z, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                nVar = null;
            }
            return companion.a(context, str, z, nVar);
        }

        public final Intent a(Context context, String entitlementId, boolean isWonEntryRequest, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) FastPassDetailActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            intent.putExtra("key_won_entry_request", isWonEntryRequest);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ P7.a a;
        final /* synthetic */ FastPassDetailActivity b;
        final /* synthetic */ U7.c c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        public b(P7.a aVar, FastPassDetailActivity fastPassDetailActivity, U7.c cVar, String str, String str2) {
            this.a = aVar;
            this.b = fastPassDetailActivity;
            this.c = cVar;
            this.d = str;
            this.e = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P7.a aVar = this.a;
            T7.h hVar = aVar instanceof AttractionV2 ? T7.h.b : T7.h.d;
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(DetailMapActivity.INSTANCE.a(cVar, aVar.getId(), hVar, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : this.c.a6(), (240 & 32) != 0 ? n.e.b : null, (240 & 64) != 0 ? null : this.d, (240 & 128) != 0 ? null : this.e));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((U7.a) t).eh(), ((U7.a) t2).eh());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ U7.c a;
        final /* synthetic */ FastPassDetailActivity b;

        public e(U7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.a = cVar;
            this.b = fastPassDetailActivity;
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
            C1346t.c(this.a);
            if (C1959z.x(this.a)) {
                Date date = new Date();
                h8.f fVar = this.a;
                EnumC1956x enumC1956x = ((fVar instanceof h8.f) && fVar.a6() == O7.l.c) ? EnumC1956x.TIME_LONG : EnumC1956x.TIME_SHORT;
                C1346t.c(this.a);
                if (C1959z.t(this.a, date, enumC1956x)) {
                    androidx.appcompat.app.c cVar = this.b;
                    FastPassInfoActivity.Companion aVar = FastPassInfoActivity.INSTANCE;
                    C1346t.c(this.a);
                    cVar.startActivity(aVar.a(cVar, this.a));
                    return;
                }
                C0684x c0684x = C0684x.a;
                androidx.appcompat.app.c cVar2 = this.b;
                C1346t.c(this.a);
                c0684x.a(cVar2, this.a);
                return;
            }
            C1346t.d(this.a, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.fastpass.FastPassNonStandardInfoV2");
            U7.c cVar3 = (o) this.a;
            if (cVar3.b() != p.i) {
                if (!C1959z.j(this.a)) {
                    C0684x.a.a(this.b, this.a);
                    return;
                } else {
                    androidx.appcompat.app.c cVar4 = this.b;
                    cVar4.startActivity(FastPassInfoActivity.INSTANCE.a(cVar4, cVar3));
                    return;
                }
            }
            if (!C1959z.j(cVar3) || !cVar3.ge().after(new Date())) {
                C0684x.a.a(this.b, this.a);
            } else {
                androidx.appcompat.app.c cVar5 = this.b;
                cVar5.startActivity(FastPassInfoActivity.INSTANCE.a(cVar5, cVar3));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ U7.c b;
        final /* synthetic */ FastPassDetailActivity c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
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

        public f(View view, U7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.a = view;
            this.b = cVar;
            this.c = fastPassDetailActivity;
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
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (!C1959z.s(this.b)) {
                C0684x.a.c(this.c);
            } else {
                androidx.appcompat.app.c cVar = this.c;
                cVar.startActivityForResult(FastPassCancelActivity.INSTANCE.a(cVar, ((FastPassStandardEntitlementV2) this.b.Pe().get(0)).rl(), C1959z.q(this.b), C0.c.b(), this.b.a6()), 1000);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ U7.c b;
        final /* synthetic */ FastPassDetailActivity c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ g b;

            public a(View view, g gVar) {
                this.a = view;
                this.b = gVar;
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

        public g(View view, U7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.a = view;
            this.b = cVar;
            this.c = fastPassDetailActivity;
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
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (!C1909J0.c(this.b)) {
                C0684x.a.d(this.c);
            } else {
                androidx.appcompat.app.c cVar = this.c;
                cVar.startActivityForResult(FastPassCancelActivity.Companion.b(FastPassCancelActivity.INSTANCE, cVar, ((FastPassStandardEntitlementV2) this.b.Pe().get(0)).rl(), C1909J0.b(this.b), C0.b.b(), null, 16, null), 1000);
            }
        }
    }

    /* JADX INFO: compiled from: FastPassDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h extends BroadcastReceiver {
        h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1346t.f(context, "context");
            C1346t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        FastPassDetailActivity fastPassDetailActivity = FastPassDetailActivity.this;
                        fastPassDetailActivity.u5(fastPassDetailActivity.X4(((FastPassDetailScreen) fastPassDetailActivity.a5().getStore().b()).getFastPassInfo()));
                        return;
                    }
                    return;
                }
                if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    FastPassDetailActivity fastPassDetailActivity2 = FastPassDetailActivity.this;
                    fastPassDetailActivity2.u5(fastPassDetailActivity2.X4(((FastPassDetailScreen) fastPassDetailActivity2.a5().getStore().b()).getFastPassInfo()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ FastPassDetailActivity b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ i b;

            public a(View view, i iVar) {
                this.a = view;
                this.b = iVar;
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

        public i(View view, FastPassDetailActivity fastPassDetailActivity) {
            this.a = view;
            this.b = fastPassDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            androidx.appcompat.app.c cVar = this.b;
            cVar.startActivity(NotificationSettingsActivity.Companion.b(NotificationSettingsActivity.INSTANCE, cVar, null, 2, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T4(U7.c fastPassInfo) {
        if (fastPassInfo instanceof U7.q) {
            w7.b bVar = ((U7.q) fastPassInfo).a6() != O7.l.b ? w7.b.J1 : w7.b.o2;
            X2().w1("StandbyPass_StandbyPassDetail");
            w7.d.a.k(this, bVar);
            return;
        }
        if (fastPassInfo instanceof o) {
            o oVar = (o) fastPassInfo;
            if (oVar.b() == p.d || oVar.b() == p.f) {
                X2().w1("PriorityPass_PriorityPassDetail");
                w7.d.a.k(this, w7.b.d2);
                return;
            } else {
                X2().w1("StandbyPass_StandbyPassDetail");
                w7.d.a.k(this, w7.b.V0);
                return;
            }
        }
        if (fastPassInfo instanceof h8.f) {
            X2().w1("DisneyPremierAccess_DisneyPremierAccessDetail");
            w7.d.a.k(this, w7.b.T1);
        } else if (fastPassInfo instanceof i8.c) {
            X2().w1("PriorityPass_PriorityPassDetail");
            w7.d.a.k(this, w7.b.d2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String U4(FastPassDetailActivity fastPassDetailActivity) {
        return fastPassDetailActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean X4(U7.c fastPassInfo) {
        P7.a aVarA;
        if (fastPassInfo == null) {
            return null;
        }
        if (fastPassInfo instanceof U7.q) {
            aVarA = ((U7.q) fastPassInfo).a();
        } else if (fastPassInfo instanceof o) {
            aVarA = (P7.a) C1321q.n0(((o) fastPassInfo).a());
        } else if (fastPassInfo instanceof h8.f) {
            aVarA = ((h8.f) fastPassInfo).b();
        } else {
            aVarA = fastPassInfo instanceof i8.c ? ((i8.c) fastPassInfo).a() : null;
        }
        AttractionV2 attractionV2 = aVarA instanceof AttractionV2 ? (AttractionV2) aVarA : null;
        if (attractionV2 != null) {
            return Boolean.valueOf(attractionV2.bn());
        }
        return null;
    }

    private final String Z4() {
        return (String) this.entitlementId.getValue();
    }

    private final n b5() {
        return (n) this.transitionType.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    private final void c5(U7.c fastPassInfo) {
        P7.a aVar;
        P7.a aVarA;
        p079za.q qVarA;
        w wVar;
        w wVar2;
        int i2;
        w wVar3;
        w wVar4;
        w wVar5 = null;
        if (fastPassInfo instanceof U7.q) {
            aVarA = ((U7.q) fastPassInfo).a();
        } else if (fastPassInfo instanceof o) {
            aVarA = (P7.a) C1321q.n0(((o) fastPassInfo).a());
        } else {
            if (!(fastPassInfo instanceof h8.f)) {
                if (fastPassInfo instanceof i8.c) {
                    aVarA = ((i8.c) fastPassInfo).a();
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    return;
                }
                if (fastPassInfo instanceof h8.f) {
                    h8.f fVar = (h8.f) fastPassInfo;
                    qVarA = p079za.w.a(fVar.h(), fVar.i());
                } else {
                    qVarA = p079za.w.a(null, null);
                }
                String str = (String) qVarA.a();
                String str2 = (String) qVarA.b();
                wVar = this.binding;
                if (wVar == null) {
                    C1346t.w("binding");
                    wVar = null;
                }
                wVar.C.setFacility(aVar);
                wVar2 = this.binding;
                if (wVar2 == null) {
                    C1346t.w("binding");
                    wVar2 = null;
                }
                Button buttonMap = wVar2.z;
                C1346t.e(buttonMap, "buttonMap");
                if (C1908E0.b(fastPassInfo)) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                buttonMap.setVisibility(i2);
                wVar3 = this.binding;
                if (wVar3 == null) {
                    C1346t.w("binding");
                    wVar3 = null;
                }
                Button buttonMap2 = wVar3.z;
                C1346t.e(buttonMap2, "buttonMap");
                buttonMap2.setOnClickListener(new b(aVar, this, fastPassInfo, str, str2));
                wVar4 = this.binding;
                if (wVar4 == null) {
                    C1346t.w("binding");
                } else {
                    wVar5 = wVar4;
                }
                FrameLayout container = wVar5.B;
                C1346t.e(container, "container");
                container.setVisibility(0);
            }
            aVarA = ((h8.f) fastPassInfo).b();
        }
        aVar = aVarA;
        if (aVar == null) {
            return;
        }
        if (fastPassInfo instanceof h8.f) {
            h8.f fVar2 = (h8.f) fastPassInfo;
            qVarA = p079za.w.a(fVar2.h(), fVar2.i());
        } else {
            qVarA = p079za.w.a(null, null);
        }
        String str3 = (String) qVarA.a();
        String str4 = (String) qVarA.b();
        wVar = this.binding;
        if (wVar == null) {
            C1346t.w("binding");
            wVar = null;
        }
        wVar.C.setFacility(aVar);
        wVar2 = this.binding;
        if (wVar2 == null) {
            C1346t.w("binding");
            wVar2 = null;
        }
        Button buttonMap3 = wVar2.z;
        C1346t.e(buttonMap3, "buttonMap");
        if (C1908E0.b(fastPassInfo)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        buttonMap3.setVisibility(i2);
        wVar3 = this.binding;
        if (wVar3 == null) {
            C1346t.w("binding");
            wVar3 = null;
        }
        Button buttonMap4 = wVar3.z;
        C1346t.e(buttonMap4, "buttonMap");
        buttonMap4.setOnClickListener(new b(aVar, this, fastPassInfo, str3, str4));
        wVar4 = this.binding;
        if (wVar4 == null) {
            C1346t.w("binding");
        } else {
            wVar5 = wVar4;
        }
        FrameLayout container2 = wVar5.B;
        C1346t.e(container2, "container");
        container2.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d5(List<? extends U7.a> reservedTickets) {
        w wVar = this.binding;
        w wVar2 = null;
        if (wVar == null) {
            C1346t.w("binding");
            wVar = null;
        }
        wVar.S.removeAllViews();
        w wVar3 = this.binding;
        if (wVar3 == null) {
            C1346t.w("binding");
            wVar3 = null;
        }
        ReservationExplanationItemView.e(wVar3.R, R.string.label_fastpass_use_ticket_num_title, getString(R.string.label_fastpass_use_ticket_num, Integer.valueOf(reservedTickets.size())), false, 4, null);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservedTickets) {
            if (hashSet.add(((U7.a) obj).eh())) {
                arrayList.add(obj);
            }
        }
        List listT0 = C1321q.T0(arrayList, new c());
        w wVar4 = this.binding;
        if (wVar4 == null) {
            C1346t.w("binding");
        } else {
            wVar2 = wVar4;
        }
        LinearLayout ticketsContainer = wVar2.S;
        C1346t.e(ticketsContainer, "ticketsContainer");
        C1939o0.A(listT0, ticketsContainer, new Ka.l() { // from class: d9.E
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return FastPassDetailActivity.e5(this.a, (U7.a) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 e5(FastPassDetailActivity fastPassDetailActivity, U7.a it) {
        C1346t.f(it, "it");
        i0 i0Var = new i0(fastPassDetailActivity, null, 0, 6, null);
        U7.c fastPassInfo = ((FastPassDetailScreen) fastPassDetailActivity.a5().getStore().b()).getFastPassInfo();
        i0Var.setNeedNextSelectionTime(fastPassInfo != null ? fastPassInfo.gc() : false);
        i0Var.setContentEntitlementInfo(it);
        return i0Var;
    }

    private final boolean f5() {
        return ((Boolean) this.isWon.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean g5(FastPassDetailActivity fastPassDetailActivity) {
        return fastPassDetailActivity.getIntent().getBooleanExtra("key_won_entry_request", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(FastPassDetailActivity fastPassDetailActivity, List list) {
        C1346t.c(list);
        fastPassDetailActivity.d5(list);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j5(FastPassDetailActivity fastPassDetailActivity, U7.c cVar) {
        String string;
        String strV0;
        Date dateM;
        C1346t.c(cVar);
        fastPassDetailActivity.T4(cVar);
        fastPassDetailActivity.c5(cVar);
        fastPassDetailActivity.u5(fastPassDetailActivity.X4(cVar));
        if (C1940p.l(cVar.O8(), cVar.ge())) {
            string = C1959z.h(cVar, fastPassDetailActivity);
        } else {
            Date dateO8 = cVar.O8();
            String string2 = fastPassDetailActivity.getString(R.string.label_date_format_5);
            C1346t.e(string2, "getString(...)");
            string = M.a(dateO8, string2) + " " + C1959z.h(cVar, fastPassDetailActivity);
        }
        if (C1959z.x(cVar)) {
            string = fastPassDetailActivity.getString(R.string.label_fastpass_time_format, string, C1959z.c(cVar, fastPassDetailActivity));
        }
        String str = string;
        C1346t.c(str);
        w wVar = fastPassDetailActivity.binding;
        w wVar2 = null;
        if (wVar == null) {
            C1346t.w("binding");
            wVar = null;
        }
        ReservationExplanationItemView.e(wVar.T, cVar.ya(), str, false, 4, null);
        w wVar3 = fastPassDetailActivity.binding;
        if (wVar3 == null) {
            C1346t.w("binding");
            wVar3 = null;
        }
        TextView caution = wVar3.A;
        C1346t.e(caution, "caution");
        d1.j(caution, cVar.c4());
        w wVar4 = fastPassDetailActivity.binding;
        if (wVar4 == null) {
            C1346t.w("binding");
            wVar4 = null;
        }
        Button buttonFastPass = wVar4.x;
        C1346t.e(buttonFastPass, "buttonFastPass");
        buttonFastPass.setOnClickListener(new e(cVar, fastPassDetailActivity));
        Integer numB4 = cVar.B4();
        if (numB4 != null) {
            int iIntValue = numB4.intValue();
            w wVar5 = fastPassDetailActivity.binding;
            if (wVar5 == null) {
                C1346t.w("binding");
                wVar5 = null;
            }
            ReservationExplanationItemView.e(wVar5.N, R.string.label_fastpass_detail_show_running_time_title, fastPassDetailActivity.getString(R.string.label_fastpass_detail_show_running_time, Integer.valueOf(iIntValue)), false, 4, null);
        }
        boolean z = cVar instanceof h8.f;
        if (z && (dateM = ((h8.f) cVar).m()) != null) {
            String string3 = fastPassDetailActivity.getString(R.string.label_time);
            C1346t.e(string3, "getString(...)");
            String strA = M.a(dateM, string3);
            w wVar6 = fastPassDetailActivity.binding;
            if (wVar6 == null) {
                C1346t.w("binding");
                wVar6 = null;
            }
            ReservationExplanationItemView.e(wVar6.O, R.string.label_premier_access_confirm_show_start_time_title, strA, false, 4, null);
        }
        String strE4 = cVar.E4();
        if (strE4 != null) {
            w wVar7 = fastPassDetailActivity.binding;
            if (wVar7 == null) {
                C1346t.w("binding");
                wVar7 = null;
            }
            ReservationExplanationItemView.e(wVar7.M, R.string.label_fastpass_detail_show_place_name_title, strE4, false, 4, null);
        }
        if (z) {
            w wVar8 = fastPassDetailActivity.binding;
            if (wVar8 == null) {
                C1346t.w("binding");
                wVar8 = null;
            }
            wVar8.L.a(R.string.label_fastpass_detail_show_area_name_title, cVar);
        }
        if (z) {
            h8.f fVar = (h8.f) cVar;
            if (fVar.ff() == j0.b) {
                List<String> listC = C1939o0.C(fVar.l());
                if (listC != null) {
                    String string4 = fastPassDetailActivity.getString(R.string.premier_access_seat_number_join_format);
                    C1346t.e(string4, "getString(...)");
                    strV0 = C1321q.v0(listC, string4, null, null, 0, null, null, 62, null);
                } else {
                    strV0 = null;
                }
                w wVar9 = fastPassDetailActivity.binding;
                if (wVar9 == null) {
                    C1346t.w("binding");
                    wVar9 = null;
                }
                ReservationExplanationItemView.e(wVar9.K, R.string.label_fastpass_detail_show_seat_number, strV0, false, 4, null);
            }
        }
        boolean zU = true;
        if (z) {
            h8.f fVar2 = (h8.f) cVar;
            if (fVar2.a6() == O7.l.c) {
                if (fVar2.a() == null) {
                    w wVar10 = fastPassDetailActivity.binding;
                    if (wVar10 == null) {
                        C1346t.w("binding");
                        wVar10 = null;
                    }
                    ReservationExplanationItemView.e(wVar10.E, R.string.label_fastpass_detail_number_of_people_title, fastPassDetailActivity.getString(R.string.label_fastpass_detail_number_of_people_value, fVar2.k()), false, 4, null);
                } else if (fVar2.a().intValue() >= 1) {
                    List listN = C1321q.n(fastPassDetailActivity.getString(R.string.label_fastpass_detail_park_ticket_holders, fVar2.n()), fastPassDetailActivity.getString(R.string.label_fastpass_detail_children_under_3_years_old, fVar2.a()));
                    w wVar11 = fastPassDetailActivity.binding;
                    if (wVar11 == null) {
                        C1346t.w("binding");
                        wVar11 = null;
                    }
                    ReservationExplanationItemView reservationExplanationItemView = wVar11.E;
                    String string5 = fastPassDetailActivity.getString(R.string.label_fastpass_detail_number_of_people_title);
                    C1346t.e(string5, "getString(...)");
                    ReservationExplanationItemView.h(reservationExplanationItemView, string5, listN, false, 4, null);
                } else {
                    w wVar12 = fastPassDetailActivity.binding;
                    if (wVar12 == null) {
                        C1346t.w("binding");
                        wVar12 = null;
                    }
                    ReservationExplanationItemView.e(wVar12.E, R.string.label_fastpass_detail_number_of_people_title, fastPassDetailActivity.getString(R.string.label_fastpass_detail_number_of_people_value, fVar2.k()), false, 4, null);
                }
            }
        }
        w wVar13 = fastPassDetailActivity.binding;
        if (wVar13 == null) {
            C1346t.w("binding");
            wVar13 = null;
        }
        ReservationExplanationItemView ticketNum = wVar13.R;
        C1346t.e(ticketNum, "ticketNum");
        O7.l lVarA6 = cVar.a6();
        O7.l lVar = O7.l.c;
        ticketNum.setVisibility(lVarA6 != lVar ? 0 : 8);
        w wVar14 = fastPassDetailActivity.binding;
        if (wVar14 == null) {
            C1346t.w("binding");
            wVar14 = null;
        }
        wVar14.x.setText(C1911O0.h(cVar, fastPassDetailActivity));
        w wVar15 = fastPassDetailActivity.binding;
        if (wVar15 == null) {
            C1346t.w("binding");
            wVar15 = null;
        }
        wVar15.x.setCompoundDrawablesWithIntrinsicBounds(0, C1959z.a(cVar), 0, 0);
        w wVar16 = fastPassDetailActivity.binding;
        if (wVar16 == null) {
            C1346t.w("binding");
            wVar16 = null;
        }
        Button buttonFastPassCancel = wVar16.y;
        C1346t.e(buttonFastPassCancel, "buttonFastPassCancel");
        boolean z2 = cVar instanceof U7.q;
        buttonFastPassCancel.setVisibility(z2 ? 0 : 8);
        w wVar17 = fastPassDetailActivity.binding;
        if (wVar17 == null) {
            C1346t.w("binding");
            wVar17 = null;
        }
        Button buttonFastPass2 = wVar17.x;
        C1346t.e(buttonFastPass2, "buttonFastPass");
        if (z && ((h8.f) cVar).a6() == lVar) {
            zU = C1959z.u(cVar, null, EnumC1956x.TIME_LONG, 1, null);
        } else if (C1911O0.w(cVar)) {
            zU = false;
        }
        buttonFastPass2.setVisibility(zU ? 0 : 8);
        w wVar18 = fastPassDetailActivity.binding;
        if (wVar18 == null) {
            C1346t.w("binding");
            wVar18 = null;
        }
        LinearLayout menuButtonContainer = wVar18.D;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        w wVar19 = fastPassDetailActivity.binding;
        if (wVar19 == null) {
            C1346t.w("binding");
            wVar19 = null;
        }
        LinearLayout menuButtonContainer2 = wVar19.D;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        if (z2) {
            Date date = new Date();
            w wVar20 = fastPassDetailActivity.binding;
            if (wVar20 == null) {
                C1346t.w("binding");
                wVar20 = null;
            }
            Button buttonFastPassCancel2 = wVar20.y;
            C1346t.e(buttonFastPassCancel2, "buttonFastPassCancel");
            buttonFastPassCancel2.setVisibility(C1959z.u(cVar, date, null, 2, null) ? 0 : 8);
            w wVar21 = fastPassDetailActivity.binding;
            if (wVar21 == null) {
                C1346t.w("binding");
                wVar21 = null;
            }
            Button buttonFastPassCancel3 = wVar21.y;
            C1346t.e(buttonFastPassCancel3, "buttonFastPassCancel");
            buttonFastPassCancel3.setOnClickListener(new f(buttonFastPassCancel3, cVar, fastPassDetailActivity));
        }
        if (cVar instanceof i8.c) {
            Date date2 = new Date();
            w wVar22 = fastPassDetailActivity.binding;
            if (wVar22 == null) {
                C1346t.w("binding");
                wVar22 = null;
            }
            wVar22.y.setText(fastPassDetailActivity.getString(R.string.label_priority_pass_detail_cancel));
            w wVar23 = fastPassDetailActivity.binding;
            if (wVar23 == null) {
                C1346t.w("binding");
                wVar23 = null;
            }
            Button buttonFastPassCancel4 = wVar23.y;
            C1346t.e(buttonFastPassCancel4, "buttonFastPassCancel");
            buttonFastPassCancel4.setVisibility(C1959z.u(cVar, date2, null, 2, null) ? 0 : 8);
            w wVar24 = fastPassDetailActivity.binding;
            if (wVar24 == null) {
                C1346t.w("binding");
            } else {
                wVar2 = wVar24;
            }
            Button buttonFastPassCancel5 = wVar2.y;
            C1346t.e(buttonFastPassCancel5, "buttonFastPassCancel");
            buttonFastPassCancel5.setOnClickListener(new g(buttonFastPassCancel5, cVar, fastPassDetailActivity));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(FastPassDetailActivity fastPassDetailActivity, RequestStatus requestStatus) {
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            fastPassDetailActivity.x4(fastPassDetailActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            fastPassDetailActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G p5(FastPassDetailActivity fastPassDetailActivity, B8.a aVar) {
        fastPassDetailActivity.o();
        q.g(fastPassDetailActivity.W4(), new Ka.a[]{fastPassDetailActivity.V4().d()}, null, null, 6, null);
        K.s(fastPassDetailActivity, aVar.getError(), new Ka.a() { // from class: d9.C
            @Override // Ka.a
            public final Object invoke() {
                return FastPassDetailActivity.q5();
            }
        }, new Ka.a() { // from class: d9.D
            @Override // Ka.a
            public final Object invoke() {
                return FastPassDetailActivity.r5();
            }
        }, L.DIALOG, null, false, 96, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u5(Boolean autoRidePhotoLink) {
        if (autoRidePhotoLink != null) {
            Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
            w wVar = null;
            if (!(loginSession != null ? loginSession.f() : false) || !autoRidePhotoLink.booleanValue()) {
                w wVar2 = this.binding;
                if (wVar2 == null) {
                    C1346t.w("binding");
                } else {
                    wVar = wVar2;
                }
                LinearLayout rideShotLayout = wVar.F;
                C1346t.e(rideShotLayout, "rideShotLayout");
                rideShotLayout.setVisibility(8);
                return;
            }
            w wVar3 = this.binding;
            if (wVar3 == null) {
                C1346t.w("binding");
                wVar3 = null;
            }
            LinearLayout rideShotLayout2 = wVar3.F;
            C1346t.e(rideShotLayout2, "rideShotLayout");
            rideShotLayout2.setVisibility(0);
            if (Y4(this)) {
                w wVar4 = this.binding;
                if (wVar4 == null) {
                    C1346t.w("binding");
                    wVar4 = null;
                }
                TextView rideShotSetting = wVar4.H;
                C1346t.e(rideShotSetting, "rideShotSetting");
                rideShotSetting.setVisibility(8);
                w wVar5 = this.binding;
                if (wVar5 == null) {
                    C1346t.w("binding");
                } else {
                    wVar = wVar5;
                }
                wVar.G.setText(getString(R.string.label_attraction_ride_shot_message_app_linking_enabled));
                return;
            }
            w wVar6 = this.binding;
            if (wVar6 == null) {
                C1346t.w("binding");
                wVar6 = null;
            }
            TextView rideShotSetting2 = wVar6.H;
            C1346t.e(rideShotSetting2, "rideShotSetting");
            rideShotSetting2.setVisibility(0);
            w wVar7 = this.binding;
            if (wVar7 == null) {
                C1346t.w("binding");
                wVar7 = null;
            }
            TextView rideShotSetting3 = wVar7.H;
            C1346t.e(rideShotSetting3, "rideShotSetting");
            rideShotSetting3.setOnClickListener(new i(rideShotSetting3, this));
            w wVar8 = this.binding;
            if (wVar8 == null) {
                C1346t.w("binding");
            } else {
                wVar = wVar8;
            }
            wVar.G.setText(getString(R.string.label_attraction_ride_shot_message_app_linking_disabled));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n v5(FastPassDetailActivity fastPassDetailActivity) {
        Serializable serializableExtra = fastPassDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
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

    public final C1769i0 V4() {
        C1769i0 c1769i0 = this.actionCreator;
        if (c1769i0 != null) {
            return c1769i0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<FastPassDetailScreen> W4() {
        q<FastPassDetailScreen> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public boolean Y4(Context context) {
        return e0.a.d(this, context);
    }

    public final FastPassDetailScreenStoreWrapper a5() {
        FastPassDetailScreenStoreWrapper fastPassDetailScreenStoreWrapper = this.storeWrapper;
        if (fastPassDetailScreenStoreWrapper != null) {
            return fastPassDetailScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarB5 = b5();
        if (nVarB5 != null) {
            nVarB5.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            int i2 = -1;
            if (resultCode == -1) {
                U7.c fastPassInfo = ((FastPassDetailScreen) a5().getStore().b()).getFastPassInfo();
                O7.l fastPassFacilityCategory = ((FastPassDetailScreen) a5().getStore().b()).getFastPassFacilityCategory();
                Object obj = null;
                String[] stringArrayExtra = data != null ? data.getStringArrayExtra("key_canceled_entitlements") : null;
                if (fastPassInfo == null || stringArrayExtra == null) {
                    return;
                }
                List listPe = fastPassInfo.Pe();
                if (listPe == null || !listPe.isEmpty()) {
                    Iterator it = listPe.iterator();
                    while (it.hasNext()) {
                        if (!C1314j.y(stringArrayExtra, ((P7.b) it.next()).rl())) {
                            String string = fastPassInfo instanceof i8.c ? getString(R.string.label_priority_pass_cancel_finish) : getString(R.string.label_fastpass_cancel_finish);
                            C1346t.c(string);
                            ShortMessage.Companion companion = ShortMessage.INSTANCE;
                            ViewDataBinding viewDataBinding = this.binding;
                            if (viewDataBinding == null) {
                                C1346t.w("binding");
                                viewDataBinding = null;
                            }
                            View viewO = viewDataBinding.o();
                            C1346t.e(viewO, "getRoot(...)");
                            ShortMessage.Companion.e(companion, viewO, string, -1, 0, 8, null).Q();
                            getIntent().putExtra("key_fastpass_canceled", false);
                            setResult(-1, getIntent());
                            q.g(W4(), new Ka.a[]{V4().h(fastPassInfo, C1314j.l0(stringArrayExtra), fastPassFacilityCategory)}, null, null, 6, null);
                            for (Object obj2 : fastPassInfo.Pe()) {
                                if (!C1314j.y(stringArrayExtra, ((P7.b) obj2).rl())) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            P7.b bVar = (P7.b) obj;
                            if (bVar != null) {
                                q.g(W4(), new Ka.a[]{V4().f(bVar.rl())}, null, null, 6, null);
                                return;
                            }
                            return;
                        }
                    }
                }
                Intent intent = new Intent((Context) this, (Class<?>) MainActivity.class);
                intent.addFlags(603979776);
                if (fastPassInfo instanceof U7.q) {
                    i2 = 1015;
                } else if (fastPassInfo instanceof i8.c) {
                    i2 = 1036;
                }
                intent.putExtra("key_fastpass_request_code", i2);
                intent.putExtra("key_fastpass_canceled", true);
                startActivity(intent);
                finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R.transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        y7.a.a.a(this).p(new Q1()).a(this);
        w wVarG = androidx.databinding.f.g(this, R.layout.activity_fastpass_detail);
        this.binding = wVarG;
        ViewDataBinding viewDataBinding = null;
        if (wVarG == null) {
            C1346t.w("binding");
            wVarG = null;
        }
        ImageButton imageButton = wVarG.w;
        if (f5()) {
            imageButton.setImageResource(R.drawable.icon_close_03);
        } else {
            C1346t.c(imageButton);
            t5(imageButton, b5());
        }
        C1346t.c(imageButton);
        imageButton.setOnClickListener(new d());
        String strZ4 = Z4();
        if (strZ4 != null) {
            q.g(W4(), new Ka.a[]{V4().f(strZ4)}, null, null, 6, null);
        }
        if (f5() && savedInstanceState == null) {
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            ViewDataBinding viewDataBinding2 = this.binding;
            if (viewDataBinding2 == null) {
                C1346t.w("binding");
            } else {
                viewDataBinding = viewDataBinding2;
            }
            View viewO = viewDataBinding.o();
            C1346t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R.string.label_entry_request_won_toast_message, -1, 0, 8, null).Q();
        }
        n nVarB5 = b5();
        if (nVarB5 != null) {
            nVarB5.c(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.settingsReceiver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        registerReceiver(this.settingsReceiver, intentFilter);
        u5(X4(((FastPassDetailScreen) a5().getStore().b()).getFastPassInfo()));
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = a5().getStore().c.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar = new Ka.l() { // from class: d9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.h5(this.a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: d9.F
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.i5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = a5().getStore().d.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar2 = new Ka.l() { // from class: d9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.j5(this.a, (c) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: d9.H
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.k5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C1346t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = a5().getStore().b.f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar3 = new Ka.l() { // from class: d9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.l5(this.a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: d9.J
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.m5(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar3 = bVar5;
        }
        hc.a<B8.a<FastPassDetailScreen>> aVar = a5().getStore().f;
        final Ka.l lVar4 = new Ka.l() { // from class: d9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.n5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: d9.L
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassDetailActivity.o5(lVar4, obj);
            }
        }).f(new jp.tokyodisneyresort.portalapp.utils.C0());
        final Ka.l lVar5 = new Ka.l() { // from class: d9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.p5(this.a, (B8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: d9.N
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.s5(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }

    protected void onStop() {
        super.onStop();
        A4();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    public void t5(ImageButton imageButton, n nVar) {
        InterfaceC1129w.a.a(this, imageButton, nVar);
    }
}
