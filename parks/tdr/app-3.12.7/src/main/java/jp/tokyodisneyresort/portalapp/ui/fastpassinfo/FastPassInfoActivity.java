package jp.tokyodisneyresort.portalapp.ui.fastpassinfo;

import C8.C0752k;
import H8.p0;
import K8.Z;
import K8.e0;
import Ka.p;
import L7.EnumC1451l;
import L7.EnumC1456p;
import R7.FastPassNonStandardInfoV2;
import R7.FastPassStandardInfoV2;
import R7.c;
import Tb.h;
import Xb.e;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.disney.id.android.Guest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.di.modules.W1;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p063e9.y;
import p088g8.f;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.AbstractC5056s;
import p283v8.r;
import p296w8.C5614x0;
import p311xa.A;
import p311xa.C5707a;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: FastPassInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0001YB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010'\u001a\u0012\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010P\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0004\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity;", "LH8/p0;", "LK8/e0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Lt7/s;", "E", "Lt7/s;", "binding", "LR7/b;", "F", "Lza/k;", "b5", "()LR7/b;", "type", "", "", "kotlin.jvm.PlatformType", "G", "Y4", "()Ljava/util/List;", "entitlementIds", "Ljava/util/Date;", "H", "Ljava/util/Date;", "selectedIssueDate", "", "I", "Z", "isClickFutureMultiAssignButton", "J", "isSetTopMargin", "LL7/p;", "V", "Z4", "()LL7/p;", "fastPassNonStandardType", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "W", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "a5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;)V", "storeWrapper", "Lw8/x0;", "X", "Lw8/x0;", "W4", "()Lw8/x0;", "setActionCreator", "(Lw8/x0;)V", "actionCreator", "Lv8/r;", "LC8/k;", "Y", "Lv8/r;", "X4", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "Lic/b;", "compositeSubscription", "Le9/y;", "i0", "Le9/y;", "pagerAdapter", "j0", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPassInfoActivity extends p0 implements e0 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5056s binding;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private Date selectedIssueDate;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean isClickFutureMultiAssignButton;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean isSetTopMargin;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @a
    public FastPassInfoScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @a
    public C5614x0 actionCreator;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @a
    public r<C0752k> asyncDispatcher;

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private y pagerAdapter;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k type = l.a(new Ka.a() { // from class: e9.d
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.x5(this.f33123a);
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k entitlementIds = l.a(new Ka.a() { // from class: e9.e
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.U4(this.f33124a);
        }
    });

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k fastPassNonStandardType = l.a(new Ka.a() { // from class: e9.f
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.V4(this.f33125a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassInfoActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LR7/c;", "fastPassInfo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LR7/c;)Landroid/content/Intent;", "", "KEY_FAST_PASS_TYPE", "Ljava/lang/String;", "KEY_ENTITLEMENT_IDS", "KEY_FAST_PASS_NON_STANDARD_TYPE", "", "REQUEST_CODE_FUTURE_MULTI_ASSIGN", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, R7.c fastPassInfo) {
            R7.b bVar;
            C4448t.f(context, "context");
            C4448t.f(fastPassInfo, "fastPassInfo");
            List<M7.b> listFf = fastPassInfo.ff();
            ArrayList arrayList = new ArrayList(C4423q.v(listFf, 10));
            Iterator<T> it = listFf.iterator();
            while (it.hasNext()) {
                arrayList.add(((M7.b) it.next()).getEntitlementId());
            }
            if (fastPassInfo instanceof FastPassStandardInfoV2) {
                bVar = R7.b.STANDARD;
            } else if (fastPassInfo instanceof FastPassNonStandardInfoV2) {
                bVar = R7.b.NON_STANDARD;
            } else if (fastPassInfo instanceof f) {
                bVar = R7.b.PREMIER_ACCESS;
            } else {
                if (!(fastPassInfo instanceof p101h8.c)) {
                    throw new IllegalArgumentException("Unknown class");
                }
                bVar = R7.b.PRIORITY_PASS;
            }
            EnumC1456p fastPassNonStandardType = fastPassInfo instanceof FastPassNonStandardInfoV2 ? ((FastPassNonStandardInfoV2) fastPassInfo).getFastPassNonStandardType() : null;
            Intent intent = new Intent(context, (Class<?>) FastPassInfoActivity.class);
            intent.putExtra("key_type", bVar);
            intent.putExtra("key_entitlement_ids", (String[]) arrayList.toArray(new String[0]));
            intent.putExtra("key_fast_pass_non_standard_type", fastPassNonStandardType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FastPassInfoActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44204b;

        static {
            int[] iArr = new int[EnumC1456p.values().length];
            try {
                iArr[EnumC1456p.RECOVERY_FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1456p.RECOVERY_PRIORITY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44203a = iArr;
            int[] iArr2 = new int[R7.b.values().length];
            try {
                iArr2[R7.b.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[R7.b.NON_STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[R7.b.PREMIER_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[R7.b.PRIORITY_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f44204b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassInfoActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List U4(FastPassInfoActivity fastPassInfoActivity) {
        String[] stringArrayExtra = fastPassInfoActivity.getIntent().getStringArrayExtra("key_entitlement_ids");
        if (stringArrayExtra != null) {
            return C4416j.l0(stringArrayExtra);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC1456p V4(FastPassInfoActivity fastPassInfoActivity) {
        Serializable serializableExtra = fastPassInfoActivity.getIntent().getSerializableExtra("key_fast_pass_non_standard_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardType");
        return (EnumC1456p) serializableExtra;
    }

    private final List<String> Y4() {
        return (List) this.entitlementIds.getValue();
    }

    private final EnumC1456p Z4() {
        return (EnumC1456p) this.fastPassNonStandardType.getValue();
    }

    private final R7.b b5() {
        return (R7.b) this.type.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c5(FastPassInfoActivity fastPassInfoActivity, View cardView) {
        C4448t.f(cardView, "cardView");
        AbstractC5056s abstractC5056s = fastPassInfoActivity.binding;
        AbstractC5056s abstractC5056s2 = null;
        if (abstractC5056s == null) {
            C4448t.w("binding");
            abstractC5056s = null;
        }
        ViewPager fastPassViewPager = abstractC5056s.f54033x;
        C4448t.e(fastPassViewPager, "fastPassViewPager");
        fastPassInfoActivity.v5(cardView, fastPassViewPager);
        if (!fastPassInfoActivity.isSetTopMargin) {
            AbstractC5056s abstractC5056s3 = fastPassInfoActivity.binding;
            if (abstractC5056s3 == null) {
                C4448t.w("binding");
            } else {
                abstractC5056s2 = abstractC5056s3;
            }
            ConstraintLayout passLayout = abstractC5056s2.f54035z;
            C4448t.e(passLayout, "passLayout");
            fastPassInfoActivity.w5(fastPassInfoActivity, passLayout);
            fastPassInfoActivity.isSetTopMargin = true;
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(FastPassInfoActivity fastPassInfoActivity, String ticketNo, Date issueDate) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(issueDate, "issueDate");
        if (!fastPassInfoActivity.isClickFutureMultiAssignButton) {
            fastPassInfoActivity.isClickFutureMultiAssignButton = true;
            fastPassInfoActivity.selectedIssueDate = issueDate;
            r.g(fastPassInfoActivity.X4(), new Ka.a[]{fastPassInfoActivity.W4().r(ticketNo)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q e5(p pVar, Object obj, Object obj2) {
        return (q) pVar.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    public static final G f5(FastPassInfoActivity fastPassInfoActivity, q qVar) {
        int i10;
        R7.c cVar = (R7.c) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        y yVar = fastPassInfoActivity.pagerAdapter;
        AbstractC5056s abstractC5056s = null;
        if (yVar == null) {
            C4448t.w("pagerAdapter");
            yVar = null;
        }
        yVar.x(cVar);
        AbstractC5056s abstractC5056s2 = fastPassInfoActivity.binding;
        if (abstractC5056s2 == null) {
            C4448t.w("binding");
            abstractC5056s2 = null;
        }
        TextView textView = abstractC5056s2.f54034y.f52092d;
        int i11 = R$string.label_fast_pass_info_page_indicator;
        Integer numValueOf = Integer.valueOf(iIntValue);
        y yVar2 = fastPassInfoActivity.pagerAdapter;
        if (yVar2 == null) {
            C4448t.w("pagerAdapter");
            yVar2 = null;
        }
        textView.setText(fastPassInfoActivity.getString(i11, numValueOf, Integer.valueOf(yVar2.d())));
        A.B(cVar, fastPassInfoActivity);
        AbstractC5056s abstractC5056s3 = fastPassInfoActivity.binding;
        if (abstractC5056s3 == null) {
            C4448t.w("binding");
        } else {
            abstractC5056s = abstractC5056s3;
        }
        TextView textView2 = abstractC5056s.f54034y.f52091c;
        if (cVar instanceof FastPassNonStandardInfoV2) {
            FastPassNonStandardInfoV2 fastPassNonStandardInfoV2 = (FastPassNonStandardInfoV2) cVar;
            if (fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.REFUND_OR_MULTIEXP_UNDECIDED || fastPassNonStandardInfoV2.getFastPassNonStandardType() == EnumC1456p.MULTIEXP_USE_DECIDED) {
                i10 = R$string.label_fast_pass_info_notes_refund;
            } else {
                i10 = R$string.label_fast_pass_info_notes;
            }
        } else {
            i10 = R$string.label_fast_pass_info_notes;
        }
        textView2.setText(i10);
        if (fastPassInfoActivity.b5() == R7.b.STANDARD) {
            C4877d.f51552a.k(fastPassInfoActivity, cVar.getFacilityCategory() != EnumC1451l.ATTRACTION ? EnumC4875b.STANDBY_PASS_TICKET : EnumC4875b.STANDBY_PASS_ATTRACTION_TICKET);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h5(FutureMultiAssignResponse futureMultiAssignResponse) {
        return Boolean.valueOf(futureMultiAssignResponse != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean i5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(FastPassInfoActivity fastPassInfoActivity, FutureMultiAssignResponse futureMultiAssignResponse) {
        r.g(fastPassInfoActivity.X4(), new Ka.a[]{fastPassInfoActivity.W4().p()}, null, null, 6, null);
        FutureMultiAssignActivity.Companion companion = FutureMultiAssignActivity.INSTANCE;
        Date date = fastPassInfoActivity.selectedIssueDate;
        if (date == null) {
            date = new Date();
        }
        fastPassInfoActivity.startActivityForResult(companion.a(fastPassInfoActivity, date), 1);
        fastPassInfoActivity.selectedIssueDate = null;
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
    public static final G n5(final FastPassInfoActivity fastPassInfoActivity, final A8.a aVar) {
        fastPassInfoActivity.isClickFutureMultiAssignButton = false;
        if (C5742s.M(aVar.getError()) || C5742s.L(aVar.getError()) || C5742s.o(aVar.getError()) || C5742s.p(aVar.getError()) || C5742s.q(aVar.getError())) {
            Z.INSTANCE.d(C5742s.h(aVar.getError(), fastPassInfoActivity, false, null, 6, null)).L(fastPassInfoActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.r(aVar.getError())) {
            Ka.a aVar2 = new Ka.a() { // from class: e9.i
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.o5(this.f33128a, aVar);
                }
            };
            String string = fastPassInfoActivity.getString(R$string.label_snack_bar_title_error);
            C4448t.e(string, "getString(...)");
            M.O(fastPassInfoActivity, string, C5742s.h(aVar.getError(), fastPassInfoActivity, false, null, 6, null), aVar2, new Ka.a() { // from class: e9.j
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.p5();
                }
            }, false, 32, null);
        } else {
            Ka.a aVar3 = new Ka.a() { // from class: e9.k
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.q5(this.f33130a, aVar);
                }
            };
            Throwable error = aVar.getError();
            Ka.a aVar4 = new Ka.a() { // from class: e9.m
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.r5();
                }
            };
            N n10 = N.DIALOG;
            String string2 = fastPassInfoActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string2, "getString(...)");
            M.s(fastPassInfoActivity, error, aVar4, aVar3, n10, string2, false, 64, null);
        }
        r.g(fastPassInfoActivity.X4(), new Ka.a[]{fastPassInfoActivity.W4().n()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(FastPassInfoActivity fastPassInfoActivity, A8.a aVar) {
        r<C0752k> rVarX4 = fastPassInfoActivity.X4();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarX4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(FastPassInfoActivity fastPassInfoActivity, A8.a aVar) {
        r<C0752k> rVarX4 = fastPassInfoActivity.X4();
        Ka.a[] aVarArrA = aVar.a();
        r.g(rVarX4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q t5(R7.c cVar, Integer num) {
        return w.a(cVar, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final R7.b x5(FastPassInfoActivity fastPassInfoActivity) {
        Serializable serializableExtra = fastPassInfoActivity.getIntent().getSerializableExtra("key_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.fastpass.FastPassInfoType");
        return (R7.b) serializableExtra;
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5056s abstractC5056s = this.binding;
        if (abstractC5056s == null) {
            C4448t.w("binding");
            abstractC5056s = null;
        }
        return abstractC5056s.o();
    }

    public final C5614x0 W4() {
        C5614x0 c5614x0 = this.actionCreator;
        if (c5614x0 != null) {
            return c5614x0;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<C0752k> X4() {
        r<C0752k> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final FastPassInfoScreenStoreWrapper a5() {
        FastPassInfoScreenStoreWrapper fastPassInfoScreenStoreWrapper = this.storeWrapper;
        if (fastPassInfoScreenStoreWrapper != null) {
            return fastPassInfoScreenStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.d(this);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        this.isClickFutureMultiAssignButton = false;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            if (data == null || (stringExtra = data.getStringExtra("key_assign_ticket_no")) == null) {
                stringExtra = "";
            }
            boolean booleanExtra = data != null ? data.getBooleanExtra("key_assigned_flag", true) : true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(W4().k(stringExtra, booleanExtra));
            List<String> listY4 = Y4();
            if (listY4 != null) {
                arrayList.add(W4().t(listY4));
            }
            r<C0752k> rVarX4 = X4();
            Ka.a[] aVarArr = (Ka.a[]) arrayList.toArray(new Ka.a[0]);
            r.g(rVarX4, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p269u7.a.INSTANCE.a(this).m(new W1()).a(this);
        this.binding = (AbstractC5056s) androidx.databinding.f.g(this, R$layout.activity_fast_pass_info);
        C5707a.e(this);
        C5707a.g(this, 1.0f);
        AbstractC5056s abstractC5056s = this.binding;
        if (abstractC5056s == null) {
            C4448t.w("binding");
            abstractC5056s = null;
        }
        OlcToolbar toolbar = abstractC5056s.f54031A;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        y yVar = new y(this, X2().getStore().b().getIsInPark());
        yVar.A(new Ka.l() { // from class: e9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.c5(this.f33126a, (View) obj);
            }
        });
        yVar.z(new p() { // from class: e9.h
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FastPassInfoActivity.d5(this.f33127a, (String) obj, (Date) obj2);
            }
        });
        this.pagerAdapter = yVar;
        AbstractC5056s abstractC5056s2 = this.binding;
        if (abstractC5056s2 == null) {
            C4448t.w("binding");
            abstractC5056s2 = null;
        }
        ViewPager viewPager = abstractC5056s2.f54033x;
        viewPager.setAdapter(yVar);
        C4448t.c(viewPager);
        u5(this, viewPager);
        viewPager.c(new d());
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this, R$animator.flip_icon);
        AbstractC5056s abstractC5056s3 = this.binding;
        if (abstractC5056s3 == null) {
            C4448t.w("binding");
            abstractC5056s3 = null;
        }
        animatorLoadAnimator.setTarget(abstractC5056s3.f54034y.f52090b);
        animatorLoadAnimator.start();
        List<String> listY4 = Y4();
        if (listY4 == null) {
            return;
        }
        int i10 = b.f44204b[b5().ordinal()];
        if (i10 == 1) {
            r.g(X4(), new Ka.a[]{W4().v(listY4)}, null, null, 6, null);
            U.x1(W2(), "StandbyPass_StandbyPass", null, 2, null);
            return;
        }
        if (i10 == 2) {
            r.g(X4(), new Ka.a[]{W4().t(listY4)}, null, null, 6, null);
            int i11 = b.f44203a[Z4().ordinal()];
            if (i11 == 1 || i11 == 2) {
                U.x1(W2(), "PriorityPass_PriorityPass", null, 2, null);
            } else {
                U.x1(W2(), "StandbyPass_StandbyPass", null, 2, null);
            }
            C4877d.f51552a.k(this, EnumC4875b.FASTPASS_TICKET);
            return;
        }
        if (i10 == 3) {
            r.g(X4(), new Ka.a[]{W4().z(listY4)}, null, null, 6, null);
            U.x1(W2(), "DisneyPremierAccess_DisneyPremierAccess", null, 2, null);
            C4877d.f51552a.k(this, EnumC4875b.PREMIER_ACCESS_TICKET);
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            r.g(X4(), new Ka.a[]{W4().B(listY4)}, null, null, 6, null);
            U.x1(W2(), "PriorityPass_PriorityPass", null, 2, null);
            C4877d.f51552a.k(this, EnumC4875b.PRIORITY_PASS_TICKET);
        }
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        hc.a<R7.c> aVar = a5().getStore().f1282c;
        hc.a<Integer> aVar2 = a5().getStore().f1283d;
        final p pVar = new p() { // from class: e9.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FastPassInfoActivity.t5((c) obj, (Integer) obj2);
            }
        };
        Tb.c cVarF = Tb.c.c(aVar, aVar2, new e() { // from class: e9.o
            @Override // Xb.e
            public final Object b(Object obj, Object obj2) {
                return FastPassInfoActivity.e5(pVar, obj, obj2);
            }
        }).f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: e9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.f5(this.f33135a, (q) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: e9.q
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.g5(lVar, obj);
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
        hc.a<FutureMultiAssignResponse> aVar3 = a5().getStore().f1284e;
        final Ka.l lVar2 = new Ka.l() { // from class: e9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.h5((FutureMultiAssignResponse) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar3.k(new Xb.d() { // from class: e9.s
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassInfoActivity.i5(lVar2, obj);
            }
        }).f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: e9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.j5(this.f33138a, (FutureMultiAssignResponse) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: e9.u
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.k5(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C4448t.w("compositeSubscription");
        } else {
            bVar3 = bVar4;
        }
        hc.a<A8.a<C0752k>> aVar4 = a5().getStore().f1285f;
        final Ka.l lVar4 = new Ka.l() { // from class: e9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.l5((A8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar4.k(new Xb.d() { // from class: e9.c
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassInfoActivity.m5(lVar4, obj);
            }
        }).f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: e9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.n5(this.f33132a, (A8.a) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: e9.n
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.s5(lVar5, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar3, hVarV3);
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

    public void u5(p0 p0Var, ViewPager viewPager) {
        e0.a.b(this, p0Var, viewPager);
    }

    public void v5(View view, ViewPager viewPager) {
        e0.a.c(this, view, viewPager);
    }

    public void w5(p0 p0Var, ConstraintLayout constraintLayout) {
        e0.a.d(this, p0Var, constraintLayout);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ViewPager.j {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            r.g(FastPassInfoActivity.this.X4(), new Ka.a[]{FastPassInfoActivity.this.W4().x(position)}, null, null, 6, null);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
