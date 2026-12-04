package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import B8.b;
import D8.LocationState;
import I8.q0;
import L8.C0379u;
import O1.m;
import O1.r;
import O7.N;
import O8.c;
import Tb.h;
import U7.C1960z0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import i8.j;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.C1823q3;
import p079za.G;
import p079za.k;
import p079za.l;
import w7.U;
import x7.r0;

/* JADX INFO: compiled from: PriorityPassActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001VB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001d\u0010L\u001a\u0004\u0018\u00010G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000b0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;", "LI8/q0;", "Ld7/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "", "O4", "()I", "Li8/j;", "offer", "Lza/G;", "Y4", "(Li8/j;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lx7/r0;", "F", "Lx7/r0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "G", "Ldagger/android/DispatchingAndroidInjector;", "M4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "H", "Lw8/d;", "P4", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "Q4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lx8/q3;", "J", "Lx8/q3;", "L4", "()Lx8/q3;", "setActionCreator", "(Lx8/q3;)V", "actionCreator", "Landroid/content/Intent;", "V", "Landroid/content/Intent;", "resultIntent", "LTb/h;", "W", "LTb/h;", "timerSubscription", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "X", "Lza/k;", "N4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lkotlin/Function1;", "Y", "LKa/l;", "offerConfirmLister", "Lkotlin/Function0;", "Z", "LKa/a;", "offerContinueListener", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PriorityPassActivity extends q0 implements d7.b, a {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private r0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public C1823q3 actionCreator;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final Intent resultIntent = new Intent();

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: ja.f
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassActivity.K4(this.a);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final Ka.l<j, G> offerConfirmLister = new Ka.l() { // from class: ja.g
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassActivity.R4(this.a, (j) obj);
        }
    };

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final Ka.a<G> offerContinueListener = new Ka.a() { // from class: ja.h
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassActivity.S4(this.a);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PriorityPassActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)Landroid/content/Intent;", "", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_PARK_TYPE", "KEY_CATEGORY_TYPE", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_OFFERED_NEXT_SELECTION_TIME", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) PriorityPassActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
                intent.putExtra("key_park_type", (Serializable) facility.K6());
            }
            intent.putExtra("key_category_type", categoryType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PriorityPassActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b K4(PriorityPassActivity priorityPassActivity) {
        Serializable serializableExtra = priorityPassActivity.getIntent().getSerializableExtra("key_category_type");
        if (serializableExtra instanceof jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) {
            return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
        }
        return null;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b N4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int O4() {
        r rVarB = O1.a.a(this, R.id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.t();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(PriorityPassActivity priorityPassActivity, j it) {
        C1346t.f(it, "it");
        d.c(priorityPassActivity.P4(), new ActionCreate[]{priorityPassActivity.L4().u(it.d(), it.a()), priorityPassActivity.L4().M(true)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G S4(PriorityPassActivity priorityPassActivity) {
        List<String> listK;
        if (priorityPassActivity.O4() == R.id.priorityPassFacilitySelectFragment) {
            List list = (List) priorityPassActivity.Q4().b().e();
            if (list != null) {
                listK = new ArrayList<>(C1321q.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listK.add(((i8.k) it.next()).g().Zm());
                }
            } else {
                listK = C1321q.k();
            }
            String str = (String) priorityPassActivity.Q4().d().e();
            String str2 = str != null ? str : "";
            d dVarP4 = priorityPassActivity.P4();
            ActionCreate actionCreateP = priorityPassActivity.L4().p(str2);
            C1823q3 c1823q3L4 = priorityPassActivity.L4();
            N n = (N) priorityPassActivity.Q4().j().e();
            if (n == null) {
                n = N.b;
            }
            dVarP4.b(new ActionCreate[]{actionCreateP, c1823q3L4.J(n, listK, ((LocationState) priorityPassActivity.Y2().getStore().b()).getOpenState())}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
        } else {
            String str3 = (String) priorityPassActivity.Q4().d().e();
            d.c(priorityPassActivity.P4(), new ActionCreate[]{priorityPassActivity.L4().p(str3 != null ? str3 : "")}, null, null, 6, null);
            O1.a.a(priorityPassActivity, R.id.nav_host_fragment).R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G T4(PriorityPassActivity priorityPassActivity, List it) {
        Integer numValueOf;
        C1346t.f(it, "it");
        int iO4 = priorityPassActivity.O4();
        if (iO4 == R.id.priorityPassFacilitySelectFragment) {
            numValueOf = Integer.valueOf(it.isEmpty() ? R.id.action_priorityPassFacilitySelectFragment_to_priorityPassConfirmFragment : R.id.action_priorityPassFacilitySelectFragment_to_priorityPassConflictFragment);
        } else if (iO4 == R.id.priorityPassFacilityDetailFragment) {
            numValueOf = Integer.valueOf(it.isEmpty() ? R.id.action_priorityPassFacilityDetailFragment_to_priorityPassConfirmFragment : R.id.action_priorityPassFacilityDetailFragment_to_priorityPassConflictFragment);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            O1.a.a(priorityPassActivity, R.id.nav_host_fragment).L(numValueOf.intValue());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(PriorityPassActivity priorityPassActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            priorityPassActivity.x4(priorityPassActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            priorityPassActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(PriorityPassActivity priorityPassActivity, j it) {
        C1346t.f(it, "it");
        priorityPassActivity.Y4(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W4(PriorityPassActivity priorityPassActivity, B8.b it) {
        C1346t.f(it, "it");
        priorityPassActivity.o();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G X4(PriorityPassActivity priorityPassActivity, i8.l it) {
        W wBn;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2;
        String strRl;
        C1346t.f(it, "it");
        FastPassStandardV2 fastPassStandardV2A = it.a();
        if (fastPassStandardV2A != null && (wBn = fastPassStandardV2A.bn()) != null) {
            if (wBn.isEmpty()) {
                wBn = null;
            }
            if (wBn != null && (fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) wBn.get(0)) != null && (strRl = fastPassStandardEntitlementV2.rl()) != null) {
                priorityPassActivity.resultIntent.putExtra("key_offered_entitlement_id_priority_pass", strRl);
                w7.d dVar = w7.d.a;
                c cVar = (c) priorityPassActivity.Q4().e().e();
                dVar.e(priorityPassActivity, cVar != null ? cVar.L4() : null);
            }
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) priorityPassActivity.Q4().c().e();
        if ((bVar == null ? -1 : b.a[bVar.ordinal()]) == 1 && !it.b().isEmpty()) {
            Date dateZ9 = ((PriorityPassSelectionTime) it.b().get(0)).z9();
            int i = R.string.label_priority_pass_show_ticketing_confirm_submit_notify;
            String string = priorityPassActivity.getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            String string2 = priorityPassActivity.getString(i, M.a(dateZ9, string));
            C1346t.e(string2, "getString(...)");
            priorityPassActivity.resultIntent.putExtra("key_offered_next_selection_time_priority_pass", string2);
        }
        U uX2 = priorityPassActivity.X2();
        c cVar2 = (c) priorityPassActivity.Q4().e().e();
        uX2.t1(cVar2 != null ? cVar2.G4() : null);
        priorityPassActivity.X2().w1("PriorityPass_Get");
        priorityPassActivity.finish();
        return G.a;
    }

    private final void Y4(final j offer) {
        String strI;
        Object objE = Q4().e().e();
        i8.a aVar = objE instanceof i8.a ? (i8.a) objE : null;
        C0379u.Companion companion = C0379u.INSTANCE;
        C0379u.b bVar = C0379u.b.PRIORITY_PASS;
        if (aVar == null || (strI = aVar.i()) == null) {
            strI = "";
        }
        C0379u c0379uA = companion.a(bVar, strI);
        c0379uA.Y(new Ka.a() { // from class: ja.i
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassActivity.Z4(this.a, offer);
            }
        });
        c0379uA.Z(this.offerContinueListener);
        c0379uA.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z4(PriorityPassActivity priorityPassActivity, j jVar) {
        priorityPassActivity.offerConfirmLister.invoke(jVar);
        return G.a;
    }

    public final C1823q3 L4() {
        C1823q3 c1823q3 = this.actionCreator;
        if (c1823q3 != null) {
            return c1823q3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> M4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final d P4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final PriorityPassScreenStore Q4() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        View viewO = viewDataBinding.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public dagger.android.a<Object> f() {
        return M4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        setResult(-1, this.resultIntent);
        super/*android.app.Activity*/.finish();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void l(m mVar, C1823q3 c1823q3, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        a.C0155a.a(this, mVar, c1823q3, priorityPassScreenStore, dVar, date);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_priority_pass);
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_category_type", N4());
        U7.a.a(this, R.id.nav_host_fragment).h0(R.navigation.nav_graph_priority_pass, bundle);
        C1960z0.z(Q4().f(), this, new Ka.l() { // from class: ja.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.U4(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(Q4().w0(), this, new Ka.l() { // from class: ja.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.V4(this.a, (j) obj);
            }
        });
        C1960z0.z(Q4().a(), this, new Ka.l() { // from class: ja.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.W4(this.a, (b) obj);
            }
        });
        C1960z0.z(Q4().v0(), this, new Ka.l() { // from class: ja.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.X4(this.a, (i8.l) obj);
            }
        });
        C1960z0.z(Q4().t0(), this, new Ka.l() { // from class: ja.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.T4(this.a, (List) obj);
            }
        });
        N serializableExtra = getIntent().getSerializableExtra("key_park_type");
        N parkType = serializableExtra instanceof N ? serializableExtra : null;
        if (parkType == null && (parkType = ((LocationState) Y2().getStore().b()).getParkType()) == null) {
            parkType = N.b;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarN4 = N4();
        if (bVarN4 != null) {
            d.c(P4(), new ActionCreate[]{L4().I(getIntent().getStringExtra("key_facility_code"), parkType, bVarN4)}, null, null, 6, null);
        }
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        h hVar = this.timerSubscription;
        if (hVar == null || hVar.b()) {
            return;
        }
        hVar.d();
    }
}
