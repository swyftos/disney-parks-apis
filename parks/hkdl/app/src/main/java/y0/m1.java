package y0;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.k2;
import com.baidu.location.LocationConst;
import g3.TextLayoutResult;
import g3.x2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import l3.ImeOptions;
import l3.TextFieldValue;
import p009o0.s2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJU\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J5\u0010/\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010J\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010S\u001a\u0004\bT\u0010UR$\u0010]\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010_¨\u0006a"}, d2 = {"Ly0/m1;", "Landroidx/compose/ui/platform/k2;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/e1;", "", "localToScreen", "Ly0/b1;", "inputMethodManager", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Ly0/b1;)V", "p", "()V", "Ll3/t0;", "value", "Ly0/h1$a;", "textInputNode", "Ll3/u;", "imeOptions", "", "Ll3/j;", "onEditCommand", "Ll3/t;", "onImeActionPerformed", "q", "(Ll3/t0;Ly0/h1$a;Ll3/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttributes", "Ly0/p1;", "k", "(Landroid/view/inputmethod/EditorInfo;)Ly0/p1;", "oldValue", "newValue", "r", "(Ll3/t0;Ll3/t0;)V", "Le2/g;", "rect", "m", "(Le2/g;)V", "textFieldValue", "Ll3/i0;", "offsetMapping", "Lg3/u2;", "textLayoutResult", "innerTextFieldBounds", "decorationBoxBounds", "s", "(Ll3/t0;Ll3/i0;Lg3/u2;Le2/g;Le2/g;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Ly0/b1;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Lo0/s2;", "e", "Lo0/s2;", "legacyTextFieldState", "La1/n1;", "f", "La1/n1;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/h3;", "g", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "h", "Ll3/t0;", "getState", "()Ll3/t0;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "i", "Ll3/u;", "", "Ljava/lang/ref/WeakReference;", "j", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "Lkotlin/Lazy;", "l", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "getFocusedRect$foundation_release", "()Landroid/graphics/Rect;", "setFocusedRect$foundation_release", "(Landroid/graphics/Rect;)V", "focusedRect", "Ly0/g1;", "Ly0/g1;", "cursorAnchorInfoController", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m1 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b1 inputMethodManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private s2 legacyTextFieldState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a1.n1 textFieldSelectionManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h3 viewConfiguration;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Rect focusedRect;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g1 cursorAnchorInfoController;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function1<? super List<? extends l3.j>, Unit> onEditCommand = new Function1() { // from class: y0.j1
        public final Object invoke(Object obj) {
            return m1.n((List) obj);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function1<? super l3.t, Unit> onImeActionPerformed = new Function1() { // from class: y0.k1
        public final Object invoke(Object obj) {
            return m1.o((l3.t) obj);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue state = new TextFieldValue("", x2.INSTANCE.a(), (x2) null, 4, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImeOptions imeOptions = ImeOptions.INSTANCE.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private List<WeakReference<p1>> ics = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Lazy baseInputConnection = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: y0.l1
        public final Object invoke() {
            return m1.j(this.f23655a);
        }
    });

    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"y0/m1$a", "Ly0/a1;", "", "Ll3/j;", "editCommands", "", "d", "(Ljava/util/List;)V", "Ll3/t;", "imeAction", "c", "(I)V", "Landroid/view/KeyEvent;", "event", "a", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "b", "(ZZZZZZ)V", "Ly0/p1;", "inputConnection", "e", "(Ly0/p1;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements a1 {
        a() {
        }

        @Override // y0.a1
        public void a(KeyEvent event) {
            m1.this.l().sendKeyEvent(event);
        }

        @Override // y0.a1
        public void b(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
            m1.this.cursorAnchorInfoController.b(immediate, monitor, includeInsertionMarker, includeCharacterBounds, includeEditorBounds, includeLineBounds);
        }

        @Override // y0.a1
        public void c(int imeAction) {
            m1.this.onImeActionPerformed.invoke(l3.t.j(imeAction));
        }

        @Override // y0.a1
        public void d(List<? extends l3.j> editCommands) {
            m1.this.onEditCommand.invoke(editCommands);
        }

        @Override // y0.a1
        public void e(p1 inputConnection) {
            int size = m1.this.ics.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (Intrinsics.areEqual(((WeakReference) m1.this.ics.get(i6)).get(), inputConnection)) {
                    m1.this.ics.remove(i6);
                    return;
                }
            }
        }
    }

    public m1(View view, Function1<? super androidx.compose.ui.graphics.e1, Unit> function1, b1 b1Var) {
        this.view = view;
        this.inputMethodManager = b1Var;
        this.cursorAnchorInfoController = new g1(function1, b1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseInputConnection j(m1 m1Var) {
        return new BaseInputConnection(m1Var.view, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection l() {
        return (BaseInputConnection) this.baseInputConnection.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(l3.t tVar) {
        return Unit.INSTANCE;
    }

    private final void p() {
        this.inputMethodManager.b();
    }

    @Override // androidx.compose.ui.platform.k2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p1 a(EditorInfo outAttributes) {
        h0.c(outAttributes, this.state.m(), this.state.getSelection(), this.imeOptions, null, 8, null);
        i1.d(outAttributes);
        p1 p1Var = new p1(this.state, new a(), this.imeOptions.getAutoCorrect(), this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
        this.ics.add(new WeakReference<>(p1Var));
        return p1Var;
    }

    public final void m(e2.g rect) {
        Rect rect2;
        this.focusedRect = new Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    public final void q(TextFieldValue value, h1.a textInputNode, ImeOptions imeOptions, Function1<? super List<? extends l3.j>, Unit> onEditCommand, Function1<? super l3.t, Unit> onImeActionPerformed) {
        this.state = value;
        this.imeOptions = imeOptions;
        this.onEditCommand = onEditCommand;
        this.onImeActionPerformed = onImeActionPerformed;
        this.legacyTextFieldState = textInputNode != null ? textInputNode.getLegacyTextFieldState() : null;
        this.textFieldSelectionManager = textInputNode != null ? textInputNode.getTextFieldSelectionManager() : null;
        this.viewConfiguration = textInputNode != null ? textInputNode.getViewConfiguration() : null;
    }

    public final void r(TextFieldValue oldValue, TextFieldValue newValue) {
        boolean z6 = (x2.g(this.state.getSelection(), newValue.getSelection()) && Intrinsics.areEqual(this.state.getComposition(), newValue.getComposition())) ? false : true;
        this.state = newValue;
        int size = this.ics.size();
        for (int i6 = 0; i6 < size; i6++) {
            p1 p1Var = this.ics.get(i6).get();
            if (p1Var != null) {
                p1Var.h(newValue);
            }
        }
        this.cursorAnchorInfoController.a();
        if (Intrinsics.areEqual(oldValue, newValue)) {
            if (z6) {
                b1 b1Var = this.inputMethodManager;
                int iL = x2.l(newValue.getSelection());
                int iK = x2.k(newValue.getSelection());
                x2 composition = this.state.getComposition();
                int iL2 = composition != null ? x2.l(composition.getPackedValue()) : -1;
                x2 composition2 = this.state.getComposition();
                b1Var.a(iL, iK, iL2, composition2 != null ? x2.k(composition2.getPackedValue()) : -1);
                return;
            }
            return;
        }
        if (oldValue != null && (!Intrinsics.areEqual(oldValue.m(), newValue.m()) || (x2.g(oldValue.getSelection(), newValue.getSelection()) && !Intrinsics.areEqual(oldValue.getComposition(), newValue.getComposition())))) {
            p();
            return;
        }
        int size2 = this.ics.size();
        for (int i7 = 0; i7 < size2; i7++) {
            p1 p1Var2 = this.ics.get(i7).get();
            if (p1Var2 != null) {
                p1Var2.i(this.state, this.inputMethodManager);
            }
        }
    }

    public final void s(TextFieldValue textFieldValue, l3.i0 offsetMapping, TextLayoutResult textLayoutResult, e2.g innerTextFieldBounds, e2.g decorationBoxBounds) {
        this.cursorAnchorInfoController.d(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
    }
}
