package fk0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.v2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c0.w0;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.twobigears.audio360.AudioEngine;
import d3.u;
import g1.af;
import g1.u7;
import gk0.s;
import k1.c0;
import k1.d3;
import k1.m0;
import k1.n0;
import k1.q0;
import k1.q3;
import k3.y;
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
import o0.i3;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "section", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "f", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n607#2:162\n604#2,6:163\n1282#3,3:169\n1285#3,3:173\n1282#3,6:177\n1282#3,6:183\n1282#3,6:190\n1282#3,6:229\n1282#3,6:272\n605#4:172\n75#5:176\n75#5:189\n87#6,6:196\n94#6:285\n80#7,6:202\n87#7,3:217\n90#7,2:226\n80#7,6:245\n87#7,3:260\n90#7,2:269\n94#7:280\n94#7:284\n391#8,9:208\n400#8:228\n391#8,9:251\n400#8:271\n401#8,2:278\n401#8,2:282\n4360#9,6:220\n4360#9,6:263\n70#10:235\n67#10,9:236\n77#10:281\n1#11:286\n66#12,5:287\n*S KotlinDebug\n*F\n+ 1 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n*L\n54#1:162\n54#1:163,6\n54#1:169,3\n54#1:173,3\n60#1:177,6\n74#1:183,6\n91#1:190,6\n108#1:229,6\n140#1:272,6\n54#1:172\n56#1:176\n75#1:189\n97#1:196,6\n97#1:285\n97#1:202,6\n97#1:217,3\n97#1:226,2\n133#1:245,6\n133#1:260,3\n133#1:269,2\n133#1:280\n97#1:284\n97#1:208,9\n97#1:228\n133#1:251,9\n133#1:271\n133#1:278,2\n97#1:282,2\n97#1:220,6\n133#1:263,6\n133#1:235\n133#1:236,9\n133#1:281\n69#1:287,5\n*E\n"})
public final class n {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionKt$FormMessageSection$1$1$listener$1$1", f = "FormMessageSection.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ v2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v2 v2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = v2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v2 v2Var = this.k;
                int iM = v2Var.m();
                this.j = 1;
                if (v2Var.o(iM, this) == coroutine_suspended) {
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
        int j;
        final /* synthetic */ d2.i k;
        final /* synthetic */ androidx.compose.ui.focus.k l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d2.i iVar, androidx.compose.ui.focus.k kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = iVar;
            this.l = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.k.w(true);
                this.j = 1;
                if (z0.b(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            androidx.compose.ui.focus.k.g(this.l, 0, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSectionKt$FormMessageSection$2$2$3$1$1$1", f = "FormMessageSection.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ v2 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v2 v2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = v2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                v2 v2Var = this.k;
                int iM = v2Var.m();
                this.j = 1;
                if (v2Var.o(iM, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"fk0/n$d", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 FormMessageSection.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/FormMessageSectionKt\n*L\n1#1,69:1\n70#2,2:70\n*E\n"})
    public static final class d implements m0 {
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
    public static final void f(Modifier modifier, final InputSection inputSection, Input.ValidationError validationError, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        String title;
        final String title2;
        Object obj;
        Modifier modifier4;
        int i4;
        final Input.ValidationError validationError2 = validationError;
        Intrinsics.checkNotNullParameter(inputSection, "section");
        Composer composerD = composer.D(1592417747);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(inputSection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(validationError2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            Modifier modifier5 = i5 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1592417747, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.FormMessageSection (FormMessageSection.kt:51)");
            }
            final v2 v2VarD = k2.d(0, composerD, 0, 1);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            final p0 p0Var = (p0) objO;
            final ViewTreeObserver viewTreeObserver = ((View) composerD.p(AndroidCompositionLocals_androidKt.k())).getViewTreeObserver();
            boolean zChanged = composerD.changed(v2VarD) | composerD.R(p0Var) | composerD.R(viewTreeObserver);
            Object objO2 = composerD.O();
            if (zChanged || objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: fk0.i
                    public final Object invoke(Object obj2) {
                        return n.g(viewTreeObserver, v2VarD, p0Var, (n0) obj2);
                    }
                };
                composerD.I(objO2);
            }
            q0.c(viewTreeObserver, (Function1) objO2, composerD, 0);
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new androidx.compose.ui.focus.k();
                composerD.I(objO3);
            }
            androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objO3;
            d2.i iVar = (d2.i) composerD.p(g1.g());
            InputSection.SingleInputSection singleInputSection = inputSection instanceof InputSection.SingleInputSection ? (InputSection.SingleInputSection) inputSection : null;
            if (singleInputSection == null) {
                composerD.v(1804372573);
                composerD.t();
                modifier4 = modifier5;
                composer2 = composerD;
            } else {
                composerD.v(1804372574);
                Input input = singleInputSection.getInput();
                Boolean required = input.getRequired();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(required, bool)) {
                    composerD.v(2142025873);
                    title = b3.h.b(kj0.h.e0, new Object[]{input.getLabel().getTitle()}, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(2142029356);
                    composerD.t();
                    title = input.getLabel().getTitle();
                }
                if (Intrinsics.areEqual(input.getRequired(), bool)) {
                    composerD.v(2142033288);
                    title2 = b3.h.b(kj0.h.j0, new Object[]{input.getLabel().getTitle()}, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(2142037484);
                    composerD.t();
                    title2 = input.getLabel().getTitle();
                }
                String id = ((InputSection.SingleInputSection) inputSection).getInput().getId();
                boolean zR = composerD.R(iVar);
                Object objO4 = composerD.O();
                if (zR || objO4 == aVar.a()) {
                    obj = null;
                    objO4 = new b(iVar, kVar, null);
                    composerD.I(objO4);
                } else {
                    obj = null;
                }
                q0.g(id, (Function2) objO4, composerD, 0);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierH = g3.h(aVar2, 0.0f, 1, obj);
                androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                pk0.a.c cVar = pk0.a.c.a;
                androidx.compose.foundation.layout.i.f fVarR = iVar2.r(cVar.e());
                y1.e.a aVar3 = y1.e.a;
                d0 d0VarA = b0.a(fVarR, aVar3.g(), composerD, 54);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
                w2.g.a aVar4 = w2.g.y0;
                Function0 function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarA, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                Function2 function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                f0 f0Var = f0.a;
                final String strB = b3.h.b(kj0.h.i0, new Object[]{title}, composerD, 0);
                boolean zChanged2 = composerD.changed(strB) | composerD.changed(title2);
                Object objO5 = composerD.O();
                if (zChanged2 || objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: fk0.j
                        public final Object invoke(Object obj2) {
                            return n.i(strB, title2, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO5);
                }
                Modifier modifierN = o2.n(g3.h(androidx.compose.foundation.q0.b(androidx.compose.ui.focus.l.a(u.f(modifier5, false, (Function1) objO5, 1, (Object) null), kVar), false, (e0.m) null, 3, (Object) null), 0.0f, 1, (Object) null), cVar.f());
                r3.j.a aVar5 = r3.j.b;
                int iA = aVar5.a();
                u7 u7Var = u7.a;
                int i6 = u7.b;
                Modifier modifier6 = modifier5;
                int i7 = i3;
                modifier4 = modifier6;
                af.g(title, modifierN, pk0.k.j(u7Var, composerD, i6).getForm().getFormInputTitleText(), (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composerD, i6).y(), composerD, 0, 0, 130040);
                composer2 = composerD;
                String hintText = input.getHintText();
                if (hintText == null) {
                    composer2.v(-1621082447);
                    composer2.t();
                    i4 = i6;
                } else {
                    composer2.v(-1621082446);
                    i4 = i6;
                    af.g(hintText, o2.n(g3.h(aVar2, 0.0f, 1, (Object) null), cVar.f()), pk0.k.j(u7Var, composer2, i6).getForm().getFormSubTitleText(), (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar5.f()), 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer2, i6).A(), composer2, 48, 0, 130040);
                    composer2 = composer2;
                    Unit unit = Unit.INSTANCE;
                    composer2.t();
                }
                Modifier modifierI = k2.i(androidx.compose.foundation.h.d(g3.f(aVar2, 0.0f, 1, (Object) null), pk0.k.j(u7Var, composer2, i4).getForm().getFormInputBackground(), (x1) null, 2, (Object) null), v2VarD, false, (w0) null, false, 14, (Object) null);
                d0 d0VarI = p.i(aVar3.o(), false);
                int iHashCode2 = Long.hashCode(k1.g.b(composer2, 0));
                c0 c0VarI2 = composer2.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composer2, modifierI);
                Function0 function0A2 = aVar4.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A2);
                } else {
                    composer2.j();
                }
                Composer composerA2 = q3.a(composer2);
                q3.b(composerA2, d0VarI, aVar4.e());
                q3.b(composerA2, c0VarI2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar4.f());
                v vVar = v.a;
                boolean zChanged3 = composer2.changed(v2VarD) | composer2.R(p0Var);
                Object objO6 = composer2.O();
                if (zChanged3 || objO6 == aVar.a()) {
                    objO6 = new Function0() { // from class: fk0.k
                        public final Object invoke() {
                            return n.j(v2VarD, p0Var);
                        }
                    };
                    composer2.I(objO6);
                }
                validationError2 = validationError;
                s.b(input, validationError2, (Function0) objO6, composer2, (i7 >> 3) & 112);
                composer2.l();
                composer2.l();
                Unit unit2 = Unit.INSTANCE;
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: fk0.l
                public final Object invoke(Object obj2, Object obj3) {
                    return n.k(modifier3, inputSection, validationError2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 g(ViewTreeObserver viewTreeObserver, final v2 v2Var, final p0 p0Var, n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: fk0.m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                n.h(v2Var, p0Var);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new d(viewTreeObserver, onGlobalLayoutListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(v2 v2Var, p0 p0Var) {
        if (v2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(v2Var, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, String str2, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        d3.d0.d0(f0Var, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(v2 v2Var, p0 p0Var) {
        if (v2Var.getCanScrollForward()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new c(v2Var, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit k(Modifier modifier, InputSection inputSection, Input.ValidationError validationError, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        f(modifier, inputSection, validationError, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
