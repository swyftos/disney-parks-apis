package jp.tokyodisneyresort.portalapp.ui.creditcard;

import C8.C0744c;
import F7.VeriTransError;
import H8.p0;
import K8.J;
import K8.Z;
import Ka.s;
import L7.APIError;
import Q8.H;
import Tb.h;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import androidx.view.B;
import androidx.viewpager.widget.ViewPager;
import java.io.Serializable;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.di.modules.M0;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.veritrans.VeriTransApiException;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.NoSwipeViewPager;
import jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.ShortMessage;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p246sa.n;
import p256t7.AbstractC4967i;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.C5608w;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;

/* JADX INFO: compiled from: CreditInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00109\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u0010\u0004\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010G\u001a\u0004\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "<init>", "()V", "", "label", "Lza/G;", "d5", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "x0", "c0", "P0", "H0", "Landroid/view/View;", "U2", "()Landroid/view/View;", "onStart", "onStop", "finish", "Lt7/i;", "E", "Lt7/i;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/common/NoSwipeViewPager;", "F", "Ljp/tokyodisneyresort/portalapp/ui/common/NoSwipeViewPager;", "creditInfoViewPager", "Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "G", "Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "b5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;)V", "storeWrapper", "Lw8/w;", "H", "Lw8/w;", "Z4", "()Lw8/w;", "setActionCreator", "(Lw8/w;)V", "actionCreator", "Lv8/r;", "LC8/c;", "I", "Lv8/r;", "a5", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "J", "Lic/b;", "subscription", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/b;", "V", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/b;", "creditInfoPagerAdapter", "Lsa/n;", "W", "Lza/k;", "c5", "()Lsa/n;", "transitionType", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CreditInfoActivity extends p0 implements a.InterfaceC0366a {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC4967i binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private NoSwipeViewPager creditInfoViewPager;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public CreditInfoScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5608w actionCreator;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<C0744c> asyncDispatcher;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private ic.b subscription;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.creditcard.b creditInfoPagerAdapter = new jp.tokyodisneyresort.portalapp.ui.creditcard.b(this);

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k transitionType = l.a(new Ka.a() { // from class: Q8.a
        @Override // Ka.a
        public final Object invoke() {
            return CreditInfoActivity.B5(this.f10188a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.creditcard.CreditInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lsa/n;", "transitionType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lsa/n;)Landroid/content/Intent;", "", "KEY_RESULT_CREDIT_CARD_INFO_EXISTS", "Ljava/lang/String;", "KEY_TRANSITION_TYPE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, n nVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                nVar = n.e.f51692b;
            }
            return companion.a(context, nVar);
        }

        public final Intent a(Context context, n transitionType) {
            C4448t.f(context, "context");
            C4448t.f(transitionType, "transitionType");
            Intent intent = new Intent(context, (Class<?>) CreditInfoActivity.class);
            intent.putExtra("key_transition_type", transitionType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43496a;

        static {
            int[] iArr = new int[p246sa.a.values().length];
            try {
                iArr[p246sa.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p246sa.a.CREDIT_EDIT_STEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43496a = iArr;
        }
    }

    /* JADX INFO: compiled from: CreditInfoActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$d", "Landroidx/activity/B;", "Lza/G;", "handleOnBackPressed", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends B {
        d() {
            super(true);
        }

        @Override // androidx.view.B
        public void handleOnBackPressed() {
            NoSwipeViewPager noSwipeViewPager = CreditInfoActivity.this.creditInfoViewPager;
            NoSwipeViewPager noSwipeViewPager2 = null;
            if (noSwipeViewPager == null) {
                C4448t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            int currentItem = noSwipeViewPager.getCurrentItem();
            if (currentItem == p246sa.a.CREDIT_ADD_STEP.getPosition() || currentItem == p246sa.a.CREDIT_EDIT_STEP.getPosition()) {
                NoSwipeViewPager noSwipeViewPager3 = CreditInfoActivity.this.creditInfoViewPager;
                if (noSwipeViewPager3 == null) {
                    C4448t.w("creditInfoViewPager");
                } else {
                    noSwipeViewPager2 = noSwipeViewPager3;
                }
                noSwipeViewPager2.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
                H hV = CreditInfoActivity.this.creditInfoPagerAdapter.getCurrentInputView();
                if (hV != null) {
                    hV.Y();
                }
            } else if (currentItem == p246sa.a.CREDIT_CONFIRM_STEP.getPosition()) {
                Intent intent = new Intent();
                intent.putExtra("key_result_credit_card_info_exists", CreditInfoActivity.this.b5().getStore().b().getIsCardExists());
                if (CreditInfoActivity.this.b5().getStore().b().getIsCardChanged()) {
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
        creditInfoActivity.creditInfoPagerAdapter.y(bool.booleanValue());
        if (C4448t.a(bool, Boolean.FALSE)) {
            NoSwipeViewPager noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C4448t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
        }
        if (bool.booleanValue()) {
            C4877d.f51552a.k(creditInfoActivity, EnumC4875b.USER_PAYMENT_SETTING);
        } else {
            C4877d.f51552a.k(creditInfoActivity, EnumC4875b.USER_PAYMENT_UNREGISTERED);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n B5(CreditInfoActivity creditInfoActivity) {
        Serializable serializableExtra = creditInfoActivity.getIntent().getSerializableExtra("key_transition_type");
        if (serializableExtra instanceof n) {
            return (n) serializableExtra;
        }
        return null;
    }

    private final n c5() {
        return (n) this.transitionType.getValue();
    }

    private final void d5(String label) {
        if (C4448t.a(label, getString(R$string.label_card_delete))) {
            r.g(a5(), new Ka.a[]{Z4().j()}, null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(CreditInfoActivity creditInfoActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(creditInfoActivity.getString(R$string.label_credit_delete_message));
        String string = creditInfoActivity.getString(R$string.label_card_delete);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(CreditInfoActivity creditInfoActivity, String it) {
        C4448t.f(it, "it");
        creditInfoActivity.d5(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(CreditInfoActivity creditInfoActivity) {
        NoSwipeViewPager noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C4448t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(CreditInfoActivity creditInfoActivity, p246sa.a creditStep, String cardNumber, String cardHolder, String expiryDate, String securityCode) {
        C4448t.f(creditStep, "creditStep");
        C4448t.f(cardNumber, "cardNumber");
        C4448t.f(cardHolder, "cardHolder");
        C4448t.f(expiryDate, "expiryDate");
        C4448t.f(securityCode, "securityCode");
        if (creditInfoActivity.b5().getStore().b().getRequestStatus().d() != t.REQUESTING) {
            r.g(creditInfoActivity.a5(), new Ka.a[]{creditInfoActivity.Z4().l(creditStep, cardNumber, cardHolder, expiryDate, securityCode)}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(CreditInfoActivity creditInfoActivity, CreditCardResponse creditCardResponse) {
        creditInfoActivity.creditInfoPagerAdapter.z(creditCardResponse);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    public static final G l5(CreditInfoActivity creditInfoActivity, p246sa.a aVar) {
        NoSwipeViewPager noSwipeViewPager;
        AbstractC4967i abstractC4967i;
        int i10 = aVar == null ? -1 : b.f43496a[aVar.ordinal()];
        AbstractC4967i abstractC4967i2 = null;
        if (i10 == -1) {
            noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C4448t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            abstractC4967i = creditInfoActivity.binding;
            if (abstractC4967i == null) {
                C4448t.w("binding");
            } else {
                abstractC4967i2 = abstractC4967i;
            }
            View viewO = abstractC4967i2.o();
            C4448t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R$string.label_credit_info_edit_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        } else if (i10 == 1) {
            NoSwipeViewPager noSwipeViewPager2 = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager2 == null) {
                C4448t.w("creditInfoViewPager");
                noSwipeViewPager2 = null;
            }
            noSwipeViewPager2.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion2 = ShortMessage.INSTANCE;
            AbstractC4967i abstractC4967i3 = creditInfoActivity.binding;
            if (abstractC4967i3 == null) {
                C4448t.w("binding");
            } else {
                abstractC4967i2 = abstractC4967i3;
            }
            View viewO2 = abstractC4967i2.o();
            C4448t.e(viewO2, "getRoot(...)");
            ShortMessage.Companion.d(companion2, viewO2, R$string.label_credit_info_new_regist_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        } else if (i10 == 2) {
            noSwipeViewPager = creditInfoActivity.creditInfoViewPager;
            if (noSwipeViewPager == null) {
                C4448t.w("creditInfoViewPager");
                noSwipeViewPager = null;
            }
            noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_CONFIRM_STEP.getPosition());
            ShortMessage.Companion companion3 = ShortMessage.INSTANCE;
            abstractC4967i = creditInfoActivity.binding;
            if (abstractC4967i == null) {
                C4448t.w("binding");
            } else {
                abstractC4967i2 = abstractC4967i;
            }
            View viewO3 = abstractC4967i2.o();
            C4448t.e(viewO3, "getRoot(...)");
            ShortMessage.Companion.d(companion3, viewO3, R$string.label_credit_info_edit_complete_message, 0, 0, 8, null).Q();
            creditInfoActivity.setResult(-1);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(A8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(final CreditInfoActivity creditInfoActivity, final A8.a aVar) {
        String strG;
        APIError aPIErrorA;
        r.g(creditInfoActivity.a5(), new Ka.a[]{creditInfoActivity.Z4().h()}, null, null, 6, null);
        J loadingDialogFragment = creditInfoActivity.getLoadingDialogFragment();
        if (loadingDialogFragment != null) {
            loadingDialogFragment.N(true);
        }
        creditInfoActivity.W(null);
        Throwable error = aVar.getError();
        if (error instanceof ApiException) {
            ApiException apiExceptionA = C5742s.a(aVar);
            if (apiExceptionA != null ? apiExceptionA.c("error.payment.internalCredit", "error.payment.rateLimited") : false) {
                String string = creditInfoActivity.getString(R$string.label_snack_bar_title_error);
                C4448t.e(string, "getString(...)");
                ApiException apiExceptionA2 = C5742s.a(aVar);
                if (apiExceptionA2 == null || (aPIErrorA = apiExceptionA2.a()) == null || (strG = C5742s.g(aPIErrorA, creditInfoActivity, false, null, 6, null)) == null) {
                    strG = "";
                }
                W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string, strG, new Ka.a() { // from class: Q8.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return CreditInfoActivity.q5();
                    }
                }, null)));
            }
        } else if (error instanceof VeriTransApiException) {
            VeriTransApiException veriTransApiExceptionK = C5742s.k(aVar);
            if (veriTransApiExceptionK != null ? veriTransApiExceptionK.b("system_error", "invalid_lang", "digit_check_error", "invalid_card_number", "invalid_cardholder_name", "invalid_card_expire", "invalid_security_code", "invalid_token_api_key", "invalid_request_format", "missing_card_number", "missing_card_expire", "missing_token_api_key", "unauthorized_merchant") : false) {
                Z zB = Z.INSTANCE.b(new Ka.l() { // from class: Q8.m
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return CreditInfoActivity.r5(aVar, creditInfoActivity, (Z.a) obj);
                    }
                });
                zB.p(new Ka.l() { // from class: Q8.n
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return CreditInfoActivity.s5(this.f10200a, (String) obj);
                    }
                });
                zB.L(creditInfoActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
            }
        } else {
            Throwable error2 = aVar.getError();
            Ka.a aVar2 = new Ka.a() { // from class: Q8.o
                @Override // Ka.a
                public final Object invoke() {
                    return CreditInfoActivity.t5();
                }
            };
            Ka.a aVar3 = new Ka.a() { // from class: Q8.p
                @Override // Ka.a
                public final Object invoke() {
                    return CreditInfoActivity.u5(this.f10201a, aVar);
                }
            };
            N n10 = N.DIALOG;
            String string2 = creditInfoActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.s(creditInfoActivity, error2, aVar2, aVar3, n10, string2, false, 64, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(A8.a aVar, CreditInfoActivity creditInfoActivity, Z.a build) {
        String strD;
        VeriTransError error;
        C4448t.f(build, "$this$build");
        build.c(true);
        VeriTransApiException veriTransApiExceptionK = C5742s.k(aVar);
        if (veriTransApiExceptionK == null || (error = veriTransApiExceptionK.getError()) == null || (strD = C5742s.d(error, creditInfoActivity)) == null) {
            strD = "";
        }
        build.f(strD);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(CreditInfoActivity creditInfoActivity, String it) {
        C4448t.f(it, "it");
        creditInfoActivity.d5(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5(CreditInfoActivity creditInfoActivity, A8.a aVar) {
        r<C0744c> rVarA5 = creditInfoActivity.a5();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarA5, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(CreditInfoActivity creditInfoActivity, RequestStatus requestStatus) {
        v vVarC = requestStatus.c();
        v vVar = v.FULL_SCREEN;
        if (vVarC == vVar && requestStatus.d() == t.REQUESTING) {
            creditInfoActivity.v4(creditInfoActivity);
        } else if (requestStatus.c() == vVar && requestStatus.d() == t.SUCCEEDED) {
            creditInfoActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(CreditInfoActivity creditInfoActivity, Boolean bool) {
        if (bool.booleanValue()) {
            r.g(creditInfoActivity.a5(), new Ka.a[]{creditInfoActivity.Z4().f()}, null, null, 6, null);
            ShortMessage.Companion companion = ShortMessage.INSTANCE;
            AbstractC4967i abstractC4967i = creditInfoActivity.binding;
            if (abstractC4967i == null) {
                C4448t.w("binding");
                abstractC4967i = null;
            }
            View viewO = abstractC4967i.o();
            C4448t.e(viewO, "getRoot(...)");
            ShortMessage.Companion.d(companion, viewO, R$string.label_credit_info_delete_complete_message, 0, 0, 8, null).Q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0366a
    public void H0() {
        Intent intent = new Intent();
        intent.putExtra("key_result_credit_card_info_exists", b5().getStore().b().getIsCardExists());
        if (b5().getStore().b().getIsCardChanged()) {
            setResult(-1, intent);
        } else {
            setResult(0, intent);
        }
        onBackPressed();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0366a
    public void P0() {
        Z zB = Z.INSTANCE.b(new Ka.l() { // from class: Q8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.e5(this.f10195a, (Z.a) obj);
            }
        });
        zB.p(new Ka.l() { // from class: Q8.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.f5(this.f10196a, (String) obj);
            }
        });
        zB.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }

    @Override // H8.p0
    public View U2() {
        NoSwipeViewPager noSwipeViewPager = this.creditInfoViewPager;
        if (noSwipeViewPager != null) {
            return noSwipeViewPager;
        }
        C4448t.w("creditInfoViewPager");
        return null;
    }

    public final C5608w Z4() {
        C5608w c5608w = this.actionCreator;
        if (c5608w != null) {
            return c5608w;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<C0744c> a5() {
        r<C0744c> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final CreditInfoScreenStoreWrapper b5() {
        CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper = this.storeWrapper;
        if (creditInfoScreenStoreWrapper != null) {
            return creditInfoScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0366a
    public void c0() {
        NoSwipeViewPager noSwipeViewPager = this.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C4448t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_EDIT_STEP.getPosition());
        H hV = this.creditInfoPagerAdapter.getCurrentInputView();
        if (hV != null) {
            hV.Y();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        n nVarC5 = c5();
        if (nVarC5 != null) {
            nVarC5.a(this);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        v4(this);
        AbstractC4967i abstractC4967i = (AbstractC4967i) f.g(this, R$layout.activity_creditcard_info);
        this.binding = abstractC4967i;
        NoSwipeViewPager noSwipeViewPager = null;
        if (abstractC4967i == null) {
            C4448t.w("binding");
            abstractC4967i = null;
        }
        this.creditInfoViewPager = abstractC4967i.f53486w;
        p269u7.a.INSTANCE.a(this).e(new M0()).a(this);
        r.g(a5(), new Ka.a[]{Z4().n()}, v.FULL_SCREEN, null, 4, null);
        NoSwipeViewPager noSwipeViewPager2 = this.creditInfoViewPager;
        if (noSwipeViewPager2 == null) {
            C4448t.w("creditInfoViewPager");
            noSwipeViewPager2 = null;
        }
        jp.tokyodisneyresort.portalapp.ui.creditcard.b bVar = this.creditInfoPagerAdapter;
        bVar.B(this);
        bVar.A(new Ka.a() { // from class: Q8.l
            @Override // Ka.a
            public final Object invoke() {
                return CreditInfoActivity.g5(this.f10197a);
            }
        });
        bVar.C(new s() { // from class: Q8.q
            @Override // Ka.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return CreditInfoActivity.h5(this.f10203a, (p246sa.a) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
            }
        });
        noSwipeViewPager2.setAdapter(bVar);
        NoSwipeViewPager noSwipeViewPager3 = this.creditInfoViewPager;
        if (noSwipeViewPager3 == null) {
            C4448t.w("creditInfoViewPager");
        } else {
            noSwipeViewPager = noSwipeViewPager3;
        }
        noSwipeViewPager.c(new c());
        n nVarC5 = c5();
        if (nVarC5 != null) {
            nVarC5.c(this);
        }
        getOnBackPressedDispatcher().i(this, new d());
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.subscription = bVar;
        Tb.c<R> cVarF = b5().getStore().f1246c.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: Q8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.A5(this.f10204a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: Q8.w
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.i5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("subscription");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = b5().getStore().f1247d.f(new E0());
        final Ka.l lVar2 = new Ka.l() { // from class: Q8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.j5(this.f10210a, (CreditCardResponse) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: Q8.b
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.k5(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.subscription;
        if (bVar4 == null) {
            C4448t.w("subscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = b5().getStore().f1248e.f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: Q8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.l5(this.f10190a, (p246sa.a) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: Q8.d
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.m5(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.subscription;
        if (bVar5 == null) {
            C4448t.w("subscription");
            bVar5 = null;
        }
        hc.a<A8.a<C0744c>> aVar = b5().getStore().f1251h;
        final Ka.l lVar4 = new Ka.l() { // from class: Q8.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.n5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF4 = aVar.k(new Xb.d() { // from class: Q8.f
            @Override // Xb.d
            public final Object a(Object obj) {
                return CreditInfoActivity.o5(lVar4, obj);
            }
        }).f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: Q8.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.p5(this.f10193a, (A8.a) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: Q8.h
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.v5(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.subscription;
        if (bVar6 == null) {
            C4448t.w("subscription");
            bVar6 = null;
        }
        Tb.c<R> cVarF5 = b5().getStore().f1245b.f(new E0());
        final Ka.l lVar6 = new Ka.l() { // from class: Q8.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.w5(this.f10205a, (RequestStatus) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: Q8.t
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.x5(lVar6, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.subscription;
        if (bVar7 == null) {
            C4448t.w("subscription");
        } else {
            bVar3 = bVar7;
        }
        Tb.c<R> cVarF6 = b5().getStore().f1250g.f(new E0());
        final Ka.l lVar7 = new Ka.l() { // from class: Q8.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CreditInfoActivity.y5(this.f10207a, (Boolean) obj);
            }
        };
        h hVarV6 = cVarF6.v(new Xb.b() { // from class: Q8.v
            @Override // Xb.b
            public final void a(Object obj) {
                CreditInfoActivity.z5(lVar7, obj);
            }
        });
        C4448t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar3, hVarV6);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        ic.b bVar = this.subscription;
        if (bVar == null) {
            C4448t.w("subscription");
            bVar = null;
        }
        bVar.d();
        y4();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.creditcard.a.InterfaceC0366a
    public void x0() {
        NoSwipeViewPager noSwipeViewPager = this.creditInfoViewPager;
        if (noSwipeViewPager == null) {
            C4448t.w("creditInfoViewPager");
            noSwipeViewPager = null;
        }
        noSwipeViewPager.setCurrentItem(p246sa.a.CREDIT_ADD_STEP.getPosition());
        H hV = this.creditInfoPagerAdapter.getCurrentInputView();
        if (hV != null) {
            hV.Y();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/creditcard/CreditInfoActivity$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements ViewPager.j {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            if (position == p246sa.a.CREDIT_ADD_STEP.getPosition() || position == p246sa.a.CREDIT_EDIT_STEP.getPosition()) {
                C4877d.f51552a.k(CreditInfoActivity.this, EnumC4875b.USER_PAYMENT_EDIT);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
