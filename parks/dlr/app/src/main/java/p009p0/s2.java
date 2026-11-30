package p009p0;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.platform.v2;
import g2.i;
import j3.TextStyle;
import j3.e;
import j3.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.TextFieldValue;
import o3.b1;
import o3.m;
import o3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import p008n1.y2;
import x2.r;
import x3.d;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJi\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010E\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\f\"\u0004\bC\u0010DR+\u0010L\u001a\u00020F2\u0006\u0010?\u001a\u00020F8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010NR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010^\u001a\u00020Y2\u0006\u0010?\u001a\u00020Y8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010A\u001a\u0004\bG\u0010[\"\u0004\b\\\u0010]R+\u0010a\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010A\u001a\u0004\b_\u0010\f\"\u0004\b`\u0010DR+\u0010e\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010A\u001a\u0004\bc\u0010\f\"\u0004\bd\u0010DR+\u0010i\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u0010\f\"\u0004\bh\u0010DR+\u0010l\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010A\u001a\u0004\bj\u0010\f\"\u0004\bk\u0010DR$\u0010q\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010\fR+\u0010u\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010A\u001a\u0004\bs\u0010\f\"\u0004\bt\u0010DR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR+\u0010{\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010A\u001a\u0004\b8\u0010\f\"\u0004\bz\u0010DR+\u0010~\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010A\u001a\u0004\bZ\u0010\f\"\u0004\b}\u0010DR$\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\u000e\n\u0005\bj\u0010\u0080\u0001\u001a\u0005\bw\u0010\u0082\u0001R'\u0010\u0084\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\u000e\n\u0005\b_\u0010\u0080\u0001\u001a\u0005\bn\u0010\u0082\u0001R'\u0010\u0085\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\n0\u00178\u0006¢\u0006\u000e\n\u0005\bg\u0010\u0080\u0001\u001a\u0005\br\u0010\u0082\u0001R\u001b\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0006¢\u0006\u000e\n\u0005\bc\u0010\u0087\u0001\u001a\u0005\bR\u0010\u0088\u0001R&\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b%\u0010\u008a\u0001\u001a\u0005\b|\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R1\u0010\u0090\u0001\u001a\u00030\u008e\u00012\u0007\u0010?\u001a\u00030\u008e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bU\u0010A\u001a\u0005\b\u007f\u0010\u008b\u0001\"\u0006\b\u008f\u0001\u0010\u008d\u0001R1\u0010\u0091\u0001\u001a\u00030\u008e\u00012\u0007\u0010?\u001a\u00030\u008e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\b\u000b\u0010A\u001a\u0005\b@\u0010\u008b\u0001\"\u0006\b\u008a\u0001\u0010\u008d\u0001R,\u0010\u0095\u0001\u001a\u0004\u0018\u00010M2\b\u0010m\u001a\u0004\u0018\u00010M8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bb\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u0099\u0001\u001a\u0004\u0018\u00010Q2\b\u0010m\u001a\u0004\u0018\u00010Q8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bf\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lp0/s2;", "", "Lp0/k3;", "textDelegate", "Ln1/y2;", "recomposeScope", "Landroidx/compose/ui/platform/v2;", "keyboardController", "<init>", "(Lp0/k3;Ln1/y2;Landroidx/compose/ui/platform/v2;)V", "", "B", "()Z", "Lj3/e;", "untransformedText", "visualText", "Lj3/g3;", "textStyle", "softWrap", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lo3/t0;", "", "onValueChange", "Lp0/m2;", "keyboardActions", "Lg2/i;", "focusManager", "Landroidx/compose/ui/graphics/i0;", "selectionBackgroundColor", "X", "(Lj3/e;Lj3/e;Lj3/g3;ZLx3/d;Ln3/m$b;Lkotlin/jvm/functions/Function1;Lp0/m2;Lg2/i;J)V", "a", "Lp0/k3;", "z", "()Lp0/k3;", "setTextDelegate", "(Lp0/k3;)V", "b", "Ln1/y2;", "getRecomposeScope", "()Ln1/y2;", "c", "Landroidx/compose/ui/platform/v2;", "l", "()Landroidx/compose/ui/platform/v2;", "Lo3/m;", "d", "Lo3/m;", "s", "()Lo3/m;", "processor", "Lo3/b1;", "e", "Lo3/b1;", "j", "()Lo3/b1;", "N", "(Lo3/b1;)V", "inputSession", "<set-?>", "f", "Ln1/b2;", "h", "L", "(Z)V", "hasFocus", "Lx3/h;", "g", "o", "()F", "R", "(F)V", "minHeightForSingleLineField", "Lx2/r;", "Lx2/r;", "_layoutCoordinates", "Ln1/b2;", "Lp0/z4;", "i", "layoutResultState", "Lj3/e;", "A", "()Lj3/e;", "setUntransformedText", "(Lj3/e;)V", "Lp0/z1;", "k", "()Lp0/z1;", "K", "(Lp0/z1;)V", "handleState", "w", "U", "showFloatingToolbar", "m", "y", "W", "showSelectionHandleStart", "n", "x", "V", "showSelectionHandleEnd", "v", "T", "showCursorHandle", "value", "p", "Z", "D", "isLayoutResultStale", "q", "C", "M", "isInTouchMode", "Lp0/k2;", "r", "Lp0/k2;", "keyboardActionRunner", "I", "autofillHighlightOn", "t", "O", "justAutofilled", "u", "Lkotlin/jvm/functions/Function1;", "onValueChangeOriginal", "()Lkotlin/jvm/functions/Function1;", "Lo3/t;", "onImeActionPerformed", "onImeActionPerformedWithResult", "Landroidx/compose/ui/graphics/i1;", "Landroidx/compose/ui/graphics/i1;", "()Landroidx/compose/ui/graphics/i1;", "highlightPaint", "J", "()J", "setSelectionBackgroundColor-8_81llA", "(J)V", "Lj3/e3;", "S", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "()Lx2/r;", "P", "(Lx2/r;)V", "layoutCoordinates", "()Lp0/z4;", "Q", "(Lp0/z4;)V", "layoutResult", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1154:1\n113#2:1155\n85#3:1156\n117#3,2:1157\n85#3:1159\n117#3,2:1160\n85#3:1163\n117#3,2:1164\n85#3:1166\n117#3,2:1167\n85#3:1169\n117#3,2:1170\n85#3:1172\n117#3,2:1173\n85#3:1175\n117#3,2:1176\n85#3:1178\n117#3,2:1179\n85#3:1181\n117#3,2:1182\n85#3:1184\n117#3,2:1185\n85#3:1187\n117#3,2:1188\n85#3:1190\n117#3,2:1191\n1#4:1162\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n*L\n760#1:1155\n757#1:1156\n757#1:1157,2\n760#1:1159\n760#1:1160,2\n819#1:1163\n819#1:1164,2\n829#1:1166\n829#1:1167,2\n835#1:1169\n835#1:1170,2\n841#1:1172\n841#1:1173,2\n847#1:1175\n847#1:1176,2\n859#1:1178\n859#1:1179,2\n865#1:1181\n865#1:1182,2\n866#1:1184\n866#1:1185,2\n905#1:1187\n905#1:1188,2\n906#1:1190\n906#1:1191,2\n*E\n"})
public final class s2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final b2 selectionPreviewHighlightRange;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final b2 deletionPreviewHighlightRange;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k3 textDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y2 recomposeScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final v2 keyboardController;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m processor = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b1 inputSession;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 hasFocus;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 minHeightForSingleLineField;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private r _layoutCoordinates;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2<z4> layoutResultState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private e untransformedText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 handleState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 showFloatingToolbar;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 showSelectionHandleStart;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 showSelectionHandleEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 showCursorHandle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isLayoutResultStale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isInTouchMode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k2 keyboardActionRunner;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 autofillHighlightOn;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 justAutofilled;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super TextFieldValue, Unit> onValueChangeOriginal;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<TextFieldValue, Unit> onValueChange;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<t, Unit> onImeActionPerformed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<t, Boolean> onImeActionPerformedWithResult;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i1 highlightPaint;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private long selectionBackgroundColor;

    public s2(@NotNull k3 k3Var, @NotNull y2 y2Var, @Nullable v2 v2Var) {
        this.textDelegate = k3Var;
        this.recomposeScope = y2Var;
        this.keyboardController = v2Var;
        Boolean bool = Boolean.FALSE;
        this.hasFocus = q4.d(bool, null, 2, null);
        this.minHeightForSingleLineField = q4.d(h.e(h.h(0)), null, 2, null);
        this.layoutResultState = q4.d(null, null, 2, null);
        this.handleState = q4.d(z1.None, null, 2, null);
        this.showFloatingToolbar = q4.d(bool, null, 2, null);
        this.showSelectionHandleStart = q4.d(bool, null, 2, null);
        this.showSelectionHandleEnd = q4.d(bool, null, 2, null);
        this.showCursorHandle = q4.d(bool, null, 2, null);
        this.isLayoutResultStale = true;
        this.isInTouchMode = q4.d(Boolean.TRUE, null, 2, null);
        this.keyboardActionRunner = new k2(v2Var);
        this.autofillHighlightOn = q4.d(bool, null, 2, null);
        this.justAutofilled = q4.d(bool, null, 2, null);
        this.onValueChangeOriginal = new Function1() { // from class: p0.o2
            public final Object invoke(Object obj) {
                return s2.H((TextFieldValue) obj);
            }
        };
        this.onValueChange = new Function1() { // from class: p0.p2
            public final Object invoke(Object obj) {
                return s2.G(this.f20777a, (TextFieldValue) obj);
            }
        };
        this.onImeActionPerformed = new Function1() { // from class: p0.q2
            public final Object invoke(Object obj) {
                return s2.E(this.f20786a, (t) obj);
            }
        };
        this.onImeActionPerformedWithResult = new Function1() { // from class: p0.r2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(s2.F(this.f20899a, (t) obj));
            }
        };
        this.highlightPaint = androidx.compose.ui.graphics.m.a();
        this.selectionBackgroundColor = i0.INSTANCE.j();
        e3.Companion companion = e3.INSTANCE;
        this.selectionPreviewHighlightRange = q4.d(e3.b(companion.a()), null, 2, null);
        this.deletionPreviewHighlightRange = q4.d(e3.b(companion.a()), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(s2 s2Var, t tVar) {
        s2Var.keyboardActionRunner.d(tVar.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(s2 s2Var, t tVar) {
        return s2Var.keyboardActionRunner.d(tVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(s2 s2Var, TextFieldValue textFieldValue) {
        String strM = textFieldValue.m();
        e eVar = s2Var.untransformedText;
        if (!Intrinsics.areEqual(strM, eVar != null ? eVar.getText() : null)) {
            s2Var.K(z1.None);
            if (s2Var.k()) {
                s2Var.O(false);
            } else {
                s2Var.I(false);
            }
        }
        e3.Companion companion = e3.INSTANCE;
        s2Var.S(companion.a());
        s2Var.J(companion.a());
        s2Var.onValueChangeOriginal.invoke(textFieldValue);
        s2Var.recomposeScope.invalidate();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(TextFieldValue textFieldValue) {
        return Unit.INSTANCE;
    }

    @Nullable
    /* JADX INFO: renamed from: A, reason: from getter */
    public final e getUntransformedText() {
        return this.untransformedText;
    }

    public final boolean B() {
        return (e3.h(u()) && e3.h(f())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getIsLayoutResultStale() {
        return this.isLayoutResultStale;
    }

    public final void I(boolean z5) {
        this.autofillHighlightOn.setValue(Boolean.valueOf(z5));
    }

    public final void J(long j6) {
        this.deletionPreviewHighlightRange.setValue(e3.b(j6));
    }

    public final void K(@NotNull z1 z1Var) {
        this.handleState.setValue(z1Var);
    }

    public final void L(boolean z5) {
        this.hasFocus.setValue(Boolean.valueOf(z5));
    }

    public final void M(boolean z5) {
        this.isInTouchMode.setValue(Boolean.valueOf(z5));
    }

    public final void N(@Nullable b1 b1Var) {
        this.inputSession = b1Var;
    }

    public final void O(boolean z5) {
        this.justAutofilled.setValue(Boolean.valueOf(z5));
    }

    public final void P(@Nullable r rVar) {
        this._layoutCoordinates = rVar;
    }

    public final void Q(@Nullable z4 z4Var) {
        this.layoutResultState.setValue(z4Var);
        this.isLayoutResultStale = false;
    }

    public final void R(float f6) {
        this.minHeightForSingleLineField.setValue(h.e(f6));
    }

    public final void S(long j6) {
        this.selectionPreviewHighlightRange.setValue(e3.b(j6));
    }

    public final void T(boolean z5) {
        this.showCursorHandle.setValue(Boolean.valueOf(z5));
    }

    public final void U(boolean z5) {
        this.showFloatingToolbar.setValue(Boolean.valueOf(z5));
    }

    public final void V(boolean z5) {
        this.showSelectionHandleEnd.setValue(Boolean.valueOf(z5));
    }

    public final void W(boolean z5) {
        this.showSelectionHandleStart.setValue(Boolean.valueOf(z5));
    }

    public final void X(@NotNull e untransformedText, @NotNull e visualText, @NotNull TextStyle textStyle, boolean softWrap, @NotNull d density, @NotNull n3.m.b fontFamilyResolver, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @NotNull m2 keyboardActions, @NotNull i focusManager, long selectionBackgroundColor) {
        this.onValueChangeOriginal = onValueChange;
        this.selectionBackgroundColor = selectionBackgroundColor;
        k2 k2Var = this.keyboardActionRunner;
        k2Var.f(keyboardActions);
        k2Var.e(focusManager);
        this.untransformedText = untransformedText;
        k3 k3VarC = l3.c(this.textDelegate, visualText, textStyle, density, fontFamilyResolver, softWrap, 0, 0, 0, CollectionsKt.emptyList(), 448, null);
        if (this.textDelegate != k3VarC) {
            this.isLayoutResultStale = true;
        }
        this.textDelegate = k3VarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e() {
        return ((Boolean) this.autofillHighlightOn.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f() {
        return ((e3) this.deletionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final z1 g() {
        return (z1) this.handleState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final i1 getHighlightPaint() {
        return this.highlightPaint;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final b1 getInputSession() {
        return this.inputSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return ((Boolean) this.justAutofilled.getValue()).booleanValue();
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final v2 getKeyboardController() {
        return this.keyboardController;
    }

    @Nullable
    public final r m() {
        r rVar = this._layoutCoordinates;
        if (rVar == null || !rVar.t()) {
            return null;
        }
        return rVar;
    }

    @Nullable
    public final z4 n() {
        return this.layoutResultState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float o() {
        return ((h) this.minHeightForSingleLineField.getValue()).getValue();
    }

    @NotNull
    public final Function1<t, Unit> p() {
        return this.onImeActionPerformed;
    }

    @NotNull
    public final Function1<t, Boolean> q() {
        return this.onImeActionPerformedWithResult;
    }

    @NotNull
    public final Function1<TextFieldValue, Unit> r() {
        return this.onValueChange;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final m getProcessor() {
        return this.processor;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getSelectionBackgroundColor() {
        return this.selectionBackgroundColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long u() {
        return ((e3) this.selectionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return ((Boolean) this.showFloatingToolbar.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x() {
        return ((Boolean) this.showSelectionHandleEnd.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y() {
        return ((Boolean) this.showSelectionHandleStart.getValue()).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: z, reason: from getter */
    public final k3 getTextDelegate() {
        return this.textDelegate;
    }
}
