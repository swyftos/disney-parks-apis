package jp.tokyodisneyresort.portalapp.ui.creditcard;

import D8.C0301c;
import I8.q0;
import L8.I;
import L8.Y;
import R8.H;
import Tb.h;
import U7.C1946s;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.B;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.K0;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.veritrans.VeriTransApiException;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.n;
import p066w8.RequestStatus;
import p066w8.q;
import p066w8.s;
import p066w8.u;
import p070x8.C1848w;
import p079za.G;
import p079za.k;
import p079za.l;
import x7.i;

/* JADX INFO: compiled from: CreditInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00109\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u0010\u0004\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010G\u001a\u0004\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "<init>", "()V", "", "label", "Lza/G;", "f5", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "v0", "b0", "P0", "H0", "Landroid/view/View;", "V2", "()Landroid/view/View;", "onStart", "onStop", "finish", "Lx7/i;", "F", "Lx7/i;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/common/NoSwipeViewPager;", "G", "Ljp/tokyodisneyresort/portalapp/ui/common/NoSwipeViewPager;", "creditInfoViewPager", "Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "d5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;)V", "storeWrapper", "Lx8/w;", "I", "Lx8/w;", "b5", "()Lx8/w;", "setActionCreator", "(Lx8/w;)V", "actionCreator", "Lw8/q;", "LD8/c;", "J", "Lw8/q;", "c5", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "V", "Lic/b;", "subscription", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/b;", "W", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/b;", "creditInfoPagerAdapter", "Lta/n;", "X", "Lza/k;", "e5", "()Lta/n;", "transitionType", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class CreditInfoActivity extends q0 implements a.InterfaceC0097a {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private i binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private NoSwipeViewPager creditInfoViewPager;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public CreditInfoScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public C1848w actionCreator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public q<C0301c> asyncDispatcher;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private ic.b subscription;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.creditcard.b creditInfoPagerAdapter = new jp.tokyodisneyresort.portalapp.ui.creditcard.b(this);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: R8.a
        @Override // Ka.a
        public final Object invoke() {
            return CreditInfoActivity.D5(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lta/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lta/n;)Landroid/content/Intent;", "", "KEY_RESULT_CREDIT_CARD_INFO_EXISTS", "Ljava/lang/String;", "KEY_TRANSITION_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i, Object obj) {
            if ((i & 2) != 0) {
                nVar = n.e.b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C1346t.f(context, "context");
            C1346t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) CreditInfoActivity.class);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.a.values().length];
            try {
                iArr[p058ta.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p058ta.a.CREDIT_EDIT_STEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$d", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends B {
        d() {
            super(true);
        }

        public void handleOnBackPressed() {
            NoSwipeViewPager noSwipeViewPager = CreditInfoActivity.this.creditInfoViewPager;
            NoSwipeViewPager noSwipeViewPager2 = null;
            if (noSwipeViewPager == null) {
                C1346t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            int currentItem = noSwipeViewPager.getCurrentItem();
            if (currentItem == p058ta.a.CREDIT_ADD_STEP.getPosition() || currentItem == p058ta.a.CREDIT_EDIT_STEP.getPosition()) {
                NoSwipeViewPager noSwipeViewPager3 = CreditInfoActivity.this.creditInfoViewPager;
                if (noSwipeViewPager3 == null) {
                    C1346t.w("creditInfoViewPager");
                } else {
                    noSwipeViewPager2 = noSwipeViewPager3;
                }
                noSwipeViewPager2.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
                H hV = CreditInfoActivity.this.creditInfoPagerAdapter.getCurrentInputView();
                if (hV != null) {
                    hV.W();
                }
            } else if (currentItem == p058ta.a.CREDIT_CONFIRM_STEP.getPosition()) {
                Intent intent = new Intent();
                intent.putExtra("key_result_credit_card_info_exists", ((C0301c) CreditInfoActivity.this.d5().getStore().b()).getIsCardExists());
                if (((C0301c) CreditInfoActivity.this.d5().getStore().b()).getIsCardChanged()) {
                    CreditInfoActivity.this.setResult(-1, intent);
                } else {
                    CreditInfoActivity.this.setResult(0, intent);
                }
            }
            CreditInfoActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A5(CreditInfoActivity creditInfoActivity, Boolean bool) {
        if (bool.booleanValue()) {
            q.g(creditInfoActivity.c5(), new Ka.a[]{creditInfoActivity.b5().f()}, null, null, 6, null);
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            ViewDataBinding viewDataBinding = creditInfoActivity.binding;
            if (viewDataBinding == null) {
                C1346t.w("binding");
                viewDataBinding = null;
            }
            View viewO = viewDataBinding.o();
            C1346t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R.string.label_credit_info_delete_complete_message, 0, 0, 8, null).Q();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G C5(CreditInfoActivity creditInfoActivity, Boolean bool) {
        creditInfoActivity.creditInfoPagerAdapter.y(bool.booleanValue());
        if (C1346t.a(bool, Boolean.FALSE)) {
            NoSwipeViewPager noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C1346t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
        }
        if (bool.booleanValue()) {
            w7.d.a.k(creditInfoActivity, w7.b.z0);
        } else {
            w7.d.a.k(creditInfoActivity, w7.b.B0);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n D5(CreditInfoActivity creditInfoActivity) {
        Serializable serializableExtra = creditInfoActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    private final n e5() {
        return (n) this.transitionType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f5(String label) {
        if (C1346t.a(label, getString(R.string.label_card_delete))) {
            q.g(c5(), new Ka.a[]{b5().j()}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G g5(CreditInfoActivity creditInfoActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(creditInfoActivity.getString(R.string.label_credit_delete_message));
        String string = creditInfoActivity.getString(R.string.label_card_delete);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(CreditInfoActivity creditInfoActivity, String it) {
        C1346t.f(it, "it");
        creditInfoActivity.f5(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(CreditInfoActivity creditInfoActivity) {
        NoSwipeViewPager noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C1346t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(CreditInfoActivity creditInfoActivity, p058ta.a creditStep, String cardNumber, String cardHolder, String expiryDate, String securityCode) {
        C1346t.f(creditStep, "creditStep");
        C1346t.f(cardNumber, "cardNumber");
        C1346t.f(cardHolder, "cardHolder");
        C1346t.f(expiryDate, "expiryDate");
        C1346t.f(securityCode, "securityCode");
        if (((C0301c) creditInfoActivity.d5().getStore().b()).getRequestStatus().d() != s.REQUESTING) {
            q.g(creditInfoActivity.c5(), new Ka.a[]{creditInfoActivity.b5().l(creditStep, cardNumber, cardHolder, expiryDate, securityCode)}, u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(CreditInfoActivity creditInfoActivity, CreditCardResponse creditCardResponse) {
        creditInfoActivity.creditInfoPagerAdapter.z(creditCardResponse);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G n5(CreditInfoActivity creditInfoActivity, p058ta.a aVar) {
        NoSwipeViewPager noSwipeViewPager;
        ViewDataBinding viewDataBinding;
        int i = aVar == null ? -1 : b.a[aVar.ordinal()];
        ViewDataBinding viewDataBinding2 = null;
        if (i == -1) {
            noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C1346t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            viewDataBinding = creditInfoActivity.binding;
            if (viewDataBinding == null) {
                C1346t.w("binding");
            } else {
                viewDataBinding2 = viewDataBinding;
            }
            View viewO = viewDataBinding2.o();
            C1346t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R.string.label_credit_info_edit_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        } else if (i == 1) {
            NoSwipeViewPager noSwipeViewPager2 = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager2 == null) {
                C1346t.w("creditInfoViewPager");
                noSwipeViewPager2 = null;
            }
            noSwipeViewPager2.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion2 = ShortMessage.INSTANCE;
            ViewDataBinding viewDataBinding3 = creditInfoActivity.binding;
            if (viewDataBinding3 == null) {
                C1346t.w("binding");
            } else {
                viewDataBinding2 = viewDataBinding3;
            }
            View viewO2 = viewDataBinding2.o();
            C1346t.e(viewO2, "getRoot(...)");
            ShortMessage.Companion.d(companion2, viewO2, R.string.label_credit_info_new_regist_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        } else if (i == 2) {
            noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C1346t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion3 = ShortMessage.INSTANCE;
            viewDataBinding = creditInfoActivity.binding;
            if (viewDataBinding == null) {
                C1346t.w("binding");
            } else {
                viewDataBinding2 = viewDataBinding;
            }
            View viewO3 = viewDataBinding2.o();
            C1346t.e(viewO3, "getRoot(...)");
            ShortMessage.Companion.d(companion3, viewO3, R.string.label_credit_info_edit_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean q5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G r5(final CreditInfoActivity creditInfoActivity, final B8.a aVar) {
        String strG;
        O7.a aVarA;
        q.g(creditInfoActivity.c5(), new Ka.a[]{creditInfoActivity.b5().h()}, null, null, 6, null);
        I loadingDialogFragment = creditInfoActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.P(true);
        }
        creditInfoActivity.E0(null);
        Throwable error = aVar.getError();
        if (error instanceof ApiException) {
            ApiException apiExceptionA = C1946s.a(aVar);
            if (apiExceptionA != null ? apiExceptionA.c(new String[]{"error.payment.internalCredit", "error.payment.rateLimited"}) : false) {
                String string = creditInfoActivity.getString(R.string.label_snack_bar_title_error);
                C1346t.e(string, "getString(...)");
                ApiException apiExceptionA2 = C1946s.a(aVar);
                if (apiExceptionA2 == null || (aVarA = apiExceptionA2.a()) == null || (strG = C1946s.g(aVarA, creditInfoActivity, false, null, 6, null)) == null) {
                    strG = "";
                }
                X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string, strG, new Ka.a() { // from class: R8.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return CreditInfoActivity.s5();
                    }
                }, null)));
            }
        } else if (error instanceof VeriTransApiException) {
            VeriTransApiException veriTransApiExceptionL = C1946s.l(aVar);
            if (veriTransApiExceptionL != null ? veriTransApiExceptionL.b(new String[]{"system_error", "invalid_lang", "digit_check_error", "invalid_card_number", "invalid_cardholder_name", "invalid_card_expire", "invalid_security_code", "invalid_token_api_key", "invalid_request_format", "missing_card_number", "missing_card_expire", "missing_token_api_key", "unauthorized_merchant"}) : false) {
                Y yB = Y.INSTANCE.b(new Ka.l() { // from class: R8.m
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return CreditInfoActivity.t5(aVar, creditInfoActivity, (Y.a) obj);
                    }
                });
                yB.o(new Ka.l() { // from class: R8.n
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return CreditInfoActivity.u5(this.a, (String) obj);
                    }
                });
                yB.N(creditInfoActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            }
        } else {
            Throwable error2 = aVar.getError();
            Ka.a aVar2 = new Ka.a() { // from class: R8.o
                @Override // Ka.a
                public final Object invoke() {
                    return CreditInfoActivity.v5();
                }
            };
            Ka.a aVar3 = new Ka.a() { // from class: R8.p
                @Override // Ka.a
                public final Object invoke() {
                    return CreditInfoActivity.w5(this.a, aVar);
                }
            };
            L l = L.DIALOG;
            String string2 = creditInfoActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.s(creditInfoActivity, error2, aVar2, aVar3, l, string2, false, 64, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G t5(B8.a aVar, CreditInfoActivity creditInfoActivity, Y.a build) {
        String strD;
        I7.d dVarA;
        C1346t.f(build, "$this$build");
        build.c(true);
        VeriTransApiException veriTransApiExceptionL = C1946s.l(aVar);
        if (veriTransApiExceptionL == null || (dVarA = veriTransApiExceptionL.a()) == null || (strD = C1946s.d(dVarA, creditInfoActivity)) == null) {
            strD = "";
        }
        build.f(strD);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5(CreditInfoActivity creditInfoActivity, String it) {
        C1346t.f(it, "it");
        creditInfoActivity.f5(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(CreditInfoActivity creditInfoActivity, B8.a aVar) {
        q<C0301c> qVarC5 = creditInfoActivity.c5();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarC5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(CreditInfoActivity creditInfoActivity, RequestStatus requestStatus) {
        u uVarC = requestStatus.c();
        u uVar = u.FULL_SCREEN;
        if (uVarC == uVar && requestStatus.d() == s.REQUESTING) {
            creditInfoActivity.x4(creditInfoActivity);
        } else if (requestStatus.c() == uVar && requestStatus.d() == s.SUCCEEDED) {
            creditInfoActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0097a
    public void H0() {
        Intent intent = new Intent();
        intent.putExtra("key_result_credit_card_info_exists", ((C0301c) d5().getStore().b()).getIsCardExists());
        if (((C0301c) d5().getStore().b()).getIsCardChanged()) {
            setResult(-1, intent);
        } else {
            setResult(0, intent);
        }
        onBackPressed();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0097a
    public void P0() {
        Y yB = Y.INSTANCE.b(new Ka.l() { // from class: R8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.g5(this.a, (Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: R8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.h5(this.a, (String) obj);
            }
        });
        yB.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    @Override // I8.q0
    public View V2() {
        ViewPager viewPager = this.creditInfoViewPager;
        if (viewPager != null) {
            return viewPager;
        }
        C1346t.w("creditInfoViewPager");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0097a
    public void b0() {
        NoSwipeViewPager noSwipeViewPager = this.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C1346t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_EDIT_STEP.getPosition());
        H hV = this.creditInfoPagerAdapter.getCurrentInputView();
        if (hV != null) {
            hV.W();
        }
    }

    public final C1848w b5() {
        C1848w c1848w = this.actionCreator;
        if (c1848w != null) {
            return c1848w;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<C0301c> c5() {
        q<C0301c> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final CreditInfoScreenStoreWrapper d5() {
        CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper = this.storeWrapper;
        if (creditInfoScreenStoreWrapper != null) {
            return creditInfoScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        n nVarE5 = e5();
        if (nVarE5 != null) {
            nVarE5.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        x4(this);
        i iVarG = f.g(this, R.layout.activity_creditcard_info);
        this.binding = iVarG;
        NoSwipeViewPager noSwipeViewPager = null;
        if (iVarG == null) {
            C1346t.w("binding");
            iVarG = null;
        }
        this.creditInfoViewPager = iVarG.w;
        y7.a.a.a(this).e(new K0()).a(this);
        q.g(c5(), new Ka.a[]{b5().n()}, u.FULL_SCREEN, null, 4, null);
        NoSwipeViewPager noSwipeViewPager2 = this.creditInfoViewPager;
        if (noSwipeViewPager2 == null) {
            C1346t.w("creditInfoViewPager");
            noSwipeViewPager2 = null;
        }
        jp.tokyodisneyresort.portalapp.ui.creditcard.b bVar = this.creditInfoPagerAdapter;
        bVar.B(this);
        bVar.A(new Ka.a() { // from class: R8.l
            @Override // Ka.a
            public final Object invoke() {
                return CreditInfoActivity.i5(this.a);
            }
        });
        bVar.C(new Ka.s() { // from class: R8.q
            @Override // Ka.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return CreditInfoActivity.j5(this.a, (p058ta.a) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
            }
        });
        noSwipeViewPager2.setAdapter(bVar);
        NoSwipeViewPager noSwipeViewPager3 = this.creditInfoViewPager;
        if (noSwipeViewPager3 == null) {
            C1346t.w("creditInfoViewPager");
        } else {
            noSwipeViewPager = noSwipeViewPager3;
        }
        noSwipeViewPager.c(new c());
        n nVarE5 = e5();
        if (nVarE5 != null) {
            nVarE5.c(this);
        }
        getOnBackPressedDispatcher().i(this, new d());
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.subscription = bVar;
        Tb.c<R> cVarF = d5().getStore().c.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: R8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.C5(this.a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: R8.w
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.k5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("subscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = d5().getStore().d.f(new C0());
        final Ka.l lVar2 = new Ka.l() { // from class: R8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.l5(this.a, (CreditCardResponse) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: R8.b
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.m5(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscription;
        if (bVar4 == null) {
            C1346t.w("subscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = d5().getStore().e.f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: R8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.n5(this.a, (p058ta.a) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: R8.d
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.o5(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscription;
        if (bVar5 == null) {
            C1346t.w("subscription");
            bVar5 = null;
        }
        hc.a<B8.a<C0301c>> aVar = d5().getStore().h;
        final Ka.l lVar4 = new Ka.l() { // from class: R8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.p5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: R8.f
            @Override // Xb.d
            public final Object a(Object obj) {
                return CreditInfoActivity.q5(lVar4, obj);
            }
        }).f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: R8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.r5(this.a, (B8.a) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: R8.h
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.x5(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.subscription;
        if (bVar6 == null) {
            C1346t.w("subscription");
            bVar6 = null;
        }
        Tb.c<R> cVarF5 = d5().getStore().b.f(new C0());
        final Ka.l lVar6 = new Ka.l() { // from class: R8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.y5(this.a, (RequestStatus) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: R8.t
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.z5(lVar6, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.subscription;
        if (bVar7 == null) {
            C1346t.w("subscription");
        } else {
            bVar3 = bVar7;
        }
        Tb.c<R> cVarF6 = d5().getStore().g.f(new C0());
        final Ka.l lVar7 = new Ka.l() { // from class: R8.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.A5(this.a, (Boolean) obj);
            }
        };
        h hVarV6 = cVarF6.v(new Xb.b() { // from class: R8.v
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.B5(lVar7, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar3, hVarV6);
    }

    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscription;
        if (bVar == null) {
            C1346t.w("subscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0097a
    public void v0() {
        NoSwipeViewPager noSwipeViewPager = this.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C1346t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p058ta.a.CREDIT_ADD_STEP.getPosition());
        H hV = this.creditInfoPagerAdapter.getCurrentInputView();
        if (hV != null) {
            hV.W();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        public void f(int position) {
            if (position == p058ta.a.CREDIT_ADD_STEP.getPosition() || position == p058ta.a.CREDIT_EDIT_STEP.getPosition()) {
                w7.d.a.k(CreditInfoActivity.this, w7.b.A0);
            }
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
