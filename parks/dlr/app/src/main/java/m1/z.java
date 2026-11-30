package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\ba\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b \u0010\u0011R\u001a\u0010$\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010&\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u0010\u000f\u001a\u0004\b\n\u0010\u0011R\u001a\u0010(\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010*\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010,\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00102\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b1\u0010\u0011R\u0017\u00105\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b4\u0010\u0011R\u0017\u00108\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u0010\u000f\u001a\u0004\b7\u0010\u0011R\u0017\u0010;\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u0010\u000f\u001a\u0004\b:\u0010\u0011R\u0017\u0010>\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b<\u0010\u000f\u001a\u0004\b=\u0010\u0011R\u0017\u0010A\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b?\u0010\u000f\u001a\u0004\b@\u0010\u0011R\u0017\u0010D\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bB\u0010\u000f\u001a\u0004\bC\u0010\u0011R\u0017\u0010G\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bE\u0010\u000f\u001a\u0004\bF\u0010\u0011R\u0017\u0010J\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\bI\u0010\u0011R\u0017\u0010L\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bK\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010R\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\bR\u0017\u0010X\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bV\u0010\u000f\u001a\u0004\bW\u0010\u0011R\u0017\u0010[\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bY\u0010\u000f\u001a\u0004\bZ\u0010\u0011R\u0017\u0010^\u001a\u00020M8\u0006¢\u0006\f\n\u0004\b\\\u0010O\u001a\u0004\b]\u0010QR\u0017\u0010a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b_\u0010\u001b\u001a\u0004\b`\u0010\u001dR\u0017\u0010d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010j\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bi\u0010\bR\u0017\u0010m\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bk\u0010\u001b\u001a\u0004\bl\u0010\u001dR\u0017\u0010p\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\bo\u0010\bR\u0017\u0010s\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\br\u0010\bR\u0017\u0010v\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bt\u0010\u001b\u001a\u0004\bu\u0010\u001dR\u0017\u0010y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010\u0006\u001a\u0004\bx\u0010\bR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bz\u0010\u0006\u001a\u0004\b{\u0010\bR\u0017\u0010\u007f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b}\u0010\u000f\u001a\u0004\b~\u0010\u0011R\u001a\u0010\u0082\u0001\u001a\u00020M8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010O\u001a\u0005\b\u0081\u0001\u0010QR\u001a\u0010\u0085\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u000f\u001a\u0005\b\u0084\u0001\u0010\u0011R\u001a\u0010\u0088\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u000f\u001a\u0005\b\u0087\u0001\u0010\u0011R\u001a\u0010\u008b\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u000f\u001a\u0005\b\u008a\u0001\u0010\u0011R\u001a\u0010\u008e\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u000f\u001a\u0005\b\u008d\u0001\u0010\u0011R\u001a\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR\u001a\u0010\u0094\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u000f\u001a\u0005\b\u0093\u0001\u0010\u0011R\u001a\u0010\u0097\u0001\u001a\u00020M8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010O\u001a\u0005\b\u0096\u0001\u0010QR\u001a\u0010\u009a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\u0006\u001a\u0005\b\u0099\u0001\u0010\bR\u0019\u0010\u009c\u0001\u001a\u00020\r8\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010\u000f\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u009e\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009d\u0001\u0010\u0006\u001a\u0004\b'\u0010\bR\u001a\u0010¡\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u0006\u001a\u0005\b \u0001\u0010\bR\u001a\u0010¤\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u000f\u001a\u0005\b£\u0001\u0010\u0011R\u001a\u0010§\u0001\u001a\u00020M8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010O\u001a\u0005\b¦\u0001\u0010QR\u001a\u0010ª\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010\u0006\u001a\u0005\b©\u0001\u0010\bR\u001a\u0010\u00ad\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010\u000f\u001a\u0005\b¬\u0001\u0010\u0011¨\u0006®\u0001"}, d2 = {"Lm1/z;", "", "<init>", "()V", "Lx3/h;", "b", "F", "getDividerLeadingSpace-D9Ej5fM", "()F", "DividerLeadingSpace", "c", "getDividerTrailingSpace-D9Ej5fM", "DividerTrailingSpace", "Lm1/n;", "d", "Lm1/n;", "getFocusIndicatorColor", "()Lm1/n;", "FocusIndicatorColor", "e", "getListItemContainerColor", "ListItemContainerColor", "f", "getListItemContainerElevation-D9Ej5fM", "ListItemContainerElevation", "Lm1/m0;", "g", "Lm1/m0;", "getListItemContainerShape", "()Lm1/m0;", "ListItemContainerShape", "h", "a", "ListItemDisabledLabelTextColor", "", "i", "ListItemDisabledLabelTextOpacity", "j", "ListItemDisabledLeadingIconColor", "k", "ListItemDisabledLeadingIconOpacity", "l", "ListItemDisabledTrailingIconColor", "m", "ListItemDisabledTrailingIconOpacity", "n", "getListItemDraggedContainerElevation-D9Ej5fM", "ListItemDraggedContainerElevation", "o", "getListItemDraggedLabelTextColor", "ListItemDraggedLabelTextColor", "p", "getListItemDraggedLeadingIconColor", "ListItemDraggedLeadingIconColor", "q", "getListItemDraggedTrailingIconColor", "ListItemDraggedTrailingIconColor", "r", "getListItemFocusLabelTextColor", "ListItemFocusLabelTextColor", "s", "getListItemFocusLeadingIconColor", "ListItemFocusLeadingIconColor", "t", "getListItemFocusTrailingIconColor", "ListItemFocusTrailingIconColor", "u", "getListItemHoverLabelTextColor", "ListItemHoverLabelTextColor", "v", "getListItemHoverLeadingIconColor", "ListItemHoverLeadingIconColor", "w", "getListItemHoverTrailingIconColor", "ListItemHoverTrailingIconColor", "x", "ListItemLabelTextColor", "Lm1/a1;", "y", "Lm1/a1;", "getListItemLabelTextFont", "()Lm1/a1;", "ListItemLabelTextFont", "z", "getListItemLargeLeadingVideoHeight-D9Ej5fM", "ListItemLargeLeadingVideoHeight", "A", "getListItemLeadingAvatarColor", "ListItemLeadingAvatarColor", "B", "getListItemLeadingAvatarLabelColor", "ListItemLeadingAvatarLabelColor", "C", "getListItemLeadingAvatarLabelFont", "ListItemLeadingAvatarLabelFont", "D", "getListItemLeadingAvatarShape", "ListItemLeadingAvatarShape", "E", "getListItemLeadingAvatarSize-D9Ej5fM", "ListItemLeadingAvatarSize", "ListItemLeadingIconColor", "G", "ListItemLeadingIconSize", "H", "getListItemLeadingImageHeight-D9Ej5fM", "ListItemLeadingImageHeight", "I", "getListItemLeadingImageShape", "ListItemLeadingImageShape", "J", "getListItemLeadingImageWidth-D9Ej5fM", "ListItemLeadingImageWidth", "K", "getListItemLeadingSpace-D9Ej5fM", "ListItemLeadingSpace", "L", "getListItemLeadingVideoShape", "ListItemLeadingVideoShape", "M", "getListItemLeadingVideoWidth-D9Ej5fM", "ListItemLeadingVideoWidth", "N", "getListItemOneLineContainerHeight-D9Ej5fM", "ListItemOneLineContainerHeight", "O", "getListItemOverlineColor", "ListItemOverlineColor", "P", "getListItemOverlineFont", "ListItemOverlineFont", "Q", "getListItemPressedLabelTextColor", "ListItemPressedLabelTextColor", "R", "getListItemPressedLeadingIconColor", "ListItemPressedLeadingIconColor", "S", "getListItemPressedTrailingIconColor", "ListItemPressedTrailingIconColor", "T", "getListItemSelectedTrailingIconColor", "ListItemSelectedTrailingIconColor", "U", "getListItemSmallLeadingVideoHeight-D9Ej5fM", "ListItemSmallLeadingVideoHeight", "V", "getListItemSupportingTextColor", "ListItemSupportingTextColor", "W", "getListItemSupportingTextFont", "ListItemSupportingTextFont", "X", "getListItemThreeLineContainerHeight-D9Ej5fM", "ListItemThreeLineContainerHeight", "Y", "ListItemTrailingIconColor", "Z", "ListItemTrailingIconSize", "a0", "getListItemTrailingSpace-D9Ej5fM", "ListItemTrailingSpace", "b0", "getListItemTrailingSupportingTextColor", "ListItemTrailingSupportingTextColor", "c0", "getListItemTrailingSupportingTextFont", "ListItemTrailingSupportingTextFont", "d0", "getListItemTwoLineContainerHeight-D9Ej5fM", "ListItemTwoLineContainerHeight", "e0", "getListItemUnselectedTrailingIconColor", "ListItemUnselectedTrailingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListTokens.kt\nandroidx/compose/material3/tokens/ListTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,81:1\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n*S KotlinDebug\n*F\n+ 1 ListTokens.kt\nandroidx/compose/material3/tokens/ListTokens\n*L\n24#1:82\n25#1:83\n48#1:84\n53#1:85\n55#1:86\n56#1:87\n58#1:88\n59#1:89\n61#1:90\n62#1:91\n69#1:92\n72#1:93\n74#1:94\n75#1:95\n78#1:96\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemLeadingAvatarColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemLeadingAvatarLabelColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final a1 ListItemLeadingAvatarLabelFont;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final m0 ListItemLeadingAvatarShape;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float ListItemLeadingAvatarSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemLeadingIconColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final float ListItemLeadingIconSize;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final float ListItemLeadingImageHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final m0 ListItemLeadingImageShape;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final float ListItemLeadingImageWidth;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final float ListItemLeadingSpace;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final m0 ListItemLeadingVideoShape;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float ListItemLeadingVideoWidth;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final float ListItemOneLineContainerHeight;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemOverlineColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final a1 ListItemOverlineFont;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemPressedLabelTextColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemPressedLeadingIconColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemPressedTrailingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemSelectedTrailingIconColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final float ListItemSmallLeadingVideoHeight;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemSupportingTextColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final a1 ListItemSupportingTextFont;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final float ListItemThreeLineContainerHeight;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final n ListItemTrailingIconColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final float ListItemTrailingIconSize;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemTrailingSpace;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float DividerLeadingSpace;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemTrailingSupportingTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float DividerTrailingSpace;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 ListItemTrailingSupportingTextFont;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemTwoLineContainerHeight;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemUnselectedTrailingIconColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemContainerElevation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ListItemContainerShape;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDisabledLabelTextColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemDisabledLabelTextOpacity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDisabledLeadingIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemDisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDisabledTrailingIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemDisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemDraggedContainerElevation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDraggedLabelTextColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDraggedLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemDraggedTrailingIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemFocusLabelTextColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemFocusLeadingIconColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemFocusTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemHoverLabelTextColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemHoverLeadingIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemHoverTrailingIconColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemLabelTextColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 ListItemLabelTextFont;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemLargeLeadingVideoHeight;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z f19084a = new z();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusIndicatorColor = n.Secondary;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ListItemContainerColor = n.Surface;

    static {
        float f6 = (float) 16.0d;
        DividerLeadingSpace = x3.h.h(f6);
        DividerTrailingSpace = x3.h.h(f6);
        t tVar = t.f18750a;
        ListItemContainerElevation = tVar.a();
        m0 m0Var = m0.CornerNone;
        ListItemContainerShape = m0Var;
        n nVar = n.OnSurface;
        ListItemDisabledLabelTextColor = nVar;
        ListItemDisabledLabelTextOpacity = 0.38f;
        ListItemDisabledLeadingIconColor = nVar;
        ListItemDisabledLeadingIconOpacity = 0.38f;
        ListItemDisabledTrailingIconColor = nVar;
        ListItemDisabledTrailingIconOpacity = 0.38f;
        ListItemDraggedContainerElevation = tVar.e();
        ListItemDraggedLabelTextColor = nVar;
        n nVar2 = n.OnSurfaceVariant;
        ListItemDraggedLeadingIconColor = nVar2;
        ListItemDraggedTrailingIconColor = nVar2;
        ListItemFocusLabelTextColor = nVar;
        ListItemFocusLeadingIconColor = nVar2;
        ListItemFocusTrailingIconColor = nVar2;
        ListItemHoverLabelTextColor = nVar;
        ListItemHoverLeadingIconColor = nVar2;
        ListItemHoverTrailingIconColor = nVar2;
        ListItemLabelTextColor = nVar;
        ListItemLabelTextFont = a1.BodyLarge;
        ListItemLargeLeadingVideoHeight = x3.h.h((float) 69.0d);
        ListItemLeadingAvatarColor = n.PrimaryContainer;
        ListItemLeadingAvatarLabelColor = n.OnPrimaryContainer;
        ListItemLeadingAvatarLabelFont = a1.TitleMedium;
        ListItemLeadingAvatarShape = m0.CornerFull;
        ListItemLeadingAvatarSize = x3.h.h((float) 40.0d);
        ListItemLeadingIconColor = nVar2;
        float f7 = (float) 24.0d;
        ListItemLeadingIconSize = x3.h.h(f7);
        float f8 = (float) 56.0d;
        ListItemLeadingImageHeight = x3.h.h(f8);
        ListItemLeadingImageShape = m0Var;
        ListItemLeadingImageWidth = x3.h.h(f8);
        ListItemLeadingSpace = x3.h.h(f6);
        ListItemLeadingVideoShape = m0Var;
        ListItemLeadingVideoWidth = x3.h.h((float) 100.0d);
        ListItemOneLineContainerHeight = x3.h.h(f8);
        ListItemOverlineColor = nVar2;
        a1 a1Var = a1.LabelSmall;
        ListItemOverlineFont = a1Var;
        ListItemPressedLabelTextColor = nVar;
        ListItemPressedLeadingIconColor = nVar2;
        ListItemPressedTrailingIconColor = nVar2;
        ListItemSelectedTrailingIconColor = n.Primary;
        ListItemSmallLeadingVideoHeight = x3.h.h(f8);
        ListItemSupportingTextColor = nVar2;
        ListItemSupportingTextFont = a1.BodyMedium;
        ListItemThreeLineContainerHeight = x3.h.h((float) 88.0d);
        ListItemTrailingIconColor = nVar2;
        ListItemTrailingIconSize = x3.h.h(f7);
        ListItemTrailingSpace = x3.h.h(f6);
        ListItemTrailingSupportingTextColor = nVar2;
        ListItemTrailingSupportingTextFont = a1Var;
        ListItemTwoLineContainerHeight = x3.h.h((float) 72.0d);
        ListItemUnselectedTrailingIconColor = nVar;
    }

    private z() {
    }

    @NotNull
    public final n a() {
        return ListItemDisabledLabelTextColor;
    }

    public final float b() {
        return ListItemDisabledLabelTextOpacity;
    }

    @NotNull
    public final n c() {
        return ListItemDisabledLeadingIconColor;
    }

    public final float d() {
        return ListItemDisabledLeadingIconOpacity;
    }

    @NotNull
    public final n e() {
        return ListItemDisabledTrailingIconColor;
    }

    public final float f() {
        return ListItemDisabledTrailingIconOpacity;
    }

    @NotNull
    public final n g() {
        return ListItemLabelTextColor;
    }

    @NotNull
    public final n h() {
        return ListItemLeadingIconColor;
    }

    public final float i() {
        return ListItemLeadingIconSize;
    }

    @NotNull
    public final n j() {
        return ListItemTrailingIconColor;
    }

    public final float k() {
        return ListItemTrailingIconSize;
    }
}
