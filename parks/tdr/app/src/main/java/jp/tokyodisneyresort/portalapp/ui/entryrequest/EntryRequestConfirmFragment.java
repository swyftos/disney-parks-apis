package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import L8.Y;
import O7.l;
import Tb.h;
import U7.C1939o0;
import U7.C1946s;
import U7.C1960z0;
import U7.W0;
import U7.d1;
import U7.q1;
import W8.D1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.lifecycle.r;
import io.realm.W;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.EntryRequestOfferResponseV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.exceptions.IllegalEntryRequestParamsException;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.g;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.H;
import p070x8.P;
import p079za.G;
import p079za.q;
import p079za.v;
import w7.U;
import x7.R4;

/* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 e2\u00020\u0001:\u0002*fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0003R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006g"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "entryRequestResponse", "LR7/h;", "winningEntryRequest", "", "entitlementId", "Lza/G;", "x0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;LR7/h;Ljava/lang/String;)V", "entryRequestOfferResponse", "matchedEntitlementId", "C0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;Ljava/lang/String;LR7/h;)V", "r0", "y0", "D0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onPause", "Lx7/R4;", "b", "Lx7/R4;", "binding", "Lw8/d;", "c", "Lw8/d;", "S", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "Y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lx8/P;", "e", "Lx8/P;", "X", "()Lx8/P;", "setSharedActionCreator", "(Lx8/P;)V", "sharedActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "Z", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;)V", "store", "Lx8/H;", "g", "Lx8/H;", "R", "()Lx8/H;", "setActionCreator", "(Lx8/H;)V", "actionCreator", "Lw7/U;", "h", "Lw7/U;", "V", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "LTb/h;", "i", "LTb/h;", "entryStartfLoadingTimerSubscription", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "j", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "listener", "k", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestConfirmFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private R4 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public P sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public EntryRequestConfirmScreenStore store;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public H actionCreator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private h entryStartfLoadingTimerSubscription;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private b listener;

    /* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "", "Landroid/content/Intent;", "resultIntent", "", "matchedEntitlementId", "winningEntryGroupId", "Lza/G;", "G0", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface b {
        void G0(Intent resultIntent, String matchedEntitlementId, String winningEntryGroupId);
    }

    /* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements Ka.l {
        final /* synthetic */ r a;
        final /* synthetic */ LiveData b;
        final /* synthetic */ LiveData c;
        final /* synthetic */ LiveData d;
        final /* synthetic */ LiveData e;

        public d(r rVar, LiveData liveData, LiveData liveData2, LiveData liveData3, LiveData liveData4) {
            this.a = rVar;
            this.b = liveData;
            this.c = liveData2;
            this.d = liveData3;
            this.e = liveData4;
        }

        public final void a(Object obj) {
            Object objE = this.a.e();
            Object objE2 = this.b.e();
            Object objE3 = this.c.e();
            Object objE4 = this.d.e();
            Object objE5 = this.e.e();
            if (objE == null || objE2 == null || objE3 == null || objE4 == null || objE5 == null) {
                return;
            }
            long jLongValue = ((Number) objE3).longValue();
            List list = (List) objE2;
            this.a.p(new H.InitializeParams(list, jLongValue, (String) objE4, (String) objE5));
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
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
            P1.d.a(EntryRequestConfirmFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestConfirmFragment b;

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

        public f(View view, EntryRequestConfirmFragment entryRequestConfirmFragment) {
            this.a = view;
            this.b = entryRequestConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            List<? extends TicketGroupTicketV3> list = (List) C1960z0.E(this.b.Z().W());
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) C1960z0.E(this.b.Z().e());
            EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) C1960z0.E(this.b.Z().Z());
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) C1960z0.E(this.b.Z().Y());
            Integer num = (Integer) this.b.Y().f1().e();
            l lVar = (l) this.b.Y().q1().e();
            this.b.y0();
            p066w8.d.c(this.b.S(), new ActionCreate[]{this.b.R().k(list, entryRequestFacilityV2, entryRequestFacilityStage, entryRequestAreaInfo, num, lVar)}, u.FULL_SCREEN, null, 4, null);
            this.b.V().w1("EntryRequest_Start");
            this.b.V().b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(EntryRequestConfirmFragment entryRequestConfirmFragment, Long l) {
        p066w8.d.c(entryRequestConfirmFragment.S(), new ActionCreate[]{entryRequestConfirmFragment.R().l(false)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void C0(EntryRequestOfferResponseV2 entryRequestOfferResponse, String matchedEntitlementId, R7.h winningEntryRequest) {
        R7.h hVar;
        Intent intentA;
        String strZm;
        W wZm;
        RealmString realmString;
        if (matchedEntitlementId != null) {
            FastPassDetailActivity.Companion companion = FastPassDetailActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            EntryRequestOfferFastPass entryRequestOfferFastPassAn = entryRequestOfferResponse.an();
            if (entryRequestOfferFastPassAn == null || (wZm = entryRequestOfferFastPassAn.Zm()) == null || (realmString = (RealmString) C1321q.n0(wZm)) == null || (strZm = realmString.Zm()) == null) {
                strZm = "";
            }
            intentA = companion.a(contextRequireContext, strZm, true, n.e.b);
            hVar = winningEntryRequest;
        } else {
            WinningEntryRequestDetailActivity.Companion companion2 = WinningEntryRequestDetailActivity.INSTANCE;
            Context contextRequireContext2 = requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            hVar = winningEntryRequest;
            intentA = companion2.a(contextRequireContext2, hVar, true, true, n.e.b);
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.G0(intentA, matchedEntitlementId, hVar.e());
        }
    }

    private final void D0() {
        h hVar = this.entryStartfLoadingTimerSubscription;
        if (hVar != null) {
            hVar.d();
        }
        this.entryStartfLoadingTimerSubscription = null;
        p066w8.d.c(S(), new ActionCreate[]{R().f()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(final EntryRequestConfirmFragment entryRequestConfirmFragment, List it) {
        String string;
        C1346t.f(it, "it");
        l lVar = (l) entryRequestConfirmFragment.Y().q1().e();
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) entryRequestConfirmFragment.Y().p1().e();
        Integer num = (Integer) entryRequestConfirmFragment.Y().f1().e();
        int iIntValue = num != null ? num.intValue() : 0;
        int size = it.size() + iIntValue;
        int size2 = it.size();
        R4 r4 = null;
        if (lVar == l.c) {
            string = entryRequestFacilityV2 != null ? entryRequestFacilityV2.an() : null;
        } else {
            string = entryRequestConfirmFragment.getString(R.string.label_entry_confirm_person_num_title);
        }
        R4 r5 = entryRequestConfirmFragment.binding;
        if (r5 == null) {
            C1346t.w("binding");
            r5 = null;
        }
        r5.T.setText(string);
        R4 r6 = entryRequestConfirmFragment.binding;
        if (r6 == null) {
            C1346t.w("binding");
            r6 = null;
        }
        r6.S.setText(String.valueOf(size));
        R4 r7 = entryRequestConfirmFragment.binding;
        if (r7 == null) {
            C1346t.w("binding");
            r7 = null;
        }
        r7.U.setText(entryRequestConfirmFragment.getString(R.string.label_person_num_split_format, new Object[]{entryRequestFacilityV2 != null ? entryRequestFacilityV2.bn() : null, Integer.valueOf(size2)}));
        R4 r8 = entryRequestConfirmFragment.binding;
        if (r8 == null) {
            C1346t.w("binding");
            r8 = null;
        }
        r8.x.setText(entryRequestConfirmFragment.getString(R.string.label_person_num_split_format, new Object[]{entryRequestFacilityV2 != null ? entryRequestFacilityV2.cn() : null, Integer.valueOf(iIntValue)}));
        R4 r10 = entryRequestConfirmFragment.binding;
        if (r10 == null) {
            C1346t.w("binding");
            r10 = null;
        }
        r10.e0.removeAllViews();
        R4 r11 = entryRequestConfirmFragment.binding;
        if (r11 == null) {
            C1346t.w("binding");
        } else {
            r4 = r11;
        }
        LinearLayout useTicketsContainer = r4.e0;
        C1346t.e(useTicketsContainer, "useTicketsContainer");
        C1939o0.A(it, useTicketsContainer, new Ka.l() { // from class: W8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.b0(this.a, (TicketGroupTicketV3) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 b0(EntryRequestConfirmFragment entryRequestConfirmFragment, TicketGroupTicketV3 ticketGroupTicket) {
        C1346t.f(ticketGroupTicket, "ticketGroupTicket");
        Context contextRequireContext = entryRequestConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        D1 d1 = new D1(contextRequireContext, null, 0, 6, null);
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicket.bn();
        d1.setNickname(ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null);
        TicketInfoV7 ticketInfoV7Bn2 = ticketGroupTicket.bn();
        String strXj = ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.Xj() : null;
        TicketInfoV7 ticketInfoV7Bn3 = ticketGroupTicket.bn();
        d1.G(strXj, ticketInfoV7Bn3 != null ? ticketInfoV7Bn3.oe() : null);
        TicketInfoV7 ticketInfoV7Bn4 = ticketGroupTicket.bn();
        d1.setTicketNo(ticketInfoV7Bn4 != null ? ticketInfoV7Bn4.eh() : null);
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestAreaInfo it) {
        C1346t.f(it, "it");
        l lVar = (l) entryRequestConfirmFragment.Y().q1().e();
        R4 r4 = null;
        if ((lVar == null ? -1 : c.a[lVar.ordinal()]) == 1) {
            R4 r5 = entryRequestConfirmFragment.binding;
            if (r5 == null) {
                C1346t.w("binding");
            } else {
                r4 = r5;
            }
            TextView curtainTimeAreaText = r4.A;
            C1346t.e(curtainTimeAreaText, "curtainTimeAreaText");
            d1.j(curtainTimeAreaText, it.an());
        } else {
            R4 r6 = entryRequestConfirmFragment.binding;
            if (r6 == null) {
                C1346t.w("binding");
            } else {
                r4 = r6;
            }
            TextView areaNameText = r4.w;
            C1346t.e(areaNameText, "areaNameText");
            d1.j(areaNameText, it.an());
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestConfirmFragment entryRequestConfirmFragment, RequestStatus it) {
        EntryRequestActivity entryRequestActivity;
        C1346t.f(it, "it");
        if (it.c() != u.FULL_SCREEN) {
            return G.a;
        }
        EntryRequestActivity entryRequestActivity2 = null;
        if (it.d() == s.REQUESTING) {
            EntryRequestActivity activity = entryRequestConfirmFragment.getActivity();
            if (activity instanceof EntryRequestActivity) {
                entryRequestActivity = activity;
            }
            if (entryRequestActivity2 != null) {
                entryRequestActivity2 = entryRequestActivity;
                entryRequestActivity2.x4(entryRequestActivity2);
            }
        } else if (it.d() == s.SUCCEEDED && !C1346t.a(entryRequestConfirmFragment.Z().a0().e(), Boolean.TRUE)) {
            androidx.fragment.app.u activity2 = entryRequestConfirmFragment.getActivity();
            g gVar = activity2 instanceof g ? (g) activity2 : null;
            if (gVar != null) {
                gVar.o();
            }
        }
        entryRequestActivity2 = entryRequestActivity;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final EntryRequestConfirmFragment entryRequestConfirmFragment, q qVar) {
        C1346t.f(qVar, "<destruct>");
        v vVar = (v) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        final EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) vVar.f();
        final R7.h hVar = (R7.h) vVar.g();
        q qVar2 = (q) vVar.h();
        if (entryRequestOfferResponseV2 == null || hVar == null || qVar2 == null || zBooleanValue) {
            return G.a;
        }
        g activity = entryRequestConfirmFragment.getActivity();
        g gVar = activity instanceof g ? activity : null;
        if (gVar != null) {
            gVar.o();
        }
        p066w8.d.c(entryRequestConfirmFragment.S(), new ActionCreate[]{entryRequestConfirmFragment.R().f()}, null, null, 6, null);
        final String str = (String) qVar2.c();
        Exception exc = (Exception) qVar2.d();
        if (exc == null) {
            entryRequestConfirmFragment.x0(entryRequestOfferResponseV2, hVar, str);
        } else {
            Context contextRequireContext = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Ka.a aVar = new Ka.a() { // from class: W8.n
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.f0(this.a, entryRequestOfferResponseV2, hVar, str);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: W8.o
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.g0(this.a);
                }
            };
            L l = L.DIALOG;
            String string = entryRequestConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.r(contextRequireContext, exc, aVar, aVar2, l, string, true);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, R7.h hVar, String str) {
        entryRequestConfirmFragment.x0(entryRequestOfferResponseV2, hVar, str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(EntryRequestConfirmFragment entryRequestConfirmFragment) {
        EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) entryRequestConfirmFragment.Z().V().e();
        if (entryRequestOfferResponseV2 != null) {
            p066w8.d.c(entryRequestConfirmFragment.S(), new ActionCreate[]{entryRequestConfirmFragment.R().j(entryRequestOfferResponseV2)}, u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestConfirmFragment entryRequestConfirmFragment, String it) {
        C1346t.f(it, "it");
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) C1960z0.E(entryRequestConfirmFragment.Z().e());
        Entertainment entertainmentFn = entryRequestFacilityV2.fn();
        if (entertainmentFn == null) {
            return G.a;
        }
        w7.d dVar = w7.d.a;
        Context contextRequireContext = entryRequestConfirmFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.c(contextRequireContext, entryRequestFacilityV2.K6(), entertainmentFn.a4());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(final EntryRequestConfirmFragment entryRequestConfirmFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.C(it.getError()) || C1946s.D(it.getError()) || C1946s.B(it.getError())) {
            Context contextRequireContext = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            Throwable error = it.getError();
            Context contextRequireContext2 = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.H(contextRequireContext, null, C1946s.h(error, contextRequireContext2, false, null, 6, null), null, 8, null);
        } else if (C1946s.E(it.getError()) || C1946s.A(it.getError()) || (it.getError() instanceof IllegalEntryRequestParamsException)) {
            Context contextRequireContext3 = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext3, "requireContext(...)");
            Throwable error2 = it.getError();
            Context contextRequireContext4 = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext4, "requireContext(...)");
            K.G(contextRequireContext3, null, C1946s.h(error2, contextRequireContext4, false, Integer.valueOf(R.string.label_error_entry_request_failed), 2, null), new Ka.a() { // from class: W8.p
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.j0(this.a);
                }
            });
        } else {
            Ka.a aVar = new Ka.a() { // from class: W8.q
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.m0(this.a, it);
                }
            };
            String string = entryRequestConfirmFragment.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            Context contextRequireContext5 = entryRequestConfirmFragment.requireContext();
            C1346t.e(contextRequireContext5, "requireContext(...)");
            K.s(contextRequireContext5, it.getError(), new Ka.a() { // from class: W8.r
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.n0();
                }
            }, aVar, L.DIALOG, string, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(EntryRequestConfirmFragment entryRequestConfirmFragment) {
        entryRequestConfirmFragment.requireActivity().finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(EntryRequestConfirmFragment entryRequestConfirmFragment, B8.b bVar) {
        p066w8.d dVarS = entryRequestConfirmFragment.S();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarS, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(EntryRequestConfirmFragment entryRequestConfirmFragment, H.InitializeParams it) {
        C1346t.f(it, "it");
        p066w8.d.c(entryRequestConfirmFragment.S(), new ActionCreate[]{entryRequestConfirmFragment.R().i(it)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        R4 r4 = entryRequestConfirmFragment.binding;
        R4 r5 = null;
        if (r4 == null) {
            C1346t.w("binding");
            r4 = null;
        }
        FacilityIconView facilityIconView = r4.X;
        Entertainment entertainmentFn = it.fn();
        facilityIconView.J(entertainmentFn != null ? entertainmentFn.mh() : null, it.K6(), R.drawable.icon_showparade_02);
        R4 r6 = entryRequestConfirmFragment.binding;
        if (r6 == null) {
            C1346t.w("binding");
            r6 = null;
        }
        TextView showNameText = r6.Z;
        C1346t.e(showNameText, "showNameText");
        d1.j(showNameText, it.nn());
        l lVar = (l) entryRequestConfirmFragment.Y().q1().e();
        if ((lVar == null ? -1 : c.a[lVar.ordinal()]) == 1) {
            R4 r7 = entryRequestConfirmFragment.binding;
            if (r7 == null) {
                C1346t.w("binding");
                r7 = null;
            }
            TextView showVenueText = r7.b0;
            C1346t.e(showVenueText, "showVenueText");
            d1.j(showVenueText, it.on());
            R4 r8 = entryRequestConfirmFragment.binding;
            if (r8 == null) {
                C1346t.w("binding");
            } else {
                r5 = r8;
            }
            TextView performanceTimeText = r5.P;
            C1346t.e(performanceTimeText, "performanceTimeText");
            d1.j(performanceTimeText, entryRequestConfirmFragment.getString(R.string.label_show_performance_time_format, new Object[]{it.jn()}));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    public static final G q0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestFacilityStage stage) {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String string;
        String string2;
        C1346t.f(stage, "stage");
        Date dateGn = stage.gn();
        R4 r4 = null;
        if (dateGn != null) {
            String string3 = entryRequestConfirmFragment.getString(R.string.label_time);
            C1346t.e(string3, "getString(...)");
            strA = M.a(dateGn, string3);
        } else {
            strA = null;
        }
        Date dateCn = stage.cn();
        if (dateCn != null) {
            String string4 = entryRequestConfirmFragment.getString(R.string.label_time);
            C1346t.e(string4, "getString(...)");
            strA2 = M.a(dateCn, string4);
        } else {
            strA2 = null;
        }
        Date dateFn = stage.fn();
        if (dateFn != null) {
            String string5 = entryRequestConfirmFragment.getString(R.string.label_time);
            C1346t.e(string5, "getString(...)");
            strA3 = M.a(dateFn, string5);
        } else {
            strA3 = null;
        }
        Date dateEn = stage.en();
        if (dateEn != null) {
            String string6 = entryRequestConfirmFragment.getString(R.string.label_time);
            C1346t.e(string6, "getString(...)");
            strA4 = M.a(dateEn, string6);
        } else {
            strA4 = null;
        }
        if (strA3 == null && strA4 == null) {
            string = null;
        } else if (strA4 != null) {
            string = strA3 == null ? entryRequestConfirmFragment.getString(R.string.label_time_format_end, new Object[]{strA4}) : entryRequestConfirmFragment.getString(R.string.label_time_format_start_to_end, new Object[]{strA3, strA4});
        } else if (strA3 != null) {
            string = entryRequestConfirmFragment.getString(R.string.label_time_format_start, new Object[]{strA3});
        } else {
            string = null;
        }
        l lVar = (l) entryRequestConfirmFragment.Y().q1().e();
        if ((lVar == null ? -1 : c.a[lVar.ordinal()]) == 1) {
            R4 r5 = entryRequestConfirmFragment.binding;
            if (r5 == null) {
                C1346t.w("binding");
                r5 = null;
            }
            TextView openTimeText = r5.N;
            C1346t.e(openTimeText, "openTimeText");
            d1.j(openTimeText, strA);
            R4 r6 = entryRequestConfirmFragment.binding;
            if (r6 == null) {
                C1346t.w("binding");
                r6 = null;
            }
            TextView curtainTimeText = r6.D;
            C1346t.e(curtainTimeText, "curtainTimeText");
            d1.j(curtainTimeText, strA2);
            R4 r7 = entryRequestConfirmFragment.binding;
            if (r7 == null) {
                C1346t.w("binding");
                r7 = null;
            }
            Group showInfoGroup = r7.Y;
            C1346t.e(showInfoGroup, "showInfoGroup");
            showInfoGroup.setVisibility(0);
            R4 r8 = entryRequestConfirmFragment.binding;
            if (r8 == null) {
                C1346t.w("binding");
                r8 = null;
            }
            Group entryRequestInfoGroup = r8.F;
            C1346t.e(entryRequestInfoGroup, "entryRequestInfoGroup");
            entryRequestInfoGroup.setVisibility(8);
            R4 r10 = entryRequestConfirmFragment.binding;
            if (r10 == null) {
                C1346t.w("binding");
                r10 = null;
            }
            Group childTicketGroup = r10.y;
            C1346t.e(childTicketGroup, "childTicketGroup");
            childTicketGroup.setVisibility(entryRequestConfirmFragment.Y().f1().e() != null ? 0 : 8);
            R4 r11 = entryRequestConfirmFragment.binding;
            if (r11 == null) {
                C1346t.w("binding");
            } else {
                r4 = r11;
            }
            TextView curtainTimeReceptionTimeText = r4.B;
            C1346t.e(curtainTimeReceptionTimeText, "curtainTimeReceptionTimeText");
            d1.j(curtainTimeReceptionTimeText, string);
        } else {
            if (strA == null && strA2 == null) {
                string2 = null;
            } else if (strA2 != null) {
                string2 = strA == null ? entryRequestConfirmFragment.getString(R.string.label_time_format_end, new Object[]{strA2}) : entryRequestConfirmFragment.getString(R.string.label_time_format_start_to_end, new Object[]{strA, strA2});
            } else if (strA != null) {
                string2 = entryRequestConfirmFragment.getString(R.string.label_time_format_start, new Object[]{strA});
            } else {
                string2 = null;
            }
            R4 r12 = entryRequestConfirmFragment.binding;
            if (r12 == null) {
                C1346t.w("binding");
                r12 = null;
            }
            r12.V.setText(string2);
            R4 r13 = entryRequestConfirmFragment.binding;
            if (r13 == null) {
                C1346t.w("binding");
                r13 = null;
            }
            TextView entryRequestTimeText = r13.K;
            C1346t.e(entryRequestTimeText, "entryRequestTimeText");
            d1.j(entryRequestTimeText, string);
            R4 r14 = entryRequestConfirmFragment.binding;
            if (r14 == null) {
                C1346t.w("binding");
                r14 = null;
            }
            Group showInfoGroup2 = r14.Y;
            C1346t.e(showInfoGroup2, "showInfoGroup");
            showInfoGroup2.setVisibility(8);
            R4 r15 = entryRequestConfirmFragment.binding;
            if (r15 == null) {
                C1346t.w("binding");
                r15 = null;
            }
            Group entryRequestInfoGroup2 = r15.F;
            C1346t.e(entryRequestInfoGroup2, "entryRequestInfoGroup");
            entryRequestInfoGroup2.setVisibility(0);
            R4 r16 = entryRequestConfirmFragment.binding;
            if (r16 == null) {
                C1346t.w("binding");
            } else {
                r4 = r16;
            }
            Group childTicketGroup2 = r4.y;
            C1346t.e(childTicketGroup2, "childTicketGroup");
            childTicketGroup2.setVisibility(8);
        }
        return G.a;
    }

    private final void r0() {
        final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: W8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.s0(this.a, (L8.Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: W8.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.u0(yB, (String) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: W8.u
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestConfirmFragment.v0(yB);
            }
        });
        getChildFragmentManager().r().e(yB, (String) null).j();
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(EntryRequestConfirmFragment entryRequestConfirmFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(entryRequestConfirmFragment.getString(R.string.label_entry_lose_dialog_title));
        String strQn = ((EntryRequestFacilityV2) C1960z0.E(entryRequestConfirmFragment.Z().e())).qn();
        if (strQn == null) {
            strQn = "";
        }
        build.f(strQn);
        String string = entryRequestConfirmFragment.getString(R.string.label_entry_lose_dialog_button);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        build.c(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(Y y, String it) {
        C1346t.f(it, "it");
        y.requireActivity().finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(Y y) {
        y.requireActivity().finish();
        return G.a;
    }

    private final void x0(EntryRequestOfferResponseV2 entryRequestResponse, R7.h winningEntryRequest, String entitlementId) {
        p066w8.d.c(S(), new ActionCreate[]{X().I(winningEntryRequest)}, null, null, 6, null);
        if (entitlementId != null) {
            p066w8.d.c(S(), new ActionCreate[]{X().y(entitlementId)}, null, null, 6, null);
        }
        if (W0.b(entryRequestResponse) == R7.g.c) {
            C0(entryRequestResponse, entitlementId, winningEntryRequest);
        } else {
            r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0() {
        if (this.entryStartfLoadingTimerSubscription != null) {
            return;
        }
        p066w8.d.c(S(), new ActionCreate[]{R().l(true)}, null, null, 6, null);
        Tb.c<R> cVarF = Tb.c.y(4000L, TimeUnit.MILLISECONDS).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: W8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.A0(this.a, (Long) obj);
            }
        };
        this.entryStartfLoadingTimerSubscription = cVarF.v(new Xb.b() { // from class: W8.v
            @Override // Xb.b
            public final void a(Object obj) {
                EntryRequestConfirmFragment.B0(lVar, obj);
            }
        });
    }

    public final H R() {
        H h = this.actionCreator;
        if (h != null) {
            return h;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.d S() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U V() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final P X() {
        P p = this.sharedActionCreator;
        if (p != null) {
            return p;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final EntryRequestScreenStore Y() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final EntryRequestConfirmScreenStore Z() {
        EntryRequestConfirmScreenStore entryRequestConfirmScreenStore = this.store;
        if (entryRequestConfirmScreenStore != null) {
            return entryRequestConfirmScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        H.InitializeParams initializeParamsA = H.InitializeParams.INSTANCE.a();
        LiveData<List<String>> liveDataL1 = Y().l1();
        LiveData<Long> liveDataS1 = Y().s1();
        LiveData<String> liveDataU1 = Y().u1();
        LiveData<String> liveDataN1 = Y().n1();
        r rVar = new r();
        rVar.p(initializeParamsA);
        Iterator it = C1321q.n(liveDataL1, liveDataS1, liveDataU1, liveDataN1).iterator();
        while (it.hasNext()) {
            rVar.q((LiveData) it.next(), new C1960z0.d(new d(rVar, liveDataL1, liveDataS1, liveDataU1, liveDataN1)));
        }
        LiveData liveDataA = androidx.lifecycle.H.a(rVar);
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner, new Ka.l() { // from class: W8.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.o0(this.a, (p070x8.H.InitializeParams) obj);
            }
        });
        LiveData<EntryRequestFacilityV2> liveDataE = Z().e();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataE, viewLifecycleOwner2, new Ka.l() { // from class: W8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.p0(this.a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<EntryRequestFacilityStage> liveDataZ = Z().Z();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataZ, viewLifecycleOwner3, new Ka.l() { // from class: W8.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.q0(this.a, (EntryRequestFacilityStage) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataW = Z().W();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW, viewLifecycleOwner4, new Ka.l() { // from class: W8.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.a0(this.a, (List) obj);
            }
        });
        LiveData<EntryRequestAreaInfo> liveDataY = Z().Y();
        m viewLifecycleOwner5 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner5, new Ka.l() { // from class: W8.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.c0(this.a, (EntryRequestAreaInfo) obj);
            }
        });
        LiveData<RequestStatus> liveDataF = Y().f();
        m viewLifecycleOwner6 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataF, viewLifecycleOwner6, new Ka.l() { // from class: W8.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.d0(this.a, (RequestStatus) obj);
            }
        });
        LiveData liveDataJ = C1960z0.j(C1960z0.k(Z().V(), Z().b0(), Z().U()), Z().a0());
        m viewLifecycleOwner7 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataJ, viewLifecycleOwner7, new Ka.l() { // from class: W8.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.e0(this.a, (p079za.q) obj);
            }
        });
        LiveData<String> liveDataX = Z().X();
        m viewLifecycleOwner8 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataX, viewLifecycleOwner8, new Ka.l() { // from class: W8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.h0(this.a, (String) obj);
            }
        });
        LiveData<B8.b> liveDataA2 = Z().a();
        m viewLifecycleOwner9 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA2, viewLifecycleOwner9, new Ka.l() { // from class: W8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.i0(this.a, (B8.b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        b bVar = context instanceof b ? (b) context : null;
        this.listener = bVar;
        if (bVar != null) {
            return;
        }
        throw new ClassCastException(context + " must implement OnFastPassTypeSelectedListener");
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        ViewDataBinding viewDataBindingD = R4.D(inflater);
        this.binding = viewDataBindingD;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        View viewO = viewDataBindingD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        D0();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        R4 r4 = this.binding;
        if (r4 == null) {
            C1346t.w("binding");
            r4 = null;
        }
        r4.M.e();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        R4 r4 = this.binding;
        if (r4 == null) {
            C1346t.w("binding");
            r4 = null;
        }
        r4.M.h();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        R4 r4 = this.binding;
        R4 r5 = null;
        if (r4 == null) {
            C1346t.w("binding");
            r4 = null;
        }
        OlcToolbar toolbar = r4.d0;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        R4 r6 = this.binding;
        if (r6 == null) {
            C1346t.w("binding");
        } else {
            r5 = r6;
        }
        TextView entryRequestStartText = r5.J;
        C1346t.e(entryRequestStartText, "entryRequestStartText");
        entryRequestStartText.setOnClickListener(new f(entryRequestStartText, this));
        V().w1("EntryRequest_Confirmation");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.p0);
    }
}
