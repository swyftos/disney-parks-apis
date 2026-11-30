package p004d3;

import androidx.compose.ui.graphics.x1;
import g3.x2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.t;
import z1.q;
import z1.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b&\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b \u0010\nR&\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\b\u0012\u0004\b-\u0010\u0003\u001a\u0004\b,\u0010\nR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\b\u001a\u0004\b0\u0010\nR\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\b\u001a\u0004\b3\u0010\nR&\u00107\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010\b\u0012\u0004\b6\u0010\u0003\u001a\u0004\b5\u0010\nR\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b%\u0010\nR\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020?0\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\b\u001a\u0004\bA\u0010\nR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\b\u001a\u0004\bF\u0010\nR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\b@\u0010\nR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\b\u001a\u0004\b:\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\bL\u0010\nR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\b\u001a\u0004\bO\u0010\nR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\bI\u0010\nR#\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0\u00050\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\b\u001a\u0004\bT\u0010\nR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\bV\u0010\nR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\b\u001a\u0004\bE\u0010\nR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b2\u0010\nR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020R0\u00048\u0006¢\u0006\f\n\u0004\bZ\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020\\0\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\b\u001a\u0004\b^\u0010\nR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b+\u0010\nR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\b\u001a\u0004\bZ\u0010\nR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020c0\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\b\u001a\u0004\bd\u0010\nR\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\b\u001a\u0004\bS\u0010\nR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020i0h0\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\b\u001a\u0004\b/\u0010\nR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\b\u001a\u0004\b=\u0010\nR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020i0\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\b\u001a\u0004\bN\u0010\nR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020m0\u00048\u0006¢\u0006\f\n\u0004\bn\u0010\b\u001a\u0004\b]\u0010\n¨\u0006p"}, d2 = {"Ld3/a0;", "", "<init>", "()V", "Ld3/e0;", "", "", "b", "Ld3/e0;", "d", "()Ld3/e0;", "ContentDescription", "c", "H", "StateDescription", "Ld3/i;", "C", "ProgressBarRangeInfo", "e", "A", "PaneTitle", "", "f", "E", "SelectableGroup", "Ld3/b;", "g", "a", "CollectionInfo", "Ld3/c;", "h", "CollectionItemInfo", "i", "j", "Heading", "Disabled", "Ld3/g;", "k", "y", "LiveRegion", "", "l", "Focused", "m", "q", "getIsContainer$annotations", "IsContainer", "n", "w", "IsTraversalGroup", "o", "u", "IsSensitiveData", "p", "getInvisibleToUser$annotations", "InvisibleToUser", "HideFromAccessibility", "Lz1/s;", "r", "ContentType", "Lz1/q;", "s", "ContentDataType", "", "t", "N", "TraversalIndex", "Ld3/l;", "HorizontalScrollAxisRange", "v", "O", "VerticalScrollAxisRange", "IsPopup", "x", "IsDialog", "Ld3/j;", "D", "Role", "z", "I", "TestTag", "LinkTestMarker", "Lg3/e;", "B", "J", "Text", "L", "TextSubstitution", "IsShowingTextSubstitution", "InputText", "F", "EditableText", "Lg3/x2;", "G", "K", "TextSelectionRange", "Ll3/t;", "ImeAction", "Selected", "Lf3/a;", "M", "ToggleableState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "MaxTextLength", "Landroidx/compose/ui/graphics/x1;", "P", "Shape", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1558:1\n481#2:1559\n475#2:1560\n475#2:1561\n481#2:1562\n475#2:1563\n475#2:1564\n475#2:1565\n475#2:1566\n475#2:1567\n475#2:1568\n475#2:1569\n475#2:1570\n475#2:1571\n475#2:1572\n481#2:1573\n481#2:1574\n481#2:1575\n481#2:1576\n475#2:1577\n475#2:1578\n475#2:1579\n475#2:1580\n475#2:1581\n475#2:1582\n475#2:1583\n475#2:1584\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n*L\n41#1:1559\n49#1:1560\n52#1:1561\n56#1:1562\n66#1:1563\n69#1:1564\n72#1:1565\n75#1:1566\n78#1:1567\n81#1:1568\n84#1:1569\n90#1:1570\n148#1:1571\n151#1:1572\n155#1:1573\n167#1:1574\n186#1:1575\n213#1:1576\n227#1:1577\n230#1:1578\n233#1:1579\n236#1:1580\n239#1:1581\n242#1:1582\n245#1:1583\n248#1:1584\n*E\n"})
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f11719a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final e0<List<String>> ContentDescription = new e0<>("ContentDescription", true, b.f11746a, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final e0<String> StateDescription = new e0<>("StateDescription", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final e0<ProgressBarRangeInfo> ProgressBarRangeInfo = new e0<>("ProgressBarRangeInfo", true);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final e0<String> PaneTitle = new e0<>("PaneTitle", true, i.f11753a, null, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> SelectableGroup = new e0<>("SelectableGroup", true);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final e0<p004d3.b> CollectionInfo = new e0<>("CollectionInfo", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final e0<p004d3.c> CollectionItemInfo = new e0<>("CollectionItemInfo", true);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> Heading = new e0<>("Heading", true);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> Disabled = new e0<>("Disabled", true);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final e0<p004d3.g> LiveRegion = new e0<>("LiveRegion", true);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final e0<Boolean> Focused = new e0<>("Focused", true);

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final e0<Boolean> IsContainer = new e0<>("IsContainer", true);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final e0<Boolean> IsTraversalGroup = new e0<>("IsTraversalGroup", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final e0<Boolean> IsSensitiveData = new e0<>("IsSensitiveData", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> InvisibleToUser = new e0<>("InvisibleToUser", e.f11749a);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> HideFromAccessibility = new e0<>("HideFromAccessibility", d.f11748a);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final e0<s> ContentType = new e0<>("ContentType", c.f11747a);

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final e0<q> ContentDataType = new e0<>("ContentDataType", a.f11745a);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final e0<Float> TraversalIndex = new e0<>("TraversalIndex", n.f11758a);

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final e0<ScrollAxisRange> HorizontalScrollAxisRange = new e0<>("HorizontalScrollAxisRange", true);

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final e0<ScrollAxisRange> VerticalScrollAxisRange = new e0<>("VerticalScrollAxisRange", true);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> IsPopup = new e0<>("IsPopup", true, g.f11751a, null, 8, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final e0<Unit> IsDialog = new e0<>("IsDialog", true, f.f11750a, null, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final e0<p004d3.j> Role = new e0<>("Role", true, j.f11754a, null, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final e0<String> TestTag = new e0<>("TestTag", false, l.f11756a, null, 8, null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final e0<Unit> LinkTestMarker = new e0<>("LinkTestMarker", false, h.f11752a, null, 8, null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final e0<List<g3.e>> Text = new e0<>("Text", true, m.f11757a, null, 8, null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final e0<g3.e> TextSubstitution = new e0<>("TextSubstitution", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final e0<Boolean> IsShowingTextSubstitution = new e0<>("IsShowingTextSubstitution", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final e0<g3.e> InputText = new e0<>("InputText", true);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final e0<g3.e> EditableText = new e0<>("EditableText", true);

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final e0<x2> TextSelectionRange = new e0<>("TextSelectionRange", true);

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final e0<t> ImeAction = new e0<>("ImeAction", true);

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final e0<Boolean> Selected = new e0<>("Selected", true);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final e0<f3.a> ToggleableState = new e0<>("ToggleableState", true);

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final e0<Unit> Password = new e0<>("Password", true);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final e0<String> Error = new e0<>("Error", true);

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final e0<Function1<Object, Integer>> IndexForKey = new e0<>("IndexForKey", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final e0<Boolean> IsEditable = new e0<>("IsEditable", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final e0<Integer> MaxTextLength = new e0<>("MaxTextLength", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final e0<x1> Shape = new e0<>("Shape", false, k.f11755a, null, 8, null);
    public static final int Q = 8;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz1/q;", "parentValue", "<unused var>", "a", "(Lz1/q;Lz1/q;)Lz1/q;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function2<q, q, q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11745a = new a();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11746a = new b();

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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz1/s;", "parentValue", "<unused var>", "a", "(Lz1/s;Lz1/s;)Lz1/s;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function2<s, s, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11747a = new c();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f11748a = new d();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f11749a = new e();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f11750a = new f();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f11751a = new g();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f11752a = new h();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f11753a = new i();

        i() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld3/j;", "parentValue", "<unused var>", "a", "(Ld3/j;I)Ld3/j;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function2<p004d3.j, p004d3.j, p004d3.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f11754a = new j();

        j() {
            super(2);
        }

        public final p004d3.j a(p004d3.j jVar, int i6) {
            return jVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p004d3.j) obj, ((p004d3.j) obj2).getValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "parentValue", "<unused var>", "a", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;)Landroidx/compose/ui/graphics/x1;"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function2<x1, x1, x1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f11755a = new k();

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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f11756a = new l();

        l() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            return str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lg3/e;", "parentValue", "childValue", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$Text$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1558:1\n1#2:1559\n*E\n"})
    static final class m extends Lambda implements Function2<List<? extends g3.e>, List<? extends g3.e>, List<? extends g3.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f11757a = new m();

        m() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<g3.e> invoke(List<g3.e> list, List<g3.e> list2) {
            List<g3.e> mutableList;
            if (list == null || (mutableList = CollectionsKt.toMutableList(list)) == null) {
                return list2;
            }
            mutableList.addAll(list2);
            return mutableList;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "a", "(Ljava/lang/Float;F)Ljava/lang/Float;"}, k = 3, mv = {2, 0, 0})
    static final class n extends Lambda implements Function2<Float, Float, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f11758a = new n();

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

    public final e0<String> A() {
        return PaneTitle;
    }

    public final e0<Unit> B() {
        return Password;
    }

    public final e0<ProgressBarRangeInfo> C() {
        return ProgressBarRangeInfo;
    }

    public final e0<p004d3.j> D() {
        return Role;
    }

    public final e0<Unit> E() {
        return SelectableGroup;
    }

    public final e0<Boolean> F() {
        return Selected;
    }

    public final e0<x1> G() {
        return Shape;
    }

    public final e0<String> H() {
        return StateDescription;
    }

    public final e0<String> I() {
        return TestTag;
    }

    public final e0<List<g3.e>> J() {
        return Text;
    }

    public final e0<x2> K() {
        return TextSelectionRange;
    }

    public final e0<g3.e> L() {
        return TextSubstitution;
    }

    public final e0<f3.a> M() {
        return ToggleableState;
    }

    public final e0<Float> N() {
        return TraversalIndex;
    }

    public final e0<ScrollAxisRange> O() {
        return VerticalScrollAxisRange;
    }

    public final e0<p004d3.b> a() {
        return CollectionInfo;
    }

    public final e0<p004d3.c> b() {
        return CollectionItemInfo;
    }

    public final e0<q> c() {
        return ContentDataType;
    }

    public final e0<List<String>> d() {
        return ContentDescription;
    }

    public final e0<s> e() {
        return ContentType;
    }

    public final e0<Unit> f() {
        return Disabled;
    }

    public final e0<g3.e> g() {
        return EditableText;
    }

    public final e0<String> h() {
        return Error;
    }

    public final e0<Boolean> i() {
        return Focused;
    }

    public final e0<Unit> j() {
        return Heading;
    }

    public final e0<Unit> k() {
        return HideFromAccessibility;
    }

    public final e0<ScrollAxisRange> l() {
        return HorizontalScrollAxisRange;
    }

    public final e0<t> m() {
        return ImeAction;
    }

    public final e0<Function1<Object, Integer>> n() {
        return IndexForKey;
    }

    public final e0<g3.e> o() {
        return InputText;
    }

    public final e0<Unit> p() {
        return InvisibleToUser;
    }

    public final e0<Boolean> q() {
        return IsContainer;
    }

    public final e0<Unit> r() {
        return IsDialog;
    }

    public final e0<Boolean> s() {
        return IsEditable;
    }

    public final e0<Unit> t() {
        return IsPopup;
    }

    public final e0<Boolean> u() {
        return IsSensitiveData;
    }

    public final e0<Boolean> v() {
        return IsShowingTextSubstitution;
    }

    public final e0<Boolean> w() {
        return IsTraversalGroup;
    }

    public final e0<Unit> x() {
        return LinkTestMarker;
    }

    public final e0<p004d3.g> y() {
        return LiveRegion;
    }

    public final e0<Integer> z() {
        return MaxTextLength;
    }
}
