package jp.tokyodisneyresort.portalapp.ui.fastpass;

import C8.FastPassNonStandardDetailScreen;
import H8.p0;
import L7.EnumC1456p;
import L7.EnumC1457q;
import L7.N;
import R7.FastPassNonStandardInfoV2;
import Ua.s;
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
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.di.modules.C3667a2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import p037c9.C2453a;
import p037c9.C2475x;
import p037c9.i0;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.n;
import p256t7.AbstractC5110y;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.B0;
import p311xa.A;
import p311xa.C5738p0;
import p311xa.C5742s;
import p311xa.Q0;
import p311xa.f1;
import p311xa.t1;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010;\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassNonStandardDetailActivity;", "LH8/p0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "W4", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;)V", "storeWrapper", "Lw8/B0;", "F", "Lw8/B0;", "T4", "()Lw8/B0;", "setActionCreator", "(Lw8/B0;)V", "actionCreator", "Lv8/r;", "LC8/m;", "G", "Lv8/r;", "U4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "H", "Lic/b;", "compositeSubscription", "Lt7/y;", "I", "Lt7/y;", "binding", "", "J", "Lza/k;", "V4", "()Ljava/lang/String;", "entitlementId", "Lsa/n;", "V", "X4", "()Lsa/n;", "transitionType", "W", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPassNonStandardDetailActivity extends p0 {

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @a
    public FastPassNonStandardDetailScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @a
    public B0 actionCreator;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @a
    public r<FastPassNonStandardDetailScreen> asyncDispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private AbstractC5110y binding;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k entitlementId = l.a(new Ka.a() { // from class: c9.P
        @Override // Ka.a
        public final Object invoke() {
            return FastPassNonStandardDetailActivity.S4(this.f23195a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: c9.Y
        @Override // Ka.a
        public final Object invoke() {
            return FastPassNonStandardDetailActivity.n5(this.f23202a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass/FastPassNonStandardDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entitlementId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lsa/n;", "transitionType", "b", "(Landroid/content/Context;Ljava/lang/String;Lsa/n;)Landroid/content/Intent;", "KEY_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_RESULT_ENTITLEMENT_ID", "KEY_TRANSITION_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, String entitlementId) {
            C4448t.f(context, "context");
            C4448t.f(entitlementId, "entitlementId");
            Intent intent = new Intent(context, (Class<?>) FastPassNonStandardDetailActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            return intent;
        }

        public final Intent b(Context context, String entitlementId, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(entitlementId, "entitlementId");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) FastPassNonStandardDetailActivity.class);
            intent.putExtra("key_entitlement_id", entitlementId);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FastPassNonStandardDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44101b;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.TODAY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1456p.FUTURE_FASTPASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1456p.REFUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1456p.REFUND_ENTERTAINMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1456p.MULTIEXP_USE_DECIDED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC1456p.REFUND_DECIDED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f44100a = iArr;
            int[] iArr2 = new int[N.values().length];
            try {
                iArr2[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            f44101b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassNonStandardDetailActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FastPassNonStandardInfoV2 f44103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassNonStandardDetailActivity f44104b;

        public d(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            this.f44103a = fastPassNonStandardInfoV2;
            this.f44104b = fastPassNonStandardDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f44103a.getFastPassNonStandardType() != EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED) {
                C4448t.c(this.f44103a);
                if (A.j(this.f44103a)) {
                    FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity = this.f44104b;
                    FastPassInfoActivity.Companion companion = FastPassInfoActivity.INSTANCE;
                    C4448t.c(this.f44103a);
                    fastPassNonStandardDetailActivity.startActivity(companion.a(fastPassNonStandardDetailActivity, this.f44103a));
                    return;
                }
                C2475x c2475x = C2475x.f23248a;
                FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity2 = this.f44104b;
                C4448t.c(this.f44103a);
                c2475x.a(fastPassNonStandardDetailActivity2, this.f44103a);
                return;
            }
            List<FastPassNonStandardEntitlementV3> listFf = this.f44103a.ff();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFf) {
                if (((FastPassNonStandardEntitlementV3) obj).getUseStatus() == EnumC1457q.BOOKED) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((FastPassNonStandardEntitlementV3) it.next()).getEntitlementId());
            }
            if (!arrayList2.isEmpty()) {
                String strV4 = this.f44104b.V4();
                if (strV4 != null) {
                    r.g(this.f44104b.U4(), new Ka.a[]{this.f44104b.T4().h(strV4, arrayList2)}, v.FULL_SCREEN, null, 4, null);
                    return;
                }
                return;
            }
            C4448t.c(this.f44103a);
            if (A.j(this.f44103a)) {
                FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity3 = this.f44104b;
                FastPassInfoActivity.Companion companion2 = FastPassInfoActivity.INSTANCE;
                C4448t.c(this.f44103a);
                fastPassNonStandardDetailActivity3.startActivity(companion2.a(fastPassNonStandardDetailActivity3, this.f44103a));
                return;
            }
            C2475x c2475x2 = C2475x.f23248a;
            FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity4 = this.f44104b;
            C4448t.c(this.f44103a);
            c2475x2.a(fastPassNonStandardDetailActivity4, this.f44103a);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FastPassNonStandardInfoV2 f44105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FastPassNonStandardDetailActivity f44106b;

        public e(FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
            this.f44105a = fastPassNonStandardInfoV2;
            this.f44106b = fastPassNonStandardDetailActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String refundHtmlText = this.f44105a.getRefundHtmlText();
            if (refundHtmlText != null) {
                FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity = this.f44106b;
                fastPassNonStandardDetailActivity.startActivity(WebViewActivity.Companion.b(WebViewActivity.INSTANCE, fastPassNonStandardDetailActivity, refundHtmlText, false, null, 12, null));
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC5110y abstractC5110y = FastPassNonStandardDetailActivity.this.binding;
            AbstractC5110y abstractC5110y2 = null;
            if (abstractC5110y == null) {
                C4448t.w("binding");
                abstractC5110y = null;
            }
            if (abstractC5110y.f54365O.g()) {
                AbstractC5110y abstractC5110y3 = FastPassNonStandardDetailActivity.this.binding;
                if (abstractC5110y3 == null) {
                    C4448t.w("binding");
                    abstractC5110y3 = null;
                }
                abstractC5110y3.f54363M.setImageResource(R$drawable.icon_accordion_01);
                AbstractC5110y abstractC5110y4 = FastPassNonStandardDetailActivity.this.binding;
                if (abstractC5110y4 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5110y2 = abstractC5110y4;
                }
                abstractC5110y2.f54365O.c();
                return;
            }
            AbstractC5110y abstractC5110y5 = FastPassNonStandardDetailActivity.this.binding;
            if (abstractC5110y5 == null) {
                C4448t.w("binding");
                abstractC5110y5 = null;
            }
            abstractC5110y5.f54363M.setImageResource(R$drawable.icon_accordion_02);
            AbstractC5110y abstractC5110y6 = FastPassNonStandardDetailActivity.this.binding;
            if (abstractC5110y6 == null) {
                C4448t.w("binding");
            } else {
                abstractC5110y2 = abstractC5110y6;
            }
            abstractC5110y2.f54365O.e();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC5110y abstractC5110y = FastPassNonStandardDetailActivity.this.binding;
            AbstractC5110y abstractC5110y2 = null;
            if (abstractC5110y == null) {
                C4448t.w("binding");
                abstractC5110y = null;
            }
            if (abstractC5110y.f54370T.g()) {
                AbstractC5110y abstractC5110y3 = FastPassNonStandardDetailActivity.this.binding;
                if (abstractC5110y3 == null) {
                    C4448t.w("binding");
                    abstractC5110y3 = null;
                }
                abstractC5110y3.f54368R.setImageResource(R$drawable.icon_accordion_01);
                AbstractC5110y abstractC5110y4 = FastPassNonStandardDetailActivity.this.binding;
                if (abstractC5110y4 == null) {
                    C4448t.w("binding");
                } else {
                    abstractC5110y2 = abstractC5110y4;
                }
                abstractC5110y2.f54370T.c();
                return;
            }
            AbstractC5110y abstractC5110y5 = FastPassNonStandardDetailActivity.this.binding;
            if (abstractC5110y5 == null) {
                C4448t.w("binding");
                abstractC5110y5 = null;
            }
            abstractC5110y5.f54368R.setImageResource(R$drawable.icon_accordion_02);
            AbstractC5110y abstractC5110y6 = FastPassNonStandardDetailActivity.this.binding;
            if (abstractC5110y6 == null) {
                C4448t.w("binding");
            } else {
                abstractC5110y2 = abstractC5110y6;
            }
            abstractC5110y2.f54370T.e();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((FastPassNonStandardEntitlementV3) t10).getTicketNo(), ((FastPassNonStandardEntitlementV3) t11).getTicketNo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String S4(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
        return fastPassNonStandardDetailActivity.getIntent().getStringExtra("key_entitlement_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String V4() {
        return (String) this.entitlementId.getValue();
    }

    private final n X4() {
        return (n) this.transitionType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y4(final FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, final FastPassNonStandardInfoV2 fastPassNonStandardInfoV2) {
        int i10;
        String string;
        String str;
        String string2;
        String str2;
        AbstractC5110y abstractC5110y = fastPassNonStandardDetailActivity.binding;
        AbstractC5110y abstractC5110y2 = null;
        if (abstractC5110y == null) {
            C4448t.w("binding");
            abstractC5110y = null;
        }
        Button buttonFastpass = abstractC5110y.f54380z;
        C4448t.e(buttonFastpass, "buttonFastpass");
        C4448t.c(fastPassNonStandardInfoV2);
        buttonFastpass.setVisibility(!Q0.w(fastPassNonStandardInfoV2) && !A.y(fastPassNonStandardInfoV2) ? 0 : 8);
        AbstractC5110y abstractC5110y3 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y3 == null) {
            C4448t.w("binding");
            abstractC5110y3 = null;
        }
        LinearLayout menuButtonContainer = abstractC5110y3.f54359I;
        C4448t.e(menuButtonContainer, "menuButtonContainer");
        AbstractC5110y abstractC5110y4 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y4 == null) {
            C4448t.w("binding");
            abstractC5110y4 = null;
        }
        LinearLayout menuButtonContainer2 = abstractC5110y4.f54359I;
        C4448t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(t1.a(menuButtonContainer2) ? 0 : 8);
        AbstractC5110y abstractC5110y5 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y5 == null) {
            C4448t.w("binding");
            abstractC5110y5 = null;
        }
        Button buttonFastpass2 = abstractC5110y5.f54380z;
        C4448t.e(buttonFastpass2, "buttonFastpass");
        buttonFastpass2.setOnClickListener(new d(fastPassNonStandardInfoV2, fastPassNonStandardDetailActivity));
        AbstractC5110y abstractC5110y6 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y6 == null) {
            C4448t.w("binding");
            abstractC5110y6 = null;
        }
        Button buttonRefund = abstractC5110y6.f54351A;
        C4448t.e(buttonRefund, "buttonRefund");
        buttonRefund.setVisibility(A.w(fastPassNonStandardInfoV2) && A.j(fastPassNonStandardInfoV2) ? 0 : 8);
        AbstractC5110y abstractC5110y7 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y7 == null) {
            C4448t.w("binding");
            abstractC5110y7 = null;
        }
        Button buttonRefund2 = abstractC5110y7.f54351A;
        C4448t.e(buttonRefund2, "buttonRefund");
        buttonRefund2.setOnClickListener(new e(fastPassNonStandardInfoV2, fastPassNonStandardDetailActivity));
        EnumC1456p fastPassNonStandardType = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType == null ? -1 : b.f44100a[fastPassNonStandardType.ordinal()]) {
            case 1:
                i10 = R$drawable.img_ticket_detail_priority_today;
                break;
            case 2:
            case 3:
                i10 = R$drawable.img_ticket_detail_dpa_priority_today;
                break;
            case 4:
                i10 = R$drawable.img_ticket_detail_priority_after;
                break;
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$drawable.img_ticket_detail_dpa_priority_after;
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                i10 = R$drawable.img_ticket_detail_dpa_priority_todays_refund;
                break;
            default:
                i10 = R$drawable.icon_attraction_01;
                break;
        }
        AbstractC5110y abstractC5110y8 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y8 == null) {
            C4448t.w("binding");
            abstractC5110y8 = null;
        }
        abstractC5110y8.f54357G.setImageResource(i10);
        AbstractC5110y abstractC5110y9 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y9 == null) {
            C4448t.w("binding");
            abstractC5110y9 = null;
        }
        TextView caution = abstractC5110y9.f54352B;
        C4448t.e(caution, "caution");
        caution.setVisibility(8);
        EnumC1456p fastPassNonStandardType2 = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType2 == null ? -1 : b.f44100a[fastPassNonStandardType2.ordinal()]) {
            case 1:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_today_fast_pass);
                str = string;
                break;
            case 2:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_today_premier_access);
                str = string;
                break;
            case 3:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_today_premier_access_and_refund);
                str = string;
                break;
            case 4:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_future_fast_pass);
                str = string;
                break;
            case 5:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_future_premier_access);
                str = string;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_future_premier_access_and_refund);
                str = string;
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 11:
                str = null;
                break;
            case 9:
            case 10:
                string = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_detail_how_to_use_multiexp);
                str = string;
                break;
            default:
                string = "";
                str = string;
                break;
        }
        AbstractC5110y abstractC5110y10 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y10 == null) {
            C4448t.w("binding");
            abstractC5110y10 = null;
        }
        ReservationExplanationItemView.e(abstractC5110y10.f54356F, R$string.label_fastpass_nonstandard_detail_how_to_use_title, str, false, 4, null);
        EnumC1456p fastPassNonStandardType3 = fastPassNonStandardInfoV2.getFastPassNonStandardType();
        switch (fastPassNonStandardType3 == null ? -1 : b.f44100a[fastPassNonStandardType3.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 9:
            case 10:
                string2 = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_expiration_date_today);
                str2 = string2;
                break;
            case 4:
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                string2 = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_expiration_date_future);
                str2 = string2;
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                string2 = fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_nonstandard_expiration_date_refund);
                str2 = string2;
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            default:
                str2 = null;
                break;
        }
        AbstractC5110y abstractC5110y11 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y11 == null) {
            C4448t.w("binding");
            abstractC5110y11 = null;
        }
        ReservationExplanationItemView expirationDate = abstractC5110y11.f54355E;
        C4448t.e(expirationDate, "expirationDate");
        expirationDate.setVisibility(fastPassNonStandardInfoV2.getFastPassNonStandardType() != EnumC1456p.REFUND_ENTERTAINMENT && fastPassNonStandardInfoV2.getFastPassNonStandardType() != EnumC1456p.REFUND_DECIDED ? 0 : 8);
        AbstractC5110y abstractC5110y12 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y12 == null) {
            C4448t.w("binding");
            abstractC5110y12 = null;
        }
        ReservationExplanationItemView expirationDate2 = abstractC5110y12.f54355E;
        C4448t.e(expirationDate2, "expirationDate");
        if (expirationDate2.getVisibility() == 0) {
            AbstractC5110y abstractC5110y13 = fastPassNonStandardDetailActivity.binding;
            if (abstractC5110y13 == null) {
                C4448t.w("binding");
                abstractC5110y13 = null;
            }
            ReservationExplanationItemView.f(abstractC5110y13.f54355E, str2, A.g(fastPassNonStandardInfoV2, fastPassNonStandardDetailActivity), false, 4, null);
        }
        AbstractC5110y abstractC5110y14 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y14 == null) {
            C4448t.w("binding");
            abstractC5110y14 = null;
        }
        abstractC5110y14.f54376Z.setText(A.r(fastPassNonStandardInfoV2, fastPassNonStandardDetailActivity));
        AbstractC5110y abstractC5110y15 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y15 == null) {
            C4448t.w("binding");
            abstractC5110y15 = null;
        }
        TextView description = abstractC5110y15.f54354D;
        C4448t.e(description, "description");
        f1.j(description, fastPassNonStandardInfoV2.getCaution());
        AbstractC5110y abstractC5110y16 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y16 == null) {
            C4448t.w("binding");
            abstractC5110y16 = null;
        }
        ReservationExplanationItemView.e(abstractC5110y16.f54374X, R$string.label_fastpass_use_ticket_num_title, fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_use_ticket_num, Integer.valueOf(fastPassNonStandardInfoV2.ff().size())), false, 4, null);
        AbstractC5110y abstractC5110y17 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y17 == null) {
            C4448t.w("binding");
            abstractC5110y17 = null;
        }
        abstractC5110y17.f54375Y.removeAllViews();
        List listT0 = C4423q.T0(fastPassNonStandardInfoV2.ff(), new h());
        AbstractC5110y abstractC5110y18 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y18 == null) {
            C4448t.w("binding");
            abstractC5110y18 = null;
        }
        LinearLayout ticketsContainer = abstractC5110y18.f54375Y;
        C4448t.e(ticketsContainer, "ticketsContainer");
        C5738p0.A(listT0, ticketsContainer, new Ka.l() { // from class: c9.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.Z4(this.f23198a, fastPassNonStandardInfoV2, (FastPassNonStandardEntitlementV3) obj);
            }
        });
        boolean zY = A.y(fastPassNonStandardInfoV2);
        boolean z10 = str == null || s.i0(str);
        AbstractC5110y abstractC5110y19 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y19 == null) {
            C4448t.w("binding");
            abstractC5110y19 = null;
        }
        TextView attractionListLabel = abstractC5110y19.f54378x;
        C4448t.e(attractionListLabel, "attractionListLabel");
        attractionListLabel.setVisibility(!zY ? 0 : 8);
        AbstractC5110y abstractC5110y20 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y20 == null) {
            C4448t.w("binding");
            abstractC5110y20 = null;
        }
        int i11 = 4;
        abstractC5110y20.f54372V.setVisibility((zY && z10) ? 4 : 0);
        AbstractC5110y abstractC5110y21 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y21 == null) {
            C4448t.w("binding");
            abstractC5110y21 = null;
        }
        View view = abstractC5110y21.f54377w;
        if (zY) {
            i11 = 8;
        } else if (!z10) {
            i11 = 0;
        }
        view.setVisibility(i11);
        AbstractC5110y abstractC5110y22 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y22 == null) {
            C4448t.w("binding");
            abstractC5110y22 = null;
        }
        abstractC5110y22.f54364N.removeAllViews();
        AbstractC5110y abstractC5110y23 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y23 == null) {
            C4448t.w("binding");
            abstractC5110y23 = null;
        }
        abstractC5110y23.f54369S.removeAllViews();
        List<M7.a> listA = fastPassNonStandardInfoV2.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((M7.a) obj).getParkType() == N.TDL) {
                arrayList.add(obj);
            }
        }
        List<M7.a> listA2 = fastPassNonStandardInfoV2.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA2) {
            if (((M7.a) obj2).getParkType() == N.TDS) {
                arrayList2.add(obj2);
            }
        }
        AbstractC5110y abstractC5110y24 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y24 == null) {
            C4448t.w("binding");
            abstractC5110y24 = null;
        }
        ConstraintLayout tdlAttractionsContainer = abstractC5110y24.f54362L;
        C4448t.e(tdlAttractionsContainer, "tdlAttractionsContainer");
        tdlAttractionsContainer.setVisibility(!arrayList.isEmpty() && !A.y(fastPassNonStandardInfoV2) ? 0 : 8);
        AbstractC5110y abstractC5110y25 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y25 == null) {
            C4448t.w("binding");
            abstractC5110y25 = null;
        }
        ConstraintLayout tdsAttractionsContainer = abstractC5110y25.f54367Q;
        C4448t.e(tdsAttractionsContainer, "tdsAttractionsContainer");
        tdsAttractionsContainer.setVisibility(!arrayList2.isEmpty() && !A.y(fastPassNonStandardInfoV2) ? 0 : 8);
        N parkType = fastPassNonStandardDetailActivity.X2().getStore().b().getParkType();
        int i12 = parkType != null ? b.f44101b[parkType.ordinal()] : -1;
        if (i12 != 1) {
            if (i12 == 2) {
                AbstractC5110y abstractC5110y26 = fastPassNonStandardDetailActivity.binding;
                if (abstractC5110y26 == null) {
                    C4448t.w("binding");
                    abstractC5110y26 = null;
                }
                abstractC5110y26.f54368R.setImageResource(R$drawable.icon_accordion_02);
                AbstractC5110y abstractC5110y27 = fastPassNonStandardDetailActivity.binding;
                if (abstractC5110y27 == null) {
                    C4448t.w("binding");
                    abstractC5110y27 = null;
                }
                abstractC5110y27.f54370T.e();
            }
            G g10 = G.f62060a;
        } else {
            AbstractC5110y abstractC5110y28 = fastPassNonStandardDetailActivity.binding;
            if (abstractC5110y28 == null) {
                C4448t.w("binding");
                abstractC5110y28 = null;
            }
            abstractC5110y28.f54363M.setImageResource(R$drawable.icon_accordion_02);
            AbstractC5110y abstractC5110y29 = fastPassNonStandardDetailActivity.binding;
            if (abstractC5110y29 == null) {
                C4448t.w("binding");
                abstractC5110y29 = null;
            }
            abstractC5110y29.f54365O.e();
            G g11 = G.f62060a;
        }
        AbstractC5110y abstractC5110y30 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y30 == null) {
            C4448t.w("binding");
            abstractC5110y30 = null;
        }
        LinearLayout tdlAttractionsList = abstractC5110y30.f54364N;
        C4448t.e(tdlAttractionsList, "tdlAttractionsList");
        C5738p0.A(arrayList, tdlAttractionsList, new Ka.l() { // from class: c9.U
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return FastPassNonStandardDetailActivity.a5(this.f23200a, (M7.a) obj3);
            }
        });
        AbstractC5110y abstractC5110y31 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y31 == null) {
            C4448t.w("binding");
            abstractC5110y31 = null;
        }
        LinearLayout tdsAttractionsList = abstractC5110y31.f54369S;
        C4448t.e(tdsAttractionsList, "tdsAttractionsList");
        C5738p0.A(arrayList2, tdsAttractionsList, new Ka.l() { // from class: c9.V
            @Override // Ka.l
            public final Object invoke(Object obj3) {
                return FastPassNonStandardDetailActivity.b5(this.f23201a, (M7.a) obj3);
            }
        });
        AbstractC5110y abstractC5110y32 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y32 == null) {
            C4448t.w("binding");
            abstractC5110y32 = null;
        }
        TextView tdlAttractionsTitle = abstractC5110y32.f54366P;
        C4448t.e(tdlAttractionsTitle, "tdlAttractionsTitle");
        tdlAttractionsTitle.setOnClickListener(fastPassNonStandardDetailActivity.new f());
        AbstractC5110y abstractC5110y33 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y33 == null) {
            C4448t.w("binding");
            abstractC5110y33 = null;
        }
        TextView tdsAttractionsTitle = abstractC5110y33.f54371U;
        C4448t.e(tdsAttractionsTitle, "tdsAttractionsTitle");
        tdsAttractionsTitle.setOnClickListener(fastPassNonStandardDetailActivity.new g());
        AbstractC5110y abstractC5110y34 = fastPassNonStandardDetailActivity.binding;
        if (abstractC5110y34 == null) {
            C4448t.w("binding");
        } else {
            abstractC5110y2 = abstractC5110y34;
        }
        FrameLayout container = abstractC5110y2.f54353C;
        C4448t.e(container, "container");
        container.setVisibility(0);
        C4877d.f51552a.k(fastPassNonStandardDetailActivity, A.y(fastPassNonStandardInfoV2) ? EnumC4875b.FASTPASS_REFUND : EnumC4875b.FASTPASS_DETAIL_PRIORITY_TICKET);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    public static final i0 Z4(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, FastPassNonStandardInfoV2 fastPassNonStandardInfoV2, FastPassNonStandardEntitlementV3 it) {
        boolean z10;
        C4448t.f(it, "it");
        i0 i0Var = new i0(fastPassNonStandardDetailActivity, null, 0, 6, null);
        if (fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.TODAY_FASTPASS || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.TODAY_PREMIER_ACCESS || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.TODAY_PREMIER_ACCESS_AND_REFUND || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.FUTURE_PREMIER_ACCESS || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.FUTURE_PREMIER_ACCESS_AND_REFUND || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.FUTURE_FASTPASS || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.MULTIEXP_USE_DECIDED) {
            z10 = it.Ln() > 1;
        }
        i0Var.setNeedRedemption(z10);
        i0Var.setFastPassNonStandardEntitlement(it);
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2453a a5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, M7.a it) {
        C4448t.f(it, "it");
        C2453a c2453a = new C2453a(fastPassNonStandardDetailActivity, null, 0, 6, null);
        c2453a.setFacilityBase(it);
        return c2453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2453a b5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, M7.a it) {
        C4448t.f(it, "it");
        C2453a c2453a = new C2453a(fastPassNonStandardDetailActivity, null, 0, 6, null);
        c2453a.setFacilityBase(it);
        return c2453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            fastPassNonStandardDetailActivity.v4(fastPassNonStandardDetailActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            fastPassNonStandardDetailActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, A8.a aVar) {
        fastPassNonStandardDetailActivity.q();
        r.g(fastPassNonStandardDetailActivity.U4(), new Ka.a[]{fastPassNonStandardDetailActivity.T4().d()}, null, null, 6, null);
        String string = C5742s.J(aVar.getError()) ? fastPassNonStandardDetailActivity.getString(R$string.label_fastpass_update_reason_failed) : "";
        C4448t.c(string);
        M.s(fastPassNonStandardDetailActivity, aVar.getError(), new Ka.a() { // from class: c9.W
            @Override // Ka.a
            public final Object invoke() {
                return FastPassNonStandardDetailActivity.i5();
            }
        }, new Ka.a() { // from class: c9.X
            @Override // Ka.a
            public final Object invoke() {
                return FastPassNonStandardDetailActivity.j5();
            }
        }, jp.tokyodisneyresort.portalapp.utils.N.DIALOG, string, false, 64, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, String str) {
        if (str != null) {
            fastPassNonStandardDetailActivity.getIntent().putExtra("key_offered_entitlement_id_nonstandard_detail", str);
            fastPassNonStandardDetailActivity.setResult(-1, fastPassNonStandardDetailActivity.getIntent());
            fastPassNonStandardDetailActivity.finish();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n n5(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity) {
        Serializable serializableExtra = fastPassNonStandardDetailActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    public final B0 T4() {
        B0 b10 = this.actionCreator;
        if (b10 != null) {
            return b10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5110y abstractC5110y = this.binding;
        if (abstractC5110y == null) {
            C4448t.w("binding");
            abstractC5110y = null;
        }
        return abstractC5110y.o();
    }

    public final r<FastPassNonStandardDetailScreen> U4() {
        r<FastPassNonStandardDetailScreen> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final FastPassNonStandardDetailScreenStoreWrapper W4() {
        FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper = this.storeWrapper;
        if (fastPassNonStandardDetailScreenStoreWrapper != null) {
            return fastPassNonStandardDetailScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarX4 = X4();
        if (nVarX4 != null) {
            nVarX4.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p269u7.a.INSTANCE.a(this).h(new C3667a2()).a(this);
        AbstractC5110y abstractC5110y = (AbstractC5110y) androidx.databinding.f.g(this, R$layout.activity_fastpass_nonstandard_detail);
        this.binding = abstractC5110y;
        if (abstractC5110y == null) {
            C4448t.w("binding");
            abstractC5110y = null;
        }
        FrameLayout container = abstractC5110y.f54353C;
        C4448t.e(container, "container");
        container.setVisibility(8);
        AbstractC5110y abstractC5110y2 = this.binding;
        if (abstractC5110y2 == null) {
            C4448t.w("binding");
            abstractC5110y2 = null;
        }
        ImageButton buttonBack = abstractC5110y2.f54379y;
        C4448t.e(buttonBack, "buttonBack");
        buttonBack.setOnClickListener(new c());
        String strV4 = V4();
        if (strV4 != null) {
            r.g(U4(), new Ka.a[]{T4().f(strV4)}, null, null, 6, null);
        }
        U.x1(W2(), "StandbyPass_MultiExperienceTicketDetail", null, 2, null);
        n nVarX4 = X4();
        if (nVarX4 != null) {
            nVarX4.c(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        y4();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = W4().getStore().f1293c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: c9.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.Y4(this.f23203a, (FastPassNonStandardInfoV2) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: c9.a0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.c5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = W4().getStore().f1292b.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: c9.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.d5(this.f23208a, (RequestStatus) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: c9.c0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.e5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C4448t.w("compositeSubscription");
            bVar4 = null;
        }
        hc.a<A8.a<FastPassNonStandardDetailScreen>> aVar = W4().getStore().f1295e;
        final Ka.l lVar3 = new Ka.l() { // from class: c9.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.f5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar.k(new Xb.d() { // from class: c9.e0
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassNonStandardDetailActivity.g5(lVar3, obj);
            }
        }).f(new E0());
        final Ka.l lVar4 = new Ka.l() { // from class: c9.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.h5(this.f23214a, (A8.a) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: c9.g0
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.k5(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C4448t.w("compositeSubscription");
        } else {
            bVar3 = bVar5;
        }
        Tb.c<R> cVarF4 = W4().getStore().f1297g.f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: c9.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassNonStandardDetailActivity.l5(this.f23196a, (String) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: c9.S
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassNonStandardDetailActivity.m5(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar3, hVarV4);
    }
}
