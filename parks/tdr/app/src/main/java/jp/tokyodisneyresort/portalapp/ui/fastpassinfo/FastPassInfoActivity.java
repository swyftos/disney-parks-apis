package jp.tokyodisneyresort.portalapp.ui.fastpassinfo;

import D8.C0309k;
import D8.LocationState;
import I8.q0;
import L8.Y;
import L8.d0;
import O7.p;
import Tb.h;
import U7.C1946s;
import U7.C1959z;
import U7.c;
import U7.o;
import Xb.e;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import h8.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.U1;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p014f9.y;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.q;
import p070x8.C1834t0;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.w;
import x7.s;

/* JADX INFO: compiled from: FastPassInfoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0001YB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010'\u001a\u0012\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010O\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b.\u0010I\u0012\u0004\bN\u0010\u0004\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity;", "LI8/q0;", "LL8/d0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lx7/s;", "F", "Lx7/s;", "binding", "LU7/b;", "G", "Lza/k;", "d5", "()LU7/b;", "type", "", "", "kotlin.jvm.PlatformType", "H", "a5", "()Ljava/util/List;", "entitlementIds", "Ljava/util/Date;", "I", "Ljava/util/Date;", "selectedIssueDate", "", "J", "Z", "isClickFutureMultiAssignButton", "V", "isSetTopMargin", "LO7/p;", "W", "b5", "()LO7/p;", "fastPassNonStandardType", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "X", "Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "c5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassInfoScreenStoreWrapper;)V", "storeWrapper", "Lx8/t0;", "Y", "Lx8/t0;", "Y4", "()Lx8/t0;", "setActionCreator", "(Lx8/t0;)V", "actionCreator", "Lw8/q;", "LD8/k;", "Lw8/q;", "Z4", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Lic/b;", "i0", "Lic/b;", "compositeSubscription", "Lf9/y;", "j0", "Lf9/y;", "pagerAdapter", "k0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FastPassInfoActivity extends q0 implements d0 {

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private s binding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Date selectedIssueDate;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private boolean isClickFutureMultiAssignButton;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean isSetTopMargin;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @a
    public FastPassInfoScreenStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @a
    public C1834t0 actionCreator;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @a
    public q<C0309k> asyncDispatcher;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private y pagerAdapter;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k type = l.a(new Ka.a() { // from class: f9.d
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.z5(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k entitlementIds = l.a(new Ka.a() { // from class: f9.e
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.W4(this.a);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k fastPassNonStandardType = l.a(new Ka.a() { // from class: f9.f
        @Override // Ka.a
        public final Object invoke() {
            return FastPassInfoActivity.X4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastPassInfoActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LU7/c;", "fastPassInfo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;LU7/c;)Landroid/content/Intent;", "", "KEY_FAST_PASS_TYPE", "Ljava/lang/String;", "KEY_ENTITLEMENT_IDS", "KEY_FAST_PASS_NON_STANDARD_TYPE", "", "REQUEST_CODE_FUTURE_MULTI_ASSIGN", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, U7.c fastPassInfo) {
            U7.b bVar;
            C1346t.f(context, "context");
            C1346t.f(fastPassInfo, "fastPassInfo");
            List listPe = fastPassInfo.Pe();
            ArrayList arrayList = new ArrayList(C1321q.v(listPe, 10));
            Iterator it = listPe.iterator();
            while (it.hasNext()) {
                arrayList.add(((P7.b) it.next()).rl());
            }
            if (fastPassInfo instanceof U7.q) {
                bVar = U7.b.a;
            } else if (fastPassInfo instanceof o) {
                bVar = U7.b.b;
            } else if (fastPassInfo instanceof f) {
                bVar = U7.b.c;
            } else {
                if (!(fastPassInfo instanceof i8.c)) {
                    throw new IllegalArgumentException("Unknown class");
                }
                bVar = U7.b.d;
            }
            p pVarB = fastPassInfo instanceof o ? ((o) fastPassInfo).b() : null;
            Intent intent = new Intent(context, (Class<?>) FastPassInfoActivity.class);
            intent.putExtra("key_type", (Serializable) bVar);
            intent.putExtra("key_entitlement_ids", (String[]) arrayList.toArray(new String[0]));
            intent.putExtra("key_fast_pass_non_standard_type", (Serializable) pVarB);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FastPassInfoActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[U7.b.values().length];
            try {
                iArr2[U7.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[U7.b.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[U7.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[U7.b.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastPassInfoActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List W4(FastPassInfoActivity fastPassInfoActivity) {
        String[] stringArrayExtra = fastPassInfoActivity.getIntent().getStringArrayExtra("key_entitlement_ids");
        if (stringArrayExtra != null) {
            return C1314j.l0(stringArrayExtra);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p X4(FastPassInfoActivity fastPassInfoActivity) {
        p serializableExtra = fastPassInfoActivity.getIntent().getSerializableExtra("key_fast_pass_non_standard_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardType");
        return serializableExtra;
    }

    private final List<String> a5() {
        return (List) this.entitlementIds.getValue();
    }

    private final p b5() {
        return (p) this.fastPassNonStandardType.getValue();
    }

    private final U7.b d5() {
        return (U7.b) this.type.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(FastPassInfoActivity fastPassInfoActivity, View cardView) {
        C1346t.f(cardView, "cardView");
        s sVar = fastPassInfoActivity.binding;
        s sVar2 = null;
        if (sVar == null) {
            C1346t.w("binding");
            sVar = null;
        }
        ViewPager fastPassViewPager = sVar.x;
        C1346t.e(fastPassViewPager, "fastPassViewPager");
        fastPassInfoActivity.x5(cardView, fastPassViewPager);
        if (!fastPassInfoActivity.isSetTopMargin) {
            s sVar3 = fastPassInfoActivity.binding;
            if (sVar3 == null) {
                C1346t.w("binding");
            } else {
                sVar2 = sVar3;
            }
            ConstraintLayout passLayout = sVar2.z;
            C1346t.e(passLayout, "passLayout");
            fastPassInfoActivity.y5(fastPassInfoActivity, passLayout);
            fastPassInfoActivity.isSetTopMargin = true;
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(FastPassInfoActivity fastPassInfoActivity, String ticketNo, Date issueDate) {
        C1346t.f(ticketNo, "ticketNo");
        C1346t.f(issueDate, "issueDate");
        if (!fastPassInfoActivity.isClickFutureMultiAssignButton) {
            fastPassInfoActivity.isClickFutureMultiAssignButton = true;
            fastPassInfoActivity.selectedIssueDate = issueDate;
            q.g(fastPassInfoActivity.Z4(), new Ka.a[]{fastPassInfoActivity.Y4().r(ticketNo)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q g5(Ka.p pVar, Object obj, Object obj2) {
        return (p079za.q) pVar.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G h5(FastPassInfoActivity fastPassInfoActivity, p079za.q qVar) {
        int i;
        o oVar = (U7.c) qVar.a();
        int iIntValue = ((Number) qVar.b()).intValue();
        y yVar = fastPassInfoActivity.pagerAdapter;
        s sVar = null;
        if (yVar == null) {
            C1346t.w("pagerAdapter");
            yVar = null;
        }
        yVar.x(oVar);
        s sVar2 = fastPassInfoActivity.binding;
        if (sVar2 == null) {
            C1346t.w("binding");
            sVar2 = null;
        }
        TextView textView = sVar2.y.d;
        int i2 = R.string.label_fast_pass_info_page_indicator;
        Integer numValueOf = Integer.valueOf(iIntValue);
        y yVar2 = fastPassInfoActivity.pagerAdapter;
        if (yVar2 == null) {
            C1346t.w("pagerAdapter");
            yVar2 = null;
        }
        textView.setText(fastPassInfoActivity.getString(i2, numValueOf, Integer.valueOf(yVar2.d())));
        C1959z.B(oVar, fastPassInfoActivity);
        s sVar3 = fastPassInfoActivity.binding;
        if (sVar3 == null) {
            C1346t.w("binding");
        } else {
            sVar = sVar3;
        }
        TextView textView2 = sVar.y.c;
        if (oVar instanceof o) {
            o oVar2 = oVar;
            if (oVar2.b() == p.q || oVar2.b() == p.r) {
                i = R.string.label_fast_pass_info_notes_refund;
            } else {
                i = R.string.label_fast_pass_info_notes;
            }
        } else {
            i = R.string.label_fast_pass_info_notes;
        }
        textView2.setText(i);
        if (fastPassInfoActivity.d5() == U7.b.a) {
            w7.d.a.k(fastPassInfoActivity, oVar.a6() != O7.l.b ? w7.b.K1 : w7.b.p2);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j5(FutureMultiAssignResponse futureMultiAssignResponse) {
        return Boolean.valueOf(futureMultiAssignResponse != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean k5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G l5(FastPassInfoActivity fastPassInfoActivity, FutureMultiAssignResponse futureMultiAssignResponse) {
        q.g(fastPassInfoActivity.Z4(), new Ka.a[]{fastPassInfoActivity.Y4().p()}, null, null, 6, null);
        FutureMultiAssignActivity.Companion companion = FutureMultiAssignActivity.INSTANCE;
        Date date = fastPassInfoActivity.selectedIssueDate;
        if (date == null) {
            date = new Date();
        }
        fastPassInfoActivity.startActivityForResult(companion.a(fastPassInfoActivity, date), 1);
        fastPassInfoActivity.selectedIssueDate = null;
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n5(B8.a aVar) {
        return Boolean.valueOf(aVar != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean o5(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G p5(final FastPassInfoActivity fastPassInfoActivity, final B8.a aVar) {
        fastPassInfoActivity.isClickFutureMultiAssignButton = false;
        if (C1946s.N(aVar.getError()) || C1946s.M(aVar.getError()) || C1946s.p(aVar.getError()) || C1946s.q(aVar.getError()) || C1946s.r(aVar.getError())) {
            Y.INSTANCE.d(C1946s.h(aVar.getError(), fastPassInfoActivity, false, null, 6, null)).N(fastPassInfoActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.s(aVar.getError())) {
            Ka.a aVar2 = new Ka.a() { // from class: f9.i
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.q5(this.a, aVar);
                }
            };
            String string = fastPassInfoActivity.getString(R.string.label_snack_bar_title_error);
            C1346t.e(string, "getString(...)");
            K.O(fastPassInfoActivity, string, C1946s.h(aVar.getError(), fastPassInfoActivity, false, null, 6, null), aVar2, new Ka.a() { // from class: f9.j
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.r5();
                }
            }, false, 32, null);
        } else {
            Ka.a aVar3 = new Ka.a() { // from class: f9.k
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.s5(this.a, aVar);
                }
            };
            Throwable error = aVar.getError();
            Ka.a aVar4 = new Ka.a() { // from class: f9.m
                @Override // Ka.a
                public final Object invoke() {
                    return FastPassInfoActivity.t5();
                }
            };
            L l = L.DIALOG;
            String string2 = fastPassInfoActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string2, "getString(...)");
            K.s(fastPassInfoActivity, error, aVar4, aVar3, l, string2, false, 64, null);
        }
        q.g(fastPassInfoActivity.Z4(), new Ka.a[]{fastPassInfoActivity.Y4().n()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(FastPassInfoActivity fastPassInfoActivity, B8.a aVar) {
        q<C0309k> qVarZ4 = fastPassInfoActivity.Z4();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarZ4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(FastPassInfoActivity fastPassInfoActivity, B8.a aVar) {
        q<C0309k> qVarZ4 = fastPassInfoActivity.Z4();
        Ka.a[] aVarArrA = aVar.a();
        q.g(qVarZ4, (Ka.a[]) Arrays.copyOf(aVarArrA, aVarArrA.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.q v5(U7.c cVar, Integer num) {
        return w.a(cVar, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final U7.b z5(FastPassInfoActivity fastPassInfoActivity) {
        U7.b serializableExtra = fastPassInfoActivity.getIntent().getSerializableExtra("key_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.fastpass.FastPassInfoType");
        return serializableExtra;
    }

    @Override // I8.q0
    public View V2() {
        ViewDataBinding viewDataBinding = this.binding;
        if (viewDataBinding == null) {
            C1346t.w("binding");
            viewDataBinding = null;
        }
        return viewDataBinding.o();
    }

    public final C1834t0 Y4() {
        C1834t0 c1834t0 = this.actionCreator;
        if (c1834t0 != null) {
            return c1834t0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final q<C0309k> Z4() {
        q<C0309k> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final FastPassInfoScreenStoreWrapper c5() {
        FastPassInfoScreenStoreWrapper fastPassInfoScreenStoreWrapper = this.storeWrapper;
        if (fastPassInfoScreenStoreWrapper != null) {
            return fastPassInfoScreenStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.d(this);
    }

    @Override // I8.q0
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
            arrayList.add(Y4().k(stringExtra, booleanExtra));
            List<String> listA5 = a5();
            if (listA5 != null) {
                arrayList.add(Y4().t(listA5));
            }
            q<C0309k> qVarZ4 = Z4();
            Ka.a[] aVarArr = (Ka.a[]) arrayList.toArray(new Ka.a[0]);
            q.g(qVarZ4, (Ka.a[]) Arrays.copyOf(aVarArr, aVarArr.length), null, null, 6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        y7.a.a.a(this).n(new U1()).a(this);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_fast_pass_info);
        U7.a.e(this);
        U7.a.g(this, 1.0f);
        s sVar = this.binding;
        s sVar2 = null;
        if (sVar == null) {
            C1346t.w("binding");
            sVar = null;
        }
        OlcToolbar toolbar = sVar.A;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c());
        y yVar = new y(this, ((LocationState) Y2().getStore().b()).getIsInPark());
        yVar.A(new Ka.l() { // from class: f9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.e5(this.a, (View) obj);
            }
        });
        yVar.z(new Ka.p() { // from class: f9.h
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FastPassInfoActivity.f5(this.a, (String) obj, (Date) obj2);
            }
        });
        this.pagerAdapter = yVar;
        s sVar3 = this.binding;
        if (sVar3 == null) {
            C1346t.w("binding");
            sVar3 = null;
        }
        ViewPager viewPager = sVar3.x;
        viewPager.setAdapter(yVar);
        C1346t.c(viewPager);
        w5(this, viewPager);
        viewPager.c(new d());
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this, R.animator.flip_icon);
        s sVar4 = this.binding;
        if (sVar4 == null) {
            C1346t.w("binding");
        } else {
            sVar2 = sVar4;
        }
        animatorLoadAnimator.setTarget(sVar2.y.b);
        animatorLoadAnimator.start();
        List<String> listA5 = a5();
        if (listA5 == null) {
            return;
        }
        int i = b.b[d5().ordinal()];
        if (i == 1) {
            q.g(Z4(), new Ka.a[]{Y4().v(listA5)}, null, null, 6, null);
            X2().w1("StandbyPass_StandbyPass");
            return;
        }
        if (i == 2) {
            q.g(Z4(), new Ka.a[]{Y4().t(listA5)}, null, null, 6, null);
            int i2 = b.a[b5().ordinal()];
            if (i2 == 1 || i2 == 2) {
                X2().w1("PriorityPass_PriorityPass");
            } else {
                X2().w1("StandbyPass_StandbyPass");
            }
            w7.d.a.k(this, w7.b.W0);
            return;
        }
        if (i == 3) {
            q.g(Z4(), new Ka.a[]{Y4().z(listA5)}, null, null, 6, null);
            X2().w1("DisneyPremierAccess_DisneyPremierAccess");
            w7.d.a.k(this, w7.b.U1);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            q.g(Z4(), new Ka.a[]{Y4().B(listA5)}, null, null, 6, null);
            X2().w1("PriorityPass_PriorityPass");
            w7.d.a.k(this, w7.b.e2);
        }
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        hc.a<U7.c> aVar = c5().getStore().c;
        hc.a<Integer> aVar2 = c5().getStore().d;
        final Ka.p pVar = new Ka.p() { // from class: f9.a
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return FastPassInfoActivity.v5((c) obj, (Integer) obj2);
            }
        };
        Tb.c cVarF = Tb.c.c(aVar, aVar2, new e() { // from class: f9.o
            @Override // Xb.e
            public final Object b(Object obj, Object obj2) {
                return FastPassInfoActivity.g5(pVar, obj, obj2);
            }
        }).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: f9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.h5(this.a, (p079za.q) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: f9.q
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.i5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("compositeSubscription");
            bVar2 = null;
        }
        hc.a<FutureMultiAssignResponse> aVar3 = c5().getStore().e;
        final Ka.l lVar2 = new Ka.l() { // from class: f9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.j5((FutureMultiAssignResponse) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar3.k(new Xb.d() { // from class: f9.s
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassInfoActivity.k5(lVar2, obj);
            }
        }).f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: f9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.l5(this.a, (FutureMultiAssignResponse) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: f9.u
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.m5(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar3 = bVar4;
        }
        hc.a<B8.a<C0309k>> aVar4 = c5().getStore().f;
        final Ka.l lVar4 = new Ka.l() { // from class: f9.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.n5((B8.a) obj);
            }
        };
        Tb.c<R> cVarF3 = aVar4.k(new Xb.d() { // from class: f9.c
            @Override // Xb.d
            public final Object a(Object obj) {
                return FastPassInfoActivity.o5(lVar4, obj);
            }
        }).f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: f9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return FastPassInfoActivity.p5(this.a, (B8.a) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: f9.n
            @Override // Xb.b
            public final void a(Object obj) {
                FastPassInfoActivity.u5(lVar5, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar3, hVarV3);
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

    public void w5(q0 q0Var, ViewPager viewPager) {
        d0.a.b(this, q0Var, viewPager);
    }

    public void x5(View view, ViewPager viewPager) {
        d0.a.c(this, view, viewPager);
    }

    public void y5(q0 q0Var, ConstraintLayout constraintLayout) {
        d0.a.d(this, q0Var, constraintLayout);
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/fastpassinfo/FastPassInfoActivity$d", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewPager.j {
        public d() {
        }

        public void f(int position) {
            q.g(FastPassInfoActivity.this.Z4(), new Ka.a[]{FastPassInfoActivity.this.Y4().x(position)}, null, null, 6, null);
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
