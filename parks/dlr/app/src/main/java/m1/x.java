package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\bc\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001f\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010$\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00100\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010\u0011\u001a\u0004\b/\u0010\u0012R\u0017\u00103\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b2\u0010\u0012R\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u00107\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010\u0011\u001a\u0004\b%\u0010\u0012R\u001a\u00109\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010;\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b+\u0010\u0012R\u001a\u0010=\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010?\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010\u0011\u001a\u0004\b1\u0010\u0012R\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bK\u0010\u0011\u001a\u0004\bL\u0010\u0012R\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010R\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010\u0011\u001a\u0004\b<\u0010\u0012R\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u0017\u0010Y\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\bX\u0010\u0012R\u0017\u0010^\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\bB\u0010]R\u0017\u0010a\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b_\u0010\u0011\u001a\u0004\b`\u0010\u0012R\u0017\u0010d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bb\u0010\u0011\u001a\u0004\bc\u0010\u0012R\u0017\u0010g\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\be\u0010\u0011\u001a\u0004\bf\u0010\u0012R\u0017\u0010i\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bh\u0010\u0011\u001a\u0004\bD\u0010\u0012R\u0017\u0010l\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bj\u0010\u0011\u001a\u0004\bk\u0010\u0012R\u0017\u0010o\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bm\u0010\u0011\u001a\u0004\bn\u0010\u0012R\u0017\u0010r\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bp\u0010\u0011\u001a\u0004\bq\u0010\u0012R\u0017\u0010u\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bs\u0010\u0011\u001a\u0004\bt\u0010\u0012R\u0017\u0010w\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bv\u0010\u0011\u001a\u0004\bK\u0010\u0012R\u0017\u0010z\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bx\u0010\u0011\u001a\u0004\by\u0010\u0012R\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010~\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b}\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0080\u0001\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u007f\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0083\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u0011\u001a\u0005\b\u0082\u0001\u0010\u0012R\u001a\u0010\u0086\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0011\u001a\u0005\b\u0085\u0001\u0010\u0012R\u001a\u0010\u0089\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0011\u001a\u0005\b\u0088\u0001\u0010\u0012R\u0019\u0010\u008b\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u008a\u0001\u0010\u0011\u001a\u0004\bF\u0010\u0012R\u001a\u0010\u008e\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0011\u001a\u0005\b\u008d\u0001\u0010\u0012R\u001a\u0010\u0091\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0011\u001a\u0005\b\u0090\u0001\u0010\u0012R\u001a\u0010\u0094\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u0011\u001a\u0005\b\u0093\u0001\u0010\u0012R\u001a\u0010\u0097\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u0011\u001a\u0005\b\u0096\u0001\u0010\u0012R\u0019\u0010\u0099\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u0098\u0001\u0010\u0011\u001a\u0004\bN\u0010\u0012R\u001a\u0010\u009c\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0011\u001a\u0005\b\u009b\u0001\u0010\u0012R\u0019\u0010\u009e\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u009d\u0001\u0010\u0011\u001a\u0004\b\u001a\u0010\u0012R\u001c\u0010 \u0001\u001a\u00020\u00148\u0006X\u0086D¢\u0006\r\n\u0005\b\u009f\u0001\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001a\u0010£\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010\u0011\u001a\u0005\b¢\u0001\u0010\u0012R\u001a\u0010¦\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010\u0011\u001a\u0005\b¥\u0001\u0010\u0012R\u001a\u0010©\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010\u0011\u001a\u0005\b¨\u0001\u0010\u0012R\u001a\u0010¬\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010\u0011\u001a\u0005\b«\u0001\u0010\u0012R\u0019\u0010®\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u00ad\u0001\u0010\u0011\u001a\u0004\bH\u0010\u0012R\u001a\u0010±\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010\u0011\u001a\u0005\b°\u0001\u0010\u0012R\u001a\u0010´\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b²\u0001\u0010\u0011\u001a\u0005\b³\u0001\u0010\u0012R\u001a\u0010·\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010\u0011\u001a\u0005\b¶\u0001\u0010\u0012R\u001a\u0010º\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¸\u0001\u0010\u0011\u001a\u0005\b¹\u0001\u0010\u0012R\u0019\u0010¼\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b»\u0001\u0010\u0011\u001a\u0004\bQ\u0010\u0012¨\u0006½\u0001"}, d2 = {"Lm1/x;", "", "<init>", "()V", "Lx3/h;", "b", "F", "a", "()F", "ContainerHeight", "Lm1/m0;", "c", "Lm1/m0;", "()Lm1/m0;", "ContainerShape", "Lm1/n;", "d", "Lm1/n;", "()Lm1/n;", "DisabledLabelTextColor", "", "e", "DisabledLabelTextOpacity", "f", "i", "DraggedContainerElevation", "g", "getElevatedContainerElevation-D9Ej5fM", "ElevatedContainerElevation", "h", "getElevatedDisabledContainerColor", "ElevatedDisabledContainerColor", "getElevatedDisabledContainerElevation-D9Ej5fM", "ElevatedDisabledContainerElevation", "j", "getElevatedDisabledContainerOpacity", "ElevatedDisabledContainerOpacity", "k", "getElevatedFocusContainerElevation-D9Ej5fM", "ElevatedFocusContainerElevation", "l", "getElevatedHoverContainerElevation-D9Ej5fM", "ElevatedHoverContainerElevation", "m", "getElevatedPressedContainerElevation-D9Ej5fM", "ElevatedPressedContainerElevation", "n", "getElevatedSelectedContainerColor", "ElevatedSelectedContainerColor", "o", "getElevatedUnselectedContainerColor", "ElevatedUnselectedContainerColor", "p", "FlatContainerElevation", "q", "FlatDisabledSelectedContainerColor", "r", "FlatDisabledSelectedContainerOpacity", "s", "FlatDisabledUnselectedOutlineColor", "t", "FlatDisabledUnselectedOutlineOpacity", "u", "FlatSelectedContainerColor", "v", "FlatSelectedFocusContainerElevation", "w", "FlatSelectedHoverContainerElevation", "x", "FlatSelectedOutlineWidth", "y", "FlatSelectedPressedContainerElevation", "z", "getFlatUnselectedFocusContainerElevation-D9Ej5fM", "FlatUnselectedFocusContainerElevation", "A", "getFlatUnselectedFocusOutlineColor", "FlatUnselectedFocusOutlineColor", "B", "getFlatUnselectedHoverContainerElevation-D9Ej5fM", "FlatUnselectedHoverContainerElevation", "C", "FlatUnselectedOutlineColor", "D", "FlatUnselectedOutlineWidth", "E", "getFlatUnselectedPressedContainerElevation-D9Ej5fM", "FlatUnselectedPressedContainerElevation", "getFocusIndicatorColor", "FocusIndicatorColor", "Lm1/a1;", "G", "Lm1/a1;", "()Lm1/a1;", "LabelTextFont", "H", "getSelectedDraggedLabelTextColor", "SelectedDraggedLabelTextColor", "I", "getSelectedFocusLabelTextColor", "SelectedFocusLabelTextColor", "J", "getSelectedHoverLabelTextColor", "SelectedHoverLabelTextColor", "K", "SelectedLabelTextColor", "L", "getSelectedPressedLabelTextColor", "SelectedPressedLabelTextColor", "M", "getUnselectedDraggedLabelTextColor", "UnselectedDraggedLabelTextColor", "N", "getUnselectedFocusLabelTextColor", "UnselectedFocusLabelTextColor", "O", "getUnselectedHoverLabelTextColor", "UnselectedHoverLabelTextColor", "P", "UnselectedLabelTextColor", "Q", "getUnselectedPressedLabelTextColor", "UnselectedPressedLabelTextColor", "R", "IconSize", "S", "DisabledLeadingIconColor", "T", "DisabledLeadingIconOpacity", "U", "getSelectedDraggedLeadingIconColor", "SelectedDraggedLeadingIconColor", "V", "getSelectedFocusLeadingIconColor", "SelectedFocusLeadingIconColor", "W", "getSelectedHoverLeadingIconColor", "SelectedHoverLeadingIconColor", "X", "SelectedLeadingIconColor", "Y", "getSelectedPressedLeadingIconColor", "SelectedPressedLeadingIconColor", "Z", "getUnselectedDraggedLeadingIconColor", "UnselectedDraggedLeadingIconColor", "a0", "getUnselectedFocusLeadingIconColor", "UnselectedFocusLeadingIconColor", "b0", "getUnselectedHoverLeadingIconColor", "UnselectedHoverLeadingIconColor", "c0", "UnselectedLeadingIconColor", "d0", "getUnselectedPressedLeadingIconColor", "UnselectedPressedLeadingIconColor", "e0", "DisabledTrailingIconColor", "f0", "DisabledTrailingIconOpacity", "g0", "getSelectedDraggedTrailingIconColor", "SelectedDraggedTrailingIconColor", "h0", "getSelectedFocusTrailingIconColor", "SelectedFocusTrailingIconColor", "i0", "getSelectedHoverTrailingIconColor", "SelectedHoverTrailingIconColor", "j0", "getSelectedPressedTrailingIconColor", "SelectedPressedTrailingIconColor", "k0", "SelectedTrailingIconColor", "l0", "getUnselectedDraggedTrailingIconColor", "UnselectedDraggedTrailingIconColor", "m0", "getUnselectedFocusTrailingIconColor", "UnselectedFocusTrailingIconColor", "n0", "getUnselectedHoverTrailingIconColor", "UnselectedHoverTrailingIconColor", "o0", "getUnselectedPressedTrailingIconColor", "UnselectedPressedTrailingIconColor", "p0", "UnselectedTrailingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterChipTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterChipTokens.kt\nandroidx/compose/material3/tokens/FilterChipTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,92:1\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n*S KotlinDebug\n*F\n+ 1 FilterChipTokens.kt\nandroidx/compose/material3/tokens/FilterChipTokens\n*L\n24#1:93\n46#1:94\n52#1:95\n66#1:96\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n FlatUnselectedFocusOutlineColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float FlatUnselectedHoverContainerElevation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n FlatUnselectedOutlineColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final float FlatUnselectedOutlineWidth;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float FlatUnselectedPressedContainerElevation;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n FocusIndicatorColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final a1 LabelTextFont;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedDraggedLabelTextColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedLabelTextColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedDraggedLabelTextColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedLabelTextColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n DisabledLeadingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final float DisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedDraggedLeadingIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedFocusLeadingIconColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedHoverLeadingIconColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedLeadingIconColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedLeadingIconColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedDraggedLeadingIconColor;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusLeadingIconColor;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverLeadingIconColor;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedLeadingIconColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLabelTextColor;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedLeadingIconColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledLabelTextOpacity;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledTrailingIconColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float DraggedContainerElevation;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedContainerElevation;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedDraggedTrailingIconColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ElevatedDisabledContainerColor;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusTrailingIconColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedDisabledContainerElevation;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverTrailingIconColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedDisabledContainerOpacity;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedPressedTrailingIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedFocusContainerElevation;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedTrailingIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedHoverContainerElevation;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedDraggedTrailingIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float ElevatedPressedContainerElevation;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusTrailingIconColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ElevatedSelectedContainerColor;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverTrailingIconColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ElevatedUnselectedContainerColor;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedTrailingIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float FlatContainerElevation;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedTrailingIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FlatDisabledSelectedContainerColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final float FlatDisabledSelectedContainerOpacity;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FlatDisabledUnselectedOutlineColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final float FlatDisabledUnselectedOutlineOpacity;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FlatSelectedContainerColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final float FlatSelectedFocusContainerElevation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final float FlatSelectedHoverContainerElevation;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final float FlatSelectedOutlineWidth;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final float FlatSelectedPressedContainerElevation;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float FlatUnselectedFocusContainerElevation;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final x f18925a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight = x3.h.h((float) 32.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShape = m0.CornerSmall;

    static {
        n nVar = n.OnSurface;
        DisabledLabelTextColor = nVar;
        DisabledLabelTextOpacity = 0.38f;
        t tVar = t.f18750a;
        DraggedContainerElevation = tVar.e();
        ElevatedContainerElevation = tVar.b();
        ElevatedDisabledContainerColor = nVar;
        ElevatedDisabledContainerElevation = tVar.a();
        ElevatedDisabledContainerOpacity = 0.12f;
        ElevatedFocusContainerElevation = tVar.b();
        ElevatedHoverContainerElevation = tVar.c();
        ElevatedPressedContainerElevation = tVar.b();
        n nVar2 = n.SecondaryContainer;
        ElevatedSelectedContainerColor = nVar2;
        ElevatedUnselectedContainerColor = n.SurfaceContainerLow;
        FlatContainerElevation = tVar.a();
        FlatDisabledSelectedContainerColor = nVar;
        FlatDisabledSelectedContainerOpacity = 0.12f;
        FlatDisabledUnselectedOutlineColor = nVar;
        FlatDisabledUnselectedOutlineOpacity = 0.12f;
        FlatSelectedContainerColor = nVar2;
        FlatSelectedFocusContainerElevation = tVar.a();
        FlatSelectedHoverContainerElevation = tVar.b();
        FlatSelectedOutlineWidth = x3.h.h((float) 0.0d);
        FlatSelectedPressedContainerElevation = tVar.a();
        FlatUnselectedFocusContainerElevation = tVar.a();
        n nVar3 = n.OnSurfaceVariant;
        FlatUnselectedFocusOutlineColor = nVar3;
        FlatUnselectedHoverContainerElevation = tVar.a();
        FlatUnselectedOutlineColor = n.OutlineVariant;
        FlatUnselectedOutlineWidth = x3.h.h((float) 1.0d);
        FlatUnselectedPressedContainerElevation = tVar.a();
        FocusIndicatorColor = n.Secondary;
        LabelTextFont = a1.LabelLarge;
        n nVar4 = n.OnSecondaryContainer;
        SelectedDraggedLabelTextColor = nVar4;
        SelectedFocusLabelTextColor = nVar4;
        SelectedHoverLabelTextColor = nVar4;
        SelectedLabelTextColor = nVar4;
        SelectedPressedLabelTextColor = nVar4;
        UnselectedDraggedLabelTextColor = nVar3;
        UnselectedFocusLabelTextColor = nVar3;
        UnselectedHoverLabelTextColor = nVar3;
        UnselectedLabelTextColor = nVar3;
        UnselectedPressedLabelTextColor = nVar3;
        IconSize = x3.h.h((float) 18.0d);
        DisabledLeadingIconColor = nVar;
        DisabledLeadingIconOpacity = 0.38f;
        SelectedDraggedLeadingIconColor = nVar4;
        SelectedFocusLeadingIconColor = nVar4;
        SelectedHoverLeadingIconColor = nVar4;
        SelectedLeadingIconColor = nVar4;
        SelectedPressedLeadingIconColor = nVar4;
        n nVar5 = n.Primary;
        UnselectedDraggedLeadingIconColor = nVar5;
        UnselectedFocusLeadingIconColor = nVar5;
        UnselectedHoverLeadingIconColor = nVar5;
        UnselectedLeadingIconColor = nVar5;
        UnselectedPressedLeadingIconColor = nVar5;
        DisabledTrailingIconColor = nVar;
        DisabledTrailingIconOpacity = 0.38f;
        SelectedDraggedTrailingIconColor = nVar4;
        SelectedFocusTrailingIconColor = nVar4;
        SelectedHoverTrailingIconColor = nVar4;
        SelectedPressedTrailingIconColor = nVar4;
        SelectedTrailingIconColor = nVar4;
        UnselectedDraggedTrailingIconColor = nVar3;
        UnselectedFocusTrailingIconColor = nVar3;
        UnselectedHoverTrailingIconColor = nVar3;
        UnselectedPressedTrailingIconColor = nVar3;
        UnselectedTrailingIconColor = nVar3;
    }

    private x() {
    }

    @NotNull
    public final n A() {
        return UnselectedLabelTextColor;
    }

    @NotNull
    public final n B() {
        return UnselectedLeadingIconColor;
    }

    @NotNull
    public final n C() {
        return UnselectedTrailingIconColor;
    }

    public final float a() {
        return ContainerHeight;
    }

    @NotNull
    public final m0 b() {
        return ContainerShape;
    }

    @NotNull
    public final n c() {
        return DisabledLabelTextColor;
    }

    public final float d() {
        return DisabledLabelTextOpacity;
    }

    @NotNull
    public final n e() {
        return DisabledLeadingIconColor;
    }

    public final float f() {
        return DisabledLeadingIconOpacity;
    }

    @NotNull
    public final n g() {
        return DisabledTrailingIconColor;
    }

    public final float h() {
        return DisabledTrailingIconOpacity;
    }

    public final float i() {
        return DraggedContainerElevation;
    }

    public final float j() {
        return FlatContainerElevation;
    }

    @NotNull
    public final n k() {
        return FlatDisabledSelectedContainerColor;
    }

    public final float l() {
        return FlatDisabledSelectedContainerOpacity;
    }

    @NotNull
    public final n m() {
        return FlatDisabledUnselectedOutlineColor;
    }

    public final float n() {
        return FlatDisabledUnselectedOutlineOpacity;
    }

    @NotNull
    public final n o() {
        return FlatSelectedContainerColor;
    }

    public final float p() {
        return FlatSelectedFocusContainerElevation;
    }

    public final float q() {
        return FlatSelectedHoverContainerElevation;
    }

    public final float r() {
        return FlatSelectedOutlineWidth;
    }

    public final float s() {
        return FlatSelectedPressedContainerElevation;
    }

    @NotNull
    public final n t() {
        return FlatUnselectedOutlineColor;
    }

    public final float u() {
        return FlatUnselectedOutlineWidth;
    }

    public final float v() {
        return IconSize;
    }

    @NotNull
    public final a1 w() {
        return LabelTextFont;
    }

    @NotNull
    public final n x() {
        return SelectedLabelTextColor;
    }

    @NotNull
    public final n y() {
        return SelectedLeadingIconColor;
    }

    @NotNull
    public final n z() {
        return SelectedTrailingIconColor;
    }
}
