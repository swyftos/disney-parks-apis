package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bj\n\u0002\u0018\u0002\n\u0002\b%\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010@\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010\\\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010_\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b]\u0010\f\u001a\u0004\b^\u0010\u000eR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b`\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010l\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bk\u0010\bR\u0017\u0010o\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR\u0017\u0010r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bp\u0010\f\u001a\u0004\bq\u0010\u000eR\u0017\u0010u\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bt\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\bw\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bA\u0010\bR\u0018\u0010\u0080\u0001\u001a\u00020{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u0019\u0010\u0082\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0004\bD\u0010\bR\u0019\u0010\u0084\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0083\u0001\u0010\u0006\u001a\u0004\bG\u0010\bR\u0019\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0085\u0001\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0019\u0010\u0088\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0004\bL\u0010\bR\u001a\u0010\u008b\u0001\u001a\u00020{8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010}\u001a\u0005\b\u008a\u0001\u0010\u007fR\u0019\u0010\u008d\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0004\bN\u0010\bR\u001a\u0010\u0090\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010\f\u001a\u0005\b\u008f\u0001\u0010\u000eR\u0019\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0091\u0001\u0010\u0006\u001a\u0004\bP\u0010\bR\u001a\u0010\u0095\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\f\u001a\u0005\b\u0094\u0001\u0010\u000eR\u0019\u0010\u0097\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0096\u0001\u0010\u0006\u001a\u0004\bR\u0010\bR\u001a\u0010\u009a\u0001\u001a\u00020{8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010}\u001a\u0005\b\u0099\u0001\u0010\u007fR\u0019\u0010\u009c\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010\u0006\u001a\u0004\bT\u0010\bR\u001a\u0010\u009f\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\f\u001a\u0005\b\u009e\u0001\u0010\u000e¨\u0006 \u0001"}, d2 = {"Lm1/f0;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "a", "()Lm1/n;", "CaretColor", "Lx3/h;", "c", "F", "getContainerHeight-D9Ej5fM", "()F", "ContainerHeight", "Lm1/m0;", "d", "Lm1/m0;", "()Lm1/m0;", "ContainerShape", "e", "DisabledInputColor", "f", "DisabledLabelColor", "g", "DisabledLeadingIconColor", "h", "DisabledOutlineColor", "i", "getDisabledOutlineWidth-D9Ej5fM", "DisabledOutlineWidth", "j", "DisabledSupportingColor", "k", "DisabledTrailingIconColor", "l", "ErrorFocusCaretColor", "m", "getErrorFocusInputColor", "ErrorFocusInputColor", "n", "getErrorFocusLabelColor", "ErrorFocusLabelColor", "o", "getErrorFocusLeadingIconColor", "ErrorFocusLeadingIconColor", "p", "getErrorFocusOutlineColor", "ErrorFocusOutlineColor", "q", "getErrorFocusSupportingColor", "ErrorFocusSupportingColor", "r", "getErrorFocusTrailingIconColor", "ErrorFocusTrailingIconColor", "s", "getErrorHoverInputColor", "ErrorHoverInputColor", "t", "getErrorHoverLabelColor", "ErrorHoverLabelColor", "u", "getErrorHoverLeadingIconColor", "ErrorHoverLeadingIconColor", "v", "getErrorHoverOutlineColor", "ErrorHoverOutlineColor", "w", "getErrorHoverSupportingColor", "ErrorHoverSupportingColor", "x", "getErrorHoverTrailingIconColor", "ErrorHoverTrailingIconColor", "y", "ErrorInputColor", "z", "ErrorLabelColor", "A", "ErrorLeadingIconColor", "B", "ErrorOutlineColor", "C", "ErrorSupportingColor", "D", "ErrorTrailingIconColor", "E", "FocusInputColor", "FocusLabelColor", "G", "FocusLeadingIconColor", "H", "FocusOutlineColor", "I", "getFocusOutlineWidth-D9Ej5fM", "FocusOutlineWidth", "J", "FocusSupportingColor", "K", "FocusTrailingIconColor", "L", "getHoverInputColor", "HoverInputColor", "M", "getHoverLabelColor", "HoverLabelColor", "N", "getHoverLeadingIconColor", "HoverLeadingIconColor", "O", "getHoverOutlineColor", "HoverOutlineColor", "P", "getHoverOutlineWidth-D9Ej5fM", "HoverOutlineWidth", "Q", "getHoverSupportingColor", "HoverSupportingColor", "R", "getHoverTrailingIconColor", "HoverTrailingIconColor", "S", "InputColor", "Lm1/a1;", "T", "Lm1/a1;", "getInputFont", "()Lm1/a1;", "InputFont", "U", "InputPlaceholderColor", "V", "InputPrefixColor", "W", "InputSuffixColor", "X", "LabelColor", "Y", "getLabelFont", "LabelFont", "Z", "LeadingIconColor", "a0", "getLeadingIconSize-D9Ej5fM", "LeadingIconSize", "b0", "OutlineColor", "c0", "getOutlineWidth-D9Ej5fM", "OutlineWidth", "d0", "SupportingColor", "e0", "getSupportingFont", "SupportingFont", "f0", "TrailingIconColor", "g0", "getTrailingIconSize-D9Ej5fM", "TrailingIconSize", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextFieldTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextFieldTokens.kt\nandroidx/compose/material3/tokens/OutlinedTextFieldTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,89:1\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n*S KotlinDebug\n*F\n+ 1 OutlinedTextFieldTokens.kt\nandroidx/compose/material3/tokens/OutlinedTextFieldTokens\n*L\n25#1:90\n35#1:91\n63#1:92\n70#1:93\n81#1:94\n83#1:95\n87#1:96\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorLeadingIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorOutlineColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorSupportingColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorTrailingIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n FocusInputColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n FocusLabelColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final n FocusLeadingIconColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n FocusOutlineColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final float FocusOutlineWidth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n FocusSupportingColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n FocusTrailingIconColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n HoverInputColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n HoverLabelColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n HoverLeadingIconColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n HoverOutlineColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final float HoverOutlineWidth;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n HoverSupportingColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n HoverTrailingIconColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n InputColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final a1 InputFont;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n InputPlaceholderColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n InputPrefixColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final n InputSuffixColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n LabelColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final a1 LabelFont;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final n LeadingIconColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f0 f18295a = new f0();

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private static final float LeadingIconSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n CaretColor;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n OutlineColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private static final float OutlineWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShape;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SupportingColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledInputColor;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 SupportingFont;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLabelColor;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n TrailingIconColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLeadingIconColor;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private static final float TrailingIconSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledOutlineColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledOutlineWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledSupportingColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledTrailingIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusCaretColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusInputColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusLabelColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusLeadingIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusOutlineColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusSupportingColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusTrailingIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverInputColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverLabelColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverLeadingIconColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverOutlineColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverSupportingColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorHoverTrailingIconColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorInputColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorLabelColor;

    static {
        n nVar = n.Primary;
        CaretColor = nVar;
        ContainerHeight = x3.h.h((float) 56.0d);
        ContainerShape = m0.CornerExtraSmall;
        n nVar2 = n.OnSurface;
        DisabledInputColor = nVar2;
        DisabledLabelColor = nVar2;
        DisabledLeadingIconColor = nVar2;
        DisabledOutlineColor = nVar2;
        float f6 = (float) 1.0d;
        DisabledOutlineWidth = x3.h.h(f6);
        DisabledSupportingColor = nVar2;
        DisabledTrailingIconColor = nVar2;
        n nVar3 = n.Error;
        ErrorFocusCaretColor = nVar3;
        ErrorFocusInputColor = nVar2;
        ErrorFocusLabelColor = nVar3;
        n nVar4 = n.OnSurfaceVariant;
        ErrorFocusLeadingIconColor = nVar4;
        ErrorFocusOutlineColor = nVar3;
        ErrorFocusSupportingColor = nVar3;
        ErrorFocusTrailingIconColor = nVar3;
        ErrorHoverInputColor = nVar2;
        n nVar5 = n.OnErrorContainer;
        ErrorHoverLabelColor = nVar5;
        ErrorHoverLeadingIconColor = nVar4;
        ErrorHoverOutlineColor = nVar5;
        ErrorHoverSupportingColor = nVar3;
        ErrorHoverTrailingIconColor = nVar5;
        ErrorInputColor = nVar2;
        ErrorLabelColor = nVar3;
        ErrorLeadingIconColor = nVar4;
        ErrorOutlineColor = nVar3;
        ErrorSupportingColor = nVar3;
        ErrorTrailingIconColor = nVar3;
        FocusInputColor = nVar2;
        FocusLabelColor = nVar;
        FocusLeadingIconColor = nVar4;
        FocusOutlineColor = nVar;
        FocusOutlineWidth = x3.h.h((float) 2.0d);
        FocusSupportingColor = nVar4;
        FocusTrailingIconColor = nVar4;
        HoverInputColor = nVar2;
        HoverLabelColor = nVar2;
        HoverLeadingIconColor = nVar4;
        HoverOutlineColor = nVar2;
        HoverOutlineWidth = x3.h.h(f6);
        HoverSupportingColor = nVar4;
        HoverTrailingIconColor = nVar4;
        InputColor = nVar2;
        a1 a1Var = a1.BodyLarge;
        InputFont = a1Var;
        InputPlaceholderColor = nVar4;
        InputPrefixColor = nVar4;
        InputSuffixColor = nVar4;
        LabelColor = nVar4;
        LabelFont = a1Var;
        LeadingIconColor = nVar4;
        float f7 = (float) 24.0d;
        LeadingIconSize = x3.h.h(f7);
        OutlineColor = n.Outline;
        OutlineWidth = x3.h.h(f6);
        SupportingColor = nVar4;
        SupportingFont = a1.BodySmall;
        TrailingIconColor = nVar4;
        TrailingIconSize = x3.h.h(f7);
    }

    private f0() {
    }

    @NotNull
    public final n A() {
        return LeadingIconColor;
    }

    @NotNull
    public final n B() {
        return OutlineColor;
    }

    @NotNull
    public final n C() {
        return SupportingColor;
    }

    @NotNull
    public final n D() {
        return TrailingIconColor;
    }

    @NotNull
    public final n a() {
        return CaretColor;
    }

    @NotNull
    public final m0 b() {
        return ContainerShape;
    }

    @NotNull
    public final n c() {
        return DisabledInputColor;
    }

    @NotNull
    public final n d() {
        return DisabledLabelColor;
    }

    @NotNull
    public final n e() {
        return DisabledLeadingIconColor;
    }

    @NotNull
    public final n f() {
        return DisabledOutlineColor;
    }

    @NotNull
    public final n g() {
        return DisabledSupportingColor;
    }

    @NotNull
    public final n h() {
        return DisabledTrailingIconColor;
    }

    @NotNull
    public final n i() {
        return ErrorFocusCaretColor;
    }

    @NotNull
    public final n j() {
        return ErrorInputColor;
    }

    @NotNull
    public final n k() {
        return ErrorLabelColor;
    }

    @NotNull
    public final n l() {
        return ErrorLeadingIconColor;
    }

    @NotNull
    public final n m() {
        return ErrorOutlineColor;
    }

    @NotNull
    public final n n() {
        return ErrorSupportingColor;
    }

    @NotNull
    public final n o() {
        return ErrorTrailingIconColor;
    }

    @NotNull
    public final n p() {
        return FocusInputColor;
    }

    @NotNull
    public final n q() {
        return FocusLabelColor;
    }

    @NotNull
    public final n r() {
        return FocusLeadingIconColor;
    }

    @NotNull
    public final n s() {
        return FocusOutlineColor;
    }

    @NotNull
    public final n t() {
        return FocusSupportingColor;
    }

    @NotNull
    public final n u() {
        return FocusTrailingIconColor;
    }

    @NotNull
    public final n v() {
        return InputColor;
    }

    @NotNull
    public final n w() {
        return InputPlaceholderColor;
    }

    @NotNull
    public final n x() {
        return InputPrefixColor;
    }

    @NotNull
    public final n y() {
        return InputSuffixColor;
    }

    @NotNull
    public final n z() {
        return LabelColor;
    }
}
