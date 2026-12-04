package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import B8.b;
import D8.LocationState;
import I8.q0;
import L8.C0379u;
import L8.Y;
import O1.m;
import O1.r;
import O7.N;
import Tb.h;
import U7.C1946s;
import U7.C1960z0;
import U7.v;
import U7.w;
import Y8.ShowDialogEvent;
import Y8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import dagger.android.DispatchingAndroidInjector;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p070x8.C1847v3;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;
import w7.U;
import x7.x0;

/* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\bH\u0014¢\u0006\u0004\b!\u0010\u0005J\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b+\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R(\u00108\u001a\b\u0012\u0004\u0012\u00020*018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010JR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010`\u001a\u0004\ba\u0010b¨\u0006f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity;", "LI8/q0;", "Ld7/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "<init>", "()V", "", "destinationId", "Lza/G;", "e5", "(I)V", "A5", "D5", "d5", "u5", "y5", "a5", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "finish", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onPause", "outState", "onSaveInstanceState", "onDestroy", "LL8/u$b;", "contentType", "v5", "(LL8/u$b;)V", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lx7/x0;", "F", "Lx7/x0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "G", "Ldagger/android/DispatchingAndroidInjector;", "Y4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lw8/d;", "H", "Lw8/d;", "b5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "I", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "c5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lx8/v3;", "J", "Lx8/v3;", "X4", "()Lx8/v3;", "setActionCreator", "(Lx8/v3;)V", "actionCreator", "V", "Landroid/content/Intent;", "resultIntent", "LTb/h;", "W", "LTb/h;", "timerSubscription", "", "X", "startTimeMillis", "", "Y", "Z", "isTimeOut", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Lza/k;", "Z4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RefactoredFastPassActivity extends q0 implements d7.b, a {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private x0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public C1847v3 actionCreator;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private boolean isTimeOut;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final Intent resultIntent = new Intent();

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: e9.b
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassActivity.W4(this.a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LP7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LP7/a;)Landroid/content/Intent;", "", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_OFFERED_NEXT_SELECTION_TIME", "KEY_RESULT_OFFERED_STANDBY_PASS_MESSAGE", "KEY_IS_VISIBLE_STANDBY_PASS_SNACK_BAR_TITLE", "KEY_FACILITY_CODE", "KEY_PARK_TYPE", "KEY_CATEGORY_TYPE", "", "TIMEOUT_ATTRACTION_GREETING_MINUTES", "J", "TIMEOUT_SHOP_RESTAURANT_MINUTES", "KEY_STANDBY_PASS_START_TIME", "UNINITIALIZED_TIME", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, P7.a facility) {
            C1346t.f(context, "context");
            C1346t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) RefactoredFastPassActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
                intent.putExtra("key_park_type", (Serializable) facility.K6());
            }
            intent.putExtra("key_category_type", categoryType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private final void A5() {
        D5();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = b.a[Z4().ordinal()];
        long j = (i == 1 || i == 4) ? 3L : 10L;
        if (this.startTimeMillis == 0) {
            this.startTimeMillis = jCurrentTimeMillis;
        }
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(j)) - jCurrentTimeMillis;
        if (millis <= 0) {
            d5();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final Ka.l lVar = new Ka.l() { // from class: e9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.B5(this.a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: e9.o
            @Override // Xb.b
            public final void a(Object obj) {
                RefactoredFastPassActivity.C5(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5(RefactoredFastPassActivity refactoredFastPassActivity, Long l) {
        refactoredFastPassActivity.d5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void D5() {
        h hVar = this.timerSubscription;
        if (hVar != null && !hVar.b()) {
            hVar.d();
        }
        this.timerSubscription = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b W4(RefactoredFastPassActivity refactoredFastPassActivity) {
        Serializable serializableExtra = refactoredFastPassActivity.getIntent().getSerializableExtra("key_category_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.CategoryType");
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b Z4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int a5() {
        r rVarB = O1.a.a(this, R.id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.t();
        }
        return 0;
    }

    private final void d5() {
        if (this.isTimeOut) {
            return;
        }
        this.isTimeOut = true;
        p066w8.d.c(b5(), new ActionCreate[]{X4().W(false)}, null, null, 6, null);
        y5();
    }

    private final void e5(int destinationId) {
        if (destinationId == R.id.refactoredFastPassConfirmFragment) {
            A5();
            return;
        }
        this.startTimeMillis = 0L;
        this.isTimeOut = false;
        D5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(final RefactoredFastPassActivity refactoredFastPassActivity, B8.b it) {
        C1346t.f(it, "it");
        refactoredFastPassActivity.o();
        final Throwable error = it.getError();
        if (C1946s.c1(error)) {
            Y.INSTANCE.b(new Ka.l() { // from class: e9.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.l5(error, refactoredFastPassActivity, (Y.a) obj);
                }
            }).N(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.a1(error)) {
            final Y yB = Y.INSTANCE.b(new Ka.l() { // from class: e9.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.m5(error, refactoredFastPassActivity, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: e9.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.n5(yB, refactoredFastPassActivity, (String) obj);
                }
            });
            yB.N(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.d1(error)) {
            final Y yB2 = Y.INSTANCE.b(new Ka.l() { // from class: e9.g
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.o5(error, refactoredFastPassActivity, (Y.a) obj);
                }
            });
            yB2.o(new Ka.l() { // from class: e9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.g5(yB2, refactoredFastPassActivity, (String) obj);
                }
            });
            yB2.N(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.b1(error)) {
            Y yB3 = Y.INSTANCE.b(new Ka.l() { // from class: e9.i
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.h5(error, refactoredFastPassActivity, (Y.a) obj);
                }
            });
            yB3.g0(new Ka.a() { // from class: e9.j
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassActivity.i5(this.a);
                }
            });
            yB3.N(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C1946s.i1(error)) {
            int iA5 = refactoredFastPassActivity.a5();
            if (iA5 != R.id.standbyPassFacilitySelectFragment && iA5 != R.id.standbyPassFacilityDetailFragment) {
                return G.a;
            }
            final Y yB4 = Y.INSTANCE.b(new Ka.l() { // from class: e9.k
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.j5(error, refactoredFastPassActivity, (Y.a) obj);
                }
            });
            yB4.o(new Ka.l() { // from class: e9.l
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.k5(this.a, yB4, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB4, "OlcBlurDialogFragment"));
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G g5(Y y, RefactoredFastPassActivity refactoredFastPassActivity, String it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, y.getString(R.string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel))) {
            if (refactoredFastPassActivity.a5() == R.id.standbyPassFacilitySelectFragment) {
                p066w8.d dVarB5 = refactoredFastPassActivity.b5();
                C1847v3 c1847v3X4 = refactoredFastPassActivity.X4();
                N n = (N) refactoredFastPassActivity.c5().j().e();
                if (n == null) {
                    n = N.b;
                }
                List<U7.r> listK = (List) refactoredFastPassActivity.c5().b().e();
                if (listK == null) {
                    listK = C1321q.k();
                }
                dVarB5.b(new ActionCreate[]{c1847v3X4.R(n, listK)}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else {
                O1.a.a(refactoredFastPassActivity, R.id.nav_host_fragment).R();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G h5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G i5(RefactoredFastPassActivity refactoredFastPassActivity) {
        O1.a.a(refactoredFastPassActivity, R.id.nav_host_fragment).U(R.id.refactoredFastPassTicketSelectFragment, false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G j5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R.string.label_standby_pass_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(RefactoredFastPassActivity refactoredFastPassActivity, Y y, String it) {
        C1346t.f(it, "it");
        int iA5 = refactoredFastPassActivity.a5();
        if (iA5 == R.id.standbyPassFacilitySelectFragment) {
            refactoredFastPassActivity.u5();
        } else if (iA5 == R.id.standbyPassFacilityDetailFragment) {
            refactoredFastPassActivity.u5();
            P1.d.a(y).R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G l5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(true);
        build.d(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G m5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R.string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G n5(Y y, RefactoredFastPassActivity refactoredFastPassActivity, String it) {
        C1346t.f(it, "it");
        if (C1346t.a(it, y.getString(R.string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel))) {
            if (refactoredFastPassActivity.a5() == R.id.standbyPassFacilitySelectFragment) {
                p066w8.d dVarB5 = refactoredFastPassActivity.b5();
                C1847v3 c1847v3X4 = refactoredFastPassActivity.X4();
                N n = (N) refactoredFastPassActivity.c5().j().e();
                if (n == null) {
                    n = N.b;
                }
                List<U7.r> listK = (List) refactoredFastPassActivity.c5().b().e();
                if (listK == null) {
                    listK = C1321q.k();
                }
                dVarB5.b(new ActionCreate[]{c1847v3X4.R(n, listK)}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else {
                O1.a.a(refactoredFastPassActivity, R.id.nav_host_fragment).R();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G o5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(C1946s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R.string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(RefactoredFastPassActivity refactoredFastPassActivity, w it) {
        C1346t.f(it, "it");
        if (refactoredFastPassActivity.a5() == R.id.refactoredStandbyPassTimeSelectFragment || refactoredFastPassActivity.a5() == R.id.standbyPassTicketConfirmFragment) {
            return G.a;
        }
        refactoredFastPassActivity.v5(C0379u.b.STANDBY_PASS_ATTRACTION);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q5(RefactoredFastPassActivity refactoredFastPassActivity, m mVar, r destination, Bundle bundle) {
        C1346t.f(mVar, "<unused var>");
        C1346t.f(destination, "destination");
        refactoredFastPassActivity.e5(destination.t());
        refactoredFastPassActivity.X2().p0(destination.t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G r5(RefactoredFastPassActivity refactoredFastPassActivity, boolean z) {
        if (z) {
            int iA5 = refactoredFastPassActivity.a5();
            m mVarA = O1.a.a(refactoredFastPassActivity, R.id.nav_host_fragment);
            List list = (List) refactoredFastPassActivity.c5().L0().e();
            Integer numValueOf = null;
            if (list == null || list.isEmpty()) {
                if (iA5 == R.id.standbyPassFacilitySelectFragment) {
                    numValueOf = Integer.valueOf(R.id.action_standbyPassFacilitySelectFragment_to_refactoredFastPassConfirmFragment);
                } else if (iA5 == R.id.standbyPassFacilityDetailFragment) {
                    numValueOf = Integer.valueOf(R.id.action_standbyPassFacilityDetailFragment_to_refactoredFastPassConfirmFragment);
                } else if (iA5 == R.id.standbyPassTicketConfirmFragment) {
                    numValueOf = Integer.valueOf(R.id.action_refactoredStandbyPassTicketReSelectFragment_to_refactoredFastPassConfirmFragment);
                } else if (iA5 == R.id.refactoredStandbyPassTimeSelectFragment) {
                    numValueOf = Integer.valueOf(R.id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredFastPassConfirmFragment);
                }
            } else if (iA5 == R.id.standbyPassFacilitySelectFragment) {
                numValueOf = Integer.valueOf(R.id.action_standbyPassFacilitySelectFragment_to_refactoredFastPassConflictFragment);
            } else if (iA5 == R.id.standbyPassFacilityDetailFragment) {
                numValueOf = Integer.valueOf(R.id.action_standbyPassFacilityDetailFragment_to_refactoredFastPassConflictFragment);
            } else if (iA5 == R.id.standbyPassTicketConfirmFragment) {
                numValueOf = Integer.valueOf(R.id.action_refactoredStandbyPassTicketReSelectFragment_to_refactoredFastPassConflictFragment);
            } else if (iA5 == R.id.refactoredStandbyPassTimeSelectFragment) {
                numValueOf = Integer.valueOf(R.id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredFastPassConflictFragment);
            }
            if (numValueOf != null) {
                mVarA.L(numValueOf.intValue());
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G s5(RefactoredFastPassActivity refactoredFastPassActivity, U7.u offer) {
        String string;
        SbpAttractionSelectionTime sbpAttractionSelectionTime;
        Date dateZ9;
        W wBn;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2;
        String strRl;
        C1346t.f(offer, "offer");
        FastPassStandardV2 fastPassStandardV2A = offer.a();
        if (fastPassStandardV2A != null && (wBn = fastPassStandardV2A.bn()) != null && (fastPassStandardEntitlementV2 = (FastPassStandardEntitlementV2) wBn.get(0)) != null && (strRl = fastPassStandardEntitlementV2.rl()) != null) {
            refactoredFastPassActivity.resultIntent.putExtra("key_offered_entitlement_id", strRl);
            w7.d dVar = w7.d.a;
            v vVar = (v) refactoredFastPassActivity.c5().e().e();
            dVar.h(refactoredFastPassActivity, vVar != null ? vVar.L4() : null);
        }
        refactoredFastPassActivity.resultIntent.putExtra("key_web_view_action", "STANDBY_PASS");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) refactoredFastPassActivity.c5().c().e();
        int i = bVar == null ? -1 : b.a[bVar.ordinal()];
        if (i == 1) {
            W wB = offer.b();
            if (wB != null && (!wB.isEmpty())) {
                W wB2 = offer.b();
                if (wB2 == null || (sbpAttractionSelectionTime = (SbpAttractionSelectionTime) wB2.get(0)) == null || (dateZ9 = sbpAttractionSelectionTime.z9()) == null) {
                    string = null;
                } else {
                    int i2 = R.string.label_fastpass_ticketing_confirm_submit_notify;
                    String string2 = refactoredFastPassActivity.getString(R.string.label_time);
                    C1346t.e(string2, "getString(...)");
                    string = refactoredFastPassActivity.getString(i2, M.a(dateZ9, string2));
                }
                refactoredFastPassActivity.resultIntent.putExtra("key_offered_standby_pass_message", string);
            }
        } else if (i == 2 || i == 3) {
            refactoredFastPassActivity.resultIntent.putExtra("key_is_visible_standby_pass_snack_bar_title", false);
            String string3 = refactoredFastPassActivity.getString(R.string.label_standby_pass_get_success);
            C1346t.e(string3, "getString(...)");
            C1346t.c(refactoredFastPassActivity.resultIntent.putExtra("key_offered_standby_pass_message", string3));
        }
        refactoredFastPassActivity.X2().w1("StandbyPass_Get");
        U uX2 = refactoredFastPassActivity.X2();
        v vVar2 = (v) refactoredFastPassActivity.c5().e().e();
        uX2.B1(vVar2 != null ? vVar2.G4() : null);
        refactoredFastPassActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(RefactoredFastPassActivity refactoredFastPassActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            refactoredFastPassActivity.x4(refactoredFastPassActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            refactoredFastPassActivity.o();
        }
        return G.a;
    }

    private final void u5() {
        List<String> listK;
        int i = b.a[Z4().ordinal()];
        if (i == 1) {
            p066w8.d dVarB5 = b5();
            C1847v3 c1847v3X4 = X4();
            N n = (N) c5().j().e();
            if (n == null) {
                n = N.b;
            }
            List<U7.r> listK2 = (List) c5().b().e();
            if (listK2 == null) {
                listK2 = C1321q.k();
            }
            p066w8.d.c(dVarB5, new ActionCreate[]{c1847v3X4.R(n, listK2)}, u.FULL_SCREEN, null, 4, null);
            return;
        }
        if (i == 2 || i == 3) {
            p066w8.d dVarB6 = b5();
            C1847v3 c1847v3X5 = X4();
            N n2 = (N) c5().j().e();
            if (n2 == null) {
                n2 = N.b;
            }
            O7.l lVarA = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(Z4());
            List list = (List) c5().b().e();
            if (list != null) {
                listK = new ArrayList<>(C1321q.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listK.add(((U7.r) it.next()).g().Zm());
                }
            } else {
                listK = C1321q.k();
            }
            p066w8.d.c(dVarB6, new ActionCreate[]{c1847v3X5.S(n2, lVarA, listK)}, u.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(RefactoredFastPassActivity refactoredFastPassActivity, C0379u.b bVar) {
        q<Date, Date> qVarM0 = refactoredFastPassActivity.c5().M0(bVar);
        if (qVarM0 != null) {
            p066w8.d.c(refactoredFastPassActivity.b5(), new ActionCreate[]{refactoredFastPassActivity.X4().K(qVarM0.c(), qVarM0.d()), refactoredFastPassActivity.X4().W(true)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G x5(RefactoredFastPassActivity refactoredFastPassActivity, C0379u c0379u) {
        String str = (String) refactoredFastPassActivity.c5().d().e();
        if (str != null) {
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) refactoredFastPassActivity.c5().c().e();
            int iA5 = refactoredFastPassActivity.a5();
            if (iA5 == R.id.standbyPassFacilitySelectFragment) {
                p066w8.d dVarB5 = refactoredFastPassActivity.b5();
                ActionCreate actionCreateJ = refactoredFastPassActivity.X4().J(str, bVar);
                C1847v3 c1847v3X4 = refactoredFastPassActivity.X4();
                N n = (N) refactoredFastPassActivity.c5().j().e();
                if (n == null) {
                    n = N.b;
                }
                List<U7.r> listK = (List) refactoredFastPassActivity.c5().b().e();
                if (listK == null) {
                    listK = C1321q.k();
                }
                dVarB5.b(new ActionCreate[]{actionCreateJ, c1847v3X4.R(n, listK)}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else if (iA5 == R.id.standbyPassTicketConfirmFragment) {
                a.C0111a.b(refactoredFastPassActivity, P1.d.a(c0379u), refactoredFastPassActivity.X4(), refactoredFastPassActivity.c5(), refactoredFastPassActivity.b5(), null, 16, null);
            } else {
                p066w8.d.c(refactoredFastPassActivity.b5(), new ActionCreate[]{refactoredFastPassActivity.X4().J(str, bVar)}, null, "TAG_DISPATCH_CONTENT_RESELECT", 2, null);
                O1.a.a(refactoredFastPassActivity, R.id.nav_host_fragment).R();
            }
        }
        return G.a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void y5() {
        String string;
        String string2 = getString(R.string.label_snack_bar_title_error);
        C1346t.e(string2, "getString(...)");
        int i = b.a[Z4().ordinal()];
        if (i == 1) {
            string = getString(R.string.label_fastpass_confirm_timeout_error);
        } else if (i == 2 || i == 3) {
            string = getString(R.string.label_standby_pass_confirm_timeout_error);
        } else if (i != 4) {
            string = "";
        } else {
            string = getString(R.string.label_fastpass_confirm_timeout_error);
        }
        C1346t.c(string);
        X8.a.a.b(new ShowSnackbarEvent(new A9.a.ErrorNotice(string2, string, new Ka.a() { // from class: e9.n
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.z5();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5() {
        return G.a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void T(m mVar, C1847v3 c1847v3, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p066w8.d dVar, Date date) {
        a.C0111a.a(this, mVar, c1847v3, refactoredFastPassScreenStore, dVar, date);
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

    public final C1847v3 X4() {
        C1847v3 c1847v3 = this.actionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> Y4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public final p066w8.d b5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final RefactoredFastPassScreenStore c5() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public dagger.android.a<Object> f() {
        return Y4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        setResult(-1, this.resultIntent);
        super/*android.app.Activity*/.finish();
    }

    @Override // I8.q0
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1022 && resultCode == -1) {
            this.resultIntent.putExtra("key_offered_standby_pass_message", data != null ? data.getStringExtra("key_offered_next_selection_time") : null);
            this.resultIntent.putExtra("key_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = f.g(this, R.layout.activity_refactored_fastpass);
        if (savedInstanceState != null && savedInstanceState.containsKey("key_standby_pass_start_time")) {
            this.startTimeMillis = savedInstanceState.getLong("key_standby_pass_start_time");
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_category_type", Z4());
        U7.a.a(this, R.id.nav_host_fragment).h0(R.navigation.nav_graph_fastpass, bundle);
        U7.a.a(this, R.id.nav_host_fragment).p(new m.c() { // from class: e9.p
            public final void a(m mVar, r rVar, Bundle bundle2) {
                RefactoredFastPassActivity.q5(this.a, mVar, rVar, bundle2);
            }
        });
        C1960z0.z(c5().f(), this, new Ka.l() { // from class: e9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.t5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(c5().a(), this, new Ka.l() { // from class: e9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.f5(this.a, (b) obj);
            }
        });
        C1960z0.z(c5().Q0(), this, new Ka.l() { // from class: e9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.p5(this.a, (w) obj);
            }
        });
        C1960z0.z(C1960z0.y(c5().L0()), this, new Ka.l() { // from class: e9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.r5(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(c5().P0(), this, new Ka.l() { // from class: e9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.s5(this.a, (U7.u) obj);
            }
        });
        N serializableExtra = getIntent().getSerializableExtra("key_park_type");
        N parkType = serializableExtra instanceof N ? serializableExtra : null;
        if (parkType == null && (parkType = ((LocationState) Y2().getStore().b()).getParkType()) == null) {
            parkType = N.b;
        }
        p066w8.d.c(b5(), new ActionCreate[]{X4().P(getIntent().getStringExtra("key_facility_code"), parkType, Z4())}, null, null, 6, null);
    }

    protected void onDestroy() {
        D5();
        super.onDestroy();
    }

    @Override // I8.q0
    protected void onPause() {
        super.onPause();
        D5();
    }

    @Override // I8.q0
    protected void onResume() {
        super.onResume();
        r rVarB = U7.a.a(this, R.id.nav_host_fragment).B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.t()) : null;
        int i = R.id.refactoredFastPassConfirmFragment;
        if (numValueOf == null || numValueOf.intValue() != i || this.isTimeOut) {
            return;
        }
        A5();
    }

    protected void onSaveInstanceState(Bundle outState) {
        C1346t.f(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        outState.putLong("key_standby_pass_start_time", this.startTimeMillis);
    }

    public final void v5(final C0379u.b contentType) {
        String strC4;
        C1346t.f(contentType, "contentType");
        v vVar = (v) c5().e().e();
        C0379u.Companion companion = C0379u.INSTANCE;
        if (vVar == null || (strC4 = vVar.c4()) == null) {
            strC4 = "";
        }
        final C0379u c0379uA = companion.a(contentType, strC4);
        c0379uA.Y(new Ka.a() { // from class: e9.v
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.w5(this.a, contentType);
            }
        });
        c0379uA.Z(new Ka.a() { // from class: e9.c
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.x5(this.a, c0379uA);
            }
        });
        c0379uA.N(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }
}
