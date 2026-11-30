package com.disney.wdpro.facilityui.fragments.finder;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.CategoryItem;
import com.disney.wdpro.facilityui.e2;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.c2;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.g0;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/v;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "setupUI", "l0", "a0", "observeLiveData", "h0", "f0", "i0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "g0", "onDestroyView", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "genericMapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "Lcom/disney/wdpro/facilityui/fragments/finder/o;", "adapter", "Lcom/disney/wdpro/facilityui/fragments/finder/o;", "Lbo/e;", "binding", "Lbo/e;", "", "currentItemPos", "I", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGenericFacilityTypeSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericFacilityTypeSelectorFragment.kt\ncom/disney/wdpro/facilityui/fragments/finder/GenericFacilityTypeSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n363#2,7:241\n*S KotlinDebug\n*F\n+ 1 GenericFacilityTypeSelectorFragment.kt\ncom/disney/wdpro/facilityui/fragments/finder/GenericFacilityTypeSelectorFragment\n*L\n98#1:241,7\n*E\n"})
public final class v extends androidx.fragment.app.l implements TraceFieldInterface {

    @NotNull
    public static final String CURRENT_CATEGORY = "CurrentCategory";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final float EXPAND_OVERSHOOT_INTERPOLATOR_TENSION = 1.5f;
    public static final int MAX_CATEGORIES_ITEMS_DISPLAY = 12;
    public Trace _nr_trace;
    private o adapter;

    @Nullable
    private bo.e binding;
    private int currentItemPos;
    private c2 genericMapViewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finder.v$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/v$a;", "", "<init>", "()V", "Lco/b;", "facilityType", "Lcom/disney/wdpro/facilityui/fragments/finder/v;", "a", "(Lco/b;)Lcom/disney/wdpro/facilityui/fragments/finder/v;", "", "MAX_CATEGORIES_ITEMS_DISPLAY", "I", "", "EXPAND_OVERSHOOT_INTERPOLATOR_TENSION", "F", "", "CURRENT_CATEGORY", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final v a(@Nullable CategoryItem facilityType) {
            v vVar = new v();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CurrentCategory", facilityType);
            vVar.setArguments(bundle);
            return vVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/finder/v$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "p0", "", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationStart", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation p0) {
            c2 c2Var = v.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.E0();
            v.this.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation p0) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation p0) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"com/disney/wdpro/facilityui/fragments/finder/v$c", "Landroidx/transition/k$h;", "Landroidx/transition/k;", "transition", "", "h", "(Landroidx/transition/k;)V", "a", "e", "j", "d", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements androidx.transition.k.h {
        c() {
        }

        public void a(androidx.transition.k transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        public void d(androidx.transition.k transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        public void e(androidx.transition.k transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }

        public void h(androidx.transition.k transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(v.this.getContext());
            bo.e eVar = v.this.binding;
            bVarR.y(eVar != null ? eVar.closeButton : null);
        }

        public void j(androidx.transition.k transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/facilityui/fragments/finder/v$d", "Landroid/app/Dialog;", "", "onBackPressed", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends Dialog {
        d(androidx.fragment.app.r rVar, int i) {
            super(rVar, i);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            v.this.g0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void a0() {
        FrameLayout frameLayout;
        RecyclerView recyclerView;
        TextView textView;
        bo.e eVar = this.binding;
        if (eVar != null && (textView = eVar.closeButton) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.finder.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    v.b0(this.a, view);
                }
            });
        }
        g0 g0Var = new g0(getContext(), new g0.b() { // from class: com.disney.wdpro.facilityui.fragments.finder.r
            public final void a(View view, int i) {
                v.c0(this.a, view, i);
            }
        });
        bo.e eVar2 = this.binding;
        if (eVar2 != null && (recyclerView = eVar2.facilityTypeList) != null) {
            recyclerView.addOnItemTouchListener(g0Var);
        }
        bo.e eVar3 = this.binding;
        if (eVar3 == null || (frameLayout = eVar3.filterDismissLayout) == null) {
            return;
        }
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.finder.s
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return v.e0(this.a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(v vVar, View view) {
        c2 c2Var = vVar.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(v vVar, View view, int i) {
        c2 c2Var = null;
        if (vVar.currentItemPos == i) {
            c2 c2Var2 = vVar.genericMapViewModel;
            if (c2Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var = c2Var2;
            }
            c2Var.E0();
            return;
        }
        o oVar = vVar.adapter;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            oVar = null;
        }
        oVar.I(i);
        view.setPressed(true);
        c2 c2Var3 = vVar.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        c2 c2Var4 = vVar.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var = c2Var4;
        }
        c2Var3.L0(c2Var.Y().get(i).getCategory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e0(v vVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, "<unused var>");
        vVar.g0();
        return false;
    }

    private final void f0() {
        LinearLayout linearLayout;
        bo.e eVar = this.binding;
        if (eVar == null || (linearLayout = eVar.listSelectorContainer) == null) {
            return;
        }
        androidx.transition.b bVar = new androidx.transition.b();
        bVar.j0(getResources().getInteger(k2.baymax_category_list_collapse_duration));
        androidx.transition.s.a(linearLayout, bVar);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = (int) getResources().getDimension(g2.baymax_category_selector_initial_height);
        linearLayout.setLayoutParams(layoutParams);
    }

    private final void h0() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), e2.menu_bar_fade_out);
        bo.e eVar = this.binding;
        if (eVar != null && (frameLayout2 = eVar.menuBarContainer) != null) {
            frameLayout2.startAnimation(animationLoadAnimation);
        }
        bo.e eVar2 = this.binding;
        if (eVar2 != null && (frameLayout = eVar2.filterDismissLayout) != null) {
            frameLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), e2.category_selector_background_fade_out));
        }
        animationLoadAnimation.setAnimationListener(new b());
    }

    private final void i0() {
        final LinearLayout linearLayout;
        bo.e eVar = this.binding;
        if (eVar == null || (linearLayout = eVar.listSelectorContainer) == null) {
            return;
        }
        linearLayout.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.finder.u
            @Override // java.lang.Runnable
            public final void run() {
                v.j0(this.a, linearLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(v vVar, LinearLayout linearLayout) {
        androidx.transition.b bVar = new androidx.transition.b();
        bVar.m0(new OvershootInterpolator(1.5f));
        bVar.j0(vVar.getResources().getInteger(k2.baymax_category_list_expand_duration));
        bVar.c(vVar.new c());
        androidx.transition.s.a(linearLayout, bVar);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = -2;
        linearLayout.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(v vVar, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            vVar.g0();
        }
        return Unit.INSTANCE;
    }

    private final void l0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        bo.e eVar = this.binding;
        com.disney.wdpro.commons.adapter.e eVar2 = null;
        ViewGroup.LayoutParams layoutParams = (eVar == null || (recyclerView2 = eVar.facilityTypeList) == null) ? null : recyclerView2.getLayoutParams();
        com.disney.wdpro.commons.adapter.e eVar3 = this.adapter;
        if (eVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            eVar3 = null;
        }
        int itemCount = 12;
        if (eVar3.getItemCount() <= 12) {
            com.disney.wdpro.commons.adapter.e eVar4 = this.adapter;
            if (eVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                eVar2 = eVar4;
            }
            itemCount = eVar2.getItemCount();
        }
        if (layoutParams != null) {
            layoutParams.height = itemCount * getResources().getDimensionPixelSize(g2.facility_type_item_height);
        }
        bo.e eVar5 = this.binding;
        if (eVar5 == null || (recyclerView = eVar5.facilityTypeList) == null) {
            return;
        }
        recyclerView.setLayoutParams(layoutParams);
    }

    private final void observeLiveData() {
        c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.u1().observe(this, new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.finder.t
            public final Object invoke(Object obj) {
                return v.k0(this.a, (Boolean) obj);
            }
        }));
    }

    private final void setupUI() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        GlueTextView glueTextView;
        GlueTextView glueTextView2;
        CharSequence text;
        bo.e eVar = this.binding;
        o oVar = null;
        if (eVar != null && (glueTextView2 = eVar.categorySelectHeader) != null) {
            String string = (eVar == null || glueTextView2 == null || (text = glueTextView2.getText()) == null) ? null : text.toString();
            glueTextView2.setContentDescription(string + getString(n2.accessibility_label_separator) + getString(n2.accessibility_heading_suffix));
        }
        bo.e eVar2 = this.binding;
        if (eVar2 != null && (glueTextView = eVar2.categorySelectHeader) != null) {
            glueTextView.setTypeface(com.disney.wdpro.support.font.a.d(getActivity()), 1);
        }
        c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        o oVar2 = new o(c2Var.Y());
        this.adapter = oVar2;
        bo.e eVar3 = this.binding;
        if (eVar3 != null && (recyclerView5 = eVar3.facilityTypeList) != null) {
            recyclerView5.setAdapter(oVar2);
        }
        o oVar3 = this.adapter;
        if (oVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            oVar = oVar3;
        }
        oVar.I(this.currentItemPos);
        bo.e eVar4 = this.binding;
        if (eVar4 != null && (recyclerView4 = eVar4.facilityTypeList) != null) {
            recyclerView4.setHasFixedSize(true);
        }
        bo.e eVar5 = this.binding;
        if (eVar5 != null && (recyclerView3 = eVar5.facilityTypeList) != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        }
        bo.e eVar6 = this.binding;
        if (eVar6 != null && (recyclerView2 = eVar6.facilityTypeList) != null) {
            recyclerView2.addItemDecoration(new com.disney.wdpro.support.widget.i(getActivity()));
        }
        bo.e eVar7 = this.binding;
        if (eVar7 != null && (recyclerView = eVar7.facilityTypeList) != null) {
            recyclerView.scrollToPosition(this.currentItemPos);
        }
        l0();
        i0();
    }

    public final void g0() {
        f0();
        h0();
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("GenericFacilityTypeSelectorFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "GenericFacilityTypeSelectorFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GenericFacilityTypeSelectorFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        setStyle(2, o2.CategorySelectorDialogTheme);
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((com.disney.wdpro.facilityui.b) applicationContext).m().f(this);
        this.genericMapViewModel = (c2) v1.f(requireActivity(), getViewModelFactory()).a(c2.class);
        observeLiveData();
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new d(requireActivity(), getTheme());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View viewInflate;
        try {
            TraceMachine.enterMethod(this._nr_trace, "GenericFacilityTypeSelectorFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GenericFacilityTypeSelectorFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        bo.e eVarC = bo.e.c(inflater, container, false);
        this.binding = eVarC;
        if (eVarC == null || (viewInflate = eVarC.getRoot()) == null) {
            viewInflate = inflater.inflate(l2.fragment_category_selection, container, false);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        c2 c2Var = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("CurrentCategory") : null;
        CategoryItem categoryItem = serializable instanceof CategoryItem ? (CategoryItem) serializable : null;
        if (categoryItem != null) {
            c2 c2Var2 = this.genericMapViewModel;
            if (c2Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var = c2Var2;
            }
            Iterator<GenericFacilityTypeUIModel> it = c2Var.Y().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getCategory().getId(), categoryItem.getId())) {
                    break;
                } else {
                    i++;
                }
            }
            this.currentItemPos = i;
        }
        setupUI();
        a0();
    }
}
