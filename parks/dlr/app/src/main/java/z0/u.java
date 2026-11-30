package z0;

import j3.e3;
import j3.f3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o3.CommitTextCommand;
import o3.ImeOptions;
import o3.TextFieldValue;
import o3.TransformedText;
import org.jetbrains.annotations.NotNull;
import p009p0.r1;
import p009p0.s2;
import p009p0.s3;
import p009p0.z4;
import z2.c2;
import z2.d2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b\f\u00105\"\u0004\b<\u00107R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u00105¨\u0006W"}, d2 = {"Lz0/u;", "Lz2/m;", "Lz2/c2;", "Lo3/c1;", "transformedText", "Lo3/t0;", "value", "Lp0/s2;", "state", "", "readOnly", "enabled", "isPassword", "Lo3/i0;", "offsetMapping", "Lb1/n1;", "manager", "Lo3/u;", "imeOptions", "Landroidx/compose/ui/focus/k;", "focusRequester", "<init>", "(Lo3/c1;Lo3/t0;Lp0/s2;ZZZLo3/i0;Lb1/n1;Lo3/u;Landroidx/compose/ui/focus/k;)V", "", "text", "", "r3", "(Lp0/s2;Ljava/lang/String;ZZ)V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "s3", "c", "Lo3/c1;", "getTransformedText", "()Lo3/c1;", "setTransformedText", "(Lo3/c1;)V", "d", "Lo3/t0;", "getValue", "()Lo3/t0;", "setValue", "(Lo3/t0;)V", "e", "Lp0/s2;", "getState", "()Lp0/s2;", "setState", "(Lp0/s2;)V", "f", "Z", "getReadOnly", "()Z", "setReadOnly", "(Z)V", "g", "getEnabled", "setEnabled", "h", "setPassword", "i", "Lo3/i0;", "getOffsetMapping", "()Lo3/i0;", "setOffsetMapping", "(Lo3/i0;)V", "j", "Lb1/n1;", "getManager", "()Lb1/n1;", "setManager", "(Lb1/n1;)V", "k", "Lo3/u;", "getImeOptions", "()Lo3/u;", "setImeOptions", "(Lo3/u;)V", "l", "Landroidx/compose/ui/focus/k;", "getFocusRequester", "()Landroidx/compose/ui/focus/k;", "setFocusRequester", "(Landroidx/compose/ui/focus/k;)V", "M0", "shouldMergeDescendantSemantics", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoreTextFieldSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextFieldSemanticsModifier.kt\nandroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
public final class u extends z2.m implements c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TransformedText transformedText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TextFieldValue value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean readOnly;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isPassword;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o3.i0 offsetMapping;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private b1.n1 manager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private ImeOptions imeOptions;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.focus.k focusRequester;

    public u(@NotNull TransformedText transformedText, @NotNull TextFieldValue textFieldValue, @NotNull s2 s2Var, boolean z5, boolean z6, boolean z7, @NotNull o3.i0 i0Var, @NotNull b1.n1 n1Var, @NotNull ImeOptions imeOptions, @NotNull androidx.compose.ui.focus.k kVar) {
        this.transformedText = transformedText;
        this.value = textFieldValue;
        this.state = s2Var;
        this.readOnly = z5;
        this.enabled = z6;
        this.isPassword = z7;
        this.offsetMapping = i0Var;
        this.manager = n1Var;
        this.imeOptions = imeOptions;
        this.focusRequester = kVar;
        n1Var.J0(new Function0() { // from class: z0.l
            public final Object invoke() {
                return u.f3(this.f23163a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(u uVar) {
        z2.k.j(uVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g3(u uVar, j3.e eVar) {
        uVar.state.O(true);
        uVar.state.I(true);
        uVar.r3(uVar.state, eVar.getText(), uVar.readOnly, uVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h3(u uVar) {
        b1.n1.I(uVar.manager, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i3(u uVar) {
        b1.n1.B(uVar.manager, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j3(u uVar) {
        uVar.manager.E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k3(u uVar) {
        uVar.manager.s0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l3(u uVar, List list) {
        if (uVar.state.n() == null) {
            return false;
        }
        z4 z4VarN = uVar.state.n();
        Intrinsics.checkNotNull(z4VarN);
        list.add(z4VarN.getValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m3(u uVar, j3.e eVar) {
        uVar.r3(uVar.state, eVar.getText(), uVar.readOnly, uVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n3(u uVar, p002g3.g0 g0Var, j3.e eVar) {
        if (uVar.readOnly || !uVar.enabled) {
            return false;
        }
        o3.b1 inputSession = uVar.state.getInputSession();
        if (inputSession != null) {
            s3.INSTANCE.j(CollectionsKt.listOf(new o3.j[]{new o3.p(), new CommitTextCommand(eVar, 1)}), uVar.state.getProcessor(), uVar.state.r(), inputSession);
        } else {
            uVar.state.r().invoke(new TextFieldValue(StringsKt.replaceRange(uVar.value.m(), e3.n(uVar.value.getSelection()), e3.i(uVar.value.getSelection()), eVar).toString(), f3.a(e3.n(uVar.value.getSelection()) + eVar.length()), (e3) null, 4, (DefaultConstructorMarker) null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o3(u uVar, int i6, int i7, boolean z5) {
        if (!z5) {
            i6 = uVar.offsetMapping.transformedToOriginal(i6);
        }
        if (!z5) {
            i7 = uVar.offsetMapping.transformedToOriginal(i7);
        }
        if (!uVar.enabled) {
            return false;
        }
        if (i6 == e3.n(uVar.value.getSelection()) && i7 == e3.i(uVar.value.getSelection())) {
            return false;
        }
        if (Math.min(i6, i7) < 0 || Math.max(i6, i7) > uVar.value.getText().length()) {
            uVar.manager.J();
            return false;
        }
        if (z5 || i6 == i7) {
            uVar.manager.J();
        } else {
            b1.n1.I(uVar.manager, false, 1, null);
        }
        uVar.state.r().invoke(new TextFieldValue(uVar.value.getText(), f3.b(i6, i7), (e3) null, 4, (DefaultConstructorMarker) null));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p3(u uVar) {
        uVar.state.p().invoke(o3.t.j(uVar.imeOptions.getImeAction()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q3(u uVar) {
        r1.W(uVar.state, uVar.focusRequester, !uVar.readOnly);
        return true;
    }

    private final void r3(s2 state, String text, boolean readOnly, boolean enabled) {
        if (readOnly || !enabled) {
            return;
        }
        o3.b1 inputSession = state.getInputSession();
        if (inputSession != null) {
            s3.INSTANCE.j(CollectionsKt.listOf(new o3.j[]{new o3.g(), new CommitTextCommand(text, 1)}), state.getProcessor(), state.r(), inputSession);
        } else {
            state.r().invoke(new TextFieldValue(text, f3.a(text.length()), (e3) null, 4, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t3(u uVar) {
        z2.k.j(uVar);
        return Unit.INSTANCE;
    }

    @Override // z2.c2
    public void C0(@NotNull final p002g3.g0 g0Var) {
        p002g3.d0.k0(g0Var, this.value.getText());
        p002g3.d0.h0(g0Var, this.transformedText.getText());
        p002g3.d0.A0(g0Var, this.value.getSelection());
        p002g3.d0.e0(g0Var, c2.q.INSTANCE.a());
        p002g3.d0.A(g0Var, null, new Function1() { // from class: z0.m
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u.g3(this.f23165a, (j3.e) obj));
            }
        }, 1, null);
        if (!this.enabled) {
            p002g3.d0.k(g0Var);
        }
        if (this.isPassword) {
            p002g3.d0.P(g0Var);
        }
        boolean z5 = this.enabled && !this.readOnly;
        p002g3.d0.g0(g0Var, z5);
        p002g3.d0.t(g0Var, null, new Function1() { // from class: z0.o
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u.l3(this.f23182a, (List) obj));
            }
        }, 1, null);
        if (z5) {
            p002g3.d0.z0(g0Var, null, new Function1() { // from class: z0.p
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(u.m3(this.f23184a, (j3.e) obj));
                }
            }, 1, null);
            p002g3.d0.y(g0Var, null, new Function1() { // from class: z0.q
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(u.n3(this.f23196a, g0Var, (j3.e) obj));
                }
            }, 1, null);
        }
        p002g3.d0.t0(g0Var, null, new Function3() { // from class: z0.r
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(u.o3(this.f23198a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue()));
            }
        }, 1, null);
        p002g3.d0.E(g0Var, this.imeOptions.getImeAction(), null, new Function0() { // from class: z0.s
            public final Object invoke() {
                return Boolean.valueOf(u.p3(this.f23199a));
            }
        }, 2, null);
        p002g3.d0.C(g0Var, null, new Function0() { // from class: z0.t
            public final Object invoke() {
                return Boolean.valueOf(u.q3(this.f23200a));
            }
        }, 1, null);
        p002g3.d0.G(g0Var, null, new Function0() { // from class: z0.i
            public final Object invoke() {
                return Boolean.valueOf(u.h3(this.f23158a));
            }
        }, 1, null);
        if (!e3.h(this.value.getSelection()) && !this.isPassword) {
            p002g3.d0.g(g0Var, null, new Function0() { // from class: z0.j
                public final Object invoke() {
                    return Boolean.valueOf(u.i3(this.f23161a));
                }
            }, 1, null);
            if (this.enabled && !this.readOnly) {
                p002g3.d0.i(g0Var, null, new Function0() { // from class: z0.k
                    public final Object invoke() {
                        return Boolean.valueOf(u.j3(this.f23162a));
                    }
                }, 1, null);
            }
        }
        if (!this.enabled || this.readOnly) {
            return;
        }
        p002g3.d0.R(g0Var, null, new Function0() { // from class: z0.n
            public final Object invoke() {
                return Boolean.valueOf(u.k3(this.f23180a));
            }
        }, 1, null);
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: M0 */
    public boolean getMergeDescendants() {
        return true;
    }

    public final void s3(@NotNull TransformedText transformedText, @NotNull TextFieldValue value, @NotNull s2 state, boolean readOnly, boolean enabled, boolean isPassword, @NotNull o3.i0 offsetMapping, @NotNull b1.n1 manager, @NotNull ImeOptions imeOptions, @NotNull androidx.compose.ui.focus.k focusRequester) {
        boolean z5 = this.enabled;
        boolean z6 = false;
        boolean z7 = z5 && !this.readOnly;
        boolean z8 = this.isPassword;
        ImeOptions imeOptions2 = this.imeOptions;
        b1.n1 n1Var = this.manager;
        if (enabled && !readOnly) {
            z6 = true;
        }
        this.transformedText = transformedText;
        this.value = value;
        this.state = state;
        this.readOnly = readOnly;
        this.enabled = enabled;
        this.offsetMapping = offsetMapping;
        this.manager = manager;
        this.imeOptions = imeOptions;
        this.focusRequester = focusRequester;
        if (enabled != z5 || z6 != z7 || !Intrinsics.areEqual(imeOptions, imeOptions2) || isPassword != z8 || !e3.h(value.getSelection())) {
            d2.b(this);
        }
        if (Intrinsics.areEqual(manager, n1Var)) {
            return;
        }
        manager.J0(new Function0() { // from class: z0.h
            public final Object invoke() {
                return u.t3(this.f23156a);
            }
        });
    }
}
