package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import A8.b;
import H8.p0;
import K8.C0989u;
import K8.Z;
import L7.EnumC1451l;
import L7.N;
import M7.e;
import R7.FastPassTicket;
import R7.StandbyPassOffer;
import R7.u;
import Tb.h;
import X8.ShowDialogEvent;
import X8.ShowSnackbarEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.f;
import com.disney.id.android.Guest;
import dagger.android.DispatchingAndroidInjector;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$navigation;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import kotlin.C1653a;
import kotlin.m;
import kotlin.r;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.U;
import p256t7.AbstractC5102x0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.V3;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5742s;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;

/* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u0005J\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\bH\u0014¢\u0006\u0004\b!\u0010\u0005J\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b+\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R(\u00108\u001a\b\u0012\u0004\u0012\u00020*018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010QR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001b\u0010d\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c¨\u0006f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity;", "LH8/p0;", "LZ6/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/a;", "<init>", "()V", "", "destinationId", "Lza/G;", "c5", "(I)V", "y5", "B5", "b5", "s5", "w5", "Y4", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "finish", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "onPause", "outState", "onSaveInstanceState", "onDestroy", "LK8/u$b;", "contentType", "t5", "(LK8/u$b;)V", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "Lt7/x0;", "E", "Lt7/x0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "F", "Ldagger/android/DispatchingAndroidInjector;", "W4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lv8/d;", "G", "Lv8/d;", "Z4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "H", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "a5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "sharedStore", "Lw8/V3;", "I", "Lw8/V3;", "V4", "()Lw8/V3;", "setActionCreator", "(Lw8/V3;)V", "actionCreator", "J", "Landroid/content/Intent;", "resultIntent", "LTb/h;", "V", "LTb/h;", "timerSubscription", "", "W", "startTimeMillis", "", "X", "Z", "isTimeOut", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "Y", "Lza/k;", "X4", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredFastPassActivity extends p0 implements Z6.b, a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private AbstractC5102x0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public RefactoredFastPassScreenStore sharedStore;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V3 actionCreator;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private h timerSubscription;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private long startTimeMillis;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private boolean isTimeOut;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Intent resultIntent = new Intent();

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private final k categoryType = l.a(new Ka.a() { // from class: d9.b
        @Override // Ka.a
        public final Object invoke() {
            return RefactoredFastPassActivity.U4(this.f32892a);
        }
    });

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.RefactoredFastPassActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/RefactoredFastPassActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LM7/a;", "facility", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LM7/a;)Landroid/content/Intent;", "", "KEY_RESULT_OFFERED_ENTITLEMENT_ID", "Ljava/lang/String;", "KEY_OFFERED_NEXT_SELECTION_TIME", "KEY_RESULT_OFFERED_STANDBY_PASS_MESSAGE", "KEY_IS_VISIBLE_STANDBY_PASS_SNACK_BAR_TITLE", "KEY_FACILITY_CODE", "KEY_PARK_TYPE", "KEY_CATEGORY_TYPE", "", "TIMEOUT_ATTRACTION_GREETING_MINUTES", "J", "TIMEOUT_SHOP_RESTAURANT_MINUTES", "KEY_STANDBY_PASS_START_TIME", "UNINITIALIZED_TIME", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Intent a(Context context, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, M7.a facility) {
            C4448t.f(context, "context");
            C4448t.f(categoryType, "categoryType");
            Intent intent = new Intent(context, (Class<?>) RefactoredFastPassActivity.class);
            if (facility != null) {
                intent.putExtra("key_facility_code", facility.a4());
                intent.putExtra("key_park_type", facility.getParkType());
            }
            intent.putExtra("key_category_type", categoryType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RefactoredFastPassActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44120a;

        static {
            int[] iArr = new int[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.values().length];
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44173g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44175i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44176j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.f44174h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f44120a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void B5() {
        h hVar = this.timerSubscription;
        if (hVar != null && !hVar.b()) {
            hVar.d();
        }
        this.timerSubscription = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b U4(RefactoredFastPassActivity refactoredFastPassActivity) {
        Serializable serializableExtra = refactoredFastPassActivity.getIntent().getSerializableExtra("key_category_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.CategoryType");
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) serializableExtra;
    }

    private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b X4() {
        return (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) this.categoryType.getValue();
    }

    private final int Y4() {
        r rVarB = C1653a.a(this, R$id.nav_host_fragment).B();
        if (rVarB != null) {
            return rVarB.getId();
        }
        return 0;
    }

    private final void b5() {
        if (this.isTimeOut) {
            return;
        }
        this.isTimeOut = true;
        p283v8.d.c(Z4(), new ActionCreate[]{V4().V(false)}, null, null, 6, null);
        w5();
    }

    private final void c5(int destinationId) {
        if (destinationId == R$id.refactoredFastPassConfirmFragment) {
            y5();
            return;
        }
        this.startTimeMillis = 0L;
        this.isTimeOut = false;
        B5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d5(final RefactoredFastPassActivity refactoredFastPassActivity, A8.b it) {
        C4448t.f(it, "it");
        refactoredFastPassActivity.q();
        final Throwable error = it.getError();
        if (C5742s.b1(error)) {
            Z.INSTANCE.b(new Ka.l() { // from class: d9.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.j5(error, refactoredFastPassActivity, (Z.a) obj);
                }
            }).L(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.Z0(error)) {
            final Z zB = Z.INSTANCE.b(new Ka.l() { // from class: d9.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.k5(error, refactoredFastPassActivity, (Z.a) obj);
                }
            });
            refactoredFastPassActivity.a5().c().e();
            zB.p(new Ka.l() { // from class: d9.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.l5(zB, refactoredFastPassActivity, (String) obj);
                }
            });
            zB.L(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.c1(error)) {
            final Z zB2 = Z.INSTANCE.b(new Ka.l() { // from class: d9.g
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.m5(error, refactoredFastPassActivity, (Z.a) obj);
                }
            });
            zB2.p(new Ka.l() { // from class: d9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.e5(zB2, refactoredFastPassActivity, (String) obj);
                }
            });
            zB2.L(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.a1(error)) {
            Z zB3 = Z.INSTANCE.b(new Ka.l() { // from class: d9.i
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.f5(error, refactoredFastPassActivity, (Z.a) obj);
                }
            });
            zB3.g0(new Ka.a() { // from class: d9.j
                @Override // Ka.a
                public final Object invoke() {
                    return RefactoredFastPassActivity.g5(this.f32922a);
                }
            });
            zB3.L(refactoredFastPassActivity.getSupportFragmentManager(), "OlcBlurDialogFragment");
        } else if (C5742s.h1(error)) {
            int iY4 = refactoredFastPassActivity.Y4();
            if (iY4 != R$id.standbyPassFacilitySelectFragment && iY4 != R$id.standbyPassFacilityDetailFragment) {
                return G.f62060a;
            }
            final Z zB4 = Z.INSTANCE.b(new Ka.l() { // from class: d9.k
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.h5(error, refactoredFastPassActivity, (Z.a) obj);
                }
            });
            zB4.p(new Ka.l() { // from class: d9.l
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return RefactoredFastPassActivity.i5(this.f32927a, zB4, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB4, "OlcBlurDialogFragment"));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(Z z10, RefactoredFastPassActivity refactoredFastPassActivity, String it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, z10.getString(R$string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel))) {
            if (refactoredFastPassActivity.Y4() == R$id.standbyPassFacilitySelectFragment) {
                p283v8.d dVarZ4 = refactoredFastPassActivity.Z4();
                V3 v3V4 = refactoredFastPassActivity.V4();
                N nE = refactoredFastPassActivity.a5().j().e();
                if (nE == null) {
                    nE = N.TDL;
                }
                List<FastPassTicket> listE = refactoredFastPassActivity.a5().b().e();
                if (listE == null) {
                    listE = C4423q.k();
                }
                dVarZ4.b(new ActionCreate[]{v3V4.Q(nE, listE)}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else {
                C1653a.a(refactoredFastPassActivity, R$id.nav_host_fragment).R();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(RefactoredFastPassActivity refactoredFastPassActivity) {
        C1653a.a(refactoredFastPassActivity, R$id.nav_host_fragment).U(R$id.refactoredFastPassTicketSelectFragment, false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R$string.label_standby_pass_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(RefactoredFastPassActivity refactoredFastPassActivity, Z z10, String it) {
        C4448t.f(it, "it");
        int iY4 = refactoredFastPassActivity.Y4();
        if (iY4 == R$id.standbyPassFacilitySelectFragment) {
            refactoredFastPassActivity.s5();
        } else if (iY4 == R$id.standbyPassFacilityDetailFragment) {
            refactoredFastPassActivity.s5();
            O1.d.a(z10).R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(true);
        build.d(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R$string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(Z z10, RefactoredFastPassActivity refactoredFastPassActivity, String it) {
        C4448t.f(it, "it");
        if (C4448t.a(it, z10.getString(R$string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel))) {
            if (refactoredFastPassActivity.Y4() == R$id.standbyPassFacilitySelectFragment) {
                p283v8.d dVarZ4 = refactoredFastPassActivity.Z4();
                V3 v3V4 = refactoredFastPassActivity.V4();
                N nE = refactoredFastPassActivity.a5().j().e();
                if (nE == null) {
                    nE = N.TDL;
                }
                List<FastPassTicket> listE = refactoredFastPassActivity.a5().b().e();
                if (listE == null) {
                    listE = C4423q.k();
                }
                dVarZ4.b(new ActionCreate[]{v3V4.Q(nE, listE)}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else {
                C1653a.a(refactoredFastPassActivity, R$id.nav_host_fragment).R();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(Throwable th, RefactoredFastPassActivity refactoredFastPassActivity, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(C5742s.h(th, refactoredFastPassActivity, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = refactoredFastPassActivity.getString(R$string.label_fantasy_springs_standby_pass_attraction_ticketing_check_dialog_cancel);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(RefactoredFastPassActivity refactoredFastPassActivity, StandbyPassOffer it) {
        C4448t.f(it, "it");
        if (refactoredFastPassActivity.Y4() == R$id.refactoredStandbyPassTimeSelectFragment || refactoredFastPassActivity.Y4() == R$id.standbyPassTicketConfirmFragment) {
            return G.f62060a;
        }
        refactoredFastPassActivity.t5(C0989u.b.STANDBY_PASS_ATTRACTION);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o5(RefactoredFastPassActivity refactoredFastPassActivity, m mVar, r destination, Bundle bundle) {
        C4448t.f(mVar, "<unused var>");
        C4448t.f(destination, "destination");
        refactoredFastPassActivity.c5(destination.getId());
        refactoredFastPassActivity.W2().p0(destination.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(RefactoredFastPassActivity refactoredFastPassActivity, boolean z10) {
        if (z10) {
            int iY4 = refactoredFastPassActivity.Y4();
            m mVarA = C1653a.a(refactoredFastPassActivity, R$id.nav_host_fragment);
            List<e> listE = refactoredFastPassActivity.a5().L0().e();
            Integer numValueOf = null;
            if (listE == null || listE.isEmpty()) {
                if (iY4 == R$id.standbyPassFacilitySelectFragment) {
                    numValueOf = Integer.valueOf(R$id.action_standbyPassFacilitySelectFragment_to_refactoredFastPassConfirmFragment);
                } else if (iY4 == R$id.standbyPassFacilityDetailFragment) {
                    numValueOf = Integer.valueOf(R$id.action_standbyPassFacilityDetailFragment_to_refactoredFastPassConfirmFragment);
                } else if (iY4 == R$id.standbyPassTicketConfirmFragment) {
                    numValueOf = Integer.valueOf(R$id.action_refactoredStandbyPassTicketReSelectFragment_to_refactoredFastPassConfirmFragment);
                } else if (iY4 == R$id.refactoredStandbyPassTimeSelectFragment) {
                    numValueOf = Integer.valueOf(R$id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredFastPassConfirmFragment);
                }
            } else if (iY4 == R$id.standbyPassFacilitySelectFragment) {
                numValueOf = Integer.valueOf(R$id.action_standbyPassFacilitySelectFragment_to_refactoredFastPassConflictFragment);
            } else if (iY4 == R$id.standbyPassFacilityDetailFragment) {
                numValueOf = Integer.valueOf(R$id.action_standbyPassFacilityDetailFragment_to_refactoredFastPassConflictFragment);
            } else if (iY4 == R$id.standbyPassTicketConfirmFragment) {
                numValueOf = Integer.valueOf(R$id.action_refactoredStandbyPassTicketReSelectFragment_to_refactoredFastPassConflictFragment);
            } else if (iY4 == R$id.refactoredStandbyPassTimeSelectFragment) {
                numValueOf = Integer.valueOf(R$id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredFastPassConflictFragment);
            }
            if (numValueOf != null) {
                mVarA.L(numValueOf.intValue());
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(RefactoredFastPassActivity refactoredFastPassActivity, u offer) {
        String string;
        SbpAttractionSelectionTime sbpAttractionSelectionTime;
        Date dateG9;
        W<FastPassStandardEntitlementV2> wHn;
        FastPassStandardEntitlementV2 fastPassStandardEntitlementV2;
        String entitlementId;
        C4448t.f(offer, "offer");
        FastPassStandardV2 standard = offer.getStandard();
        if (standard != null && (wHn = standard.Hn()) != null && (fastPassStandardEntitlementV2 = wHn.get(0)) != null && (entitlementId = fastPassStandardEntitlementV2.getEntitlementId()) != null) {
            refactoredFastPassActivity.resultIntent.putExtra("key_offered_entitlement_id", entitlementId);
            C4877d c4877d = C4877d.f51552a;
            R7.v vVarE = refactoredFastPassActivity.a5().e().e();
            c4877d.h(refactoredFastPassActivity, vVarE != null ? vVarE.getFacility() : null);
        }
        refactoredFastPassActivity.resultIntent.putExtra("key_web_view_action", "STANDBY_PASS");
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = refactoredFastPassActivity.a5().c().e();
        int i10 = bVarE == null ? -1 : b.f44120a[bVarE.ordinal()];
        if (i10 == 1) {
            W<SbpAttractionSelectionTime> wB = offer.b();
            if (wB != null && (!wB.isEmpty())) {
                W<SbpAttractionSelectionTime> wB2 = offer.b();
                if (wB2 == null || (sbpAttractionSelectionTime = wB2.get(0)) == null || (dateG9 = sbpAttractionSelectionTime.G9()) == null) {
                    string = null;
                } else {
                    int i11 = R$string.label_fastpass_ticketing_confirm_submit_notify;
                    String string2 = refactoredFastPassActivity.getString(R$string.label_time);
                    C4448t.e(string2, "getString(...)");
                    string = refactoredFastPassActivity.getString(i11, O.a(dateG9, string2));
                }
                refactoredFastPassActivity.resultIntent.putExtra("key_offered_standby_pass_message", string);
            }
        } else if (i10 == 2 || i10 == 3) {
            refactoredFastPassActivity.resultIntent.putExtra("key_is_visible_standby_pass_snack_bar_title", false);
            String string3 = refactoredFastPassActivity.getString(R$string.label_standby_pass_get_success);
            C4448t.e(string3, "getString(...)");
            C4448t.c(refactoredFastPassActivity.resultIntent.putExtra("key_offered_standby_pass_message", string3));
        }
        U.x1(refactoredFastPassActivity.W2(), "StandbyPass_Get", null, 2, null);
        U uW2 = refactoredFastPassActivity.W2();
        R7.v vVarE2 = refactoredFastPassActivity.a5().e().e();
        uW2.C1(vVarE2 != null ? vVarE2.G4() : null);
        refactoredFastPassActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(RefactoredFastPassActivity refactoredFastPassActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            refactoredFastPassActivity.v4(refactoredFastPassActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            refactoredFastPassActivity.q();
        }
        return G.f62060a;
    }

    private final void s5() {
        List<String> listK;
        int i10 = b.f44120a[X4().ordinal()];
        if (i10 == 1) {
            p283v8.d dVarZ4 = Z4();
            V3 v3V4 = V4();
            N nE = a5().j().e();
            if (nE == null) {
                nE = N.TDL;
            }
            List<FastPassTicket> listE = a5().b().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            p283v8.d.c(dVarZ4, new ActionCreate[]{v3V4.Q(nE, listE)}, v.FULL_SCREEN, null, 4, null);
            return;
        }
        if (i10 == 2 || i10 == 3) {
            p283v8.d dVarZ5 = Z4();
            V3 v3V5 = V4();
            N nE2 = a5().j().e();
            if (nE2 == null) {
                nE2 = N.TDL;
            }
            EnumC1451l enumC1451lA = jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.INSTANCE.a(X4());
            List<FastPassTicket> listE2 = a5().b().e();
            if (listE2 != null) {
                listK = new ArrayList<>(C4423q.v(listE2, 10));
                Iterator<T> it = listE2.iterator();
                while (it.hasNext()) {
                    listK.add(((FastPassTicket) it.next()).getTicket().Fn());
                }
            } else {
                listK = C4423q.k();
            }
            p283v8.d.c(dVarZ5, new ActionCreate[]{v3V5.R(nE2, enumC1451lA, listK)}, v.FULL_SCREEN, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5(RefactoredFastPassActivity refactoredFastPassActivity, C0989u.b bVar) {
        q<Date, Date> qVarM0 = refactoredFastPassActivity.a5().M0(bVar);
        if (qVarM0 != null) {
            p283v8.d.c(refactoredFastPassActivity.Z4(), new ActionCreate[]{refactoredFastPassActivity.V4().J(qVarM0.c(), qVarM0.d()), refactoredFastPassActivity.V4().V(true)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(RefactoredFastPassActivity refactoredFastPassActivity, C0989u c0989u) {
        String strE = refactoredFastPassActivity.a5().d().e();
        if (strE != null) {
            jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = refactoredFastPassActivity.a5().c().e();
            int iY4 = refactoredFastPassActivity.Y4();
            if (iY4 == R$id.standbyPassFacilitySelectFragment) {
                p283v8.d dVarZ4 = refactoredFastPassActivity.Z4();
                ActionCreate actionCreateI = refactoredFastPassActivity.V4().I(strE, bVarE);
                V3 v3V4 = refactoredFastPassActivity.V4();
                N nE = refactoredFastPassActivity.a5().j().e();
                if (nE == null) {
                    nE = N.TDL;
                }
                List<FastPassTicket> listE = refactoredFastPassActivity.a5().b().e();
                if (listE == null) {
                    listE = C4423q.k();
                }
                dVarZ4.b(new ActionCreate[]{actionCreateI, v3V4.Q(nE, listE)}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_RESELECT");
            } else if (iY4 == R$id.standbyPassTicketConfirmFragment) {
                a.C0380a.b(refactoredFastPassActivity, O1.d.a(c0989u), refactoredFastPassActivity.V4(), refactoredFastPassActivity.a5(), refactoredFastPassActivity.Z4(), null, 16, null);
            } else {
                p283v8.d.c(refactoredFastPassActivity.Z4(), new ActionCreate[]{refactoredFastPassActivity.V4().I(strE, bVarE)}, null, "TAG_DISPATCH_CONTENT_RESELECT", 2, null);
                C1653a.a(refactoredFastPassActivity, R$id.nav_host_fragment).R();
            }
        }
        return G.f62060a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    private final void w5() {
        String string;
        String string2 = getString(R$string.label_snack_bar_title_error);
        C4448t.e(string2, "getString(...)");
        int i10 = b.f44120a[X4().ordinal()];
        if (i10 == 1) {
            string = getString(R$string.label_fastpass_confirm_timeout_error);
        } else if (i10 == 2 || i10 == 3) {
            string = getString(R$string.label_standby_pass_confirm_timeout_error);
        } else if (i10 != 4) {
            string = "";
        } else {
            string = getString(R$string.label_fastpass_confirm_timeout_error);
        }
        C4448t.c(string);
        W8.a.f12775a.b(new ShowSnackbarEvent(new p336z9.a.ErrorNotice(string2, string, new Ka.a() { // from class: d9.n
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.x5();
            }
        }, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5() {
        return G.f62060a;
    }

    private final void y5() {
        B5();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = b.f44120a[X4().ordinal()];
        long j10 = (i10 == 1 || i10 == 4) ? 3L : 10L;
        if (this.startTimeMillis == 0) {
            this.startTimeMillis = jCurrentTimeMillis;
        }
        long millis = (this.startTimeMillis + TimeUnit.MINUTES.toMillis(j10)) - jCurrentTimeMillis;
        if (millis <= 0) {
            b5();
            return;
        }
        Tb.c<Long> cVarO = Tb.c.y(millis, TimeUnit.MILLISECONDS).o(Vb.a.b());
        final Ka.l lVar = new Ka.l() { // from class: d9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.z5(this.f32930a, (Long) obj);
            }
        };
        this.timerSubscription = cVarO.v(new Xb.b() { // from class: d9.o
            @Override // Xb.b
            public final void a(Object obj) {
                RefactoredFastPassActivity.A5(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5(RefactoredFastPassActivity refactoredFastPassActivity, Long l10) {
        refactoredFastPassActivity.b5();
        return G.f62060a;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.a
    public void P(m mVar, V3 v10, RefactoredFastPassScreenStore refactoredFastPassScreenStore, p283v8.d dVar, Date date) {
        a.C0380a.a(this, mVar, v10, refactoredFastPassScreenStore, dVar, date);
    }

    @Override // H8.p0
    public View U2() {
        AbstractC5102x0 abstractC5102x0 = this.binding;
        if (abstractC5102x0 == null) {
            C4448t.w("binding");
            abstractC5102x0 = null;
        }
        return abstractC5102x0.o();
    }

    public final V3 V4() {
        V3 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> W4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d Z4() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final RefactoredFastPassScreenStore a5() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.sharedStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return W4();
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1, this.resultIntent);
        super.finish();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1022 && resultCode == -1) {
            this.resultIntent.putExtra("key_offered_standby_pass_message", data != null ? data.getStringExtra("key_offered_next_selection_time") : null);
            this.resultIntent.putExtra("key_offered_entitlement_id", data != null ? data.getStringExtra("key_offered_entitlement_id") : null);
            finish();
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (AbstractC5102x0) f.g(this, R$layout.activity_refactored_fastpass);
        if (savedInstanceState != null && savedInstanceState.containsKey("key_standby_pass_start_time")) {
            this.startTimeMillis = savedInstanceState.getLong("key_standby_pass_start_time");
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_category_type", X4());
        C5707a.a(this, R$id.nav_host_fragment).h0(R$navigation.nav_graph_fastpass, bundle);
        C5707a.a(this, R$id.nav_host_fragment).p(new m.c() { // from class: d9.p
            @Override // N1.m.c
            public final void a(m mVar, r rVar, Bundle bundle2) {
                RefactoredFastPassActivity.o5(this.f32934a, mVar, rVar, bundle2);
            }
        });
        A0.z(a5().f(), this, new Ka.l() { // from class: d9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.r5(this.f32936a, (RequestStatus) obj);
            }
        });
        A0.z(a5().a(), this, new Ka.l() { // from class: d9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.d5(this.f32938a, (b) obj);
            }
        });
        A0.z(a5().Q0(), this, new Ka.l() { // from class: d9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.n5(this.f32940a, (StandbyPassOffer) obj);
            }
        });
        A0.z(A0.y(a5().L0()), this, new Ka.l() { // from class: d9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.p5(this.f32942a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(a5().P0(), this, new Ka.l() { // from class: d9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return RefactoredFastPassActivity.q5(this.f32945a, (u) obj);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("key_park_type");
        N parkType = serializableExtra instanceof N ? (N) serializableExtra : null;
        if (parkType == null && (parkType = X2().getStore().b().getParkType()) == null) {
            parkType = N.TDL;
        }
        p283v8.d.c(Z4(), new ActionCreate[]{V4().O(getIntent().getStringExtra("key_facility_code"), parkType, X4())}, null, null, 6, null);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onDestroy() {
        B5();
        super.onDestroy();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onPause() {
        super.onPause();
        B5();
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onResume() {
        super.onResume();
        r rVarB = C5707a.a(this, R$id.nav_host_fragment).B();
        Integer numValueOf = rVarB != null ? Integer.valueOf(rVarB.getId()) : null;
        int i10 = R$id.refactoredFastPassConfirmFragment;
        if (numValueOf == null || numValueOf.intValue() != i10 || this.isTimeOut) {
            return;
        }
        y5();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        C4448t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putLong("key_standby_pass_start_time", this.startTimeMillis);
    }

    public final void t5(final C0989u.b contentType) {
        String caution;
        C4448t.f(contentType, "contentType");
        R7.v vVarE = a5().e().e();
        C0989u.Companion companion = C0989u.INSTANCE;
        if (vVarE == null || (caution = vVarE.getCaution()) == null) {
            caution = "";
        }
        final C0989u c0989uA = companion.a(contentType, caution);
        c0989uA.W(new Ka.a() { // from class: d9.v
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.u5(this.f32947a, contentType);
            }
        });
        c0989uA.Y(new Ka.a() { // from class: d9.c
            @Override // Ka.a
            public final Object invoke() {
                return RefactoredFastPassActivity.v5(this.f32894a, c0989uA);
            }
        });
        c0989uA.L(getSupportFragmentManager(), "OlcBlurDialogFragment");
    }
}
