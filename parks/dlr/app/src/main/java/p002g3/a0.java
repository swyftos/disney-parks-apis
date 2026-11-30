package p002g3;

import androidx.compose.ui.graphics.x1;
import c2.q;
import c2.s;
import j3.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b&\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b \u0010\nR&\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\b\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\nR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\b\u001a\u0004\b0\u0010\nR\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\b\u001a\u0004\b3\u0010\nR&\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010\b\u0012\u0004\b6\u0010\u0003\u001a\u0004\b5\u0010\nR\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b%\u0010\nR\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020?0\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\b\u001a\u0004\bA\u0010\nR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\b\u001a\u0004\bF\u0010\nR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\b@\u0010\nR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\b\u001a\u0004\b:\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\bL\u0010\nR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\b\u001a\u0004\bO\u0010\nR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\bI\u0010\nR#\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00050\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\b\u001a\u0004\bT\u0010\nR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\bV\u0010\nR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\b\u001a\u0004\bE\u0010\nR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b2\u0010\nR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\bZ\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020\\0\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\b\u001a\u0004\b^\u0010\nR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b+\u0010\nR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\b\u001a\u0004\bZ\u0010\nR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020c0\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\b\u001a\u0004\bd\u0010\nR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\b\u001a\u0004\bS\u0010\nR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020i0h0\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\b\u001a\u0004\b/\u0010\nR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\b\u001a\u0004\b=\u0010\nR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020i0\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\b\u001a\u0004\bN\u0010\nR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020m0\u00048\u0006¢\u0006\f\n\u0004\bn\u0010\b\u001a\u0004\b]\u0010\n¨\u0006p"}, d2 = {"Lg3/a0;", "", "<init>", "()V", "Lg3/f0;", "", "", "b", "Lg3/f0;", "d", "()Lg3/f0;", "ContentDescription", "c", "H", "StateDescription", "Lg3/i;", "C", "ProgressBarRangeInfo", "e", "A", "PaneTitle", "", "f", "E", "SelectableGroup", "Lg3/b;", "g", "a", "CollectionInfo", "Lg3/c;", "h", "CollectionItemInfo", "i", "j", "Heading", "Disabled", "Lg3/g;", "k", "y", "LiveRegion", "", "l", "Focused", "m", "q", "getIsContainer$annotations", "IsContainer", "n", "w", "IsTraversalGroup", "o", "u", "IsSensitiveData", "p", "getInvisibleToUser$annotations", "InvisibleToUser", "HideFromAccessibility", "Lc2/s;", "r", "ContentType", "Lc2/q;", "s", "ContentDataType", "", "t", "N", "TraversalIndex", "Lg3/l;", "HorizontalScrollAxisRange", "v", "O", "VerticalScrollAxisRange", "IsPopup", "x", "IsDialog", "Lg3/j;", "D", "Role", "z", "I", "TestTag", "LinkTestMarker", "Lj3/e;", "B", "J", "Text", "L", "TextSubstitution", "IsShowingTextSubstitution", "InputText", "F", "EditableText", "Lj3/e3;", "G", "K", "TextSelectionRange", "Lo3/t;", "ImeAction", "Selected", "Li3/a;", "M", "ToggleableState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "MaxTextLength", "Landroidx/compose/ui/graphics/x1;", "P", "Shape", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1558:1\n481#2:1559\n475#2:1560\n475#2:1561\n481#2:1562\n475#2:1563\n475#2:1564\n475#2:1565\n475#2:1566\n475#2:1567\n475#2:1568\n475#2:1569\n475#2:1570\n475#2:1571\n475#2:1572\n481#2:1573\n481#2:1574\n481#2:1575\n481#2:1576\n475#2:1577\n475#2:1578\n475#2:1579\n475#2:1580\n475#2:1581\n475#2:1582\n475#2:1583\n475#2:1584\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n*L\n41#1:1559\n49#1:1560\n52#1:1561\n56#1:1562\n66#1:1563\n69#1:1564\n72#1:1565\n75#1:1566\n78#1:1567\n81#1:1568\n84#1:1569\n90#1:1570\n148#1:1571\n151#1:1572\n155#1:1573\n167#1:1574\n186#1:1575\n213#1:1576\n227#1:1577\n230#1:1578\n233#1:1579\n236#1:1580\n239#1:1581\n242#1:1582\n245#1:1583\n248#1:1584\n*E\n"})
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a0 f11569a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<List<String>> ContentDescription = new f0<>("ContentDescription", true, b.f11596l, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<String> StateDescription = new f0<>("StateDescription", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<ProgressBarRangeInfo> ProgressBarRangeInfo = new f0<>("ProgressBarRangeInfo", true);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<String> PaneTitle = new f0<>("PaneTitle", true, i.f11603l, null, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> SelectableGroup = new f0<>("SelectableGroup", true);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<p002g3.b> CollectionInfo = new f0<>("CollectionInfo", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<p002g3.c> CollectionItemInfo = new f0<>("CollectionItemInfo", true);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> Heading = new f0<>("Heading", true);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> Disabled = new f0<>("Disabled", true);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<p002g3.g> LiveRegion = new f0<>("LiveRegion", true);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Boolean> Focused = new f0<>("Focused", true);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Boolean> IsContainer = new f0<>("IsContainer", true);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Boolean> IsTraversalGroup = new f0<>("IsTraversalGroup", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Boolean> IsSensitiveData = new f0<>("IsSensitiveData", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> InvisibleToUser = new f0<>("InvisibleToUser", e.f11599l);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> HideFromAccessibility = new f0<>("HideFromAccessibility", d.f11598l);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<s> ContentType = new f0<>("ContentType", c.f11597l);

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<q> ContentDataType = new f0<>("ContentDataType", a.f11595l);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Float> TraversalIndex = new f0<>("TraversalIndex", n.f11608l);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<ScrollAxisRange> HorizontalScrollAxisRange = new f0<>("HorizontalScrollAxisRange", true);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<ScrollAxisRange> VerticalScrollAxisRange = new f0<>("VerticalScrollAxisRange", true);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> IsPopup = new f0<>("IsPopup", true, g.f11601l, null, 8, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<Unit> IsDialog = new f0<>("IsDialog", true, f.f11600l, null, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<p002g3.j> Role = new f0<>("Role", true, j.f11604l, null, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0<String> TestTag = new f0<>("TestTag", false, l.f11606l, null, 8, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final f0<Unit> LinkTestMarker = new f0<>("LinkTestMarker", false, h.f11602l, null, 8, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final f0<List<j3.e>> Text = new f0<>("Text", true, m.f11607l, null, 8, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final f0<j3.e> TextSubstitution = new f0<>("TextSubstitution", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final f0<Boolean> IsShowingTextSubstitution = new f0<>("IsShowingTextSubstitution", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final f0<j3.e> InputText = new f0<>("InputText", true);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final f0<j3.e> EditableText = new f0<>("EditableText", true);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final f0<e3> TextSelectionRange = new f0<>("TextSelectionRange", true);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final f0<t> ImeAction = new f0<>("ImeAction", true);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final f0<Boolean> Selected = new f0<>("Selected", true);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final f0<i3.a> ToggleableState = new f0<>("ToggleableState", true);

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final f0<Unit> Password = new f0<>("Password", true);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final f0<String> Error = new f0<>("Error", true);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final f0<Function1<Object, Integer>> IndexForKey = new f0<>("IndexForKey", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final f0<Boolean> IsEditable = new f0<>("IsEditable", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final f0<Integer> MaxTextLength = new f0<>("MaxTextLength", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final f0<x1> Shape = new f0<>("Shape", false, k.f11605l, null, 8, null);
    public static final int Q = 8;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc2/q;", "parentValue", "<unused var>", "a", "(Lc2/q;Lc2/q;)Lc2/q;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<q, q, q> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f11595l = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, q qVar2) {
            return qVar;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "parentValue", "childValue", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$ContentDescription$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1558:1\n1#2:1559\n*E\n"})
    static final class b extends Lambda implements Function2<List<? extends String>, List<? extends String>, List<? extends String>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f11596l = new b();

        b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(List<String> list, List<String> list2) {
            List<String> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList(list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc2/s;", "parentValue", "<unused var>", "a", "(Lc2/s;Lc2/s;)Lc2/s;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function2<s, s, s> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f11597l = new c();

        c() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke(s sVar, s sVar2) {
            return sVar;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f11598l = new d();

        d() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f11599l = new e();

        e() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "a", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f11600l = new f();

        f() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "a", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final g f11601l = new g();

        g() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f11602l = new h();

        h() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final i f11603l = new i();

        i() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg3/j;", "parentValue", "<unused var>", "a", "(Lg3/j;I)Lg3/j;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function2<p002g3.j, p002g3.j, p002g3.j> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final j f11604l = new j();

        j() {
            super(2);
        }

        public final p002g3.j a(p002g3.j jVar, int i6) {
            return jVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p002g3.j) obj, ((p002g3.j) obj2).getValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "parentValue", "<unused var>", "a", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function2<x1, x1, x1> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final k f11605l = new k();

        k() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x1 invoke(x1 x1Var, x1 x1Var2) {
            return x1Var;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class l extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final l f11606l = new l();

        l() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            return str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lj3/e;", "parentValue", "childValue", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$Text$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1558:1\n1#2:1559\n*E\n"})
    static final class m extends Lambda implements Function2<List<? extends j3.e>, List<? extends j3.e>, List<? extends j3.e>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final m f11607l = new m();

        m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<j3.e> invoke(List<j3.e> list, List<j3.e> list2) {
            List<j3.e> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList(list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Ljava/lang/Float;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function2<Float, Float, Float> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final n f11608l = new n();

        n() {
            super(2);
        }

        public final Float a(Float f6, float f7) {
            return f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Float) obj, ((Number) obj2).floatValue());
        }
    }

    private a0() {
    }

    @NotNull
    public final f0<String> A() {
        return PaneTitle;
    }

    @NotNull
    public final f0<Unit> B() {
        return Password;
    }

    @NotNull
    public final f0<ProgressBarRangeInfo> C() {
        return ProgressBarRangeInfo;
    }

    @NotNull
    public final f0<p002g3.j> D() {
        return Role;
    }

    @NotNull
    public final f0<Unit> E() {
        return SelectableGroup;
    }

    @NotNull
    public final f0<Boolean> F() {
        return Selected;
    }

    @NotNull
    public final f0<x1> G() {
        return Shape;
    }

    @NotNull
    public final f0<String> H() {
        return StateDescription;
    }

    @NotNull
    public final f0<String> I() {
        return TestTag;
    }

    @NotNull
    public final f0<List<j3.e>> J() {
        return Text;
    }

    @NotNull
    public final f0<e3> K() {
        return TextSelectionRange;
    }

    @NotNull
    public final f0<j3.e> L() {
        return TextSubstitution;
    }

    @NotNull
    public final f0<i3.a> M() {
        return ToggleableState;
    }

    @NotNull
    public final f0<Float> N() {
        return TraversalIndex;
    }

    @NotNull
    public final f0<ScrollAxisRange> O() {
        return VerticalScrollAxisRange;
    }

    @NotNull
    public final f0<p002g3.b> a() {
        return CollectionInfo;
    }

    @NotNull
    public final f0<p002g3.c> b() {
        return CollectionItemInfo;
    }

    @NotNull
    public final f0<q> c() {
        return ContentDataType;
    }

    @NotNull
    public final f0<List<String>> d() {
        return ContentDescription;
    }

    @NotNull
    public final f0<s> e() {
        return ContentType;
    }

    @NotNull
    public final f0<Unit> f() {
        return Disabled;
    }

    @NotNull
    public final f0<j3.e> g() {
        return EditableText;
    }

    @NotNull
    public final f0<String> h() {
        return Error;
    }

    @NotNull
    public final f0<Boolean> i() {
        return Focused;
    }

    @NotNull
    public final f0<Unit> j() {
        return Heading;
    }

    @NotNull
    public final f0<Unit> k() {
        return HideFromAccessibility;
    }

    @NotNull
    public final f0<ScrollAxisRange> l() {
        return HorizontalScrollAxisRange;
    }

    @NotNull
    public final f0<t> m() {
        return ImeAction;
    }

    @NotNull
    public final f0<Function1<Object, Integer>> n() {
        return IndexForKey;
    }

    @NotNull
    public final f0<j3.e> o() {
        return InputText;
    }

    @NotNull
    public final f0<Unit> p() {
        return InvisibleToUser;
    }

    @NotNull
    public final f0<Boolean> q() {
        return IsContainer;
    }

    @NotNull
    public final f0<Unit> r() {
        return IsDialog;
    }

    @NotNull
    public final f0<Boolean> s() {
        return IsEditable;
    }

    @NotNull
    public final f0<Unit> t() {
        return IsPopup;
    }

    @NotNull
    public final f0<Boolean> u() {
        return IsSensitiveData;
    }

    @NotNull
    public final f0<Boolean> v() {
        return IsShowingTextSubstitution;
    }

    @NotNull
    public final f0<Boolean> w() {
        return IsTraversalGroup;
    }

    @NotNull
    public final f0<Unit> x() {
        return LinkTestMarker;
    }

    @NotNull
    public final f0<p002g3.g> y() {
        return LiveRegion;
    }

    @NotNull
    public final f0<Integer> z() {
        return MaxTextLength;
    }
}
