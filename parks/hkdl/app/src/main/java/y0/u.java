package y0;

import com.baidu.location.LocationConst;
import g3.x2;
import g3.y2;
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
import l3.CommitTextCommand;
import l3.ImeOptions;
import l3.TextFieldValue;
import l3.TransformedText;
import p009o0.r1;
import p009o0.s2;
import p009o0.s3;
import p009o0.z4;
import w2.c2;
import w2.d2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b\f\u00105\"\u0004\b<\u00107R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u00105¨\u0006W"}, d2 = {"Ly0/u;", "Lw2/m;", "Lw2/c2;", "Ll3/c1;", "transformedText", "Ll3/t0;", "value", "Lo0/s2;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "readOnly", "enabled", "isPassword", "Ll3/i0;", "offsetMapping", "La1/n1;", "manager", "Ll3/u;", "imeOptions", "Landroidx/compose/ui/focus/k;", "focusRequester", "<init>", "(Ll3/c1;Ll3/t0;Lo0/s2;ZZZLl3/i0;La1/n1;Ll3/u;Landroidx/compose/ui/focus/k;)V", "", "text", "", "r3", "(Lo0/s2;Ljava/lang/String;ZZ)V", "Ld3/f0;", "D0", "(Ld3/f0;)V", "s3", "c", "Ll3/c1;", "getTransformedText", "()Ll3/c1;", "setTransformedText", "(Ll3/c1;)V", "d", "Ll3/t0;", "getValue", "()Ll3/t0;", "setValue", "(Ll3/t0;)V", "e", "Lo0/s2;", "getState", "()Lo0/s2;", "setState", "(Lo0/s2;)V", "f", "Z", "getReadOnly", "()Z", "setReadOnly", "(Z)V", "g", "getEnabled", "setEnabled", "h", "setPassword", "i", "Ll3/i0;", "getOffsetMapping", "()Ll3/i0;", "setOffsetMapping", "(Ll3/i0;)V", "j", "La1/n1;", "getManager", "()La1/n1;", "setManager", "(La1/n1;)V", "k", "Ll3/u;", "getImeOptions", "()Ll3/u;", "setImeOptions", "(Ll3/u;)V", "l", "Landroidx/compose/ui/focus/k;", "getFocusRequester", "()Landroidx/compose/ui/focus/k;", "setFocusRequester", "(Landroidx/compose/ui/focus/k;)V", "L0", "shouldMergeDescendantSemantics", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoreTextFieldSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextFieldSemanticsModifier.kt\nandroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
public final class u extends w2.m implements c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TransformedText transformedText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private s2 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean readOnly;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isPassword;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l3.i0 offsetMapping;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a1.n1 manager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImeOptions imeOptions;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.focus.k focusRequester;

    public u(TransformedText transformedText, TextFieldValue textFieldValue, s2 s2Var, boolean z6, boolean z7, boolean z8, l3.i0 i0Var, a1.n1 n1Var, ImeOptions imeOptions, androidx.compose.ui.focus.k kVar) {
        this.transformedText = transformedText;
        this.value = textFieldValue;
        this.state = s2Var;
        this.readOnly = z6;
        this.enabled = z7;
        this.isPassword = z8;
        this.offsetMapping = i0Var;
        this.manager = n1Var;
        this.imeOptions = imeOptions;
        this.focusRequester = kVar;
        n1Var.J0(new Function0() { // from class: y0.l
            public final Object invoke() {
                return u.f3(this.f23654a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f3(u uVar) {
        w2.k.j(uVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g3(u uVar, g3.e eVar) {
        uVar.state.O(true);
        uVar.state.I(true);
        uVar.r3(uVar.state, eVar.getText(), uVar.readOnly, uVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h3(u uVar) {
        a1.n1.I(uVar.manager, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i3(u uVar) {
        a1.n1.B(uVar.manager, false, 1, null);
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
    public static final boolean m3(u uVar, g3.e eVar) {
        uVar.r3(uVar.state, eVar.getText(), uVar.readOnly, uVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n3(u uVar, p004d3.f0 f0Var, g3.e eVar) {
        if (uVar.readOnly || !uVar.enabled) {
            return false;
        }
        l3.b1 inputSession = uVar.state.getInputSession();
        if (inputSession != null) {
            s3.INSTANCE.j(CollectionsKt.listOf(new l3.j[]{new l3.p(), new CommitTextCommand(eVar, 1)}), uVar.state.getProcessor(), uVar.state.r(), inputSession);
        } else {
            uVar.state.r().invoke(new TextFieldValue(StringsKt.replaceRange(uVar.value.m(), x2.n(uVar.value.getSelection()), x2.i(uVar.value.getSelection()), eVar).toString(), y2.a(x2.n(uVar.value.getSelection()) + eVar.length()), (x2) null, 4, (DefaultConstructorMarker) null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o3(u uVar, int i6, int i7, boolean z6) {
        if (!z6) {
            i6 = uVar.offsetMapping.a(i6);
        }
        if (!z6) {
            i7 = uVar.offsetMapping.a(i7);
        }
        if (!uVar.enabled) {
            return false;
        }
        if (i6 == x2.n(uVar.value.getSelection()) && i7 == x2.i(uVar.value.getSelection())) {
            return false;
        }
        if (Math.min(i6, i7) < 0 || Math.max(i6, i7) > uVar.value.getText().length()) {
            uVar.manager.J();
            return false;
        }
        if (z6 || i6 == i7) {
            uVar.manager.J();
        } else {
            a1.n1.I(uVar.manager, false, 1, null);
        }
        uVar.state.r().invoke(new TextFieldValue(uVar.value.getText(), y2.b(i6, i7), (x2) null, 4, (DefaultConstructorMarker) null));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p3(u uVar) {
        uVar.state.p().invoke(l3.t.j(uVar.imeOptions.getImeAction()));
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
        l3.b1 inputSession = state.getInputSession();
        if (inputSession != null) {
            s3.INSTANCE.j(CollectionsKt.listOf(new l3.j[]{new l3.g(), new CommitTextCommand(text, 1)}), state.getProcessor(), state.r(), inputSession);
        } else {
            state.r().invoke(new TextFieldValue(text, y2.a(text.length()), (x2) null, 4, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t3(u uVar) {
        w2.k.j(uVar);
        return Unit.INSTANCE;
    }

    @Override // w2.c2
    public void D0(final p004d3.f0 f0Var) {
        p004d3.d0.i0(f0Var, this.value.getText());
        p004d3.d0.f0(f0Var, this.transformedText.getText());
        p004d3.d0.w0(f0Var, this.value.getSelection());
        p004d3.d0.c0(f0Var, z1.q.INSTANCE.a());
        p004d3.d0.y(f0Var, null, new Function1() { // from class: y0.m
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u.g3(this.f23656a, (g3.e) obj));
            }
        }, 1, null);
        if (!this.enabled) {
            p004d3.d0.j(f0Var);
        }
        if (this.isPassword) {
            p004d3.d0.N(f0Var);
        }
        boolean z6 = this.enabled && !this.readOnly;
        p004d3.d0.e0(f0Var, z6);
        p004d3.d0.r(f0Var, null, new Function1() { // from class: y0.o
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u.l3(this.f23673a, (List) obj));
            }
        }, 1, null);
        if (z6) {
            p004d3.d0.v0(f0Var, null, new Function1() { // from class: y0.p
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(u.m3(this.f23675a, (g3.e) obj));
                }
            }, 1, null);
            p004d3.d0.w(f0Var, null, new Function1() { // from class: y0.q
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(u.n3(this.f23687a, f0Var, (g3.e) obj));
                }
            }, 1, null);
        }
        p004d3.d0.p0(f0Var, null, new Function3() { // from class: y0.r
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(u.o3(this.f23689a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue()));
            }
        }, 1, null);
        p004d3.d0.C(f0Var, this.imeOptions.getImeAction(), null, new Function0() { // from class: y0.s
            public final Object invoke() {
                return Boolean.valueOf(u.p3(this.f23690a));
            }
        }, 2, null);
        p004d3.d0.A(f0Var, null, new Function0() { // from class: y0.t
            public final Object invoke() {
                return Boolean.valueOf(u.q3(this.f23691a));
            }
        }, 1, null);
        p004d3.d0.E(f0Var, null, new Function0() { // from class: y0.i
            public final Object invoke() {
                return Boolean.valueOf(u.h3(this.f23649a));
            }
        }, 1, null);
        if (!x2.h(this.value.getSelection()) && !this.isPassword) {
            p004d3.d0.f(f0Var, null, new Function0() { // from class: y0.j
                public final Object invoke() {
                    return Boolean.valueOf(u.i3(this.f23652a));
                }
            }, 1, null);
            if (this.enabled && !this.readOnly) {
                p004d3.d0.h(f0Var, null, new Function0() { // from class: y0.k
                    public final Object invoke() {
                        return Boolean.valueOf(u.j3(this.f23653a));
                    }
                }, 1, null);
            }
        }
        if (!this.enabled || this.readOnly) {
            return;
        }
        p004d3.d0.P(f0Var, null, new Function0() { // from class: y0.n
            public final Object invoke() {
                return Boolean.valueOf(u.k3(this.f23671a));
            }
        }, 1, null);
    }

    @Override // w2.c2
    /* JADX INFO: renamed from: L0 */
    public boolean getMergeDescendants() {
        return true;
    }

    public final void s3(TransformedText transformedText, TextFieldValue value, s2 state, boolean readOnly, boolean enabled, boolean isPassword, l3.i0 offsetMapping, a1.n1 manager, ImeOptions imeOptions, androidx.compose.ui.focus.k focusRequester) {
        boolean z6 = this.enabled;
        boolean z7 = false;
        boolean z8 = z6 && !this.readOnly;
        boolean z9 = this.isPassword;
        ImeOptions imeOptions2 = this.imeOptions;
        a1.n1 n1Var = this.manager;
        if (enabled && !readOnly) {
            z7 = true;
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
        if (enabled != z6 || z7 != z8 || !Intrinsics.areEqual(imeOptions, imeOptions2) || isPassword != z9 || !x2.h(value.getSelection())) {
            d2.b(this);
        }
        if (Intrinsics.areEqual(manager, n1Var)) {
            return;
        }
        manager.J0(new Function0() { // from class: y0.h
            public final Object invoke() {
                return u.t3(this.f23647a);
            }
        });
    }
}
