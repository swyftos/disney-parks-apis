package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\bs\n\u0002\u0018\u0002\n\u0002\b \bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010 \u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001a\u0010&\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b%\u0010\u000eR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010*\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010.\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b!\u0010\u000eR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b$\u0010\bR\u001a\u00102\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b'\u0010\u000eR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b)\u0010\bR\u001a\u00106\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b+\u0010\u000eR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b-\u0010\bR\u001a\u0010:\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b/\u0010\u000eR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bW\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010p\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bn\u0010\f\u001a\u0004\bo\u0010\u000eR\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010\u0006\u001a\u0004\bK\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010}\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b|\u0010\bR\u0018\u0010\u0080\u0001\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b~\u0010\f\u001a\u0004\b\u007f\u0010\u000eR\u001a\u0010\u0083\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0005\b\u0082\u0001\u0010\bR\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0005\b\u0085\u0001\u0010\bR\u001a\u0010\u0089\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0005\b\u0088\u0001\u0010\bR\u001a\u0010\u008c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0005\b\u008b\u0001\u0010\bR\u001a\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0006\u001a\u0005\b\u008e\u0001\u0010\bR\u0019\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0004\bQ\u0010\bR\u001d\u0010\u0097\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0098\u0001\u0010\u0006\u001a\u0004\bT\u0010\bR\u0019\u0010\u009b\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0019\u0010\u009d\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009c\u0001\u0010\u0006\u001a\u0004\bY\u0010\bR\u0019\u0010\u009f\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009e\u0001\u0010\u0006\u001a\u0004\b\\\u0010\bR\u001d\u0010¢\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010\u0094\u0001\u001a\u0006\b¡\u0001\u0010\u0096\u0001R\u0019\u0010¤\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b£\u0001\u0010\u0006\u001a\u0004\b_\u0010\bR\u001a\u0010§\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010\f\u001a\u0005\b¦\u0001\u0010\u000eR\u0019\u0010©\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¨\u0001\u0010\u0006\u001a\u0004\bb\u0010\bR\u001d\u0010¬\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0094\u0001\u001a\u0006\b«\u0001\u0010\u0096\u0001R\u0019\u0010®\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u00ad\u0001\u0010\u0006\u001a\u0004\bd\u0010\bR\u001a\u0010±\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010\f\u001a\u0005\b°\u0001\u0010\u000e¨\u0006²\u0001"}, d2 = {"Lm1/w;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "a", "()Lm1/n;", "ActiveIndicatorColor", "Lx3/h;", "c", "F", "getActiveIndicatorHeight-D9Ej5fM", "()F", "ActiveIndicatorHeight", "d", "CaretColor", "e", "ContainerColor", "Lm1/m0;", "f", "Lm1/m0;", "()Lm1/m0;", "ContainerShape", "g", "DisabledActiveIndicatorColor", "h", "getDisabledActiveIndicatorHeight-D9Ej5fM", "DisabledActiveIndicatorHeight", "", "i", "DisabledActiveIndicatorOpacity", "j", "getDisabledContainerColor", "DisabledContainerColor", "k", "getDisabledContainerOpacity", "DisabledContainerOpacity", "l", "DisabledInputColor", "m", "DisabledInputOpacity", "n", "DisabledLabelColor", "o", "DisabledLabelOpacity", "p", "DisabledLeadingIconColor", "q", "DisabledLeadingIconOpacity", "r", "DisabledSupportingColor", "s", "DisabledSupportingOpacity", "t", "DisabledTrailingIconColor", "u", "DisabledTrailingIconOpacity", "v", "ErrorActiveIndicatorColor", "w", "getErrorFocusActiveIndicatorColor", "ErrorFocusActiveIndicatorColor", "x", "ErrorFocusCaretColor", "y", "getErrorFocusInputColor", "ErrorFocusInputColor", "z", "getErrorFocusLabelColor", "ErrorFocusLabelColor", "A", "getErrorFocusLeadingIconColor", "ErrorFocusLeadingIconColor", "B", "getErrorFocusSupportingColor", "ErrorFocusSupportingColor", "C", "getErrorFocusTrailingIconColor", "ErrorFocusTrailingIconColor", "D", "getErrorHoverActiveIndicatorColor", "ErrorHoverActiveIndicatorColor", "E", "getErrorHoverInputColor", "ErrorHoverInputColor", "getErrorHoverLabelColor", "ErrorHoverLabelColor", "G", "getErrorHoverLeadingIconColor", "ErrorHoverLeadingIconColor", "H", "getErrorHoverSupportingColor", "ErrorHoverSupportingColor", "I", "getErrorHoverTrailingIconColor", "ErrorHoverTrailingIconColor", "J", "ErrorInputColor", "K", "ErrorLabelColor", "L", "ErrorLeadingIconColor", "M", "ErrorSupportingColor", "N", "ErrorTrailingIconColor", "O", "FocusActiveIndicatorColor", "P", "getFocusActiveIndicatorHeight-D9Ej5fM", "FocusActiveIndicatorHeight", "Q", "FocusInputColor", "R", "FocusLabelColor", "S", "FocusLeadingIconColor", "T", "FocusSupportingColor", "U", "FocusTrailingIconColor", "V", "getHoverActiveIndicatorColor", "HoverActiveIndicatorColor", "W", "getHoverActiveIndicatorHeight-D9Ej5fM", "HoverActiveIndicatorHeight", "X", "getHoverInputColor", "HoverInputColor", "Y", "getHoverLabelColor", "HoverLabelColor", "Z", "getHoverLeadingIconColor", "HoverLeadingIconColor", "a0", "getHoverSupportingColor", "HoverSupportingColor", "b0", "getHoverTrailingIconColor", "HoverTrailingIconColor", "c0", "InputColor", "Lm1/a1;", "d0", "Lm1/a1;", "getInputFont", "()Lm1/a1;", "InputFont", "e0", "InputPlaceholderColor", "f0", "InputPrefixColor", "g0", "InputSuffixColor", "h0", "LabelColor", "i0", "getLabelFont", "LabelFont", "j0", "LeadingIconColor", "k0", "getLeadingIconSize-D9Ej5fM", "LeadingIconSize", "l0", "SupportingColor", "m0", "getSupportingFont", "SupportingFont", "n0", "TrailingIconColor", "o0", "getTrailingIconSize-D9Ej5fM", "TrailingIconSize", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilledTextFieldTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilledTextFieldTokens.kt\nandroidx/compose/material3/tokens/FilledTextFieldTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,91:1\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n*S KotlinDebug\n*F\n+ 1 FilledTextFieldTokens.kt\nandroidx/compose/material3/tokens/FilledTextFieldTokens\n*L\n25#1:92\n30#1:93\n64#1:94\n71#1:95\n85#1:96\n89#1:97\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorFocusLeadingIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorFocusSupportingColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorFocusTrailingIconColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverActiveIndicatorColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverInputColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverLabelColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverLeadingIconColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverSupportingColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorHoverTrailingIconColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorInputColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorLabelColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorLeadingIconColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorSupportingColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n ErrorTrailingIconColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n FocusActiveIndicatorColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final float FocusActiveIndicatorHeight;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n FocusInputColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n FocusLabelColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n FocusLeadingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final n FocusSupportingColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n FocusTrailingIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n HoverActiveIndicatorColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final float HoverActiveIndicatorHeight;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n HoverInputColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final n HoverLabelColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final n HoverLeadingIconColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w f18858a = new w();

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoverSupportingColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ActiveIndicatorColor;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoverTrailingIconColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveIndicatorHeight;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n InputColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n CaretColor;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 InputFont;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ContainerColor;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n InputPlaceholderColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShape;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n InputPrefixColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledActiveIndicatorColor;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n InputSuffixColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledActiveIndicatorHeight;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LabelColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledActiveIndicatorOpacity;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 LabelFont;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledContainerColor;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LeadingIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledContainerOpacity;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private static final float LeadingIconSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledInputColor;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SupportingColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledInputOpacity;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 SupportingFont;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLabelColor;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n TrailingIconColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledLabelOpacity;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private static final float TrailingIconSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledSupportingColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledSupportingOpacity;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorActiveIndicatorColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusActiveIndicatorColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusCaretColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusInputColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ErrorFocusLabelColor;

    static {
        n nVar = n.OnSurfaceVariant;
        ActiveIndicatorColor = nVar;
        float f6 = (float) 1.0d;
        ActiveIndicatorHeight = x3.h.h(f6);
        n nVar2 = n.Primary;
        CaretColor = nVar2;
        ContainerColor = n.SurfaceContainerHighest;
        ContainerShape = m0.CornerExtraSmallTop;
        n nVar3 = n.OnSurface;
        DisabledActiveIndicatorColor = nVar3;
        DisabledActiveIndicatorHeight = x3.h.h(f6);
        DisabledActiveIndicatorOpacity = 0.38f;
        DisabledContainerColor = nVar3;
        DisabledContainerOpacity = 0.04f;
        DisabledInputColor = nVar3;
        DisabledInputOpacity = 0.38f;
        DisabledLabelColor = nVar3;
        DisabledLabelOpacity = 0.38f;
        DisabledLeadingIconColor = nVar3;
        DisabledLeadingIconOpacity = 0.38f;
        DisabledSupportingColor = nVar3;
        DisabledSupportingOpacity = 0.38f;
        DisabledTrailingIconColor = nVar3;
        DisabledTrailingIconOpacity = 0.38f;
        n nVar4 = n.Error;
        ErrorActiveIndicatorColor = nVar4;
        ErrorFocusActiveIndicatorColor = nVar4;
        ErrorFocusCaretColor = nVar4;
        ErrorFocusInputColor = nVar3;
        ErrorFocusLabelColor = nVar4;
        ErrorFocusLeadingIconColor = nVar;
        ErrorFocusSupportingColor = nVar4;
        ErrorFocusTrailingIconColor = nVar4;
        n nVar5 = n.OnErrorContainer;
        ErrorHoverActiveIndicatorColor = nVar5;
        ErrorHoverInputColor = nVar3;
        ErrorHoverLabelColor = nVar5;
        ErrorHoverLeadingIconColor = nVar;
        ErrorHoverSupportingColor = nVar4;
        ErrorHoverTrailingIconColor = nVar5;
        ErrorInputColor = nVar3;
        ErrorLabelColor = nVar4;
        ErrorLeadingIconColor = nVar;
        ErrorSupportingColor = nVar4;
        ErrorTrailingIconColor = nVar4;
        FocusActiveIndicatorColor = nVar2;
        FocusActiveIndicatorHeight = x3.h.h((float) 2.0d);
        FocusInputColor = nVar3;
        FocusLabelColor = nVar2;
        FocusLeadingIconColor = nVar;
        FocusSupportingColor = nVar;
        FocusTrailingIconColor = nVar;
        HoverActiveIndicatorColor = nVar3;
        HoverActiveIndicatorHeight = x3.h.h(f6);
        HoverInputColor = nVar3;
        HoverLabelColor = nVar;
        HoverLeadingIconColor = nVar;
        HoverSupportingColor = nVar;
        HoverTrailingIconColor = nVar;
        InputColor = nVar3;
        a1 a1Var = a1.BodyLarge;
        InputFont = a1Var;
        InputPlaceholderColor = nVar;
        InputPrefixColor = nVar;
        InputSuffixColor = nVar;
        LabelColor = nVar;
        LabelFont = a1Var;
        LeadingIconColor = nVar;
        float f7 = (float) 24.0d;
        LeadingIconSize = x3.h.h(f7);
        SupportingColor = nVar;
        SupportingFont = a1.BodySmall;
        TrailingIconColor = nVar;
        TrailingIconSize = x3.h.h(f7);
    }

    private w() {
    }

    @NotNull
    public final n A() {
        return FocusLeadingIconColor;
    }

    @NotNull
    public final n B() {
        return FocusSupportingColor;
    }

    @NotNull
    public final n C() {
        return FocusTrailingIconColor;
    }

    @NotNull
    public final n D() {
        return InputColor;
    }

    @NotNull
    public final n E() {
        return InputPlaceholderColor;
    }

    @NotNull
    public final n F() {
        return InputPrefixColor;
    }

    @NotNull
    public final n G() {
        return InputSuffixColor;
    }

    @NotNull
    public final n H() {
        return LabelColor;
    }

    @NotNull
    public final n I() {
        return LeadingIconColor;
    }

    @NotNull
    public final n J() {
        return SupportingColor;
    }

    @NotNull
    public final n K() {
        return TrailingIconColor;
    }

    @NotNull
    public final n a() {
        return ActiveIndicatorColor;
    }

    @NotNull
    public final n b() {
        return CaretColor;
    }

    @NotNull
    public final n c() {
        return ContainerColor;
    }

    @NotNull
    public final m0 d() {
        return ContainerShape;
    }

    @NotNull
    public final n e() {
        return DisabledActiveIndicatorColor;
    }

    public final float f() {
        return DisabledActiveIndicatorOpacity;
    }

    @NotNull
    public final n g() {
        return DisabledInputColor;
    }

    public final float h() {
        return DisabledInputOpacity;
    }

    @NotNull
    public final n i() {
        return DisabledLabelColor;
    }

    public final float j() {
        return DisabledLabelOpacity;
    }

    @NotNull
    public final n k() {
        return DisabledLeadingIconColor;
    }

    public final float l() {
        return DisabledLeadingIconOpacity;
    }

    @NotNull
    public final n m() {
        return DisabledSupportingColor;
    }

    public final float n() {
        return DisabledSupportingOpacity;
    }

    @NotNull
    public final n o() {
        return DisabledTrailingIconColor;
    }

    public final float p() {
        return DisabledTrailingIconOpacity;
    }

    @NotNull
    public final n q() {
        return ErrorActiveIndicatorColor;
    }

    @NotNull
    public final n r() {
        return ErrorFocusCaretColor;
    }

    @NotNull
    public final n s() {
        return ErrorInputColor;
    }

    @NotNull
    public final n t() {
        return ErrorLabelColor;
    }

    @NotNull
    public final n u() {
        return ErrorLeadingIconColor;
    }

    @NotNull
    public final n v() {
        return ErrorSupportingColor;
    }

    @NotNull
    public final n w() {
        return ErrorTrailingIconColor;
    }

    @NotNull
    public final n x() {
        return FocusActiveIndicatorColor;
    }

    @NotNull
    public final n y() {
        return FocusInputColor;
    }

    @NotNull
    public final n z() {
        return FocusLabelColor;
    }
}
