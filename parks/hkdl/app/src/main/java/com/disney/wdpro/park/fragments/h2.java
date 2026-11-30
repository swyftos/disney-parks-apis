package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.activities.PrivacyAndLegalFoundationActivity;
import com.disney.wdpro.park.model.About;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002*+B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/disney/wdpro/park/fragments/h2;", "Lcp/b;", "Lcom/disney/wdpro/park/fragments/j2;", "Ls70/b0;", "<init>", "()V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "w2", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/fragments/j2;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "onDestroyView", "", "getInsetTargetViews", "()Ljava/util/List;", "Lu10/p;", "binding", "Lu10/p;", "Lcom/disney/wdpro/park/fragments/h2$b;", "privacyAndLegalListener", "Lcom/disney/wdpro/park/fragments/h2$b;", "Companion", "b", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class h2 extends cp.b<j2> implements s70.b0 {
    private u10.p binding;
    private b privacyAndLegalListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.h2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/fragments/h2$a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/fragments/h2;", "a", "()Lcom/disney/wdpro/park/fragments/h2;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final h2 a() {
            h2 h2Var = new h2();
            h2Var.setArguments(new Bundle());
            return h2Var;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/fragments/h2$b;", "", "Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;", "privacyAndLegal", "", "t1", "(Lcom/disney/wdpro/park/model/About$PrivacyAndLegal$Item;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void t1(About.PrivacyAndLegal.Item privacyAndLegal);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.PrivacyAndLegalViewFragment$onViewCreated$1", f = "PrivacyAndLegalViewFragment.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/park/fragments/g2;", "privacyAndLegalUiState", "", "<anonymous>", "(Lcom/disney/wdpro/park/fragments/g2;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.fragments.PrivacyAndLegalViewFragment$onViewCreated$1$1", f = "PrivacyAndLegalViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        @SourceDebugExtension({"SMAP\nPrivacyAndLegalViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyAndLegalViewFragment.kt\ncom/disney/wdpro/park/fragments/PrivacyAndLegalViewFragment$onViewCreated$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1869#2,2:130\n*S KotlinDebug\n*F\n+ 1 PrivacyAndLegalViewFragment.kt\ncom/disney/wdpro/park/fragments/PrivacyAndLegalViewFragment$onViewCreated$1$1\n*L\n67#1:130,2\n*E\n"})
        static final class a extends SuspendLambda implements Function2<g2, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ h2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h2 h2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = h2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void d(h2 h2Var, About.PrivacyAndLegal.Item item, View view) {
                b bVar = h2Var.privacyAndLegalListener;
                if (bVar != null) {
                    bVar.t1(item);
                }
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(g2 g2Var, Continuation<? super Unit> continuation) {
                return create(g2Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                List<About.PrivacyAndLegal.Item> items;
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                SnowballHeader snowballHeader;
                TextSwitcher headerViewTitle;
                About.PrivacyAndLegal.Title title;
                g2 g2Var = (g2) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (g2Var instanceof g2.Success) {
                    g2.Success success = (g2.Success) g2Var;
                    About.PrivacyAndLegal privacyAndLegal = success.getAbout().getPrivacyAndLegal();
                    String text = (privacyAndLegal == null || (title = privacyAndLegal.getTitle()) == null) ? null : title.getText();
                    u10.p pVar = this.this$0.binding;
                    if (pVar != null && (snowballHeader = pVar.privacyAndLegalSnowballHeader) != null && (headerViewTitle = snowballHeader.getHeaderViewTitle()) != null) {
                        headerViewTitle.setText(text);
                        headerViewTitle.setContentDescription(text);
                        headerViewTitle.setFocusable(true);
                        headerViewTitle.setImportantForAccessibility(1);
                    }
                    u10.p pVar2 = this.this$0.binding;
                    if (pVar2 != null && (linearLayout2 = pVar2.privacyAndLegalElements) != null) {
                        linearLayout2.removeAllViews();
                    }
                    About.PrivacyAndLegal privacyAndLegal2 = success.getAbout().getPrivacyAndLegal();
                    if (privacyAndLegal2 != null && (items = privacyAndLegal2.getItems()) != null) {
                        final h2 h2Var = this.this$0;
                        for (final About.PrivacyAndLegal.Item item : items) {
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(h2Var.getContext());
                            u10.p pVar3 = h2Var.binding;
                            u10.s sVarC = u10.s.c(layoutInflaterFrom, pVar3 != null ? pVar3.privacyAndLegalElements : null, false);
                            Intrinsics.checkNotNullExpressionValue(sVarC, "inflate(...)");
                            TextView root = sVarC.getRoot();
                            About.PrivacyAndLegal.Title title2 = item.getTitle();
                            root.setText(title2 != null ? title2.getText() : null);
                            sVarC.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.i2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    h2.c.a.d(h2Var, item, view);
                                }
                            });
                            u10.p pVar4 = h2Var.binding;
                            if (pVar4 != null && (linearLayout = pVar4.privacyAndLegalElements) != null) {
                                linearLayout.addView(sVarC.getRoot());
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h2.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarB = androidx.lifecycle.o.b(h2.v2(h2.this).E(), h2.this.getViewLifecycleOwner().getLifecycle(), (androidx.lifecycle.u.b) null, 2, (Object) null);
                a aVar = new a(h2.this, null);
                this.label = 1;
                if (ln0.k.l(iVarB, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ j2 v2(h2 h2Var) {
        return (j2) h2Var.q2();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    public List<View> getInsetTargetViews() {
        LinearLayout linearLayout;
        List<View> listListOf;
        u10.p pVar = this.binding;
        return (pVar == null || (linearLayout = pVar.privacyAndLegalElements) == null || (listListOf = CollectionsKt.listOf(linearLayout)) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof PrivacyAndLegalFoundationActivity) {
            this.privacyAndLegalListener = (b) context;
        } else {
            Objects.toString(context);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        u10.p pVarC = u10.p.c(inflater, container, false);
        this.binding = pVarC;
        if (pVarC != null) {
            return pVarC.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.privacyAndLegalListener = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: w2, reason: merged with bridge method [inline-methods] */
    public j2 p2(androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (j2) androidx.lifecycle.v1.d(requireActivity(), factory).a(j2.class);
    }
}
