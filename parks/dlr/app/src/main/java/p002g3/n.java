package p002g3;

import androidx.core.app.NotificationCompat;
import h2.e;
import j3.TextLayoutResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R5\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR)\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rRS\u0010\u001e\u001a>\u0012:\u00128\u00124\u00122\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u00160\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rRH\u0010$\u001a3\u0012/\u0012-\b\u0001\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b( \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0!\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR/\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\rR/\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b+\u0010\rR>\u0010.\u001a)\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u001a\u0010\rR;\u00101\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0/0\u00050\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u000b\u001a\u0004\b\u001b\u0010\rR/\u00103\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u000b\u001a\u0004\b2\u0010\rR/\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b4\u0010\rR/\u00108\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u000b\u001a\u0004\b7\u0010\rR)\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b9\u0010\rR/\u0010<\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u000b\u001a\u0004\b0\u0010\rR)\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u000b\u001a\u0004\b6\u0010\rR2\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010\u000b\u0012\u0004\bA\u0010\u0003\u001a\u0004\b@\u0010\rR)\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u000b\u001a\u0004\b\u0010\u0010\rR)\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u000b\u001a\u0004\b\u001c\u0010\rR)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u000b\u001a\u0004\bE\u0010\rR)\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b&\u0010\rR)\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b\n\u0010\rR)\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b\"\u0010\rR)\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\bG\u0010\rR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0M0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u0013\u0010\rR)\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\bC\u0010\rR)\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b=\u0010\rR)\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b;\u0010\rR)\u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u000b\u001a\u0004\b?\u0010\rR5\u0010V\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u000b\u001a\u0004\b*\u0010\r¨\u0006W"}, d2 = {"Lg3/n;", "", "<init>", "()V", "Lg3/f0;", "Lg3/a;", "Lkotlin/Function1;", "", "Lj3/b3;", "", "b", "Lg3/f0;", "i", "()Lg3/f0;", "GetTextLayoutResult", "Lkotlin/Function0;", "c", "l", "OnClick", "d", "n", "OnLongClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "e", "u", "ScrollBy", "Lh2/e;", "offset", "Lkotlin/coroutines/Continuation;", "f", "v", "ScrollByOffset", "", "g", "w", "ScrollToIndex", "Lj3/e;", "h", "k", "OnAutofillText", NotificationCompat.CATEGORY_PROGRESS, "SetProgress", "Lkotlin/Function3;", "j", "SetSelection", "z", "SetText", "A", "SetTextSubstitution", "m", "B", "ShowTextSubstitution", "a", "ClearTextSubstitution", "o", "InsertTextAtCursor", "p", "OnImeAction", "q", "getPerformImeAction", "getPerformImeAction$annotations", "PerformImeAction", "r", "CopyText", "s", "CutText", "t", "PasteText", "Expand", "Collapse", "Dismiss", "RequestFocus", "", "Lg3/e;", "CustomActions", "PageUp", "PageLeft", "PageDown", "C", "PageRight", "D", "GetScrollViewportLength", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsActions\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1558:1\n519#2:1559\n481#2:1560\n527#2:1561\n519#2:1562\n481#2:1563\n527#2:1564\n519#2:1565\n481#2:1566\n527#2:1567\n519#2:1568\n481#2:1569\n527#2:1570\n519#2:1571\n481#2:1572\n527#2:1573\n519#2:1574\n481#2:1575\n527#2:1576\n519#2:1577\n481#2:1578\n527#2:1579\n519#2:1580\n481#2:1581\n527#2:1582\n519#2:1583\n481#2:1584\n527#2:1585\n519#2:1586\n481#2:1587\n527#2:1588\n519#2:1589\n481#2:1590\n527#2:1591\n519#2:1592\n481#2:1593\n527#2:1594\n519#2:1595\n481#2:1596\n527#2:1597\n519#2:1598\n481#2:1599\n527#2:1600\n519#2:1601\n481#2:1602\n527#2:1603\n519#2:1604\n481#2:1605\n527#2:1606\n519#2:1607\n481#2:1608\n527#2:1609\n519#2:1610\n481#2:1611\n527#2:1612\n519#2:1613\n481#2:1614\n527#2:1615\n519#2:1616\n481#2:1617\n527#2:1618\n519#2:1619\n481#2:1620\n527#2:1621\n519#2:1622\n481#2:1623\n527#2:1624\n475#2:1625\n519#2:1626\n481#2:1627\n527#2:1628\n519#2:1629\n481#2:1630\n527#2:1631\n519#2:1632\n481#2:1633\n527#2:1634\n519#2:1635\n481#2:1636\n527#2:1637\n519#2:1638\n481#2:1639\n527#2:1640\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsActions\n*L\n282#1:1559\n282#1:1560\n282#1:1561\n285#1:1562\n285#1:1563\n285#1:1564\n288#1:1565\n288#1:1566\n288#1:1567\n291#1:1568\n291#1:1569\n291#1:1570\n297#1:1571\n297#1:1572\n297#1:1573\n300#1:1574\n300#1:1575\n300#1:1576\n303#1:1577\n303#1:1578\n303#1:1579\n306#1:1580\n306#1:1581\n306#1:1582\n309#1:1583\n309#1:1584\n309#1:1585\n312#1:1586\n312#1:1587\n312#1:1588\n315#1:1589\n315#1:1590\n315#1:1591\n318#1:1592\n318#1:1593\n318#1:1594\n321#1:1595\n321#1:1596\n321#1:1597\n324#1:1598\n324#1:1599\n324#1:1600\n337#1:1601\n337#1:1602\n337#1:1603\n340#1:1604\n340#1:1605\n340#1:1606\n343#1:1607\n343#1:1608\n343#1:1609\n346#1:1610\n346#1:1611\n346#1:1612\n349#1:1613\n349#1:1614\n349#1:1615\n352#1:1616\n352#1:1617\n352#1:1618\n355#1:1619\n355#1:1620\n355#1:1621\n358#1:1622\n358#1:1623\n358#1:1624\n361#1:1625\n364#1:1626\n364#1:1627\n364#1:1628\n367#1:1629\n367#1:1630\n367#1:1631\n370#1:1632\n370#1:1633\n370#1:1634\n373#1:1635\n373#1:1636\n373#1:1637\n377#1:1638\n377#1:1639\n377#1:1640\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PageLeft;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PageDown;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PageRight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<List<Float>, Boolean>>> GetScrollViewportLength;
    public static final int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f11672a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> GetTextLayoutResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> OnClick;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> OnLongClick;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function2<Float, Float, Boolean>>> ScrollBy;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Function2<e, Continuation<? super e>, Object>> ScrollByOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<Integer, Boolean>>> ScrollToIndex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<j3.e, Boolean>>> OnAutofillText;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<Float, Boolean>>> SetProgress;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> SetSelection;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<j3.e, Boolean>>> SetText;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<j3.e, Boolean>>> SetTextSubstitution;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<Boolean, Boolean>>> ShowTextSubstitution;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> ClearTextSubstitution;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function1<j3.e, Boolean>>> InsertTextAtCursor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> OnImeAction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PerformImeAction;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> CopyText;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> CutText;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PasteText;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> Expand;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> Collapse;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> Dismiss;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> RequestFocus;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<List<CustomAccessibilityAction>> CustomActions;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<AccessibilityAction<Function0<Boolean>>> PageUp;

    static {
        Function function = Function.f11621l;
        GetTextLayoutResult = new f0<>("GetTextLayoutResult", true, function, null, 8, null);
        OnClick = new f0<>("OnClick", true, function, null, 8, null);
        OnLongClick = new f0<>("OnLongClick", true, function, null, 8, null);
        ScrollBy = new f0<>("ScrollBy", true, function, null, 8, null);
        ScrollByOffset = new f0<>("ScrollByOffset", (Function2) null, 2, (DefaultConstructorMarker) null);
        ScrollToIndex = new f0<>("ScrollToIndex", true, function, null, 8, null);
        OnAutofillText = new f0<>("OnAutofillText", true, function, null, 8, null);
        SetProgress = new f0<>("SetProgress", true, function, null, 8, null);
        SetSelection = new f0<>("SetSelection", true, function, null, 8, null);
        SetText = new f0<>("SetText", true, function, null, 8, null);
        SetTextSubstitution = new f0<>("SetTextSubstitution", true, function, null, 8, null);
        ShowTextSubstitution = new f0<>("ShowTextSubstitution", true, function, null, 8, null);
        ClearTextSubstitution = new f0<>("ClearTextSubstitution", true, function, null, 8, null);
        InsertTextAtCursor = new f0<>("InsertTextAtCursor", true, function, null, 8, null);
        OnImeAction = new f0<>("PerformImeAction", true, function, null, 8, null);
        PerformImeAction = new f0<>("PerformImeAction", true, function, null, 8, null);
        CopyText = new f0<>("CopyText", true, function, null, 8, null);
        CutText = new f0<>("CutText", true, function, null, 8, null);
        PasteText = new f0<>("PasteText", true, function, null, 8, null);
        Expand = new f0<>("Expand", true, function, null, 8, null);
        Collapse = new f0<>("Collapse", true, function, null, 8, null);
        Dismiss = new f0<>("Dismiss", true, function, null, 8, null);
        RequestFocus = new f0<>("RequestFocus", true, function, null, 8, null);
        CustomActions = new f0<>("CustomActions", true);
        PageUp = new f0<>("PageUp", true, function, null, 8, null);
        PageLeft = new f0<>("PageLeft", true, function, null, 8, null);
        PageDown = new f0<>("PageDown", true, function, null, 8, null);
        PageRight = new f0<>("PageRight", true, function, null, 8, null);
        GetScrollViewportLength = new f0<>("GetScrollViewportLength", true, function, null, 8, null);
        E = 8;
    }

    private n() {
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<j3.e, Boolean>>> A() {
        return SetTextSubstitution;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<Boolean, Boolean>>> B() {
        return ShowTextSubstitution;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> a() {
        return ClearTextSubstitution;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> b() {
        return Collapse;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> c() {
        return CopyText;
    }

    @NotNull
    public final f0<List<CustomAccessibilityAction>> d() {
        return CustomActions;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> e() {
        return CutText;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> f() {
        return Dismiss;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> g() {
        return Expand;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<List<Float>, Boolean>>> h() {
        return GetScrollViewportLength;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<List<TextLayoutResult>, Boolean>>> i() {
        return GetTextLayoutResult;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<j3.e, Boolean>>> j() {
        return InsertTextAtCursor;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<j3.e, Boolean>>> k() {
        return OnAutofillText;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> l() {
        return OnClick;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> m() {
        return OnImeAction;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> n() {
        return OnLongClick;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> o() {
        return PageDown;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> p() {
        return PageLeft;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> q() {
        return PageRight;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> r() {
        return PageUp;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> s() {
        return PasteText;
    }

    @NotNull
    public final f0<AccessibilityAction<Function0<Boolean>>> t() {
        return RequestFocus;
    }

    @NotNull
    public final f0<AccessibilityAction<Function2<Float, Float, Boolean>>> u() {
        return ScrollBy;
    }

    @NotNull
    public final f0<Function2<e, Continuation<? super e>, Object>> v() {
        return ScrollByOffset;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<Integer, Boolean>>> w() {
        return ScrollToIndex;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<Float, Boolean>>> x() {
        return SetProgress;
    }

    @NotNull
    public final f0<AccessibilityAction<Function3<Integer, Integer, Boolean, Boolean>>> y() {
        return SetSelection;
    }

    @NotNull
    public final f0<AccessibilityAction<Function1<j3.e, Boolean>>> z() {
        return SetText;
    }
}
