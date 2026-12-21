package jp.tokyodisneyresort.portalapp.ui.fastpass;

import C8.FastPassDetailScreen;
import H8.p0;
import K8.f0;
import L7.C0;
import L7.EnumC1448j0;
import L7.EnumC1451l;
import L7.EnumC1456p;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import R7.c;
import Y7.LoginSession;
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
import com.disney.id.android.Guest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$transition;
import jp.tokyodisneyresort.portalapp.di.modules.S1;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.details.InterfaceC4219v;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import p037c9.C2475x;
import p037c9.i0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5092w;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.C5552m0;
import p311xa.A;
import p311xa.C5737p;
import p311xa.C5738p0;
import p311xa.EnumC5754y;
import p311xa.F0;
import p311xa.L0;
import p311xa.Q0;
import p311xa.f1;
import p311xa.s1;
import p311xa.t1;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: FastPassDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0007*\u0001[\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001`B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J)\u0010$\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R.\u0010C\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b<\u0010=\u0012\u0004\bB\u0010\u0005\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010V\u001a\u0004\u0018\u00010R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010N\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/details/v;", "LK8/f0;", "<init>", "()V", "LR7/c;", "fastPassInfo", "Lza/G;", "R4", "(LR7/c;)V", "a5", "", "LR7/a;", "reservedTickets", "b5", "(Ljava/util/List;)V", "", "V4", "(LR7/c;)Ljava/lang/Boolean;", "autoRidePhotoLink", "s5", "(Ljava/lang/Boolean;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "Y4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassDetailScreenStoreWrapper;)V", "storeWrapper", "Lw8/m0;", "F", "Lw8/m0;", "T4", "()Lw8/m0;", "setActionCreator", "(Lw8/m0;)V", "actionCreator", "Lv8/r;", "LC8/i;", "G", "Lv8/r;", "U4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "H", "Lic/b;", "subscriptions", "Lt7/w;", "I", "Lt7/w;", "binding", "", "J", "Lza/k;", "X4", "()Ljava/lang/String;", "entitlementId", "Lsa/n;", "V", "Z4", "()Lsa/n;", "transitionType", "W", "d5", "()Z", "isWon", "jp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h", "X", "Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h;", "settingsReceiver", "Y", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPassDetailActivity extends p0 implements InterfaceC4219v, f0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public FastPassDetailScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public C5552m0 actionCreator;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public r<FastPassDetailScreen> asyncDispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private AbstractC5092w binding;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: c9.z
        @Override // Ka.a
        public final Object invoke() {
            return FastPassDetailActivity.S4(this.f23251a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: c9.A
        @Override // Ka.a
        public final Object invoke() {
            return FastPassDetailActivity.t5(this.f23184a);
        }
    });

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k isWon = l.a(new Ka.a() { // from class: c9.B
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(FastPassDetailActivity.e5(this.f23185a));
        }
    });

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final h settingsReceiver = new h();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassDetailActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "", "isWonEntryRequest", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ZLsa/n;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_FASTPASS_CANCELED", "KEY_FASTPASS_REQUEST_CODE", "KEY_WON_ENTRY_REQUEST", "", "REQUEST_CODE_NONE", "I", "REQUEST_CODE_CANCEL", "KEY_TRANSITION_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, boolean z10, n nVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            if ((i10 & 8) != 0) {
                nVar = null;
            }
            return companion.a(context, str, z10, nVar);
        }

        public final Intent a(Context context, String entitlementId, boolean isWonEntryRequest, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(entitlementId, "entitlementId");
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ M7.a f44069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassDetailActivity f44070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ R7.c f44071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f44072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f44073e;

        public b(M7.a aVar, FastPassDetailActivity fastPassDetailActivity, R7.c cVar, String str, String str2) {
            this.f44069a = aVar;
            this.f44070b = fastPassDetailActivity;
            this.f44071c = cVar;
            this.f44072d = str;
            this.f44073e = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            M7.a aVar = this.f44069a;
            Q7.h hVar = aVar instanceof AttractionV2 ? Q7.h.ATTRACTION : Q7.h.GREETING;
            FastPassDetailActivity fastPassDetailActivity = this.f44070b;
            fastPassDetailActivity.startActivity(DetailMapActivity.INSTANCE.a(fastPassDetailActivity, aVar.getId(), hVar, (240 & 8) != 0 ? false : false, (240 & 16) != 0 ? null : this.f44071c.getFacilityCategory(), (240 & 32) != 0 ? n.e.f51692b : null, (240 & 64) != 0 ? null : this.f44072d, (240 & 128) != 0 ? null : this.f44073e));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((R7.a) t10).getTicketNo(), ((R7.a) t11).getTicketNo());
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ R7.c f44075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassDetailActivity f44076b;

        public e(R7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.f44075a = cVar;
            this.f44076b = fastPassDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C4448t.c(this.f44075a);
            if (A.x(this.f44075a)) {
                Date date = new Date();
                R7.c cVar = this.f44075a;
                EnumC5754y enumC5754y = ((cVar instanceof p088g8.f) && ((p088g8.f) cVar).getFacilityCategory() == EnumC1451l.ENTERTAINMENT) ? EnumC5754y.TIME_LONG : EnumC5754y.TIME_SHORT;
                C4448t.c(this.f44075a);
                if (A.t(this.f44075a, date, enumC5754y)) {
                    FastPassDetailActivity fastPassDetailActivity = this.f44076b;
                    FastPassInfoActivity.Companion aVar = FastPassInfoActivity.INSTANCE;
                    C4448t.c(this.f44075a);
                    fastPassDetailActivity.startActivity(aVar.a(fastPassDetailActivity, this.f44075a));
                    return;
                }
                C2475x c2475x = C2475x.f23248a;
                FastPassDetailActivity fastPassDetailActivity2 = this.f44076b;
                C4448t.c(this.f44075a);
                c2475x.a(fastPassDetailActivity2, this.f44075a);
                return;
            }
            C4448t.d(this.f44075a, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.fastpass.FastPassNonStandardInfoV2");
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) this.f44075a;
            if (fastPassNonStandardInfoV2.getFastPassNonStandardType() != EnumC1456p.DAS) {
                if (!A.j(this.f44075a)) {
                    C2475x.f23248a.a(this.f44076b, this.f44075a);
                    return;
                } else {
                    FastPassDetailActivity fastPassDetailActivity3 = this.f44076b;
                    fastPassDetailActivity3.startActivity(FastPassInfoActivity.INSTANCE.a(fastPassDetailActivity3, fastPassNonStandardInfoV2));
                    return;
                }
            }
            if (!A.j(fastPassNonStandardInfoV2) || !fastPassNonStandardInfoV2.getEndDateTime().after(new Date())) {
                C2475x.f23248a.a(this.f44076b, this.f44075a);
            } else {
                FastPassDetailActivity fastPassDetailActivity4 = this.f44076b;
                fastPassDetailActivity4.startActivity(FastPassInfoActivity.INSTANCE.a(fastPassDetailActivity4, fastPassNonStandardInfoV2));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ R7.c f44078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FastPassDetailActivity f44079c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44080a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f44081b;

            public a(View view, f fVar) {
                this.f44080a = view;
                this.f44081b = fVar;
            }

            public final void a(Long l10) {
                this.f44080a.setOnClickListener(this.f44081b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public f(View view, R7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.f44077a = view;
            this.f44078b = cVar;
            this.f44079c = fastPassDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44077a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44077a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44077a, this)));
            if (!A.s((FastPassStandardInfoV2) this.f44078b)) {
                C2475x.f23248a.c(this.f44079c);
            } else {
                FastPassDetailActivity fastPassDetailActivity = this.f44079c;
                fastPassDetailActivity.startActivityForResult(FastPassCancelActivity.INSTANCE.a(fastPassDetailActivity, ((FastPassStandardInfoV2) this.f44078b).ff().get(0).getEntitlementId(), A.q((FastPassStandardInfoV2) this.f44078b), C0.SBP_ATTRACTION.getValue(), ((FastPassStandardInfoV2) this.f44078b).getFacilityCategory()), 1000);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ R7.c f44083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FastPassDetailActivity f44084c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44085a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f44086b;

            public a(View view, g gVar) {
                this.f44085a = view;
                this.f44086b = gVar;
            }

            public final void a(Long l10) {
                this.f44085a.setOnClickListener(this.f44086b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public g(View view, R7.c cVar, FastPassDetailActivity fastPassDetailActivity) {
            this.f44082a = view;
            this.f44083b = cVar;
            this.f44084c = fastPassDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44082a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44082a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44082a, this)));
            if (!L0.c((p101h8.c) this.f44083b)) {
                C2475x.f23248a.d(this.f44084c);
            } else {
                FastPassDetailActivity fastPassDetailActivity = this.f44084c;
                fastPassDetailActivity.startActivityForResult(FastPassCancelActivity.Companion.b(FastPassCancelActivity.INSTANCE, fastPassDetailActivity, ((p101h8.c) this.f44083b).ff().get(0).getEntitlementId(), L0.b((p101h8.c) this.f44083b), C0.PRIORITY_PASS.getValue(), null, 16, null), 1000);
            }
        }
    }

    /* JADX INFO: compiled from: FastPassDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/fastpass/FastPassDetailActivity$h", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lza/G;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends BroadcastReceiver {
        h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C4448t.f(context, "context");
            C4448t.f(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -1530327060) {
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        FastPassDetailActivity fastPassDetailActivity = FastPassDetailActivity.this;
                        fastPassDetailActivity.s5(fastPassDetailActivity.V4(fastPassDetailActivity.Y4().getStore().b().getFastPassInfo()));
                        return;
                    }
                    return;
                }
                if (iHashCode == -1184851779 && action.equals("android.location.PROVIDERS_CHANGED") && Build.VERSION.SDK_INT <= 30) {
                    FastPassDetailActivity fastPassDetailActivity2 = FastPassDetailActivity.this;
                    fastPassDetailActivity2.s5(fastPassDetailActivity2.V4(fastPassDetailActivity2.Y4().getStore().b().getFastPassInfo()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f44088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassDetailActivity f44089b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f44090a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f44091b;

            public a(View view, i iVar) {
                this.f44090a = view;
                this.f44091b = iVar;
            }

            public final void a(Long l10) {
                this.f44090a.setOnClickListener(this.f44091b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public i(View view, FastPassDetailActivity fastPassDetailActivity) {
            this.f44088a = view;
            this.f44089b = fastPassDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f44088a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f44088a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f44088a, this)));
            FastPassDetailActivity fastPassDetailActivity = this.f44089b;
            fastPassDetailActivity.startActivity(NotificationSettingsActivity.Companion.b(NotificationSettingsActivity.INSTANCE, fastPassDetailActivity, null, 2, null));
        }
    }

    private final void R4(R7.c fastPassInfo) {
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            EnumC4875b enumC4875b = ((FastPassStandardInfoV2) fastPassInfo).getFacilityCategory() != EnumC1451l.ATTRACTION ? EnumC4875b.STANDBY_PASS_PLAN_DETAIL : EnumC4875b.STANDBY_PASS_ATTRACTION_PLAN_DETAIL;
            U.x1(W2(), "StandbyPass_StandbyPassDetail", null, 2, null);
            C4877d.f51552a.k(this, enumC4875b);
            return;
        }
        if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) fastPassInfo;
            if (fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.RECOVERY_FASTPASS || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.RECOVERY_PRIORITY_PASS) {
                U.x1(W2(), "PriorityPass_PriorityPassDetail", null, 2, null);
                C4877d.f51552a.k(this, EnumC4875b.PRIORITY_PASS_DETAIL);
                return;
            } else {
                U.x1(W2(), "StandbyPass_StandbyPassDetail", null, 2, null);
                C4877d.f51552a.k(this, EnumC4875b.FASTPASS_DETAIL);
                return;
            }
        }
        if (fastPassInfo instanceof p088g8.f) {
            U.x1(W2(), "DisneyPremierAccess_DisneyPremierAccessDetail", null, 2, null);
            C4877d.f51552a.k(this, EnumC4875b.PREMIER_ACCESS_DETAIL);
        } else if (fastPassInfo instanceof p101h8.c) {
            U.x1(W2(), "PriorityPass_PriorityPassDetail", null, 2, null);
            C4877d.f51552a.k(this, EnumC4875b.PRIORITY_PASS_DETAIL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String S4(FastPassDetailActivity fastPassDetailActivity) {
        return fastPassDetailActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean V4(R7.c fastPassInfo) {
        M7.a facility;
        if (fastPassInfo == null) {
            return null;
        }
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            facility = ((FastPassStandardInfoV2) fastPassInfo).getFacility();
        } else if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
            facility = (M7.a) C4423q.n0(((FastPassNonStandardInfoV2) fastPassInfo).a());
        } else if (fastPassInfo instanceof p088g8.f) {
            facility = ((p088g8.f) fastPassInfo).getFacility();
        } else {
            facility = fastPassInfo instanceof p101h8.c ? ((p101h8.c) fastPassInfo).getFacility() : null;
        }
        AttractionV2 attractionV2 = facility instanceof AttractionV2 ? (AttractionV2) facility : null;
        if (attractionV2 != null) {
            return Boolean.valueOf(attractionV2.Hn());
        }
        return null;
    }

    private final String X4() {
        return (String) this.entitlementId.getValue();
    }

    private final n Z4() {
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
    private final void a5(R7.c fastPassInfo) {
        M7.a aVar;
        M7.a facility;
        q qVarA;
        AbstractC5092w abstractC5092w;
        AbstractC5092w abstractC5092w2;
        int i10;
        AbstractC5092w abstractC5092w3;
        AbstractC5092w abstractC5092w4;
        AbstractC5092w abstractC5092w5 = null;
        if (fastPassInfo instanceof FastPassStandardInfoV2) {
            facility = ((FastPassStandardInfoV2) fastPassInfo).getFacility();
        } else if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
            facility = (M7.a) C4423q.n0(((FastPassNonStandardInfoV2) fastPassInfo).a());
        } else {
            if (!(fastPassInfo instanceof p088g8.f)) {
                if (fastPassInfo instanceof p101h8.c) {
                    facility = ((p101h8.c) fastPassInfo).getFacility();
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    return;
                }
                if (fastPassInfo instanceof p088g8.f) {
                    p088g8.f fVar = (p088g8.f) fastPassInfo;
                    qVarA = w.a(fVar.getPremierAccessAreaLatitude(), fVar.getPremierAccessAreaLongitude());
                } else {
                    qVarA = w.a(null, null);
                }
                String str = (String) qVarA.a();
                String str2 = (String) qVarA.b();
                abstractC5092w = this.binding;
                if (abstractC5092w == null) {
                    C4448t.w("binding");
                    abstractC5092w = null;
                }
                abstractC5092w.f54252C.setFacility(aVar);
                abstractC5092w2 = this.binding;
                if (abstractC5092w2 == null) {
                    C4448t.w("binding");
                    abstractC5092w2 = null;
                }
                Button buttonMap = abstractC5092w2.f54273z;
                C4448t.e(buttonMap, "buttonMap");
                if (F0.b(fastPassInfo)) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                buttonMap.setVisibility(i10);
                abstractC5092w3 = this.binding;
                if (abstractC5092w3 == null) {
                    C4448t.w("binding");
                    abstractC5092w3 = null;
                }
                Button buttonMap2 = abstractC5092w3.f54273z;
                C4448t.e(buttonMap2, "buttonMap");
                buttonMap2.setOnClickListener(new b(aVar, this, fastPassInfo, str, str2));
                abstractC5092w4 = this.binding;
                if (abstractC5092w4 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5092w5 = abstractC5092w4;
                }
                FrameLayout container = abstractC5092w5.f54251B;
                C4448t.e(container, "container");
                container.setVisibility(0);
            }
            facility = ((p088g8.f) fastPassInfo).getFacility();
        }
        aVar = facility;
        if (aVar == null) {
            return;
        }
        if (fastPassInfo instanceof p088g8.f) {
            p088g8.f fVar2 = (p088g8.f) fastPassInfo;
            qVarA = w.a(fVar2.getPremierAccessAreaLatitude(), fVar2.getPremierAccessAreaLongitude());
        } else {
            qVarA = w.a(null, null);
        }
        String str3 = (String) qVarA.a();
        String str4 = (String) qVarA.b();
        abstractC5092w = this.binding;
        if (abstractC5092w == null) {
            C4448t.w("binding");
            abstractC5092w = null;
        }
        abstractC5092w.f54252C.setFacility(aVar);
        abstractC5092w2 = this.binding;
        if (abstractC5092w2 == null) {
            C4448t.w("binding");
            abstractC5092w2 = null;
        }
        Button buttonMap3 = abstractC5092w2.f54273z;
        C4448t.e(buttonMap3, "buttonMap");
        if (F0.b(fastPassInfo)) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        buttonMap3.setVisibility(i10);
        abstractC5092w3 = this.binding;
        if (abstractC5092w3 == null) {
            C4448t.w("binding");
            abstractC5092w3 = null;
        }
        Button buttonMap4 = abstractC5092w3.f54273z;
        C4448t.e(buttonMap4, "buttonMap");
        buttonMap4.setOnClickListener(new b(aVar, this, fastPassInfo, str3, str4));
        abstractC5092w4 = this.binding;
        if (abstractC5092w4 == null) {
            C4448t.w("binding");
        } else {
            abstractC5092w5 = abstractC5092w4;
        }
        FrameLayout container2 = abstractC5092w5.f54251B;
        C4448t.e(container2, "container");
        container2.setVisibility(0);
    }

    private final void b5(List<? extends R7.a> reservedTickets) {
        AbstractC5092w abstractC5092w = this.binding;
        AbstractC5092w abstractC5092w2 = null;
        if (abstractC5092w == null) {
            C4448t.w("binding");
            abstractC5092w = null;
        }
        abstractC5092w.f54268S.removeAllViews();
        AbstractC5092w abstractC5092w3 = this.binding;
        if (abstractC5092w3 == null) {
            C4448t.w("binding");
            abstractC5092w3 = null;
        }
        ReservationExplanationItemView.e(abstractC5092w3.f54267R, R$string.label_fastpass_use_ticket_num_title, getString(R$string.label_fastpass_use_ticket_num, Integer.valueOf(reservedTickets.size())), false, 4, null);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservedTickets) {
            if (hashSet.add(((R7.a) obj).getTicketNo())) {
                arrayList.add(obj);
            }
        }
        List listT0 = C4423q.T0(arrayList, new c());
        AbstractC5092w abstractC5092w4 = this.binding;
        if (abstractC5092w4 == null) {
            C4448t.w("binding");
        } else {
            abstractC5092w2 = abstractC5092w4;
        }
        LinearLayout ticketsContainer = abstractC5092w2.f54268S;
        C4448t.e(ticketsContainer, "ticketsContainer");
        C5738p0.A(listT0, ticketsContainer, new Ka.l() { // from class: c9.E
            @Override // Ka.l
            public final Object invoke(Object obj2) {
                return FastPassDetailActivity.c5(this.f23186a, (R7.a) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 c5(FastPassDetailActivity fastPassDetailActivity, R7.a it) {
        C4448t.f(it, "it");
        i0 i0Var = new i0(fastPassDetailActivity, null, 0, 6, null);
        R7.c fastPassInfo = fastPassDetailActivity.Y4().getStore().b().getFastPassInfo();
        i0Var.setNeedNextSelectionTime(fastPassInfo != null ? fastPassInfo.getIsShowNextTime() : false);
        i0Var.setContentEntitlementInfo(it);
        return i0Var;
    }

    private final boolean d5() {
        return ((Boolean) this.isWon.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e5(FastPassDetailActivity fastPassDetailActivity) {
        return fastPassDetailActivity.getIntent().getBooleanExtra("key_won_entry_request", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(FastPassDetailActivity fastPassDetailActivity, List list) {
        C4448t.c(list);
        fastPassDetailActivity.b5(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(FastPassDetailActivity fastPassDetailActivity, R7.c cVar) {
        String string;
        String strV0;
        Date showStartDateTime;
        C4448t.c(cVar);
        fastPassDetailActivity.R4(cVar);
        fastPassDetailActivity.a5(cVar);
        fastPassDetailActivity.s5(fastPassDetailActivity.V4(cVar));
        if (C5737p.l(cVar.getStartDateTime(), cVar.getEndDateTime())) {
            string = A.h(cVar, fastPassDetailActivity);
        } else {
            Date startDateTime = cVar.getStartDateTime();
            String string2 = fastPassDetailActivity.getString(R$string.label_date_format_5);
            C4448t.e(string2, "getString(...)");
            string = O.a(startDateTime, string2) + " " + A.h(cVar, fastPassDetailActivity);
        }
        if (A.x(cVar)) {
            string = fastPassDetailActivity.getString(R$string.label_fastpass_time_format, string, A.c(cVar, fastPassDetailActivity));
        }
        String str = string;
        C4448t.c(str);
        AbstractC5092w abstractC5092w = fastPassDetailActivity.binding;
        AbstractC5092w abstractC5092w2 = null;
        if (abstractC5092w == null) {
            C4448t.w("binding");
            abstractC5092w = null;
        }
        ReservationExplanationItemView.e(abstractC5092w.f54269T, cVar.getUseTimeTitle(), str, false, 4, null);
        String caution = cVar.getCaution();
        AbstractC5092w abstractC5092w3 = fastPassDetailActivity.binding;
        if (abstractC5092w3 == null) {
            C4448t.w("binding");
            abstractC5092w3 = null;
        }
        View ticketListDivider = abstractC5092w3.f54265P;
        C4448t.e(ticketListDivider, "ticketListDivider");
        boolean zU = true;
        ticketListDivider.setVisibility(caution == null || caution.length() == 0 ? 4 : 0);
        AbstractC5092w abstractC5092w4 = fastPassDetailActivity.binding;
        if (abstractC5092w4 == null) {
            C4448t.w("binding");
            abstractC5092w4 = null;
        }
        TextView caution2 = abstractC5092w4.f54250A;
        C4448t.e(caution2, "caution");
        f1.j(caution2, caution);
        AbstractC5092w abstractC5092w5 = fastPassDetailActivity.binding;
        if (abstractC5092w5 == null) {
            C4448t.w("binding");
            abstractC5092w5 = null;
        }
        Button buttonFastPass = abstractC5092w5.f54271x;
        C4448t.e(buttonFastPass, "buttonFastPass");
        buttonFastPass.setOnClickListener(new e(cVar, fastPassDetailActivity));
        Integer showRunningTime = cVar.getShowRunningTime();
        if (showRunningTime != null) {
            int iIntValue = showRunningTime.intValue();
            AbstractC5092w abstractC5092w6 = fastPassDetailActivity.binding;
            if (abstractC5092w6 == null) {
                C4448t.w("binding");
                abstractC5092w6 = null;
            }
            ReservationExplanationItemView.e(abstractC5092w6.f54263N, R$string.label_fastpass_detail_show_running_time_title, fastPassDetailActivity.getString(R$string.label_fastpass_detail_show_running_time, Integer.valueOf(iIntValue)), false, 4, null);
            G g10 = G.f62060a;
        }
        boolean z10 = cVar instanceof p088g8.f;
        if (z10 && (showStartDateTime = ((p088g8.f) cVar).getShowStartDateTime()) != null) {
            String string3 = fastPassDetailActivity.getString(R$string.label_time);
            C4448t.e(string3, "getString(...)");
            String strA = O.a(showStartDateTime, string3);
            AbstractC5092w abstractC5092w7 = fastPassDetailActivity.binding;
            if (abstractC5092w7 == null) {
                C4448t.w("binding");
                abstractC5092w7 = null;
            }
            ReservationExplanationItemView.e(abstractC5092w7.f54264O, R$string.label_premier_access_confirm_show_start_time_title, strA, false, 4, null);
            G g11 = G.f62060a;
        }
        String showPlaceName = cVar.getShowPlaceName();
        if (showPlaceName != null) {
            AbstractC5092w abstractC5092w8 = fastPassDetailActivity.binding;
            if (abstractC5092w8 == null) {
                C4448t.w("binding");
                abstractC5092w8 = null;
            }
            ReservationExplanationItemView.e(abstractC5092w8.f54262M, R$string.label_fastpass_detail_show_place_name_title, showPlaceName, false, 4, null);
            G g12 = G.f62060a;
        }
        if (z10) {
            AbstractC5092w abstractC5092w9 = fastPassDetailActivity.binding;
            if (abstractC5092w9 == null) {
                C4448t.w("binding");
                abstractC5092w9 = null;
            }
            abstractC5092w9.f54261L.a(R$string.label_fastpass_detail_show_area_name_title, cVar);
        }
        if (z10) {
            p088g8.f fVar = (p088g8.f) cVar;
            if (fVar.getSeatType() == EnumC1448j0.SEAT) {
                List<String> listC = C5738p0.C(fVar.l());
                if (listC != null) {
                    String string4 = fastPassDetailActivity.getString(R$string.premier_access_seat_number_join_format);
                    C4448t.e(string4, "getString(...)");
                    strV0 = C4423q.v0(listC, string4, null, null, 0, null, null, 62, null);
                } else {
                    strV0 = null;
                }
                AbstractC5092w abstractC5092w10 = fastPassDetailActivity.binding;
                if (abstractC5092w10 == null) {
                    C4448t.w("binding");
                    abstractC5092w10 = null;
                }
                ReservationExplanationItemView.e(abstractC5092w10.f54260K, R$string.label_fastpass_detail_show_seat_number, strV0, false, 4, null);
            }
        }
        if (z10) {
            p088g8.f fVar2 = (p088g8.f) cVar;
            if (fVar2.getFacilityCategory() == EnumC1451l.ENTERTAINMENT) {
                if (fVar2.getAdditionalSeatAmount() != null) {
                    if (fVar2.getAdditionalSeatAmount().intValue() >= 1) {
                        List listN = C4423q.n(fastPassDetailActivity.getString(R$string.label_fastpass_detail_park_ticket_holders, fVar2.getTicketUseSeatAmount()), fastPassDetailActivity.getString(R$string.label_fastpass_detail_children_under_3_years_old, fVar2.getAdditionalSeatAmount()));
                        AbstractC5092w abstractC5092w11 = fastPassDetailActivity.binding;
                        if (abstractC5092w11 == null) {
                            C4448t.w("binding");
                            abstractC5092w11 = null;
                        }
                        ReservationExplanationItemView reservationExplanationItemView = abstractC5092w11.f54254E;
                        String string5 = fastPassDetailActivity.getString(R$string.label_fastpass_detail_number_of_people_title);
                        C4448t.e(string5, "getString(...)");
                        ReservationExplanationItemView.h(reservationExplanationItemView, string5, listN, false, 4, null);
                    } else {
                        AbstractC5092w abstractC5092w12 = fastPassDetailActivity.binding;
                        if (abstractC5092w12 == null) {
                            C4448t.w("binding");
                            abstractC5092w12 = null;
                        }
                        ReservationExplanationItemView.e(abstractC5092w12.f54254E, R$string.label_fastpass_detail_number_of_people_title, fastPassDetailActivity.getString(R$string.label_fastpass_detail_number_of_people_value, fVar2.getSeatAmount()), false, 4, null);
                    }
                    G g13 = G.f62060a;
                } else {
                    AbstractC5092w abstractC5092w13 = fastPassDetailActivity.binding;
                    if (abstractC5092w13 == null) {
                        C4448t.w("binding");
                        abstractC5092w13 = null;
                    }
                    ReservationExplanationItemView.e(abstractC5092w13.f54254E, R$string.label_fastpass_detail_number_of_people_title, fastPassDetailActivity.getString(R$string.label_fastpass_detail_number_of_people_value, fVar2.getSeatAmount()), false, 4, null);
                    G g14 = G.f62060a;
                }
            }
        }
        AbstractC5092w abstractC5092w14 = fastPassDetailActivity.binding;
        if (abstractC5092w14 == null) {
            C4448t.w("binding");
            abstractC5092w14 = null;
        }
        ReservationExplanationItemView ticketNum = abstractC5092w14.f54267R;
        C4448t.e(ticketNum, "ticketNum");
        EnumC1451l facilityCategory = cVar.getFacilityCategory();
        EnumC1451l enumC1451l = EnumC1451l.ENTERTAINMENT;
        ticketNum.setVisibility(facilityCategory != enumC1451l ? 0 : 8);
        AbstractC5092w abstractC5092w15 = fastPassDetailActivity.binding;
        if (abstractC5092w15 == null) {
            C4448t.w("binding");
            abstractC5092w15 = null;
        }
        abstractC5092w15.f54271x.setText(Q0.h(cVar, fastPassDetailActivity));
        AbstractC5092w abstractC5092w16 = fastPassDetailActivity.binding;
        if (abstractC5092w16 == null) {
            C4448t.w("binding");
            abstractC5092w16 = null;
        }
        abstractC5092w16.f54271x.setCompoundDrawablesWithIntrinsicBounds(0, A.a(cVar), 0, 0);
        AbstractC5092w abstractC5092w17 = fastPassDetailActivity.binding;
        if (abstractC5092w17 == null) {
            C4448t.w("binding");
            abstractC5092w17 = null;
        }
        Button buttonFastPassCancel = abstractC5092w17.f54272y;
        C4448t.e(buttonFastPassCancel, "buttonFastPassCancel");
        boolean z11 = cVar instanceof FastPassStandardInfoV2;
        buttonFastPassCancel.setVisibility(z11 ? 0 : 8);
        AbstractC5092w abstractC5092w18 = fastPassDetailActivity.binding;
        if (abstractC5092w18 == null) {
            C4448t.w("binding");
            abstractC5092w18 = null;
        }
        Button buttonFastPass2 = abstractC5092w18.f54271x;
        C4448t.e(buttonFastPass2, "buttonFastPass");
        if (z10 && ((p088g8.f) cVar).getFacilityCategory() == enumC1451l) {
            zU = A.u(cVar, null, EnumC5754y.TIME_LONG, 1, null);
        } else if (Q0.w(cVar)) {
            zU = false;
        }
        buttonFastPass2.setVisibility(zU ? 0 : 8);
        AbstractC5092w abstractC5092w19 = fastPassDetailActivity.binding;
        if (abstractC5092w19 == null) {
            C4448t.w("binding");
            abstractC5092w19 = null;
        }
        LinearLayout menuButtonContainer = abstractC5092w19.f54253D;
        C4448t.e(menuButtonContainer, "menuButtonContainer");
        AbstractC5092w abstractC5092w20 = fastPassDetailActivity.binding;
        if (abstractC5092w20 == null) {
            C4448t.w("binding");
            abstractC5092w20 = null;
        }
        LinearLayout menuButtonContainer2 = abstractC5092w20.f54253D;
        C4448t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(t1.a(menuButtonContainer2) ? 0 : 8);
        if (z11) {
            Date date = new Date();
            AbstractC5092w abstractC5092w21 = fastPassDetailActivity.binding;
            if (abstractC5092w21 == null) {
                C4448t.w("binding");
                abstractC5092w21 = null;
            }
            Button buttonFastPassCancel2 = abstractC5092w21.f54272y;
            C4448t.e(buttonFastPassCancel2, "buttonFastPassCancel");
            buttonFastPassCancel2.setVisibility(A.u(cVar, date, null, 2, null) ? 0 : 8);
            AbstractC5092w abstractC5092w22 = fastPassDetailActivity.binding;
            if (abstractC5092w22 == null) {
                C4448t.w("binding");
                abstractC5092w22 = null;
            }
            Button buttonFastPassCancel3 = abstractC5092w22.f54272y;
            C4448t.e(buttonFastPassCancel3, "buttonFastPassCancel");
            buttonFastPassCancel3.setOnClickListener(new f(buttonFastPassCancel3, cVar, fastPassDetailActivity));
        }
        if (cVar instanceof p101h8.c) {
            Date date2 = new Date();
            AbstractC5092w abstractC5092w23 = fastPassDetailActivity.binding;
            if (abstractC5092w23 == null) {
                C4448t.w("binding");
                abstractC5092w23 = null;
            }
            abstractC5092w23.f54272y.setText(fastPassDetailActivity.getString(R$string.label_priority_pass_detail_cancel));
            AbstractC5092w abstractC5092w24 = fastPassDetailActivity.binding;
            if (abstractC5092w24 == null) {
                C4448t.w("binding");
                abstractC5092w24 = null;
            }
            Button buttonFastPassCancel4 = abstractC5092w24.f54272y;
            C4448t.e(buttonFastPassCancel4, "buttonFastPassCancel");
            buttonFastPassCancel4.setVisibility(A.u(cVar, date2, null, 2, null) ? 0 : 8);
            AbstractC5092w abstractC5092w25 = fastPassDetailActivity.binding;
            if (abstractC5092w25 == null) {
                C4448t.w("binding");
            } else {
                abstractC5092w2 = abstractC5092w25;
            }
            Button buttonFastPassCancel5 = abstractC5092w2.f54272y;
            C4448t.e(buttonFastPassCancel5, "buttonFastPassCancel");
            buttonFastPassCancel5.setOnClickListener(new g(buttonFastPassCancel5, cVar, fastPassDetailActivity));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(FastPassDetailActivity fastPassDetailActivity, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            fastPassDetailActivity.v4(fastPassDetailActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            fastPassDetailActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean l5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(FastPassDetailActivity fastPassDetailActivity, A8.a aVar) {
        fastPassDetailActivity.q();
        r.g(fastPassDetailActivity.U4(), new Ka.a[]{fastPassDetailActivity.T4().d()}, null, null, 6, null);
        M.s(fastPassDetailActivity, aVar.getError(), new Ka.a() { // from class: c9.C
            @Override // Ka.a
            public final Object invoke() {
                return FastPassDetailActivity.o5();
            }
        }, new Ka.a() { // from class: c9.D
            @Override // Ka.a
            public final Object invoke() {
                return FastPassDetailActivity.p5();
            }
        }, N.DIALOG, null, false, 96, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s5(Boolean autoRidePhotoLink) {
        if (autoRidePhotoLink != null) {
            LoginSession loginSession = f3().getUserStore().b().getLoginSession();
            AbstractC5092w abstractC5092w = null;
            if (!(loginSession != null ? loginSession.f() : false) || !autoRidePhotoLink.booleanValue()) {
                AbstractC5092w abstractC5092w2 = this.binding;
                if (abstractC5092w2 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5092w = abstractC5092w2;
                }
                LinearLayout rideShotLayout = abstractC5092w.f54255F;
                C4448t.e(rideShotLayout, "rideShotLayout");
                rideShotLayout.setVisibility(8);
                return;
            }
            AbstractC5092w abstractC5092w3 = this.binding;
            if (abstractC5092w3 == null) {
                C4448t.w("binding");
                abstractC5092w3 = null;
            }
            LinearLayout rideShotLayout2 = abstractC5092w3.f54255F;
            C4448t.e(rideShotLayout2, "rideShotLayout");
            rideShotLayout2.setVisibility(0);
            if (W4(this)) {
                AbstractC5092w abstractC5092w4 = this.binding;
                if (abstractC5092w4 == null) {
                    C4448t.w("binding");
                    abstractC5092w4 = null;
                }
                TextView rideShotSetting = abstractC5092w4.f54257H;
                C4448t.e(rideShotSetting, "rideShotSetting");
                rideShotSetting.setVisibility(8);
                AbstractC5092w abstractC5092w5 = this.binding;
                if (abstractC5092w5 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5092w = abstractC5092w5;
                }
                abstractC5092w.f54256G.setText(getString(R$string.label_attraction_ride_shot_message_app_linking_enabled));
                return;
            }
            AbstractC5092w abstractC5092w6 = this.binding;
            if (abstractC5092w6 == null) {
                C4448t.w("binding");
                abstractC5092w6 = null;
            }
            TextView rideShotSetting2 = abstractC5092w6.f54257H;
            C4448t.e(rideShotSetting2, "rideShotSetting");
            rideShotSetting2.setVisibility(0);
            AbstractC5092w abstractC5092w7 = this.binding;
            if (abstractC5092w7 == null) {
                C4448t.w("binding");
                abstractC5092w7 = null;
            }
            TextView rideShotSetting3 = abstractC5092w7.f54257H;
            C4448t.e(rideShotSetting3, "rideShotSetting");
            rideShotSetting3.setOnClickListener(new i(rideShotSetting3, this));
            AbstractC5092w abstractC5092w8 = this.binding;
            if (abstractC5092w8 == null) {
                C4448t.w("binding");
            } else {
                abstractC5092w = abstractC5092w8;
            }
            abstractC5092w.f54256G.setText(getString(R$string.label_attraction_ride_shot_message_app_linking_disabled));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n t5(FastPassDetailActivity fastPassDetailActivity) {
        Serializable serializableExtra = fastPassDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final C5552m0 T4() {
        C5552m0 c5552m0 = this.actionCreator;
        if (c5552m0 != null) {
            return c5552m0;
        }
        C4448t.w("actionCreator");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5092w abstractC5092w = this.binding;
        if (abstractC5092w == null) {
            C4448t.w("binding");
            abstractC5092w = null;
        }
        return abstractC5092w.o();
    }

    public final r<FastPassDetailScreen> U4() {
        r<FastPassDetailScreen> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public boolean W4(Context context) {
        return f0.a.d(this, context);
    }

    public final FastPassDetailScreenStoreWrapper Y4() {
        FastPassDetailScreenStoreWrapper fastPassDetailScreenStoreWrapper = this.storeWrapper;
        if (fastPassDetailScreenStoreWrapper != null) {
            return fastPassDetailScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarZ4 = Z4();
        if (nVarZ4 != null) {
            nVarZ4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            int i10 = -1;
            if (resultCode == -1) {
                R7.c fastPassInfo = Y4().getStore().b().getFastPassInfo();
                EnumC1451l fastPassFacilityCategory = Y4().getStore().b().getFastPassFacilityCategory();
                Object obj = null;
                String[] stringArrayExtra = data != null ? data.getStringArrayExtra("key_canceled_entitlements") : null;
                if (fastPassInfo == null || stringArrayExtra == null) {
                    return;
                }
                List<M7.b> listFf = fastPassInfo.ff();
                if (listFf == null || !listFf.isEmpty()) {
                    Iterator<T> it = listFf.iterator();
                    while (it.hasNext()) {
                        if (!C4416j.y(stringArrayExtra, ((M7.b) it.next()).getEntitlementId())) {
                            String string = fastPassInfo instanceof p101h8.c ? getString(R$string.label_priority_pass_cancel_finish) : getString(R$string.label_fastpass_cancel_finish);
                            C4448t.c(string);
                            ShortMessage.Companion companion = ShortMessage.INSTANCE;
                            AbstractC5092w abstractC5092w = this.binding;
                            if (abstractC5092w == null) {
                                C4448t.w("binding");
                                abstractC5092w = null;
                            }
                            View viewO = abstractC5092w.o();
                            C4448t.e(viewO, "getRoot(...)");
                            ShortMessage.Companion.e(companion, viewO, string, -1, 0, 8, null).Q();
                            getIntent().putExtra("key_fastpass_canceled", false);
                            setResult(-1, getIntent());
                            r.g(U4(), new Ka.a[]{T4().h(fastPassInfo, C4416j.l0(stringArrayExtra), fastPassFacilityCategory)}, null, null, 6, null);
                            for (Object obj2 : fastPassInfo.ff()) {
                                if (!C4416j.y(stringArrayExtra, ((M7.b) obj2).getEntitlementId())) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            M7.b bVar = (M7.b) obj;
                            if (bVar != null) {
                                r.g(U4(), new Ka.a[]{T4().f(bVar.getEntitlementId())}, null, null, 6, null);
                                return;
                            }
                            return;
                        }
                    }
                }
                Intent intent = new Intent(this, (Class<?>) MainActivity.class);
                intent.addFlags(603979776);
                if (fastPassInfo instanceof FastPassStandardInfoV2) {
                    i10 = 1015;
                } else if (fastPassInfo instanceof p101h8.c) {
                    i10 = 1036;
                }
                intent.putExtra("key_fastpass_request_code", i10);
                intent.putExtra("key_fastpass_canceled", true);
                startActivity(intent);
                finish();
            }
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        super.onCreate(savedInstanceState);
        p269u7.a.INSTANCE.a(this).o(new S1()).a(this);
        AbstractC5092w abstractC5092w = (AbstractC5092w) androidx.databinding.f.g(this, R$layout.activity_fastpass_detail);
        this.binding = abstractC5092w;
        AbstractC5092w abstractC5092w2 = null;
        if (abstractC5092w == null) {
            C4448t.w("binding");
            abstractC5092w = null;
        }
        ImageButton imageButton = abstractC5092w.f54270w;
        if (d5()) {
            imageButton.setImageResource(R$drawable.icon_close_03);
        } else {
            C4448t.c(imageButton);
            r5(imageButton, Z4());
        }
        C4448t.c(imageButton);
        imageButton.setOnClickListener(new d());
        String strX4 = X4();
        if (strX4 != null) {
            r.g(U4(), new Ka.a[]{T4().f(strX4)}, null, null, 6, null);
        }
        if (d5() && savedInstanceState == null) {
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            AbstractC5092w abstractC5092w3 = this.binding;
            if (abstractC5092w3 == null) {
                C4448t.w("binding");
            } else {
                abstractC5092w2 = abstractC5092w3;
            }
            View viewO = abstractC5092w2.o();
            C4448t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R$string.label_entry_request_won_toast_message, -1, 0, 8, null).Q();
        }
        n nVarZ4 = Z4();
        if (nVarZ4 != null) {
            nVarZ4.c(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.settingsReceiver);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.location.PROVIDERS_CHANGED");
        registerReceiver(this.settingsReceiver, intentFilter);
        s5(V4(Y4().getStore().b().getFastPassInfo()));
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = Y4().getStore().f1272c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: c9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.f5(this.f23250a, (List) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: c9.F
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.g5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = Y4().getStore().f1273d.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: c9.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.h5(this.f23188a, (c) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: c9.H
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.i5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C4448t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = Y4().getStore().f1271b.f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: c9.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.j5(this.f23190a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: c9.J
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.k5(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar3 = bVar5;
        }
        hc.a<A8.a<FastPassDetailScreen>> aVar = Y4().getStore().f1275f;
        final Ka.l lVar4 = new Ka.l() { // from class: c9.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.l5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: c9.L
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassDetailActivity.m5(lVar4, obj);
            }
        }).f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: c9.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassDetailActivity.n5(this.f23193a, (A8.a) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: c9.N
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassDetailActivity.q5(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    public void r5(ImageButton imageButton, n nVar) {
        InterfaceC4219v.a.a(this, imageButton, nVar);
    }
}
