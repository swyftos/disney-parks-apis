package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import K8.Z;
import Ka.l;
import L7.EnumC1451l;
import O7.WinningEntryRequest;
import Tb.h;
import V8.D1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.ActivityC2321u;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.r;
import io.realm.W;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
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
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import p128j9.g;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.P4;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.H;
import p296w8.P;
import p311xa.A0;
import p311xa.C5738p0;
import p311xa.C5742s;
import p311xa.Y0;
import p311xa.f1;
import p311xa.s1;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 e2\u00020\u0001:\u0002*fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0003R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006g"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;", "entryRequestResponse", "LO7/h;", "winningEntryRequest", "", "entitlementId", "Lza/G;", "x0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;LO7/h;Ljava/lang/String;)V", "entryRequestOfferResponse", "matchedEntitlementId", "B0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2;Ljava/lang/String;LO7/h;)V", "s0", "y0", "C0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onPause", "Lt7/P4;", "b", "Lt7/P4;", "binding", "Lv8/d;", "c", "Lv8/d;", "R", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "W", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;)V", "sharedStore", "Lw8/P;", "e", "Lw8/P;", "V", "()Lw8/P;", "setSharedActionCreator", "(Lw8/P;)V", "sharedActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "Y", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;)V", "store", "Lw8/H;", "g", "Lw8/H;", "Q", "()Lw8/H;", "setActionCreator", "(Lw8/H;)V", "actionCreator", "Ls7/U;", "h", "Ls7/U;", "T", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "LTb/h;", "i", "LTb/h;", "entryStartfLoadingTimerSubscription", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "j", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "listener", "k", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EntryRequestConfirmFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private P4 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public P sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EntryRequestConfirmScreenStore store;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H actionCreator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private h entryStartfLoadingTimerSubscription;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment$b;", "", "Landroid/content/Intent;", "resultIntent", "", "matchedEntitlementId", "winningEntryGroupId", "Lza/G;", "G0", "(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void G0(Intent resultIntent, String matchedEntitlementId, String winningEntryGroupId);
    }

    /* JADX INFO: compiled from: EntryRequestConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43833a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f43833a = iArr;
        }
    }

    /* JADX INFO: compiled from: LiveDataExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f43834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LiveData f43835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LiveData f43836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LiveData f43837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ LiveData f43838e;

        public d(r rVar, LiveData liveData, LiveData liveData2, LiveData liveData3, LiveData liveData4) {
            this.f43834a = rVar;
            this.f43835b = liveData;
            this.f43836c = liveData2;
            this.f43837d = liveData3;
            this.f43838e = liveData4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object obj) {
            T tE = this.f43834a.e();
            Object objE = this.f43835b.e();
            Object objE2 = this.f43836c.e();
            Object objE3 = this.f43837d.e();
            Object objE4 = this.f43838e.e();
            if (tE == 0 || objE == null || objE2 == null || objE3 == null || objE4 == null) {
                return;
            }
            long jLongValue = ((Number) objE2).longValue();
            List list = (List) objE;
            this.f43834a.p(new H.InitializeParams(list, jLongValue, (String) objE3, (String) objE4));
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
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
            O1.d.a(EntryRequestConfirmFragment.this).R();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EntryRequestConfirmFragment f43841b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43842a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f43843b;

            public a(View view, f fVar) {
                this.f43842a = view;
                this.f43843b = fVar;
            }

            public final void a(Long l10) {
                this.f43842a.setOnClickListener(this.f43843b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, EntryRequestConfirmFragment entryRequestConfirmFragment) {
            this.f43840a = view;
            this.f43841b = entryRequestConfirmFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43840a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43840a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43840a, this)));
            List<? extends TicketGroupTicketV3> list = (List) A0.E(this.f43841b.Y().W());
            EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) A0.E(this.f43841b.Y().e());
            EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) A0.E(this.f43841b.Y().Z());
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) A0.E(this.f43841b.Y().Y());
            Integer numE = this.f43841b.W().f1().e();
            EnumC1451l enumC1451lE = this.f43841b.W().q1().e();
            this.f43841b.y0();
            p283v8.d.c(this.f43841b.R(), new ActionCreate[]{this.f43841b.Q().k(list, entryRequestFacilityV2, entryRequestFacilityStage, entryRequestAreaInfo, numE, enumC1451lE)}, v.FULL_SCREEN, null, 4, null);
            U.x1(this.f43841b.T(), "EntryRequest_Start", null, 2, null);
            this.f43841b.T().b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void B0(EntryRequestOfferResponseV2 entryRequestOfferResponse, String matchedEntitlementId, WinningEntryRequest winningEntryRequest) {
        WinningEntryRequest winningEntryRequest2;
        Intent intentA;
        String strFn;
        W<RealmString> wFn;
        RealmString realmString;
        if (matchedEntitlementId != null) {
            FastPassDetailActivity.Companion aVar = FastPassDetailActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            EntryRequestOfferFastPass entryRequestOfferFastPassGn = entryRequestOfferResponse.Gn();
            if (entryRequestOfferFastPassGn == null || (wFn = entryRequestOfferFastPassGn.Fn()) == null || (realmString = (RealmString) C4423q.n0(wFn)) == null || (strFn = realmString.Fn()) == null) {
                strFn = "";
            }
            intentA = aVar.a(contextRequireContext, strFn, true, n.e.f51692b);
            winningEntryRequest2 = winningEntryRequest;
        } else {
            WinningEntryRequestDetailActivity.Companion aVar2 = WinningEntryRequestDetailActivity.INSTANCE;
            Context contextRequireContext2 = requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            winningEntryRequest2 = winningEntryRequest;
            intentA = aVar2.a(contextRequireContext2, winningEntryRequest2, true, true, n.e.f51692b);
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.G0(intentA, matchedEntitlementId, winningEntryRequest2.getEntryGroupId());
        }
    }

    private final void C0() {
        h hVar = this.entryStartfLoadingTimerSubscription;
        if (hVar != null) {
            hVar.d();
        }
        this.entryStartfLoadingTimerSubscription = null;
        p283v8.d.c(R(), new ActionCreate[]{Q().f()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(final EntryRequestConfirmFragment entryRequestConfirmFragment, List it) {
        String string;
        C4448t.f(it, "it");
        EnumC1451l enumC1451lE = entryRequestConfirmFragment.W().q1().e();
        EntryRequestFacilityV2 entryRequestFacilityV2E = entryRequestConfirmFragment.W().p1().e();
        Integer numE = entryRequestConfirmFragment.W().f1().e();
        int iIntValue = numE != null ? numE.intValue() : 0;
        int size = it.size() + iIntValue;
        int size2 = it.size();
        P4 p10 = null;
        if (enumC1451lE == EnumC1451l.ENTERTAINMENT) {
            string = entryRequestFacilityV2E != null ? entryRequestFacilityV2E.Gn() : null;
        } else {
            string = entryRequestConfirmFragment.getString(R$string.label_entry_confirm_person_num_title);
        }
        P4 p11 = entryRequestConfirmFragment.binding;
        if (p11 == null) {
            C4448t.w("binding");
            p11 = null;
        }
        p11.f52659T.setText(string);
        P4 p12 = entryRequestConfirmFragment.binding;
        if (p12 == null) {
            C4448t.w("binding");
            p12 = null;
        }
        p12.f52658S.setText(String.valueOf(size));
        P4 p13 = entryRequestConfirmFragment.binding;
        if (p13 == null) {
            C4448t.w("binding");
            p13 = null;
        }
        p13.f52660U.setText(entryRequestConfirmFragment.getString(R$string.label_person_num_split_format, entryRequestFacilityV2E != null ? entryRequestFacilityV2E.Hn() : null, Integer.valueOf(size2)));
        P4 p14 = entryRequestConfirmFragment.binding;
        if (p14 == null) {
            C4448t.w("binding");
            p14 = null;
        }
        p14.f52680x.setText(entryRequestConfirmFragment.getString(R$string.label_person_num_split_format, entryRequestFacilityV2E != null ? entryRequestFacilityV2E.In() : null, Integer.valueOf(iIntValue)));
        P4 p15 = entryRequestConfirmFragment.binding;
        if (p15 == null) {
            C4448t.w("binding");
            p15 = null;
        }
        p15.f52670e0.removeAllViews();
        P4 p16 = entryRequestConfirmFragment.binding;
        if (p16 == null) {
            C4448t.w("binding");
        } else {
            p10 = p16;
        }
        LinearLayout useTicketsContainer = p10.f52670e0;
        C4448t.e(useTicketsContainer, "useTicketsContainer");
        C5738p0.A(it, useTicketsContainer, new l() { // from class: V8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.b0(this.f12317a, (TicketGroupTicketV3) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 b0(EntryRequestConfirmFragment entryRequestConfirmFragment, TicketGroupTicketV3 ticketGroupTicket) {
        C4448t.f(ticketGroupTicket, "ticketGroupTicket");
        Context contextRequireContext = entryRequestConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        D1 d10 = new D1(contextRequireContext, null, 0, 6, null);
        TicketInfoV7 ticketInfoV7Hn = ticketGroupTicket.Hn();
        d10.setNickname(ticketInfoV7Hn != null ? ticketInfoV7Hn.ej() : null);
        TicketInfoV7 ticketInfoV7Hn2 = ticketGroupTicket.Hn();
        String strXk = ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.xk() : null;
        TicketInfoV7 ticketInfoV7Hn3 = ticketGroupTicket.Hn();
        d10.H(strXk, ticketInfoV7Hn3 != null ? ticketInfoV7Hn3.De() : null);
        TicketInfoV7 ticketInfoV7Hn4 = ticketGroupTicket.Hn();
        d10.setTicketNo(ticketInfoV7Hn4 != null ? ticketInfoV7Hn4.zh() : null);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestAreaInfo it) {
        C4448t.f(it, "it");
        EnumC1451l enumC1451lE = entryRequestConfirmFragment.W().q1().e();
        P4 p10 = null;
        if ((enumC1451lE == null ? -1 : c.f43833a[enumC1451lE.ordinal()]) == 1) {
            P4 p11 = entryRequestConfirmFragment.binding;
            if (p11 == null) {
                C4448t.w("binding");
            } else {
                p10 = p11;
            }
            TextView curtainTimeAreaText = p10.f52640A;
            C4448t.e(curtainTimeAreaText, "curtainTimeAreaText");
            f1.j(curtainTimeAreaText, it.Gn());
        } else {
            P4 p12 = entryRequestConfirmFragment.binding;
            if (p12 == null) {
                C4448t.w("binding");
            } else {
                p10 = p12;
            }
            TextView areaNameText = p10.f52679w;
            C4448t.e(areaNameText, "areaNameText");
            f1.j(areaNameText, it.Gn());
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(EntryRequestConfirmFragment entryRequestConfirmFragment, RequestStatus it) {
        EntryRequestActivity entryRequestActivity;
        C4448t.f(it, "it");
        if (it.c() != v.FULL_SCREEN) {
            return G.f62060a;
        }
        EntryRequestActivity entryRequestActivity2 = null;
        if (it.d() == t.REQUESTING) {
            ActivityC2321u activity = entryRequestConfirmFragment.getActivity();
            if (activity instanceof EntryRequestActivity) {
                entryRequestActivity = (EntryRequestActivity) activity;
            }
            if (entryRequestActivity2 != null) {
                entryRequestActivity2 = entryRequestActivity;
                entryRequestActivity2.v4(entryRequestActivity2);
            }
        } else if (it.d() == t.SUCCEEDED && !C4448t.a(entryRequestConfirmFragment.Y().a0().e(), Boolean.TRUE)) {
            LayoutInflater.Factory activity2 = entryRequestConfirmFragment.getActivity();
            g gVar = activity2 instanceof g ? (g) activity2 : null;
            if (gVar != null) {
                gVar.q();
            }
        }
        entryRequestActivity2 = entryRequestActivity;
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(final EntryRequestConfirmFragment entryRequestConfirmFragment, q qVar) {
        C4448t.f(qVar, "<destruct>");
        p337za.v vVar = (p337za.v) qVar.a();
        boolean zBooleanValue = ((Boolean) qVar.b()).booleanValue();
        final EntryRequestOfferResponseV2 entryRequestOfferResponseV2 = (EntryRequestOfferResponseV2) vVar.f();
        final WinningEntryRequest winningEntryRequest = (WinningEntryRequest) vVar.g();
        q qVar2 = (q) vVar.h();
        if (entryRequestOfferResponseV2 == null || winningEntryRequest == null || qVar2 == null || zBooleanValue) {
            return G.f62060a;
        }
        LayoutInflater.Factory activity = entryRequestConfirmFragment.getActivity();
        g gVar = activity instanceof g ? (g) activity : null;
        if (gVar != null) {
            gVar.q();
        }
        p283v8.d.c(entryRequestConfirmFragment.R(), new ActionCreate[]{entryRequestConfirmFragment.Q().f()}, null, null, 6, null);
        final String str = (String) qVar2.c();
        Exception exc = (Exception) qVar2.d();
        if (exc == null) {
            entryRequestConfirmFragment.x0(entryRequestOfferResponseV2, winningEntryRequest, str);
        } else {
            Context contextRequireContext = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            Ka.a aVar = new Ka.a() { // from class: V8.n
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.f0(this.f12320a, entryRequestOfferResponseV2, winningEntryRequest, str);
                }
            };
            Ka.a aVar2 = new Ka.a() { // from class: V8.o
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.g0(this.f12326a);
                }
            };
            N n10 = N.DIALOG;
            String string = entryRequestConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.r(contextRequireContext, exc, aVar, aVar2, n10, string, true);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestOfferResponseV2 entryRequestOfferResponseV2, WinningEntryRequest winningEntryRequest, String str) {
        entryRequestConfirmFragment.x0(entryRequestOfferResponseV2, winningEntryRequest, str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(EntryRequestConfirmFragment entryRequestConfirmFragment) {
        EntryRequestOfferResponseV2 entryRequestOfferResponseV2E = entryRequestConfirmFragment.Y().V().e();
        if (entryRequestOfferResponseV2E != null) {
            p283v8.d.c(entryRequestConfirmFragment.R(), new ActionCreate[]{entryRequestConfirmFragment.Q().j(entryRequestOfferResponseV2E)}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(EntryRequestConfirmFragment entryRequestConfirmFragment, String it) {
        C4448t.f(it, "it");
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) A0.E(entryRequestConfirmFragment.Y().e());
        Entertainment entertainmentLn = entryRequestFacilityV2.Ln();
        if (entertainmentLn == null) {
            return G.f62060a;
        }
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = entryRequestConfirmFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.c(contextRequireContext, entryRequestFacilityV2.K6(), entertainmentLn.a4());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(final EntryRequestConfirmFragment entryRequestConfirmFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.B(it.getError()) || C5742s.C(it.getError()) || C5742s.A(it.getError())) {
            Context contextRequireContext = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            Throwable error = it.getError();
            Context contextRequireContext2 = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.H(contextRequireContext, null, C5742s.h(error, contextRequireContext2, false, null, 6, null), null, 8, null);
        } else if (C5742s.D(it.getError()) || C5742s.z(it.getError()) || (it.getError() instanceof IllegalEntryRequestParamsException)) {
            Context contextRequireContext3 = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext3, "requireContext(...)");
            Throwable error2 = it.getError();
            Context contextRequireContext4 = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext4, "requireContext(...)");
            M.G(contextRequireContext3, null, C5742s.h(error2, contextRequireContext4, false, Integer.valueOf(R$string.label_error_entry_request_failed), 2, null), new Ka.a() { // from class: V8.p
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.l0(this.f12330a);
                }
            });
        } else {
            Ka.a aVar = new Ka.a() { // from class: V8.q
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.m0(this.f12333a, it);
                }
            };
            String string = entryRequestConfirmFragment.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            Context contextRequireContext5 = entryRequestConfirmFragment.requireContext();
            C4448t.e(contextRequireContext5, "requireContext(...)");
            M.s(contextRequireContext5, it.getError(), new Ka.a() { // from class: V8.r
                @Override // Ka.a
                public final Object invoke() {
                    return EntryRequestConfirmFragment.n0();
                }
            }, aVar, N.DIALOG, string, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(EntryRequestConfirmFragment entryRequestConfirmFragment) {
        entryRequestConfirmFragment.requireActivity().finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(EntryRequestConfirmFragment entryRequestConfirmFragment, A8.b bVar) {
        p283v8.d dVarR = entryRequestConfirmFragment.R();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarR, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(EntryRequestConfirmFragment entryRequestConfirmFragment, H.InitializeParams it) {
        C4448t.f(it, "it");
        p283v8.d.c(entryRequestConfirmFragment.R(), new ActionCreate[]{entryRequestConfirmFragment.Q().i(it)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestFacilityV2 it) {
        C4448t.f(it, "it");
        P4 p10 = entryRequestConfirmFragment.binding;
        P4 p11 = null;
        if (p10 == null) {
            C4448t.w("binding");
            p10 = null;
        }
        FacilityIconView facilityIconView = p10.f52663X;
        Entertainment entertainmentLn = it.Ln();
        facilityIconView.K(entertainmentLn != null ? entertainmentLn.Hh() : null, it.K6(), R$drawable.icon_showparade_02);
        P4 p12 = entryRequestConfirmFragment.binding;
        if (p12 == null) {
            C4448t.w("binding");
            p12 = null;
        }
        TextView showNameText = p12.f52665Z;
        C4448t.e(showNameText, "showNameText");
        f1.j(showNameText, it.Tn());
        EnumC1451l enumC1451lE = entryRequestConfirmFragment.W().q1().e();
        if ((enumC1451lE == null ? -1 : c.f43833a[enumC1451lE.ordinal()]) == 1) {
            P4 p13 = entryRequestConfirmFragment.binding;
            if (p13 == null) {
                C4448t.w("binding");
                p13 = null;
            }
            TextView showVenueText = p13.f52667b0;
            C4448t.e(showVenueText, "showVenueText");
            f1.j(showVenueText, it.Un());
            P4 p14 = entryRequestConfirmFragment.binding;
            if (p14 == null) {
                C4448t.w("binding");
            } else {
                p11 = p14;
            }
            TextView performanceTimeText = p11.f52655P;
            C4448t.e(performanceTimeText, "performanceTimeText");
            f1.j(performanceTimeText, entryRequestConfirmFragment.getString(R$string.label_show_performance_time_format, it.Pn()));
        }
        return G.f62060a;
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
        C4448t.f(stage, "stage");
        Date dateMn = stage.Mn();
        P4 p10 = null;
        if (dateMn != null) {
            String string3 = entryRequestConfirmFragment.getString(R$string.label_time);
            C4448t.e(string3, "getString(...)");
            strA = O.a(dateMn, string3);
        } else {
            strA = null;
        }
        Date dateIn = stage.In();
        if (dateIn != null) {
            String string4 = entryRequestConfirmFragment.getString(R$string.label_time);
            C4448t.e(string4, "getString(...)");
            strA2 = O.a(dateIn, string4);
        } else {
            strA2 = null;
        }
        Date dateLn = stage.Ln();
        if (dateLn != null) {
            String string5 = entryRequestConfirmFragment.getString(R$string.label_time);
            C4448t.e(string5, "getString(...)");
            strA3 = O.a(dateLn, string5);
        } else {
            strA3 = null;
        }
        Date dateKn = stage.Kn();
        if (dateKn != null) {
            String string6 = entryRequestConfirmFragment.getString(R$string.label_time);
            C4448t.e(string6, "getString(...)");
            strA4 = O.a(dateKn, string6);
        } else {
            strA4 = null;
        }
        if (strA3 == null && strA4 == null) {
            string = null;
        } else if (strA4 != null) {
            string = strA3 == null ? entryRequestConfirmFragment.getString(R$string.label_time_format_end, strA4) : entryRequestConfirmFragment.getString(R$string.label_time_format_start_to_end, strA3, strA4);
        } else if (strA3 != null) {
            string = entryRequestConfirmFragment.getString(R$string.label_time_format_start, strA3);
        } else {
            string = null;
        }
        EnumC1451l enumC1451lE = entryRequestConfirmFragment.W().q1().e();
        if ((enumC1451lE == null ? -1 : c.f43833a[enumC1451lE.ordinal()]) == 1) {
            P4 p11 = entryRequestConfirmFragment.binding;
            if (p11 == null) {
                C4448t.w("binding");
                p11 = null;
            }
            TextView openTimeText = p11.f52653N;
            C4448t.e(openTimeText, "openTimeText");
            f1.j(openTimeText, strA);
            P4 p12 = entryRequestConfirmFragment.binding;
            if (p12 == null) {
                C4448t.w("binding");
                p12 = null;
            }
            TextView curtainTimeText = p12.f52643D;
            C4448t.e(curtainTimeText, "curtainTimeText");
            f1.j(curtainTimeText, strA2);
            P4 p13 = entryRequestConfirmFragment.binding;
            if (p13 == null) {
                C4448t.w("binding");
                p13 = null;
            }
            Group showInfoGroup = p13.f52664Y;
            C4448t.e(showInfoGroup, "showInfoGroup");
            showInfoGroup.setVisibility(0);
            P4 p14 = entryRequestConfirmFragment.binding;
            if (p14 == null) {
                C4448t.w("binding");
                p14 = null;
            }
            Group entryRequestInfoGroup = p14.f52645F;
            C4448t.e(entryRequestInfoGroup, "entryRequestInfoGroup");
            entryRequestInfoGroup.setVisibility(8);
            P4 p15 = entryRequestConfirmFragment.binding;
            if (p15 == null) {
                C4448t.w("binding");
                p15 = null;
            }
            Group childTicketGroup = p15.f52681y;
            C4448t.e(childTicketGroup, "childTicketGroup");
            childTicketGroup.setVisibility(entryRequestConfirmFragment.W().f1().e() != null ? 0 : 8);
            P4 p16 = entryRequestConfirmFragment.binding;
            if (p16 == null) {
                C4448t.w("binding");
            } else {
                p10 = p16;
            }
            TextView curtainTimeReceptionTimeText = p10.f52641B;
            C4448t.e(curtainTimeReceptionTimeText, "curtainTimeReceptionTimeText");
            f1.j(curtainTimeReceptionTimeText, string);
        } else {
            if (strA == null && strA2 == null) {
                string2 = null;
            } else if (strA2 != null) {
                string2 = strA == null ? entryRequestConfirmFragment.getString(R$string.label_time_format_end, strA2) : entryRequestConfirmFragment.getString(R$string.label_time_format_start_to_end, strA, strA2);
            } else if (strA != null) {
                string2 = entryRequestConfirmFragment.getString(R$string.label_time_format_start, strA);
            } else {
                string2 = null;
            }
            P4 p17 = entryRequestConfirmFragment.binding;
            if (p17 == null) {
                C4448t.w("binding");
                p17 = null;
            }
            p17.f52661V.setText(string2);
            P4 p18 = entryRequestConfirmFragment.binding;
            if (p18 == null) {
                C4448t.w("binding");
                p18 = null;
            }
            TextView entryRequestTimeText = p18.f52650K;
            C4448t.e(entryRequestTimeText, "entryRequestTimeText");
            f1.j(entryRequestTimeText, string);
            P4 p19 = entryRequestConfirmFragment.binding;
            if (p19 == null) {
                C4448t.w("binding");
                p19 = null;
            }
            Group showInfoGroup2 = p19.f52664Y;
            C4448t.e(showInfoGroup2, "showInfoGroup");
            showInfoGroup2.setVisibility(8);
            P4 p20 = entryRequestConfirmFragment.binding;
            if (p20 == null) {
                C4448t.w("binding");
                p20 = null;
            }
            Group entryRequestInfoGroup2 = p20.f52645F;
            C4448t.e(entryRequestInfoGroup2, "entryRequestInfoGroup");
            entryRequestInfoGroup2.setVisibility(0);
            P4 p21 = entryRequestConfirmFragment.binding;
            if (p21 == null) {
                C4448t.w("binding");
            } else {
                p10 = p21;
            }
            Group childTicketGroup2 = p10.f52681y;
            C4448t.e(childTicketGroup2, "childTicketGroup");
            childTicketGroup2.setVisibility(8);
        }
        return G.f62060a;
    }

    private final void s0() {
        final Z zB = Z.INSTANCE.b(new l() { // from class: V8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.t0(this.f12339a, (K8.Z.a) obj);
            }
        });
        zB.p(new l() { // from class: V8.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.u0(zB, (String) obj);
            }
        });
        zB.f0(new Ka.a() { // from class: V8.u
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestConfirmFragment.w0(zB);
            }
        });
        getChildFragmentManager().r().e(zB, null).j();
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_SHOW_LOSE_TIPS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(EntryRequestConfirmFragment entryRequestConfirmFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        build.i(entryRequestConfirmFragment.getString(R$string.label_entry_lose_dialog_title));
        String strWn = ((EntryRequestFacilityV2) A0.E(entryRequestConfirmFragment.Y().e())).Wn();
        if (strWn == null) {
            strWn = "";
        }
        build.f(strWn);
        String string = entryRequestConfirmFragment.getString(R$string.label_entry_lose_dialog_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        build.c(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(Z z10, String it) {
        C4448t.f(it, "it");
        z10.requireActivity().finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(Z z10) {
        z10.requireActivity().finish();
        return G.f62060a;
    }

    private final void x0(EntryRequestOfferResponseV2 entryRequestResponse, WinningEntryRequest winningEntryRequest, String entitlementId) {
        p283v8.d.c(R(), new ActionCreate[]{V().J(winningEntryRequest)}, null, null, 6, null);
        if (entitlementId != null) {
            p283v8.d.c(R(), new ActionCreate[]{V().z(entitlementId)}, null, null, 6, null);
        }
        if (Y0.b(entryRequestResponse) == O7.g.WIN) {
            B0(entryRequestResponse, entitlementId, winningEntryRequest);
        } else {
            s0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0() {
        if (this.entryStartfLoadingTimerSubscription != null) {
            return;
        }
        p283v8.d.c(R(), new ActionCreate[]{Q().l(true)}, null, null, 6, null);
        Tb.c<R> cVarF = Tb.c.y(4000L, TimeUnit.MILLISECONDS).f(new E0());
        final l lVar = new l() { // from class: V8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.z0(this.f12311a, (Long) obj);
            }
        };
        this.entryStartfLoadingTimerSubscription = cVarF.v(new Xb.b() { // from class: V8.v
            @Override // Xb.b
            public final void a(Object obj) {
                EntryRequestConfirmFragment.A0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(EntryRequestConfirmFragment entryRequestConfirmFragment, Long l10) {
        p283v8.d.c(entryRequestConfirmFragment.R(), new ActionCreate[]{entryRequestConfirmFragment.Q().l(false)}, null, null, 6, null);
        return G.f62060a;
    }

    public final H Q() {
        H h10 = this.actionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.d R() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U T() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final P V() {
        P p10 = this.sharedActionCreator;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final EntryRequestScreenStore W() {
        EntryRequestScreenStore entryRequestScreenStore = this.sharedStore;
        if (entryRequestScreenStore != null) {
            return entryRequestScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final EntryRequestConfirmScreenStore Y() {
        EntryRequestConfirmScreenStore entryRequestConfirmScreenStore = this.store;
        if (entryRequestConfirmScreenStore != null) {
            return entryRequestConfirmScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        H.InitializeParams bVarA = H.InitializeParams.INSTANCE.a();
        LiveData<List<String>> liveDataL1 = W().l1();
        LiveData<Long> liveDataS1 = W().s1();
        LiveData<String> liveDataU1 = W().u1();
        LiveData<String> liveDataN1 = W().n1();
        r rVar = new r();
        rVar.p(bVarA);
        Iterator it = C4423q.n(liveDataL1, liveDataS1, liveDataU1, liveDataN1).iterator();
        while (it.hasNext()) {
            rVar.q((LiveData) it.next(), new A0.d(new d(rVar, liveDataL1, liveDataS1, liveDataU1, liveDataN1)));
        }
        LiveData liveDataA = androidx.p013lifecycle.H.a(rVar);
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner, new l() { // from class: V8.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.o0(this.f12351a, (p296w8.H.InitializeParams) obj);
            }
        });
        LiveData<EntryRequestFacilityV2> liveDataE = Y().e();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataE, viewLifecycleOwner2, new l() { // from class: V8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.p0(this.f12353a, (EntryRequestFacilityV2) obj);
            }
        });
        LiveData<EntryRequestFacilityStage> liveDataZ = Y().Z();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataZ, viewLifecycleOwner3, new l() { // from class: V8.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.q0(this.f12356a, (EntryRequestFacilityStage) obj);
            }
        });
        LiveData<List<TicketGroupTicketV3>> liveDataW = Y().W();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataW, viewLifecycleOwner4, new l() { // from class: V8.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.Z(this.f12358a, (List) obj);
            }
        });
        LiveData<EntryRequestAreaInfo> liveDataY = Y().Y();
        InterfaceC2340m viewLifecycleOwner5 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner5, new l() { // from class: V8.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.c0(this.f12200a, (EntryRequestAreaInfo) obj);
            }
        });
        LiveData<RequestStatus> liveDataF = W().f();
        InterfaceC2340m viewLifecycleOwner6 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        A0.z(liveDataF, viewLifecycleOwner6, new l() { // from class: V8.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.d0(this.f12206a, (RequestStatus) obj);
            }
        });
        LiveData liveDataJ = A0.j(A0.k(Y().V(), Y().b0(), Y().U()), Y().a0());
        InterfaceC2340m viewLifecycleOwner7 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        A0.z(liveDataJ, viewLifecycleOwner7, new l() { // from class: V8.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.e0(this.f12207a, (p337za.q) obj);
            }
        });
        LiveData<String> liveDataX = Y().X();
        InterfaceC2340m viewLifecycleOwner8 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        A0.z(liveDataX, viewLifecycleOwner8, new l() { // from class: V8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.h0(this.f12211a, (String) obj);
            }
        });
        LiveData<A8.b> liveDataA2 = Y().a();
        InterfaceC2340m viewLifecycleOwner9 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner9, "getViewLifecycleOwner(...)");
        A0.z(liveDataA2, viewLifecycleOwner9, new l() { // from class: V8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestConfirmFragment.i0(this.f12314a, (A8.b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008a7.b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        b bVar = context instanceof b ? (b) context : null;
        this.listener = bVar;
        if (bVar != null) {
            return;
        }
        throw new ClassCastException(context + " must implement OnFastPassTypeSelectedListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        P4 p4D = P4.D(inflater);
        this.binding = p4D;
        if (p4D == null) {
            C4448t.w("binding");
            p4D = null;
        }
        View viewO = p4D.o();
        C4448t.e(viewO, "getRoot(...)");
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        P4 p10 = this.binding;
        if (p10 == null) {
            C4448t.w("binding");
            p10 = null;
        }
        p10.f52652M.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        P4 p10 = this.binding;
        if (p10 == null) {
            C4448t.w("binding");
            p10 = null;
        }
        p10.f52652M.h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        P4 p10 = this.binding;
        if (p10 == null) {
            C4448t.w("binding");
            p10 = null;
        }
        OlcToolbar toolbar = p10.f52669d0;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new e());
        P4 p11 = this.binding;
        if (p11 == null) {
            C4448t.w("binding");
            p11 = null;
        }
        TextView entryRequestStartText = p11.f52649J;
        C4448t.e(entryRequestStartText, "entryRequestStartText");
        entryRequestStartText.setOnClickListener(new f(entryRequestStartText, this));
        U.x1(T(), "EntryRequest_Confirmation", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.ENTRY_REQUEST_CONFIRM_CONTENT);
    }
}
