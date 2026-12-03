package jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail;

import D8.WinningEntryRequestDetail;
import I8.q0;
import R7.h;
import U7.C1908E0;
import U7.C1911O0;
import U7.C1939o0;
import U7.C1952v;
import U7.r1;
import W8.D1;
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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.V7;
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
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.q;
import p070x8.r4;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.R0;

/* JADX INFO: compiled from: WinningEntryRequestDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0018R\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b&\u0010#R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010M\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\u0003\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001d\u0010R\u001a\u0004\u0018\u00010N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0011\u001a\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/winningentryrequestdetail/WinningEntryRequestDetailActivity;", "LI8/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "", "F", "Lza/k;", "S4", "()J", "showId", "", "G", "T4", "()Ljava/lang/String;", "stageId", "H", "O4", "areaId", "I", "R4", "entryGroupId", "", "J", "W4", "()Z", "isDisplayClose", "V", "Y4", "isWonEntryRequest", "Lic/b;", "W", "Lic/b;", "compositeSubscription", "Lx7/R0;", "X", "Lx7/R0;", "Q4", "()Lx7/R0;", "d5", "(Lx7/R0;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "Y", "Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "U4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/WinningEntryRequestDetailStoreWrapper;)V", "storeWrapper", "Lx8/r4;", "Z", "Lx8/r4;", "N4", "()Lx8/r4;", "setActionCreator", "(Lx8/r4;)V", "actionCreator", "Lw8/q;", "LD8/Q;", "i0", "Lw8/q;", "P4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lta/n;", "j0", "V4", "()Lta/n;", "transitionType", "k0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class WinningEntryRequestDetailActivity extends q0 {

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public R0 binding;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @a
    public WinningEntryRequestDetailStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @a
    public r4 actionCreator;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    @a
    public q<WinningEntryRequestDetail> asyncDispatcher;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k showId = l.a(new Ka.a() { // from class: xa.a
        @Override // Ka.a
        public final Object invoke() {
            return Long.valueOf(WinningEntryRequestDetailActivity.e5(this.a));
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k stageId = l.a(new Ka.a() { // from class: xa.b
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.f5(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k areaId = l.a(new Ka.a() { // from class: xa.c
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.L4(this.a);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k entryGroupId = l.a(new Ka.a() { // from class: xa.d
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.M4(this.a);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k isDisplayClose = l.a(new Ka.a() { // from class: xa.e
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(WinningEntryRequestDetailActivity.X4(this.a));
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k isWonEntryRequest = l.a(new Ka.a() { // from class: xa.f
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(WinningEntryRequestDetailActivity.Z4(this.a));
        }
    });

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: xa.g
        @Override // Ka.a
        public final Object invoke() {
            return WinningEntryRequestDetailActivity.g5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.winningentryrequestdetail.WinningEntryRequestDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WinningEntryRequestDetailActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/winningentryrequestdetail/WinningEntryRequestDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LR7/h;", "winningEntryRequest", "", "isDisplayClose", "isWonEntryRequest", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LR7/h;ZZLta/n;)Landroid/content/Intent;", "", "KEY_SHOW_ID", "Ljava/lang/String;", "KEY_STAGE_ID", "KEY_AREA_ID", "KEY_ENTRY_GROUP_ID", "KEY_IS_DISPLAY_CLOSE", "KEY_WON_ENTRY_REQUEST", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, h hVar, boolean z, boolean z2, n nVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            if ((i & 16) != 0) {
                nVar = null;
            }
            return companion.a(context, hVar, z, z2, nVar);
        }

        public final Intent a(Context context, h winningEntryRequest, boolean isDisplayClose, boolean isWonEntryRequest, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(winningEntryRequest, "winningEntryRequest");
            Intent intent = new Intent(context, (Class<?>) WinningEntryRequestDetailActivity.class);
            intent.putExtra("key_show_id", winningEntryRequest.l());
            intent.putExtra("key_stage_id", winningEntryRequest.n());
            intent.putExtra("key_area_id", winningEntryRequest.b());
            intent.putExtra("key_entry_group_id", winningEntryRequest.e());
            intent.putExtra("key_is_display_close", isDisplayClose);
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
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WinningEntryRequestDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Entertainment entertainmentC;
            h winningEntryRequest = ((WinningEntryRequestDetail) WinningEntryRequestDetailActivity.this.U4().getStore().b()).getWinningEntryRequest();
            if (winningEntryRequest == null || (entertainmentC = winningEntryRequest.c()) == null) {
                return;
            }
            androidx.appcompat.app.c cVar = WinningEntryRequestDetailActivity.this;
            cVar.startActivity(DetailMapActivity.INSTANCE.a(cVar, entertainmentC.getId(), T7.h.c, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : null, (240 & 32) != 0 ? n.e.b : null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ h b;

        public d(h hVar) {
            this.b = hVar;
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
            androidx.appcompat.app.c cVar = WinningEntryRequestDetailActivity.this;
            EntryRequestInfoActivity.Companion aVar = EntryRequestInfoActivity.INSTANCE;
            C1346t.c(this.b);
            cVar.startActivity(aVar.a(cVar, this.b, n.c.b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_area_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String M4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_entry_group_id");
    }

    private final String O4() {
        return (String) this.areaId.getValue();
    }

    private final String R4() {
        return (String) this.entryGroupId.getValue();
    }

    private final long S4() {
        return ((Number) this.showId.getValue()).longValue();
    }

    private final String T4() {
        return (String) this.stageId.getValue();
    }

    private final n V4() {
        return (n) this.transitionType.getValue();
    }

    private final boolean W4() {
        return ((Boolean) this.isDisplayClose.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean X4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getBooleanExtra("key_is_display_close", false);
    }

    private final boolean Y4() {
        return ((Boolean) this.isWonEntryRequest.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean Z4(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getBooleanExtra("key_won_entry_request", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G a5(final WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, h hVar) {
        Button buttonTicket = winningEntryRequestDetailActivity.Q4().y;
        C1346t.e(buttonTicket, "buttonTicket");
        buttonTicket.setOnClickListener(winningEntryRequestDetailActivity.new d(hVar));
        FacilityDetailTopView facilityDetailTopView = winningEntryRequestDetailActivity.Q4().M;
        facilityDetailTopView.setName(hVar.m());
        Entertainment entertainmentC = hVar.c();
        if (entertainmentC != null) {
            facilityDetailTopView.setLocationArea(C1952v.h(entertainmentC, winningEntryRequestDetailActivity));
            facilityDetailTopView.setSponsor(entertainmentC.od());
        }
        C1346t.c(hVar);
        facilityDetailTopView.setImageData(new FacilityDetailTopView.FacilityDetailTopImageData(C1911O0.z(hVar), Integer.valueOf(hVar.ne())));
        facilityDetailTopView.setThumbnail(C1911O0.N(hVar));
        Button buttonMap = winningEntryRequestDetailActivity.Q4().x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(hVar) ? 0 : 8);
        LinearLayout menuButtonContainer = winningEntryRequestDetailActivity.Q4().E;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = winningEntryRequestDetailActivity.Q4().E;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        winningEntryRequestDetailActivity.Q4().D.removeAllViews();
        String strR = hVar.r();
        if (strR != null) {
            if (strR.length() <= 0) {
                strR = null;
            }
            if (strR != null) {
                winningEntryRequestDetailActivity.Q4().D.addView(new ReservationExplanationItemView((Context) winningEntryRequestDetailActivity, R.string.label_winning_show_detail_opening_place, strR));
            }
        }
        winningEntryRequestDetailActivity.Q4().D.addView(new ShowSeatExplanationItemView((Context) winningEntryRequestDetailActivity, hVar.j(), C1321q.v0(hVar.k(), "、", null, null, 0, null, null, 62, null), hVar.i(), hVar.s()));
        String strQ = C1911O0.q(hVar, winningEntryRequestDetailActivity);
        if (strQ.length() <= 0) {
            strQ = null;
        }
        if (strQ != null) {
            winningEntryRequestDetailActivity.Q4().D.addView(new ReservationExplanationItemView((Context) winningEntryRequestDetailActivity, R.string.label_winning_show_detail_admission_start, strQ));
        }
        String strN = C1911O0.n(hVar, winningEntryRequestDetailActivity);
        if (strN.length() <= 0) {
            strN = null;
        }
        if (strN != null) {
            winningEntryRequestDetailActivity.Q4().D.addView(new ReservationExplanationItemView((Context) winningEntryRequestDetailActivity, R.string.label_winning_show_detail_opening_time, strN));
        }
        winningEntryRequestDetailActivity.Q4().G.setText(winningEntryRequestDetailActivity.getString(R.string.label_winning_show_detail_number_people));
        winningEntryRequestDetailActivity.Q4().F.setText(winningEntryRequestDetailActivity.getString(R.string.label_winning_show_detail_seat_amount, Integer.valueOf(hVar.h())));
        Group childTicketGroup = winningEntryRequestDetailActivity.Q4().A;
        C1346t.e(childTicketGroup, "childTicketGroup");
        childTicketGroup.setVisibility(hVar.a() != 0 ? 0 : 8);
        TextView textView = winningEntryRequestDetailActivity.Q4().H;
        int i = R.string.label_person_num_split_format;
        EntryRequestFacilityMaster entryRequestFacilityMasterF = hVar.f();
        textView.setText(winningEntryRequestDetailActivity.getString(i, entryRequestFacilityMasterF != null ? entryRequestFacilityMasterF.dn() : null, Integer.valueOf(hVar.p())));
        TextView textView2 = winningEntryRequestDetailActivity.Q4().z;
        int i2 = R.string.label_person_num_split_format;
        EntryRequestFacilityMaster entryRequestFacilityMasterF2 = hVar.f();
        textView2.setText(winningEntryRequestDetailActivity.getString(i2, entryRequestFacilityMasterF2 != null ? entryRequestFacilityMasterF2.en() : null, Integer.valueOf(hVar.a())));
        winningEntryRequestDetailActivity.Q4().J.removeAllViews();
        List listO = hVar.o();
        LinearLayout usedTicketsContainer = winningEntryRequestDetailActivity.Q4().J;
        C1346t.e(usedTicketsContainer, "usedTicketsContainer");
        C1939o0.A(listO, usedTicketsContainer, new Ka.l() { // from class: xa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WinningEntryRequestDetailActivity.b5(this.a, (EntryRequestOfferHistoryTicketInfo) obj);
            }
        });
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final D1 b5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity, EntryRequestOfferHistoryTicketInfo entryRequestHistoryTicketInfo) {
        C1346t.f(entryRequestHistoryTicketInfo, "entryRequestHistoryTicketInfo");
        D1 d1 = new D1(winningEntryRequestDetailActivity, null, 0, 6, null);
        d1.setNickname(entryRequestHistoryTicketInfo.Gi());
        d1.G(entryRequestHistoryTicketInfo.Xj(), entryRequestHistoryTicketInfo.oe());
        d1.setTicketNo(entryRequestHistoryTicketInfo.eh());
        return d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final long e5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getLongExtra("key_show_id", -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String f5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        return winningEntryRequestDetailActivity.getIntent().getStringExtra("key_stage_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n g5(WinningEntryRequestDetailActivity winningEntryRequestDetailActivity) {
        Serializable serializableExtra = winningEntryRequestDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final r4 N4() {
        r4 r4Var = this.actionCreator;
        if (r4Var != null) {
            return r4Var;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<WinningEntryRequestDetail> P4() {
        q<WinningEntryRequestDetail> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final R0 Q4() {
        R0 r0 = this.binding;
        if (r0 != null) {
            return r0;
        }
        C1346t.w("binding");
        return null;
    }

    public final WinningEntryRequestDetailStoreWrapper U4() {
        WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper = this.storeWrapper;
        if (winningEntryRequestDetailStoreWrapper != null) {
            return winningEntryRequestDetailStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    @Override // I8.q0
    public View V2() {
        return Q4().o();
    }

    public final void d5(R0 r0) {
        C1346t.f(r0, "<set-?>");
        this.binding = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarV4 = V4();
        if (nVarV4 != null) {
            nVarV4.a(this);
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
        y7.a.a.a(this).a(new V7()).a(this);
        d5(f.g(this, R.layout.activity_winning_entry_request_detail));
        if (W4()) {
            Q4().w.setImageDrawable(b0.f.f(getResources(), R.drawable.icon_close_03, getTheme()));
        }
        ImageButton buttonBack = Q4().w;
        C1346t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new b());
        Button buttonMap = Q4().x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setOnClickListener(new c());
        String strT4 = T4();
        String strO4 = O4();
        String strR4 = R4();
        if (strT4 != null && strO4 != null && strR4 != null) {
            q.g(P4(), new Ka.a[]{N4().b(S4(), strT4, strO4, strR4)}, null, null, 6, null);
        }
        if (Y4()) {
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            View viewO = Q4().o();
            C1346t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R.string.label_entry_request_won_toast_message, -1, 0, 8, null).Q();
        }
        X2().w1("EntryRequest_WinningResult");
        w7.d.a.k(this, w7.b.m);
        n nVarV4 = V4();
        if (nVarV4 != null) {
            nVarV4.c(this);
        }
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = U4().getStore().b.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: xa.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return WinningEntryRequestDetailActivity.a5(this.a, (R7.h) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: xa.i
            @Override // Xb.b
            public final void a(Object obj) {
                WinningEntryRequestDetailActivity.c5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }
}
