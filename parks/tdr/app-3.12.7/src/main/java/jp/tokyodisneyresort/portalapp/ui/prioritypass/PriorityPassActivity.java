package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import A8.b;
import H8.p0;
import K8.C0989u;
import L7.N;
import N8.c;
import Tb.h;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.C1653a;
import kotlin.m;
import kotlin.r;
import p101h8.PriorityPassAttraction;
import p101h8.PriorityPassOffer;
import p101h8.PriorityPassTicket;
import p101h8.PriorityPassTicketingResult;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.U;
import p256t7.AbstractC5048r0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p283v8.v;
import p296w8.Q3;
import p311xa.A0;
import p311xa.C5707a;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: PriorityPassActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001VB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001d\u0010L\u001a\u0004\u0018\u00010G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR \u0010P\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000b0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;", "LH8/p0;", "LZ6/b;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/a;", "<init>", "()V", "", "M4", "()I", "Lh8/j;", "offer", "Lza/G;", "W4", "(Lh8/j;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lt7/r0;", "E", "Lt7/r0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "K4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "G", "Lv8/d;", "N4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "O4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lw8/Q3;", "I", "Lw8/Q3;", "J4", "()Lw8/Q3;", "setActionCreator", "(Lw8/Q3;)V", "actionCreator", "Landroid/content/Intent;", "J", "Landroid/content/Intent;", "resultIntent", "LTb/h;", "V", "LTb/h;", "timerSubscription", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "W", "Lza/k;", "L4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lkotlin/Function1;", "X", "LKa/l;", "offerConfirmLister", "Lkotlin/Function0;", "Y", "LKa/a;", "offerContinueListener", "Z", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassActivity extends p0 implements Z6.b, a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5048r0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q3 actionCreator;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Intent resultIntent = new Intent();

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: ia.f
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassActivity.I4(this.f34487a);
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final Ka.l<PriorityPassOffer, G> offerConfirmLister = new Ka.l() { // from class: ia.g
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassActivity.P4(this.f34488a, (PriorityPassOffer) obj);
        }
    };

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> offerContinueListener = new Ka.a() { // from class: ia.h
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassActivity.Q4(this.f34489a);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PriorityPassActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LM7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LM7/a;)Landroid/content/Intent;", "", "KEY_FACILITY_CODE", "Ljava/lang/String;", "KEY_PARK_TYPE", "KEY_CATEGORY_TYPE", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "KEY_RESULT_OFFERED_NEXT_SELECTION_TIME", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, M7.a facility) {
            C4448t.f(context, "context");
            C4448t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) PriorityPassActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
                intent.putExtra("key_park_type", facility.getParkType());
            }
            intent.putExtra("key_category_type", categoryType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PriorityPassActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46262a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46262a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b I4(PriorityPassActivity priorityPassActivity) {
        Serializable serializableExtra = priorityPassActivity.getIntent().getSerializableExtra("key_category_type");
        if (serializableExtra instanceof jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) {
            return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
        }
        return null;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b L4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    private final int M4() {
        r rVarB = C1653a.a(this, R$id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.getId();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P4(PriorityPassActivity priorityPassActivity, PriorityPassOffer it) {
        C4448t.f(it, "it");
        d.c(priorityPassActivity.N4(), new ActionCreate[]{priorityPassActivity.J4().s(it.getStartAt(), it.getEndAt()), priorityPassActivity.J4().L(true)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q4(PriorityPassActivity priorityPassActivity) {
        List<String> listK;
        if (priorityPassActivity.M4() == R$id.priorityPassFacilitySelectFragment) {
            List<PriorityPassTicket> listE = priorityPassActivity.O4().b().e();
            if (listE != null) {
                listK = new ArrayList<>(C4423q.v(listE, 10));
                Iterator<T> it = listE.iterator();
                while (it.hasNext()) {
                    listK.add(((PriorityPassTicket) it.next()).getTicket().Fn());
                }
            } else {
                listK = C4423q.k();
            }
            String strE = priorityPassActivity.O4().d().e();
            String str = strE != null ? strE : "";
            d dVarN4 = priorityPassActivity.N4();
            ActionCreate actionCreateM = priorityPassActivity.J4().m(str);
            Q3 q3J4 = priorityPassActivity.J4();
            N nE = priorityPassActivity.O4().j().e();
            if (nE == null) {
                nE = N.TDL;
            }
            dVarN4.b(new ActionCreate[]{actionCreateM, q3J4.I(nE, listK, priorityPassActivity.X2().getStore().b().getOpenState())}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
        } else {
            String strE2 = priorityPassActivity.O4().d().e();
            d.c(priorityPassActivity.N4(), new ActionCreate[]{priorityPassActivity.J4().m(strE2 != null ? strE2 : "")}, null, null, 6, null);
            C1653a.a(priorityPassActivity, R$id.nav_host_fragment).R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R4(PriorityPassActivity priorityPassActivity, List it) {
        Integer numValueOf;
        C4448t.f(it, "it");
        int iM4 = priorityPassActivity.M4();
        if (iM4 == R$id.priorityPassFacilitySelectFragment) {
            numValueOf = Integer.valueOf(it.isEmpty() ? R$id.action_priorityPassFacilitySelectFragment_to_priorityPassConfirmFragment : R$id.action_priorityPassFacilitySelectFragment_to_priorityPassConflictFragment);
        } else if (iM4 == R$id.priorityPassFacilityDetailFragment) {
            numValueOf = Integer.valueOf(it.isEmpty() ? R$id.action_priorityPassFacilityDetailFragment_to_priorityPassConfirmFragment : R$id.action_priorityPassFacilityDetailFragment_to_priorityPassConflictFragment);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            C1653a.a(priorityPassActivity, R$id.nav_host_fragment).L(numValueOf.intValue());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S4(PriorityPassActivity priorityPassActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            priorityPassActivity.v4(priorityPassActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            priorityPassActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T4(PriorityPassActivity priorityPassActivity, PriorityPassOffer it) {
        C4448t.f(it, "it");
        priorityPassActivity.W4(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U4(PriorityPassActivity priorityPassActivity, A8.b it) {
        C4448t.f(it, "it");
        priorityPassActivity.q();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V4(PriorityPassActivity priorityPassActivity, PriorityPassTicketingResult it) {
        W<FastPassStandardEntitlementV2> wHn;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2;
        String entitlementId;
        C4448t.f(it, "it");
        FastPassStandardV2 standard = it.getStandard();
        if (standard != null && (wHn = standard.Hn()) != null) {
            if (wHn.isEmpty()) {
                wHn = null;
            }
            if (wHn != null && (fastPassStandardEntitlementV2 = wHn.get(0)) != null && (entitlementId = fastPassStandardEntitlementV2.getEntitlementId()) != null) {
                priorityPassActivity.resultIntent.putExtra("key_offered_entitlement_id_priority_pass", entitlementId);
                C4877d c4877d = C4877d.f51552a;
                c cVarE = priorityPassActivity.O4().e().e();
                c4877d.e(priorityPassActivity, cVarE != null ? cVarE.getFacility() : null);
            }
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = priorityPassActivity.O4().c().e();
        if ((bVarE == null ? -1 : b.f46262a[bVarE.ordinal()]) == 1 && !it.b().isEmpty()) {
            Date dateG9 = it.b().get(0).G9();
            int i10 = R$string.label_priority_pass_show_ticketing_confirm_submit_notify;
            String string = priorityPassActivity.getString(R$string.label_time);
            C4448t.e(string, "getString(...)");
            String string2 = priorityPassActivity.getString(i10, O.a(dateG9, string));
            C4448t.e(string2, "getString(...)");
            priorityPassActivity.resultIntent.putExtra("key_offered_next_selection_time_priority_pass", string2);
        }
        U uW2 = priorityPassActivity.W2();
        c cVarE2 = priorityPassActivity.O4().e().e();
        uW2.t1(cVarE2 != null ? cVarE2.G4() : null);
        U.x1(priorityPassActivity.W2(), "PriorityPass_Get", null, 2, null);
        priorityPassActivity.finish();
        return G.f62060a;
    }

    private final void W4(final PriorityPassOffer offer) {
        String priorityPassCaution;
        c cVarE = O4().e().e();
        PriorityPassAttraction priorityPassAttraction = cVarE instanceof PriorityPassAttraction ? (PriorityPassAttraction) cVarE : null;
        C0989u.Companion companion = C0989u.INSTANCE;
        C0989u.b bVar = C0989u.b.PRIORITY_PASS;
        if (priorityPassAttraction == null || (priorityPassCaution = priorityPassAttraction.getPriorityPassCaution()) == null) {
            priorityPassCaution = "";
        }
        C0989u c0989uA = companion.a(bVar, priorityPassCaution);
        c0989uA.W(new Ka.a() { // from class: ia.i
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassActivity.X4(this.f34490a, offer);
            }
        });
        c0989uA.Y(this.offerContinueListener);
        c0989uA.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X4(PriorityPassActivity priorityPassActivity, PriorityPassOffer priorityPassOffer) {
        priorityPassActivity.offerConfirmLister.invoke(priorityPassOffer);
        return G.f62060a;
    }

    public final Q3 J4() {
        Q3 q10 = this.actionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> K4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final d N4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final PriorityPassScreenStore O4() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5048r0 abstractC5048r0 = this.binding;
        if (abstractC5048r0 == null) {
            C4448t.w("binding");
            abstractC5048r0 = null;
        }
        View viewO = abstractC5048r0.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return K4();
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1, this.resultIntent);
        super.finish();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC5048r0) f.g(this, R$layout.activity_priority_pass);
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_category_type", L4());
        C5707a.a(this, R$id.nav_host_fragment).h0(R$navigation.nav_graph_priority_pass, bundle);
        A0.z(O4().f(), this, new Ka.l() { // from class: ia.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.S4(this.f34482a, (RequestStatus) obj);
            }
        });
        A0.z(O4().w0(), this, new Ka.l() { // from class: ia.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.T4(this.f34483a, (PriorityPassOffer) obj);
            }
        });
        A0.z(O4().a(), this, new Ka.l() { // from class: ia.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.U4(this.f34484a, (b) obj);
            }
        });
        A0.z(O4().v0(), this, new Ka.l() { // from class: ia.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.V4(this.f34485a, (PriorityPassTicketingResult) obj);
            }
        });
        A0.z(O4().t0(), this, new Ka.l() { // from class: ia.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassActivity.R4(this.f34486a, (List) obj);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("key_park_type");
        N parkType = serializableExtra instanceof N ? (N) serializableExtra : null;
        if (parkType == null && (parkType = X2().getStore().b().getParkType()) == null) {
            parkType = N.TDL;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarL4 = L4();
        if (bVarL4 != null) {
            d.c(N4(), new ActionCreate[]{J4().H(getIntent().getStringExtra("key_facility_code"), parkType, bVarL4)}, null, null, 6, null);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        h hVar = this.timerSubscription;
        if (hVar == null || hVar.b()) {
            return;
        }
        hVar.d();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.prioritypass.a
    public void r0(m mVar, Q3 q10, PriorityPassScreenStore priorityPassScreenStore, d dVar, Date date) {
        a.C0424a.a(this, mVar, q10, priorityPassScreenStore, dVar, date);
    }
}
