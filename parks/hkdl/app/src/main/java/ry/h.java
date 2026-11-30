package ry;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.a$f;
import mv.k;
import s1.v;
import sy.MobileOrderRecommendArrivalWindowNewOfferModel;
import zu.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R(\u0010.\u001a\b\u0012\u0004\u0012\u00020!0-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00067"}, d2 = {"Lry/h;", "Luy/d;", "<init>", "()V", "", "headerText", "", "a3", "(Ljava/lang/String;)V", "V2", "Lry/i$b;", "event", "T2", "(Lry/i$b;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lry/i;", "viewModel$delegate", "Lkotlin/Lazy;", "R2", "()Lry/i;", "viewModel", "Liy/c;", "binding", "Liy/c;", "Lry/h$b;", "listener", "Lry/h$b;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "S2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,175:1\n65#2,2:176\n50#2:178\n67#2:179\n34#2,3:180\n37#2:184\n34#3:183\n1282#4,6:185\n1282#4,6:191\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment\n*L\n69#1:176,2\n69#1:178\n69#1:179\n39#1:180,3\n39#1:184\n39#1:183\n105#1:185,6\n108#1:191,6\n*E\n"})
public final class h extends uy.d {
    private iy.c binding;
    private b listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: ry.a
        public final Object invoke() {
            return h.c3(this.a);
        }
    });
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lry/h$b;", "", "Lqy/b;", "f0", "()Lqy/b;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        qy.b f0();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderArrivalWindowErrorFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorFragment\n*L\n1#1,67:1\n69#2:68\n*E\n"})
    public static final class c implements Function1<i.b, Unit> {
        public c() {
        }

        public final void a(i.b bVar) {
            h.this.T2(bVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    private final i R2() {
        return (i) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T2(i.b event) {
        if (event instanceof i.b.a) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ry.d
                @Override // java.lang.Runnable
                public final void run() {
                    h.U2(this.a);
                }
            }, ((i.b.a) event).getDelay());
            return;
        }
        if (!(event instanceof i.b.C0069b)) {
            if (event instanceof i.b.c) {
                a3(((i.b.c) event).getHeaderText());
            }
        } else {
            com.disney.wdpro.aligator.c cVarS2 = s2();
            if (cVarS2 != null) {
                cVarS2.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(h hVar) {
        r activity = hVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void V2() {
        iy.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cVar = null;
        }
        cVar.composeRecommendArrivalWindow.setContent(v.c(-804041467, true, new Function2() { // from class: ry.c
            public final Object invoke(Object obj, Object obj2) {
                return h.W2(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(final h hVar, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-804041467, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorFragment.handleScreenStates.<anonymous> (MobileOrderArrivalWindowErrorFragment.kt:98)");
            }
            i.MobileOrderRecommendAWState cVar = (i.MobileOrderRecommendAWState) d0.a(hVar.R2().F(), (CoroutineContext) null, composer, 0, 1).getValue();
            boolean zB = cVar.getLoading();
            n nVarC = cVar.getLocationBanner();
            MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModelD = cVar.getNewOfferModel();
            cVar.a();
            boolean zR = composer.R(hVar);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ry.f
                    public final Object invoke(Object obj) {
                        return h.X2(this.a, (MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                composer.I(objO);
            }
            Function1 function1 = (Function1) objO;
            boolean zR2 = composer.R(hVar);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: ry.g
                    public final Object invoke(Object obj) {
                        return h.Y2(this.a, (String) obj);
                    }
                };
                composer.I(objO2);
            }
            sy.g.d(zB, nVarC, mobileOrderRecommendArrivalWindowNewOfferModelD, null, function1, (Function1) objO2, composer, n.$stable << 3);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(h hVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        hVar.R2().E(mobileOrderRecommendArrivalWindowNewOfferModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y2(h hVar, String str) {
        hVar.R2().J(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(h hVar) {
        hVar.R2().I();
        return Unit.INSTANCE;
    }

    private final void a3(String headerText) {
        H2();
        ux.f fVarT2 = t2();
        if (fVarT2 != null) {
            fVarT2.setHeaderTitle(headerText);
            fVarT2.g();
            fVarT2.b(new Function0() { // from class: ry.e
                public final Object invoke() {
                    return h.b3(this.a);
                }
            });
        }
        uy.d.G2(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(h hVar) {
        i iVarR2 = hVar.R2();
        Bundle arguments = hVar.getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("RECOMMEND_ARRIVAL_WINDOW_DISMISS_FLOW_PARAM", false)) {
            z = true;
        }
        iVarR2.H(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i c3(h hVar) {
        hVar.S2();
        return (i) v1.c(hVar, (u1.c) null).a(i.class);
    }

    public final pu.i<i> S2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy.d
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.listener = (b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b bVar = this.listener;
        if (bVar != null) {
            bVar.f0();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        iy.c cVarC = iy.c.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(cVarC, "inflate(...)");
        this.binding = cVarC;
        if (cVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            cVarC = null;
        }
        ConstraintLayout root = cVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // uy.d
    public void onResume() {
        super.onResume();
        R2().N();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        V2();
        m0<i.b> m0VarG = R2().G();
        mv.a.a(this, m0VarG);
        m0VarG.observe(this, new a$f(new c()));
        i iVarR2 = R2();
        Bundle arguments = getArguments();
        iVarR2.K(arguments != null ? (ArrivalWindowErrorModel) arguments.getParcelable("RECOMMEND_ARRIVAL_WINDOW_MODEL_PARAM") : null);
        R2().O();
        C2(new Function0() { // from class: ry.b
            public final Object invoke() {
                return h.Z2(this.a);
            }
        });
    }
}
