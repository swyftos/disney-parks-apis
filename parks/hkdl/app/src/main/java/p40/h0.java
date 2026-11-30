package p40;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004R\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lp40/h0;", "Li40/b;", "", "<init>", "()V", "", "H2", "L2", "R2", "O2", "Q2", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "M2", "N2", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lz40/b;", "recommenderSubMenuSharedViewModel", "Lz40/b;", "getRecommenderSubMenuSharedViewModel", "()Lz40/b;", "P2", "(Lz40/b;)V", "Lb50/j;", "binding$delegate", "Ly40/d;", "I2", "()Lb50/j;", "binding", "Lm40/c;", "entryPoint", "Lm40/c;", "", "siteScheme", "Ljava/lang/String;", "", "primaryGuestAffiliations", "Ljava/util/List;", "Lk40/a;", "geniePlusAnalytics", "Lk40/a;", "J2", "()Lk40/a;", "setGeniePlusAnalytics", "(Lk40/a;)V", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "K2", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetGeniePlusFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetGeniePlusFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,878:1\n1563#2:879\n1634#2,3:880\n774#2:883\n865#2,2:884\n774#2:886\n865#2,2:887\n1869#2,2:889\n295#2,2:891\n1761#2,3:893\n*S KotlinDebug\n*F\n+ 1 GetGeniePlusFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment\n*L\n335#1:879\n335#1:880,3\n377#1:883\n377#1:884,2\n379#1:886\n379#1:887,2\n379#1:889,2\n744#1:891,2\n848#1:893,3\n*E\n"})
public final class h0 extends i40.b {
    private m40.c entryPoint;
    private List<String> primaryGuestAffiliations;
    public z40.b recommenderSubMenuSharedViewModel;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(h0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private String siteScheme = "";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.j> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.j.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.j invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.j.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment$onResume$1", f = "GetGeniePlusFragment.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new c(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            List list;
            h0 h0Var2;
            h0 h0Var3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h0Var = h0.this;
                z40.a aVar = h0Var.viewModel;
                if (aVar != null) {
                    this.L$0 = h0Var;
                    this.label = 1;
                    Object objF0 = aVar.F0(this);
                    if (objF0 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    h0Var2 = h0Var;
                    obj = objF0;
                } else {
                    list = null;
                }
                h0Var.primaryGuestAffiliations = list;
                if (h0.this.primaryGuestAffiliations != null) {
                    h0Var3 = h0.this;
                    if (h0Var3.entryPoint == m40.c.GeniePlusStandalone) {
                        h0Var3.R2();
                        h0Var3.Q2();
                        h0Var3.L2();
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var2 = (h0) this.L$0;
            ResultKt.throwOnFailure(obj);
            h0 h0Var4 = h0Var2;
            list = (List) obj;
            h0Var = h0Var4;
            h0Var.primaryGuestAffiliations = list;
            if (h0.this.primaryGuestAffiliations != null) {
                h0Var3 = h0.this;
                if (h0Var3.entryPoint == m40.c.GeniePlusStandalone) {
                    h0Var3.R2();
                    h0Var3.Q2();
                    h0Var3.L2();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void H2() {
        O2();
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.Y();
        }
    }

    private final b50.j I2() {
        return (b50.j) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L2() {
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            s9.b.d(getTime(), (Long) aVar.y1().getValue());
            List list = (List) aVar.U0().getValue();
            if (list == null) {
                J2();
                Intrinsics.checkNotNullExpressionValue(h0.class.getSimpleName(), "getSimpleName(...)");
                aVar.u0();
                throw null;
            }
            List list2 = list;
            new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                r2();
                throw null;
            }
            K2();
            throw null;
        }
    }

    private final void O2() {
        I2().screenHeaderImage.setVisibility(4);
        I2().geniePlusGroup.setVisibility(4);
        if (getPrePlanningFragment() != null) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        J2();
        Intrinsics.checkNotNullExpressionValue(h0.class.getSimpleName(), "getSimpleName(...)");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q2() {
        TextView textView = I2().howToPurchaseTitle;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R2() {
        b50.t tVarM2;
        TextView textView;
        u1 prePlanningFragment = getPrePlanningFragment();
        if (String.valueOf((prePlanningFragment == null || (tVarM2 = prePlanningFragment.M2()) == null || (textView = tVarM2.fragmentNameDisplay) == null) ? null : textView.getText()).length() == 0) {
            M2();
        }
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final k40.a J2() {
        Intrinsics.throwUninitializedPropertyAccessException("geniePlusAnalytics");
        return null;
    }

    public final m60.e K2() {
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    public void M2() {
        b50.t tVarM2;
        TextView textView;
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || (tVarM2 = prePlanningFragment.M2()) == null || (textView = tVarM2.fragmentNameDisplay) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public void N2() {
        b50.t tVarM2;
        TextView textView;
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || (tVarM2 = prePlanningFragment.M2()) == null || (textView = tVarM2.fragmentNameDisplay) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final void P2(z40.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.recommenderSubMenuSharedViewModel = bVar;
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
        P2((z40.b) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.b.class));
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_get_genie_plus, container, false);
    }

    public void onResume() {
        if (this.entryPoint == m40.c.GeniePlusStandalone) {
            O2();
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null);
        } else {
            H2();
        }
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        m40.c cVarValueOf;
        String string;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarL1 = aVar.l1()) == null || (cVarValueOf = (m40.c) r0VarL1.getValue()) == null) {
            Bundle arguments = getArguments();
            cVarValueOf = (arguments == null || (string = arguments.getString("entryPoint", m40.c.GeniePlusStandalone.toString())) == null) ? null : m40.c.valueOf(string);
        }
        this.entryPoint = cVarValueOf;
        v2();
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
