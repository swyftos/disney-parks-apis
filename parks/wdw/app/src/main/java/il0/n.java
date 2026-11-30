package il0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.w2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import g3.u;
import i1.jg;
import i1.z7;
import jl0.s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import n1.b3;
import n1.i0;
import n1.v0;
import n1.w;
import n1.w0;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "section", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "f", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n607#2:162\n604#2,6:163\n1282#3,3:169\n1285#3,3:173\n1282#3,6:177\n1282#3,6:183\n1282#3,6:190\n1282#3,6:229\n1282#3,6:272\n605#4:172\n75#5:176\n75#5:189\n87#6,6:196\n94#6:285\n80#7,6:202\n87#7,3:217\n90#7,2:226\n80#7,6:245\n87#7,3:260\n90#7,2:269\n94#7:280\n94#7:284\n391#8,9:208\n400#8:228\n391#8,9:251\n400#8:271\n401#8,2:278\n401#8,2:282\n4360#9,6:220\n4360#9,6:263\n70#10:235\n67#10,9:236\n77#10:281\n1#11:286\n66#12,5:287\n*S KotlinDebug\n*F\n+ 1 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n*L\n54#1:162\n54#1:163,6\n54#1:169,3\n54#1:173,3\n60#1:177,6\n74#1:183,6\n91#1:190,6\n108#1:229,6\n140#1:272,6\n54#1:172\n56#1:176\n75#1:189\n97#1:196,6\n97#1:285\n97#1:202,6\n97#1:217,3\n97#1:226,2\n133#1:245,6\n133#1:260,3\n133#1:269,2\n133#1:280\n97#1:284\n97#1:208,9\n97#1:228\n133#1:251,9\n133#1:271\n133#1:278,2\n97#1:282,2\n97#1:220,6\n133#1:263,6\n133#1:235\n133#1:236,9\n133#1:281\n69#1:287,5\n*E\n"})
public final class n {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionKt$FormMessageSection$1$1$listener$1$1", f = "FormMessageSection.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ w2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w2 w2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = w2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w2 w2Var = this.p;
                int iO = w2Var.o();
                this.o = 1;
                if (w2Var.q(iO, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionKt$FormMessageSection$2$1$1", f = "FormMessageSection.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ g2.i p;
        final /* synthetic */ androidx.compose.ui.focus.k q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g2.i iVar, androidx.compose.ui.focus.k kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = iVar;
            this.q = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.p.w(true);
                this.o = 1;
                if (z0.b(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            androidx.compose.ui.focus.k.g(this.q, 0, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionKt$FormMessageSection$2$2$3$1$1$1", f = "FormMessageSection.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ w2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w2 w2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = w2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w2 w2Var = this.p;
                int iO = w2Var.o();
                this.o = 1;
                if (w2Var.q(iO, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"il0/n$d", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n*L\n1#1,69:1\n70#2,2:70\n*E\n"})
    public static final class d implements v0 {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener b;

        public d(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.a = viewTreeObserver;
            this.b = onGlobalLayoutListener;
        }

        public void dispose() {
            this.a.removeOnGlobalLayoutListener(this.b);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void f(@Nullable androidx.compose.ui.e eVar, @NotNull final InputSection inputSection, @Nullable Input.ValidationError validationError, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        String title;
        final String title2;
        Object obj;
        androidx.compose.ui.e eVar4;
        int i4;
        final Input.ValidationError validationError2 = validationError;
        Intrinsics.checkNotNullParameter(inputSection, "section");
        n1.m mVarA = mVar.A(1592417747);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(inputSection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(validationError2) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar5 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(1592417747, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSection (FormMessageSection.kt:51)");
            }
            final w2 w2VarD = l2.d(0, mVarA, 0, 1);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final p0 p0Var = (p0) objN;
            final ViewTreeObserver viewTreeObserver = ((View) mVarA.l(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
            boolean zChanged = mVarA.changed(w2VarD) | mVarA.P(p0Var) | mVarA.P(viewTreeObserver);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: il0.i
                    public final Object invoke(Object obj2) {
                        return n.g(viewTreeObserver, w2VarD, p0Var, (w0) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            n1.z0.c(viewTreeObserver, (Function1) objN2, mVarA, 0);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new androidx.compose.ui.focus.k();
                mVarA.G(objN3);
            }
            androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objN3;
            g2.i iVar = (g2.i) mVarA.l(g1.g());
            InputSection.SingleInputSection singleInputSection = inputSection instanceof InputSection.SingleInputSection ? (InputSection.SingleInputSection) inputSection : null;
            if (singleInputSection == null) {
                mVarA.s(1804372573);
                mVarA.q();
                eVar4 = eVar5;
                mVar2 = mVarA;
            } else {
                mVarA.s(1804372574);
                Input input = singleInputSection.getInput();
                Boolean required = input.getRequired();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(required, bool)) {
                    mVarA.s(2142025873);
                    title = e3.h.b(nk0.h.smi_form_message_required, new Object[]{input.getLabel().getTitle()}, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(2142029356);
                    mVarA.q();
                    title = input.getLabel().getTitle();
                }
                if (Intrinsics.areEqual(input.getRequired(), bool)) {
                    mVarA.s(2142033288);
                    title2 = e3.h.b(nk0.h.smi_form_message_section_required_acccessibility, new Object[]{input.getLabel().getTitle()}, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(2142037484);
                    mVarA.q();
                    title2 = input.getLabel().getTitle();
                }
                String id = ((InputSection.SingleInputSection) inputSection).getInput().getId();
                boolean zP = mVarA.P(iVar);
                Object objN4 = mVarA.N();
                if (zP || objN4 == aVar.a()) {
                    obj = null;
                    objN4 = new b(iVar, kVar, null);
                    mVarA.G(objN4);
                } else {
                    obj = null;
                }
                n1.z0.g(id, (Function2) objN4, mVarA, 0);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, 1, obj);
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                sl0.a.c cVar = sl0.a.c.a;
                androidx.compose.foundation.layout.j.f fVarR = jVar.r(cVar.e());
                b2.e.a aVar3 = b2.e.a;
                d0 d0VarA = c0.a(fVarR, aVar3.g(), mVarA, 54);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
                z2.g.a aVar4 = z2.g.k0;
                Function0 function0A = aVar4.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarA, aVar4.e());
                z4.b(mVarA2, i0VarF, aVar4.g());
                Function2 function2B = aVar4.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar4.f());
                g0 g0Var = g0.a;
                final String strB = e3.h.b(nk0.h.smi_form_message_screen_accessibility, new Object[]{title}, mVarA, 0);
                boolean zChanged2 = mVarA.changed(strB) | mVarA.changed(title2);
                Object objN5 = mVarA.N();
                if (zChanged2 || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: il0.j
                        public final Object invoke(Object obj2) {
                            return n.i(strB, title2, (g3.g0) obj2);
                        }
                    };
                    mVarA.G(objN5);
                }
                androidx.compose.ui.e eVarN = p2.n(i3.h(q0.b(androidx.compose.ui.focus.l.a(u.f(eVar5, false, (Function1) objN5, 1, (Object) null), kVar), false, (f0.m) null, 3, (Object) null), 0.0f, 1, (Object) null), cVar.f());
                u3.j.a aVar5 = u3.j.b;
                int iA = aVar5.a();
                z7 z7Var = z7.a;
                int i6 = z7.b;
                androidx.compose.ui.e eVar6 = eVar5;
                int i7 = i3;
                eVar4 = eVar6;
                jg.j(title, eVarN, sl0.k.j(z7Var, mVarA, i6).getForm().getFormInputTitleText(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVarA, i6).A(), mVarA, 0, 0, 130040);
                mVar2 = mVarA;
                String hintText = input.getHintText();
                if (hintText == null) {
                    mVar2.s(-1621082447);
                    mVar2.q();
                    i4 = i6;
                } else {
                    mVar2.s(-1621082446);
                    i4 = i6;
                    jg.j(hintText, p2.n(i3.h(aVar2, 0.0f, 1, (Object) null), cVar.f()), sl0.k.j(z7Var, mVar2, i6).getForm().getFormSubTitleText(), (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar5.f()), 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar2, i6).C(), mVar2, 48, 0, 130040);
                    mVar2 = mVar2;
                    Unit unit = Unit.INSTANCE;
                    mVar2.q();
                }
                androidx.compose.ui.e eVarI = l2.i(androidx.compose.foundation.h.d(i3.f(aVar2, 0.0f, 1, (Object) null), sl0.k.j(z7Var, mVar2, i4).getForm().getFormInputBackground(), (x1) null, 2, (Object) null), w2VarD, false, (d0.w0) null, false, 14, (Object) null);
                d0 d0VarI = q.i(aVar3.o(), false);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF2 = mVar2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarI);
                Function0 function0A2 = aVar4.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                n1.m mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarI, aVar4.e());
                z4.b(mVarA3, i0VarF2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar4.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                boolean zChanged3 = mVar2.changed(w2VarD) | mVar2.P(p0Var);
                Object objN6 = mVar2.N();
                if (zChanged3 || objN6 == aVar.a()) {
                    objN6 = new Function0() { // from class: il0.k
                        public final Object invoke() {
                            return n.j(w2VarD, p0Var);
                        }
                    };
                    mVar2.G(objN6);
                }
                validationError2 = validationError;
                s.b(input, validationError2, (Function0) objN6, mVar2, (i7 >> 3) & 112);
                mVar2.i();
                mVar2.i();
                Unit unit2 = Unit.INSTANCE;
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: il0.l
                public final Object invoke(Object obj2, Object obj3) {
                    return n.k(eVar3, inputSection, validationError2, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 g(ViewTreeObserver viewTreeObserver, final w2 w2Var, final p0 p0Var, w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: il0.m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                n.h(w2Var, p0Var);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new d(viewTreeObserver, onGlobalLayoutListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(w2 w2Var, p0 p0Var) {
        if (w2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(w2Var, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        g3.d0.f0(g0Var, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(w2 w2Var, p0 p0Var) {
        if (w2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(w2Var, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(androidx.compose.ui.e eVar, InputSection inputSection, Input.ValidationError validationError, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        f(eVar, inputSection, validationError, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
