package jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail;

import C8.WinningEntryRequestDetail;
import H8.p0;
import O7.WinningEntryRequest;
import Q7.h;
import V8.D1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.f;
import java.io.Serializable;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$transition;
import jp.tokyodisneyresort.portalapp.di.modules.X7;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.common.ShowSeatExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.R0;
import p283v8.r;
import p296w8.T4;
import p311xa.C5738p0;
import p311xa.C5750w;
import p311xa.F0;
import p311xa.Q0;
import p311xa.t1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: WinningEntryRequestDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0018R\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b&\u0010#R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010M\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\u0003\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001d\u0010R\u001a\u0004\u0018\u00010N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0011\u001a\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/winningentryrequestdetail/WinningEntryRequestDetailActivity;", "LH8/p0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "", "E", "Lza/k;", "Q4", "()J", "showId", "", "F", "R4", "()Ljava/lang/String;", "stageId", "G", "M4", "areaId", "H", "P4", "entryGroupId", "", "I", "U4", "()Z", "isDisplayClose", "J", "W4", "isWonEntryRequest", "Lic/b;", "V", "Lic/b;", "compositeSubscription", "Lt7/R0;", "W", "Lt7/R0;", "O4", "()Lt7/R0;", "b5", "(Lt7/R0;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "X", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "S4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;)V", "storeWrapper", "Lw8/T4;", "Y", "Lw8/T4;", "L4", "()Lw8/T4;", "setActionCreator", "(Lw8/T4;)V", "actionCreator", "Lv8/r;", "LC8/S;", "Z", "Lv8/r;", "N4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lsa/n;", "i0", "T4", "()Lsa/n;", "transitionType", "j0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WinningEntryRequestDetailActivity extends p0 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public R0 binding;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @a
    public WinningEntryRequestDetailStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @a
    public T4 actionCreator;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @a
    public r<WinningEntryRequestDetail> asyncDispatcher;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final k showId = l.a(new Ka.a() { // from class: wa.a
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(WinningEntryRequestDetailActivity.c5(this.f59879a));
        }
    });

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k stageId = l.a(new Ka.a() { // from class: wa.b
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.d5(this.f59880a);
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k areaId = l.a(new Ka.a() { // from class: wa.c
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.J4(this.f59881a);
        }
    });

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k entryGroupId = l.a(new Ka.a() { // from class: wa.d
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.K4(this.f59882a);
        }
    });

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k isDisplayClose = l.a(new Ka.a() { // from class: wa.e
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(WinningEntryRequestDetailActivity.V4(this.f59883a));
        }
    });

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k isWonEntryRequest = l.a(new Ka.a() { // from class: wa.f
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(WinningEntryRequestDetailActivity.X4(this.f59884a));
        }
    });

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: wa.g
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.e5(this.f59885a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WinningEntryRequestDetailActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/winningentryrequestdetail/WinningEntryRequestDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LO7/h;", "winningEntryRequest", "", "isDisplayClose", "isWonEntryRequest", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LO7/h;ZZLsa/n;)Landroid/content/Intent;", "", "KEY_SHOW_ID", "Ljava/lang/String;", "KEY_STAGE_ID", "KEY_AREA_ID", "KEY_ENTRY_GROUP_ID", "KEY_IS_DISPLAY_CLOSE", "KEY_WON_ENTRY_REQUEST", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, WinningEntryRequest winningEntryRequest, boolean z10, boolean z11, n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            if ((i10 & 8) != 0) {
                z11 = false;
            }
            if ((i10 & 16) != 0) {
                nVar = null;
            }
            return companion.a(context, winningEntryRequest, z10, z11, nVar);
        }

        public final Intent a(Context context, WinningEntryRequest winningEntryRequest, boolean isDisplayClose, boolean isWonEntryRequest, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(winningEntryRequest, "winningEntryRequest");
            Intent intent = new Intent(context, (Class<?>) WinningEntryRequestDetailActivity.class);
            intent.putExtra("key_show_id", winningEntryRequest.getShowId());
            intent.putExtra("key_stage_id", winningEntryRequest.getStageId());
            intent.putExtra("key_area_id", winningEntryRequest.getAreaId());
            intent.putExtra("key_entry_group_id", winningEntryRequest.getEntryGroupId());
            intent.putExtra("key_is_display_close", isDisplayClose);
            intent.putExtra("key_won_entry_request", isWonEntryRequest);
            intent.putExtra("key_transition_type", transitionType);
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
            WinningEntryRequestDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Entertainment entertainment;
            WinningEntryRequest winningEntryRequest = WinningEntryRequestDetailActivity.this.S4().getStore().b().getWinningEntryRequest();
            if (winningEntryRequest == null || (entertainment = winningEntryRequest.getEntertainment()) == null) {
                return;
            }
            WinningEntryRequestDetailActivity winningEntryRequestDetailActivity = WinningEntryRequestDetailActivity.this;
            winningEntryRequestDetailActivity.startActivity(DetailMapActivity.INSTANCE.a(winningEntryRequestDetailActivity, entertainment.getId(), h.ENTERTAINMENT, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.f51692b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WinningEntryRequest f46806b;

        public d(WinningEntryRequest winningEntryRequest) {
            this.f46806b = winningEntryRequest;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WinningEntryRequestDetailActivity winningEntryRequestDetailActivity = WinningEntryRequestDetailActivity.this;
            EntryRequestInfoActivity.Companion companion = EntryRequestInfoActivity.INSTANCE;
            C4448t.c(this.f46806b);
            winningEntryRequestDetailActivity.startActivity(companion.a(winningEntryRequestDetailActivity, this.f46806b, n.c.f51690b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_area_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_entry_group_id");
    }

    private final String M4() {
        return (String) this.areaId.getValue();
    }

    private final String P4() {
        return (String) this.entryGroupId.getValue();
    }

    private final long Q4() {
        return ((Number) this.showId.getValue()).longValue();
    }

    private final String R4() {
        return (String) this.stageId.getValue();
    }

    private final n T4() {
        return (n) this.transitionType.getValue();
    }

    private final boolean U4() {
        return ((Boolean) this.isDisplayClose.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getBooleanExtra("key_is_display_close", false);
    }

    private final boolean W4() {
        return ((Boolean) this.isWonEntryRequest.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getBooleanExtra("key_won_entry_request", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(final WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, WinningEntryRequest winningEntryRequest) {
        Button buttonTicket = winningEntryRequestDetailActivity.O4().f52758y;
        C4448t.e(buttonTicket, "buttonTicket");
        buttonTicket.setOnClickListener(winningEntryRequestDetailActivity.new d(winningEntryRequest));
        FacilityDetailTopView facilityDetailTopView = winningEntryRequestDetailActivity.O4().f52755M;
        facilityDetailTopView.setName(winningEntryRequest.getShowName());
        Entertainment entertainment = winningEntryRequest.getEntertainment();
        if (entertainment != null) {
            facilityDetailTopView.setLocationArea(C5750w.h(entertainment, winningEntryRequestDetailActivity));
            facilityDetailTopView.setSponsor(entertainment.Cd());
        }
        C4448t.c(winningEntryRequest);
        facilityDetailTopView.setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(Q0.z(winningEntryRequest), Integer.valueOf(winningEntryRequest.getIconRes())));
        facilityDetailTopView.setThumbnail(Q0.N(winningEntryRequest));
        Button buttonMap = winningEntryRequestDetailActivity.O4().f52757x;
        C4448t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(F0.b(winningEntryRequest) ? 0 : 8);
        LinearLayout menuButtonContainer = winningEntryRequestDetailActivity.O4().f52747E;
        C4448t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = winningEntryRequestDetailActivity.O4().f52747E;
        C4448t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(t1.a(menuButtonContainer2) ? 0 : 8);
        winningEntryRequestDetailActivity.O4().f52746D.removeAllViews();
        String venue = winningEntryRequest.getVenue();
        if (venue != null) {
            if (venue.length() <= 0) {
                venue = null;
            }
            if (venue != null) {
                winningEntryRequestDetailActivity.O4().f52746D.addView(new ReservationExplanationItemView(winningEntryRequestDetailActivity, R$string.label_winning_show_detail_opening_place, venue));
            }
        }
        winningEntryRequestDetailActivity.O4().f52746D.addView(new ShowSeatExplanationItemView(winningEntryRequestDetailActivity, winningEntryRequest.getSeatNumberTitle(), C4423q.v0(winningEntryRequest.k(), "、", null, null, 0, null, null, 62, null), winningEntryRequest.getSeatImageUrl(), winningEntryRequest.getWinningNote()));
        String strQ = Q0.q(winningEntryRequest, winningEntryRequestDetailActivity);
        if (strQ.length() <= 0) {
            strQ = null;
        }
        if (strQ != null) {
            winningEntryRequestDetailActivity.O4().f52746D.addView(new ReservationExplanationItemView(winningEntryRequestDetailActivity, R$string.label_winning_show_detail_admission_start, strQ));
        }
        String strN = Q0.n(winningEntryRequest, winningEntryRequestDetailActivity);
        if (strN.length() <= 0) {
            strN = null;
        }
        if (strN != null) {
            winningEntryRequestDetailActivity.O4().f52746D.addView(new ReservationExplanationItemView(winningEntryRequestDetailActivity, R$string.label_winning_show_detail_opening_time, strN));
        }
        winningEntryRequestDetailActivity.O4().f52749G.setText(winningEntryRequestDetailActivity.getString(R$string.label_winning_show_detail_number_people));
        winningEntryRequestDetailActivity.O4().f52748F.setText(winningEntryRequestDetailActivity.getString(R$string.label_winning_show_detail_seat_amount, Integer.valueOf(winningEntryRequest.getSeatAmount())));
        Group childTicketGroup = winningEntryRequestDetailActivity.O4().f52743A;
        C4448t.e(childTicketGroup, "childTicketGroup");
        childTicketGroup.setVisibility(winningEntryRequest.getAdditionalSeatAmount() != 0 ? 0 : 8);
        TextView textView = winningEntryRequestDetailActivity.O4().f52750H;
        int i10 = R$string.label_person_num_split_format;
        EntryRequestFacilityMaster entryRequestFacilityMaster = winningEntryRequest.getEntryRequestFacilityMaster();
        textView.setText(winningEntryRequestDetailActivity.getString(i10, entryRequestFacilityMaster != null ? entryRequestFacilityMaster.Jn() : null, Integer.valueOf(winningEntryRequest.getTicketUseSeatAmount())));
        TextView textView2 = winningEntryRequestDetailActivity.O4().f52759z;
        int i11 = R$string.label_person_num_split_format;
        EntryRequestFacilityMaster entryRequestFacilityMaster2 = winningEntryRequest.getEntryRequestFacilityMaster();
        textView2.setText(winningEntryRequestDetailActivity.getString(i11, entryRequestFacilityMaster2 != null ? entryRequestFacilityMaster2.Kn() : null, Integer.valueOf(winningEntryRequest.getAdditionalSeatAmount())));
        winningEntryRequestDetailActivity.O4().f52752J.removeAllViews();
        List<EntryRequestOfferHistoryTicketInfo> listO = winningEntryRequest.o();
        LinearLayout usedTicketsContainer = winningEntryRequestDetailActivity.O4().f52752J;
        C4448t.e(usedTicketsContainer, "usedTicketsContainer");
        C5738p0.A(listO, usedTicketsContainer, new Ka.l() { // from class: wa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WinningEntryRequestDetailActivity.Z4(this.f59888a, (EntryRequestOfferHistoryTicketInfo) obj);
            }
        });
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D1 Z4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, EntryRequestOfferHistoryTicketInfo entryRequestHistoryTicketInfo) {
        C4448t.f(entryRequestHistoryTicketInfo, "entryRequestHistoryTicketInfo");
        D1 d10 = new D1(winningEntryRequestDetailActivity, null, 0, 6, null);
        d10.setNickname(entryRequestHistoryTicketInfo.ej());
        d10.H(entryRequestHistoryTicketInfo.xk(), entryRequestHistoryTicketInfo.De());
        d10.setTicketNo(entryRequestHistoryTicketInfo.zh());
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getLongExtra("key_show_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_stage_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n e5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        Serializable serializableExtra = winningEntryRequestDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final T4 L4() {
        T4 t10 = this.actionCreator;
        if (t10 != null) {
            return t10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<WinningEntryRequestDetail> N4() {
        r<WinningEntryRequestDetail> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final R0 O4() {
        R0 r10 = this.binding;
        if (r10 != null) {
            return r10;
        }
        C4448t.w("binding");
        return null;
    }

    public final WinningEntryRequestDetailStoreWrapper S4() {
        WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper = this.storeWrapper;
        if (winningEntryRequestDetailStoreWrapper != null) {
            return winningEntryRequestDetailStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        return O4().o();
    }

    public final void b5(R0 r10) {
        C4448t.f(r10, "<set-?>");
        this.binding = r10;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarT4 = T4();
        if (nVarT4 != null) {
            nVarT4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        p269u7.a.INSTANCE.a(this).a(new X7()).a(this);
        b5((R0) f.g(this, R$layout.activity_winning_entry_request_detail));
        if (U4()) {
            O4().f52756w.setImageDrawable(p001a0.f.f(getResources(), R$drawable.icon_close_03, getTheme()));
        }
        ImageButton buttonBack = O4().f52756w;
        C4448t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new b());
        Button buttonMap = O4().f52757x;
        C4448t.e(buttonMap, "buttonMap");
        buttonMap.setOnClickListener(new c());
        String strR4 = R4();
        String strM4 = M4();
        String strP4 = P4();
        if (strR4 != null && strM4 != null && strP4 != null) {
            r.g(N4(), new Ka.a[]{L4().b(Q4(), strR4, strM4, strP4)}, null, null, 6, null);
        }
        if (W4()) {
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            View viewO = O4().o();
            C4448t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R$string.label_entry_request_won_toast_message, -1, 0, 8, null).Q();
        }
        U.x1(W2(), "EntryRequest_WinningResult", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.RESERVATION_DETAIL_SHOW);
        n nVarT4 = T4();
        if (nVarT4 != null) {
            nVarT4.c(this);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = S4().getStore().f1231b.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: wa.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WinningEntryRequestDetailActivity.Y4(this.f59886a, (WinningEntryRequest) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: wa.i
            @Override // Xb.b
            public final void a(Object obj) {
                WinningEntryRequestDetailActivity.a5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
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
