package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNodeKt;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0083\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0099\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001a2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aw\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008d\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001a2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010 \u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0004\b!\u0010\"\u001aw\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b#\u0010$\u001ak\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b#\u0010%\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001e\u0010&\u001a\u001e\u0010'\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002\u001a@\u0010,\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u0001000.\u0018\u00010-2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030-2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e00H\u0002\u001aÉ\u0001\u00105\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00106\u001a\u0002072\u0014\u00108\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09\u0018\u00010-2\u001c\u0010;\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010<0-\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bA\u0010B\u001a·\u0001\u0010C\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00182\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\u0006\u0010D\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00106\u001a\u0002072\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0003¢\u0006\u0004\bE\u0010F¨\u0006G²\u0006\n\u0010H\u001a\u00020\u0018X\u008a\u008e\u0002"}, d2 = {"BasicText", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "autoSize", "Landroidx/compose/foundation/text/TextAutoSize;", "BasicText-RWo7tUw", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/foundation/text/TextAutoSize;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/text/AnnotatedString;", "inlineContent", "", "Landroidx/compose/foundation/text/InlineTextContent;", "BasicText-CL7eQgs", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/foundation/text/TextAutoSize;Landroidx/compose/runtime/Composer;III)V", "BasicText-VhcvRP8", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/runtime/Composer;II)V", "BasicText-BpD7jsM", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/Composer;II)V", "BasicText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/Composer;II)V", "selectionIdSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "measureWithTextRangeMeasureConstraints", "", "Lkotlin/Pair;", "Landroidx/compose/ui/layout/Placeable;", "Lkotlin/Function0;", "Landroidx/compose/ui/unit/IntOffset;", "measurables", "Landroidx/compose/ui/layout/Measurable;", "shouldMeasureLinks", "textModifier", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "placeholders", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "onPlaceholderLayout", "Landroidx/compose/ui/geometry/Rect;", "selectionController", "Landroidx/compose/foundation/text/modifiers/SelectionController;", "onShowTranslation", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode$TextSubstitutionValue;", "textModifier-CL7eQgs", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/TextAutoSize;)Landroidx/compose/ui/Modifier;", "LayoutWithLinksAndInlineContent", "hasInlineContent", "LayoutWithLinksAndInlineContent-11Od_4g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/AnnotatedString;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/TextStyle;IZIILandroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/foundation/text/modifiers/SelectionController;Landroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/TextAutoSize;Landroidx/compose/runtime/Composer;III)V", "foundation_release", "displayedText"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicTextKt {
    public static /* synthetic */ Unit $r8$lambda$11tedohxYiH_ke5VzH6ElipkQSU(AnnotatedString r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, Map r8, int r9, int r10, Composer r11, int r12) {
        return BasicText_VhcvRP8$lambda$18(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$84m8DroucsaDc6s0wJffwrxxnco(MutableState r0, TextAnnotatedStringNode.TextSubstitutionValue r1) {
        return BasicText_CL7eQgs$lambda$11$lambda$10(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$8CT3DYp9Fk03_PO3ekgQa7i9S_w(AnnotatedString r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, Map r8, ColorProducer r9, TextAutoSize r10, int r11, int r12, int r13, Composer r14, int r15) {
        return BasicText_CL7eQgs$lambda$12(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public static /* synthetic */ AnnotatedString $r8$lambda$CuRM0QIaPffWTDvwM8dcJnEEYaA(AnnotatedString r0) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$27$lambda$26(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$EyNxlculucLuzPakNtVM1eVgwiA(TextLinkScope r0, Function1 r1, TextLayoutResult r2) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$34$lambda$33(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$UVe8VYXOIAXz5kgquhCFVi9EQzQ(String r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, int r8, Composer r9, int r10) {
        return BasicText_BpD7jsM$lambda$15(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ AnnotatedString $r8$lambda$ZqJSCEtQ73GPAOM21uJcnX_LeR4(TextLinkScope r0, AnnotatedString r1) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$25$lambda$24(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$_9pUIZSRf1NND6bIN6LkKpdwVEc(String r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, int r8, int r9, Composer r10, int r11) {
        return BasicText_4YKlhWE$lambda$17(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: $r8$lambda$_YeCitgFgTu-xA0NR0tOq2aEwH0, reason: not valid java name */
    public static /* synthetic */ Unit m1481$r8$lambda$_YeCitgFgTuxA0NR0tOq2aEwH0(AnnotatedString r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, Map r8, ColorProducer r9, int r10, int r11, Composer r12, int r13) {
        return BasicText_RWo7tUw$lambda$14(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    /* JADX INFO: renamed from: $r8$lambda$gElMhjSPs-2Dc8YF7eb_hSfTgyA, reason: not valid java name */
    public static /* synthetic */ Long m1482$r8$lambda$gElMhjSPs2Dc8YF7eb_hSfTgyA(SelectionRegistrar r0, SaverScope r1, long r2) {
        return selectionIdSaver$lambda$19(r0, r1, r2);
    }

    public static /* synthetic */ long $r8$lambda$hxKbC1lxqO7QB5drD2NM3PfYCIQ(SelectionRegistrar r2) {
        return BasicText_CL7eQgs$lambda$5$lambda$4(r2);
    }

    public static /* synthetic */ Long $r8$lambda$iShtCG8O8p_DqSNMuyCP2m4yDxk(long r0) {
        return selectionIdSaver$lambda$20(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$pebe4cmum6Wn-OjmJWQF2uWhBx8, reason: not valid java name */
    public static /* synthetic */ boolean m1483$r8$lambda$pebe4cmum6WnOjmJWQF2uWhBx8(TextLinkScope r0) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$37$lambda$36(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$pnK7TZra7bwDu1YXTa5h-JNhnsM, reason: not valid java name */
    public static /* synthetic */ boolean m1484$r8$lambda$pnK7TZra7bwDu1YXTa5hJNhnsM(TextLinkScope r0) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$40$lambda$39(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$rpM4-WB9Jlqw-1zC3IoA5rUW2v4, reason: not valid java name */
    public static /* synthetic */ List m1485$r8$lambda$rpM4WB9Jlqw1zC3IoA5rUW2v4(MutableState r0) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$42$lambda$41(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$t7QqoitWQmaDrQWyw8GKMunSaQA(MutableState r0, List r1) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$30$lambda$29(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$urcJkoIbOSTUHh8-AtVzIOZqEXA, reason: not valid java name */
    public static /* synthetic */ long m1486$r8$lambda$urcJkoIbOSTUHh8AtVzIOZqEXA(SelectionRegistrar r2) {
        return BasicText_RWo7tUw$lambda$1$lambda$0(r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$vhwTG-ET3WnTIDHdRnIygtP1PU8, reason: not valid java name */
    public static /* synthetic */ Unit m1487$r8$lambda$vhwTGET3WnTIDHdRnIygtP1PU8(Modifier r0, AnnotatedString r1, Function1 r2, boolean r3, Map r4, TextStyle r5, int r6, boolean r7, int r8, int r9, FontFamily.Resolver r10, SelectionController r11, ColorProducer r12, Function1 r13, TextAutoSize r14, int r15, int r16, int r17, Composer r18, int r19) {
        return LayoutWithLinksAndInlineContent_11Od_4g$lambda$43(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$wHKEco3SSW57q6R_BbKIf0iAtVg(String r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, ColorProducer r8, TextAutoSize r9, int r10, int r11, Composer r12, int r13) {
        return BasicText_RWo7tUw$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$x5MdTlcuH1IZqSUnTAWzpgYEuos(String r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, int r7, ColorProducer r8, int r9, int r10, Composer r11, int r12) {
        return BasicText_VhcvRP8$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$yb5wOUl6bjM0vbN5dliMNrCHbWs(AnnotatedString r0, Modifier r1, TextStyle r2, Function1 r3, int r4, boolean r5, int r6, Map r7, int r8, int r9, Composer r10, int r11) {
        return BasicText_4YKlhWE$lambda$16(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit BasicText_4YKlhWE$lambda$16(AnnotatedString r12, Modifier r13, TextStyle r14, Function1 r15, int r16, boolean r17, int r18, Map r19, int r20, int r21, Composer r22, int r23) {
        m1488BasicText4YKlhWE(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_4YKlhWE$lambda$17(String r12, Modifier r13, TextStyle r14, Function1 r15, int r16, boolean r17, int r18, int r19, int r20, int r21, Composer r22, int r23) {
        m1489BasicText4YKlhWE(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_BpD7jsM$lambda$15(String r11, Modifier r12, TextStyle r13, Function1 r14, int r15, boolean r16, int r17, int r18, int r19, Composer r20, int r21) {
        m1490BasicTextBpD7jsM(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_CL7eQgs$lambda$12(AnnotatedString r16, Modifier r17, TextStyle r18, Function1 r19, int r20, boolean r21, int r22, int r23, Map r24, ColorProducer r25, TextAutoSize r26, int r27, int r28, int r29, Composer r30, int r31) {
        m1491BasicTextCL7eQgs(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r27 | 1), RecomposeScopeImplKt.updateChangedFlags(r28), r29);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_RWo7tUw$lambda$14(AnnotatedString r14, Modifier r15, TextStyle r16, Function1 r17, int r18, boolean r19, int r20, int r21, Map r22, ColorProducer r23, int r24, int r25, Composer r26, int r27) {
        m1492BasicTextRWo7tUw(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_RWo7tUw$lambda$3(String r14, Modifier r15, TextStyle r16, Function1 r17, int r18, boolean r19, int r20, int r21, ColorProducer r22, TextAutoSize r23, int r24, int r25, Composer r26, int r27) {
        m1493BasicTextRWo7tUw(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_VhcvRP8$lambda$13(String r13, Modifier r14, TextStyle r15, Function1 r16, int r17, boolean r18, int r19, int r20, ColorProducer r21, int r22, int r23, Composer r24, int r25) {
        m1495BasicTextVhcvRP8(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit BasicText_VhcvRP8$lambda$18(AnnotatedString r13, Modifier r14, TextStyle r15, Function1 r16, int r17, boolean r18, int r19, int r20, Map r21, int r22, int r23, Composer r24, int r25) {
        m1494BasicTextVhcvRP8(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final AnnotatedString LayoutWithLinksAndInlineContent_11Od_4g$lambda$27$lambda$26(AnnotatedString r0) {
        return r0;
    }

    private static final Unit LayoutWithLinksAndInlineContent_11Od_4g$lambda$43(Modifier r20, AnnotatedString r21, Function1 r22, boolean r23, Map r24, TextStyle r25, int r26, boolean r27, int r28, int r29, FontFamily.Resolver r30, SelectionController r31, ColorProducer r32, Function1 r33, TextAutoSize r34, int r35, int r36, int r37, Composer r38, int r39) {
        m1496LayoutWithLinksAndInlineContent11Od_4g(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$measureWithTextRangeMeasureConstraints(List r0, Function0 r1) {
        return measureWithTextRangeMeasureConstraints(r0, r1);
    }

    /* JADX INFO: renamed from: BasicText-RWo7tUw, reason: not valid java name */
    public static final void m1493BasicTextRWo7tUw(final String r38, Modifier r39, TextStyle r40, Function1<? super TextLayoutResult, Unit> r41, int r42, boolean r43, int r44, int r45, ColorProducer r46, TextAutoSize r47, Composer r48, final int r49, final int r50) {
        Composer r3 = r48.startRestartGroup(-1040751001);
        ComposerKt.sourceInformation(r3, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,color,autoSize)104@5458L7,119@6129L7,121@6142L94,154@7432L41:BasicText.kt#423gt5");
        if ((r50 & 1) == 0) goto L6;
        int r4 = r49 | 6;
    L13:
        int r6 = r50 & 2;
        if (r6 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Modifier r7 = r39;
    L24:
        int r8 = r50 & 4;
        if (r8 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        TextStyle r9 = r40;
    L35:
        int r10 = r50 & 8;
        if (r10 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        Function1<? super TextLayoutResult, Unit> r13 = r41;
    L46:
        int r14 = r50 & 16;
        if (r14 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        int r15 = r42;
    L57:
        int r16 = r50 & 32;
        if (r16 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        int r17 = r50 & 64;
        if (r17 == 0) goto L71;
        r4 = r4 | 1572864;
    L77:
        int r2 = r50 & 128;
        if (r2 == 0) goto L81;
        r4 = r4 | 12582912;
    L88:
        int r5 = r50 & 256;
        if (r5 == 0) goto L92;
        r4 = r4 | 100663296;
    L99:
        int r11 = r50 & 512;
        int r21 = 805306368;
        if (r11 == 0) goto L103;
    L101:
        r4 = r4 | r21;
    L112:
        if ((r4 & 306783379) == 306783378) goto L114;
        boolean r0 = true;
    L116:
        if (r3.shouldExecute(r0, r4 & 1) == false) goto L182;
        if (r6 == 0) goto L119;
        r7 = (Modifier) Modifier.Companion;
    L119:
        if (r8 == 0) goto L121;
        r9 = TextStyle.Companion.getDefault();
    L121:
        if (r10 == 0) goto L123;
        Function1<? super TextLayoutResult, Unit> r26 = null;
    L124:
        if (r14 == 0) goto L126;
        int r27 = TextOverflow.Companion.getClip-gIe3tQ8();
    L127:
        if (r16 == 0) goto L129;
        boolean r28 = true;
    L130:
        if (r17 == 0) goto L132;
        int r12 = Integer.MAX_VALUE;
    L133:
        if (r2 == 0) goto L135;
        int r18 = 1;
    L136:
        if (r5 == 0) goto L138;
        ColorProducer r35 = null;
    L139:
        if (r11 == 0) goto L141;
        TextAutoSize r37 = null;
    L143:
        if (ComposerKt.isTraceInProgress() == false) goto L145;
        ComposerKt.traceEventStart(-1040751001, r4, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:102)");
    L145:
        HeightInLinesModifierKt.validateMinMaxLines(r18, r12);
        CompositionLocal r19 = SelectionRegistrarKt.getLocalSelectionRegistrar();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r20 = r3.consume(r19);
        ComposerKt.sourceInformationMarkerEnd(r3);
        final SelectionRegistrar r22 = (SelectionRegistrar) r20;
        if (r22 == null) goto L158;
        r3.startReplaceGroup(356434979);
        ComposerKt.sourceInformation(r3, "107@5606L7,109@5760L77,109@5677L160,112@5850L180");
        CompositionLocal r110 = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r111 = r3.consume(r110);
        ComposerKt.sourceInformationMarkerEnd(r3);
        long r112 = ((TextSelectionColors) r111).m2154getBackgroundColor0d7_KjU();
        Object[] r1 = {r22};
        Saver<Long, Long> r113 = selectionIdSaver(r22);
        ComposerKt.sourceInformationMarkerStart(r3, 565693972, "CC(remember):BasicText.kt#9igjgp");
        boolean r23 = r3.changedInstance(r22);
        Object r24 = r3.rememberedValue();
        if (r23 == false) goto L150;
    L151:
        r24 = new BasicTextKt$$ExternalSyntheticLambda14(r22);
        r3.updateRememberedValue(r24);
    L152:
        ComposerKt.sourceInformationMarkerEnd(r3);
        long r25 = ((Number) RememberSaveableKt.rememberSaveable(r1, r113, (Function0) r24, r3, 0)).longValue();
        ComposerKt.sourceInformationMarkerStart(r3, 565696955, "CC(remember):BasicText.kt#9igjgp");
        boolean r29 = (r3.changed(r25) | r3.changed(r22)) | r3.changed(r112);
        Object r114 = r3.rememberedValue();
        if (r29 == false) goto L155;
    L156:
        r114 = new SelectionController(r25, r22, r112, null, 8, null);
        r3.updateRememberedValue(r114);
    L157:
        ComposerKt.sourceInformationMarkerEnd(r3);
        r3.endReplaceGroup();
        SelectionController r34 = (SelectionController) r114;
    L159:
        CompositionLocal r30 = CompositionLocalsKt.getLocalFontFamilyResolver();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r31 = r3.consume(r30);
        ComposerKt.sourceInformationMarkerEnd(r3);
        FontFamily.Resolver r32 = (FontFamily.Resolver) r31;
        BasicText_androidKt.BackgroundTextMeasurement(r38, r9, r32, r3, ((r4 >> 3) & 112) | (r4 & 14));
        if (r34 != null) goto L165;
        if (r26 != null) goto L165;
        if (r37 != null) goto L165;
        r3.startReplaceGroup(357887763);
        r3.endReplaceGroup();
        int r410 = r18;
        TextStyle r411 = r9;
        TextStyle r210 = r411;
        int r33 = r410;
        Modifier r36 = r7.then(new TextStringSimpleElement(r38, r411, r32, r27, r28, r12, r410, r35, null));
        Modifier r211 = r7;
    L166:
        EmptyMeasurePolicy r51 = EmptyMeasurePolicy.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r3, 544976794, "CC(Layout)P(1)122@4875L27,125@5041L333:Layout.kt#80mrfh");
        int r52 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r3, 0));
        Modifier r53 = ComposedModifierKt.materializeModifier(r3, r36);
        CompositionLocalMap r54 = r3.getCurrentCompositionLocalMap();
        Function0 r55 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r3, 1405779621, "CC(ReusableComposeNode)N(factory,update):Composables.kt#9igjgp");
        if ((r3.getApplier() instanceof Applier) == true) goto L169;
        ComposablesKt.invalidApplier();
    L169:
        r3.startReusableNode();
        if (r3.getInserting() == false) goto L172;
        r3.createNode(r55);
    L173:
        Composer r56 = Updater.constructor-impl(r3);
        Updater.set-impl(r56, r51, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r56, r54, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(r56, r53, ComposeUiNode.Companion.getSetModifier());
        Function2 r57 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r56.getInserting() == false) goto L176;
    L177:
        r56.updateRememberedValue(Integer.valueOf(r52));
        r56.apply(Integer.valueOf(r52), r57);
    L178:
        r3.endNode();
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        if (ComposerKt.isTraceInProgress() == false) goto L181;
        ComposerKt.traceEventEnd();
    L181:
        final Modifier r58 = r211;
        final TextStyle r59 = r210;
        final Function1<? super TextLayoutResult, Unit> r60 = r26;
        final int r61 = r27;
        final boolean r62 = r28;
        final int r63 = r12;
        final int r64 = r33;
        final ColorProducer r65 = r35;
        final TextAutoSize r115 = r37;
    L183:
        ScopeUpdateScope r116 = r3.endRestartGroup();
        if (r116 == null) goto L187;
        r116.updateScope(new BasicTextKt$$ExternalSyntheticLambda15(r38, r58, r59, r60, r61, r62, r63, r64, r65, r115, r49, r50));
        return;
    L187:
        return;
    L176:
        if (Intrinsics.areEqual(r56.rememberedValue(), Integer.valueOf(r52)) == true) goto L178;
    L172:
        r3.useNode();
    L165:
        r33 = r18;
        r210 = r9;
        r3.startReplaceGroup(357244017);
        ComposerKt.sourceInformation(r3, "133@6715L7");
        AnnotatedString r66 = new AnnotatedString(r38, null, 2, null);
        CompositionLocal r67 = CompositionLocalsKt.getLocalFontFamilyResolver();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r68 = r3.consume(r67);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r211 = r7;
        r36 = m1497textModifierCL7eQgs(r211, r66, r210, r26, r27, r28, r12, r33, (FontFamily.Resolver) r68, null, null, r34, r35, null, r37);
        r3.endReplaceGroup();
        goto L166
    L155:
        if (r114 != Composer.Companion.getEmpty()) goto L157;
    L150:
        if (r24 != Composer.Companion.getEmpty()) goto L152;
    L158:
        r3.startReplaceGroup(356926143);
        r3.endReplaceGroup();
        r34 = null;
        goto L159
    L141:
        r37 = r47;
        goto L143
    L138:
        r35 = r46;
        goto L139
    L135:
        r18 = r45;
        goto L136
    L132:
        r12 = r44;
        goto L133
    L129:
        r28 = r43;
        goto L130
    L126:
        r27 = r15;
        goto L127
    L123:
        r26 = r13;
        goto L124
    L182:
        r3.skipToGroupEnd();
        r62 = r43;
        r64 = r45;
        r115 = r47;
        r58 = r7;
        r59 = r9;
        r60 = r13;
        r61 = r15;
        r63 = r44;
        r65 = r46;
        goto L183
    L114:
        r0 = false;
        goto L116
    L103:
        if ((r49 & 805306368) != 0) goto L112;
        if ((r49 & 1073741824) != 0) goto L107;
        boolean r212 = r3.changed(r47);
    L108:
        if (r212 == false) goto L110;
        r21 = 536870912;
        goto L101
    L110:
        r21 = 268435456;
        goto L101
    L107:
        r212 = r3.changedInstance(r47);
        goto L108
    L92:
        if ((r49 & 100663296) != 0) goto L99;
        if (r3.changedInstance(r46) == false) goto L96;
        int r213 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r4 = r4 | r213;
        goto L99
    L96:
        r213 = 33554432;
        goto L97
    L81:
        if ((r49 & 12582912) != 0) goto L88;
        if (r3.changed(r45) == false) goto L85;
        int r214 = 8388608;
    L86:
        r4 = r4 | r214;
        goto L88
    L85:
        r214 = 4194304;
        goto L86
    L71:
        if ((r49 & 1572864) != 0) goto L77;
        if (r3.changed(r44) == false) goto L75;
        int r117 = 1048576;
    L76:
        r4 = r4 | r117;
        goto L77
    L75:
        r117 = 524288;
        goto L76
    L61:
        if ((r49 & 196608) != 0) goto L67;
        if (r3.changed(r43) == false) goto L65;
        int r118 = 131072;
    L66:
        r4 = r4 | r118;
        goto L67
    L65:
        r118 = 65536;
        goto L66
    L50:
        if ((r49 & 24576) != 0) goto L56;
        r15 = r42;
        if (r3.changed(r15) == false) goto L54;
        int r119 = 16384;
    L55:
        r4 = r4 | r119;
        goto L57
    L54:
        r119 = 8192;
        goto L55
    L39:
        if ((r49 & 3072) != 0) goto L45;
        r13 = r41;
        if (r3.changedInstance(r13) == false) goto L43;
        int r120 = 2048;
    L44:
        r4 = r4 | r120;
        goto L46
    L43:
        r120 = 1024;
        goto L44
    L28:
        if ((r49 & 384) != 0) goto L34;
        r9 = r40;
        if (r3.changed(r9) == false) goto L32;
        int r121 = 256;
    L33:
        r4 = r4 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r49 & 48) != 0) goto L23;
        r7 = r39;
        if (r3.changed(r7) == false) goto L21;
        int r69 = 32;
    L22:
        r4 = r4 | r69;
        goto L24
    L21:
        r69 = 16;
        goto L22
    L6:
        if ((r49 & 6) == 0) goto L8;
        r4 = r49;
        goto L13
    L8:
        if (r3.changed(r38) == false) goto L10;
        int r70 = 4;
    L11:
        r4 = r70 | r49;
        goto L13
    L10:
        r70 = 2;
        goto L11
    }

    private static final long BasicText_RWo7tUw$lambda$1$lambda$0(SelectionRegistrar r2) {
        return r2.nextSelectableId();
    }

    /* JADX INFO: renamed from: BasicText-CL7eQgs, reason: not valid java name */
    public static final void m1491BasicTextCL7eQgs(AnnotatedString r36, Modifier r37, TextStyle r38, Function1<? super TextLayoutResult, Unit> r39, int r40, boolean r41, int r42, int r43, Map<String, InlineTextContent> r44, ColorProducer r45, TextAutoSize r46, Composer r47, final int r48, final int r49, final int r50) {
        Composer r4 = r47.startRestartGroup(-1343466571);
        ComposerKt.sourceInformation(r4, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,inlineContent,color,autoSize)202@10280L7,219@11037L7:BasicText.kt#423gt5");
        if ((r50 & 1) == 0) goto L6;
        int r5 = r48 | 6;
    L13:
        int r8 = r50 & 2;
        if (r8 == 0) goto L17;
        r5 = r5 | 48;
    L24:
        int r10 = r50 & 4;
        if (r10 == 0) goto L28;
        r5 = r5 | 384;
    L34:
        TextStyle r11 = r38;
    L35:
        int r12 = r50 & 8;
        if (r12 == 0) goto L39;
        r5 = r5 | 3072;
    L45:
        Function1<? super TextLayoutResult, Unit> r13 = r39;
    L46:
        int r14 = r50 & 16;
        if (r14 == 0) goto L50;
        r5 = r5 | 24576;
    L56:
        int r6 = r40;
    L57:
        int r16 = r50 & 32;
        if (r16 == 0) goto L61;
        r5 = r5 | 196608;
    L67:
        int r18 = r50 & 64;
        if (r18 == 0) goto L70;
        r5 = r5 | 1572864;
        final int r7 = r42;
    L77:
        int r1 = r50 & 128;
        if (r1 == 0) goto L81;
        r5 = r5 | 12582912;
    L88:
        int r2 = r50 & 256;
        if (r2 == 0) goto L92;
        r5 = r5 | 100663296;
    L99:
        int r3 = r50 & 512;
        if (r3 == 0) goto L103;
        r5 = r5 | 805306368;
    L110:
        int r9 = r50 & 1024;
        if (r9 == 0) goto L115;
        int r23 = r49 | 6;
    L113:
        int r0 = r23;
    L126:
        if ((r5 & 306783379) == 306783378) goto L128;
    L131:
        boolean r15 = true;
    L133:
        if (r4.shouldExecute(r15, r5 & 1) == false) goto L216;
        if (r8 == 0) goto L136;
        Modifier r17 = (Modifier) Modifier.Companion;
    L137:
        if (r10 == 0) goto L139;
        TextStyle r19 = TextStyle.Companion.getDefault();
    L140:
        if (r12 == 0) goto L142;
        Function1<? super TextLayoutResult, Unit> r20 = null;
    L143:
        if (r14 == 0) goto L145;
        r6 = TextOverflow.Companion.getClip-gIe3tQ8();
    L145:
        if (r16 == 0) goto L147;
        boolean r110 = true;
    L148:
        if (r18 == 0) goto L150;
        r7 = Integer.MAX_VALUE;
    L150:
        int r35 = r7;
        int r21 = r6;
        if (r1 == 0) goto L153;
        int r22 = 1;
    L154:
        if (r2 == 0) goto L156;
        Map<String, InlineTextContent> r24 = MapsKt.emptyMap();
    L157:
        if (r3 == 0) goto L159;
        ColorProducer r111 = null;
    L160:
        if (r9 == 0) goto L162;
        TextAutoSize r112 = null;
    L164:
        if (ComposerKt.isTraceInProgress() == false) goto L166;
        ComposerKt.traceEventStart(-1343466571, r5, r0, "androidx.compose.foundation.text.BasicText (BasicText.kt:200)");
    L166:
        HeightInLinesModifierKt.validateMinMaxLines(r22, r35);
        CompositionLocal r25 = SelectionRegistrarKt.getLocalSelectionRegistrar();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r26 = r4.consume(r25);
        ComposerKt.sourceInformationMarkerEnd(r4);
        final SelectionRegistrar r27 = (SelectionRegistrar) r26;
        if (r27 == null) goto L181;
        r4.startReplaceGroup(1588280149);
        ComposerKt.sourceInformation(r4, "205@10428L7,207@10582L77,207@10499L160,210@10672L180");
        CompositionLocal r28 = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r29 = r4.consume(r28);
        ComposerKt.sourceInformationMarkerEnd(r4);
        long r30 = ((TextSelectionColors) r29).m2154getBackgroundColor0d7_KjU();
        Object[] r31 = {r27};
        Saver<Long, Long> r32 = selectionIdSaver(r27);
        ComposerKt.sourceInformationMarkerStart(r4, 1713809570, "CC(remember):BasicText.kt#9igjgp");
        boolean r33 = r4.changedInstance(r27);
        Object r34 = r4.rememberedValue();
        if (r33 == true) goto L173;
        int r210 = r35;
        if (r34 == Composer.Companion.getEmpty()) goto L174;
    L175:
        ComposerKt.sourceInformationMarkerEnd(r4);
        long r51 = ((Number) RememberSaveableKt.rememberSaveable(r31, r32, (Function0) r34, r4, 0)).longValue();
        ComposerKt.sourceInformationMarkerStart(r4, 1713812553, "CC(remember):BasicText.kt#9igjgp");
        boolean r52 = (r4.changed(r51) | r4.changed(r27)) | r4.changed(r30);
        Object r53 = r4.rememberedValue();
        if (r52 == false) goto L178;
    L179:
        r53 = new SelectionController(r51, r27, r30, null, 8, null);
        r4.updateRememberedValue(r53);
    L180:
        SelectionController r54 = (SelectionController) r53;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L182:
        boolean r113 = AnnotatedStringResolveInlineContentKt.hasInlineContent(r36);
        boolean r55 = TextAnnotatedStringNodeKt.hasLinks(r36);
        CompositionLocal r56 = CompositionLocalsKt.getLocalFontFamilyResolver();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r57 = r4.consume(r56);
        ComposerKt.sourceInformationMarkerEnd(r4);
        FontFamily.Resolver r58 = (FontFamily.Resolver) r57;
        if (r113 == true) goto L198;
        if (r55 == true) goto L198;
        r4.startReplaceGroup(1589018166);
        ComposerKt.sourceInformation(r4, "222@11096L174,230@11349L746");
        TextStyle r310 = r19;
        BasicText_androidKt.BackgroundTextMeasurement(r36, r310, r58, null, r4, ((r5 & 14) | 3072) | ((r5 >> 3) & 112));
        boolean r59 = r110;
        final AnnotatedString r60 = r36;
        int r61 = r21;
        Function1<? super TextLayoutResult, Unit> r62 = r20;
        SelectionController r114 = r54;
        int r63 = r210;
        Modifier r64 = m1497textModifierCL7eQgs(r17, r60, r310, r62, r61, r59, r63, r22, r58, null, null, r114, r111, null, r112);
        EmptyMeasurePolicy r65 = EmptyMeasurePolicy.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 544976794, "CC(Layout)P(1)122@4875L27,125@5041L333:Layout.kt#80mrfh");
        int r66 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, 0));
        Modifier r67 = ComposedModifierKt.materializeModifier(r4, r64);
        CompositionLocalMap r68 = r4.getCurrentCompositionLocalMap();
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, 1405779621, "CC(ReusableComposeNode)N(factory,update):Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L188;
        ComposablesKt.invalidApplier();
    L188:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L191;
        r4.createNode(r115);
    L192:
        Composer r116 = Updater.constructor-impl(r4);
        Updater.set-impl(r116, r65, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r116, r68, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(r116, r67, ComposeUiNode.Companion.getSetModifier());
        Function2 r69 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r116.getInserting() == false) goto L195;
    L196:
        r116.updateRememberedValue(Integer.valueOf(r66));
        r116.apply(Integer.valueOf(r66), r69);
    L197:
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
        Composer r311 = r4;
        TextStyle r70 = r310;
    L213:
        if (ComposerKt.isTraceInProgress() == false) goto L215;
        ComposerKt.traceEventEnd();
    L215:
        final int r71 = r22;
        final ColorProducer r117 = r111;
        final TextAutoSize r118 = r112;
        final Map<String, InlineTextContent> r72 = r24;
        r7 = r63;
        final boolean r73 = r59;
        final int r74 = r61;
        final Function1<? super TextLayoutResult, Unit> r75 = r62;
        final TextStyle r76 = r70;
        final Modifier r77 = r17;
    L217:
        ScopeUpdateScope r119 = r311.endRestartGroup();
        if (r119 == null) goto L221;
        r119.updateScope(new BasicTextKt$$ExternalSyntheticLambda1(r60, r77, r76, r75, r74, r73, r7, r71, r72, r117, r118, r48, r49, r50));
        return;
    L221:
        return;
    L195:
        if (Intrinsics.areEqual(r116.rememberedValue(), Integer.valueOf(r66)) == true) goto L197;
    L191:
        r4.useNode();
    L198:
        r60 = r36;
        r59 = r110;
        r61 = r21;
        r62 = r20;
        boolean r78 = false;
        SelectionController r120 = r54;
        r63 = r210;
        r4.startReplaceGroup(1590033974);
        ComposerKt.sourceInformation(r4, "253@12268L39,269@12876L292,255@12317L895");
        ComposerKt.sourceInformationMarkerStart(r4, 1713863484, "CC(remember):BasicText.kt#9igjgp");
        if ((r5 & 14) != 4) goto L201;
        r78 = true;
    L201:
        Object r79 = r4.rememberedValue();
        if (r78 == false) goto L204;
    L205:
        r79 = SnapshotStateKt.mutableStateOf$default(r60, null, 2, null);
        r4.updateRememberedValue(r79);
    L206:
        final MutableState r80 = (MutableState) r79;
        ComposerKt.sourceInformationMarkerEnd(r4);
        AnnotatedString r121 = BasicText_CL7eQgs$lambda$8(r80);
        ComposerKt.sourceInformationMarkerStart(r4, 1713883193, "CC(remember):BasicText.kt#9igjgp");
        boolean r81 = r4.changed(r80);
        Object r82 = r4.rememberedValue();
        if (r81 == false) goto L209;
    L210:
        r82 = new BasicTextKt$$ExternalSyntheticLambda20(r80);
        r4.updateRememberedValue(r82);
    L211:
        ComposerKt.sourceInformationMarkerEnd(r4);
        int r83 = r5 << 6;
        int r211 = r22;
        ColorProducer r212 = r111;
        TextAutoSize r312 = r112;
        r311 = r4;
        Modifier r122 = r17;
        TextStyle r213 = r19;
        m1496LayoutWithLinksAndInlineContent11Od_4g(r122, r121, r62, r113, r24, r213, r61, r59, r63, r211, r58, r120, r212, (Function1) r82, r312, r311, (((((((r5 >> 3) & 910) | ((r5 >> 12) & 57344)) | ((r5 << 9) & 458752)) | (3670016 & r83)) | (29360128 & r83)) | (234881024 & r83)) | (r83 & 1879048192), ((r5 >> 21) & 896) | ((r0 << 12) & 57344), 0);
        r70 = r213;
        r17 = r122;
        r311.endReplaceGroup();
        goto L213
    L209:
        if (r82 != Composer.Companion.getEmpty()) goto L211;
    L204:
        if (r79 != Composer.Companion.getEmpty()) goto L206;
    L178:
        if (r53 != Composer.Companion.getEmpty()) goto L180;
    L174:
        r34 = new BasicTextKt$$ExternalSyntheticLambda19(r27);
        r4.updateRememberedValue(r34);
        goto L175
    L173:
        r210 = r35;
        goto L174
    L181:
        r210 = r35;
        r4.startReplaceGroup(1588771313);
        r4.endReplaceGroup();
        r54 = null;
        goto L182
    L162:
        r112 = r46;
        goto L164
    L159:
        r111 = r45;
        goto L160
    L156:
        r24 = r44;
        goto L157
    L153:
        r22 = r43;
        goto L154
    L147:
        r110 = r41;
        goto L148
    L142:
        r20 = r13;
        goto L143
    L139:
        r19 = r11;
        goto L140
    L136:
        r17 = r37;
        goto L137
    L216:
        r60 = r36;
        r311 = r4;
        r311.skipToGroupEnd();
        r77 = r37;
        r71 = r43;
        r72 = r44;
        r117 = r45;
        r74 = r6;
        r76 = r11;
        r75 = r13;
        r73 = r41;
        r118 = r46;
        goto L217
    L128:
        if ((r0 & 3) != 2) goto L131;
        r15 = false;
        goto L133
    L115:
        if ((r49 & 6) == 0) goto L117;
        r0 = r49;
        goto L126
    L117:
        if ((r49 & 8) != 0) goto L119;
        boolean r214 = r4.changed(r46);
    L120:
        if (r214 == false) goto L122;
        int r215 = 4;
    L123:
        r23 = r49 | r215;
        goto L113
    L122:
        r215 = 2;
        goto L123
    L119:
        r214 = r4.changedInstance(r46);
        goto L120
    L103:
        if ((r48 & 805306368) != 0) goto L110;
        if (r4.changedInstance(r45) == false) goto L107;
        int r216 = 536870912;
    L108:
        r5 = r5 | r216;
        goto L110
    L107:
        r216 = 268435456;
        goto L108
    L92:
        if ((r48 & 100663296) != 0) goto L99;
        if (r4.changedInstance(r44) == false) goto L96;
        int r217 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r5 = r5 | r217;
        goto L99
    L96:
        r217 = 33554432;
        goto L97
    L81:
        if ((r48 & 12582912) != 0) goto L88;
        if (r4.changed(r43) == false) goto L85;
        int r218 = 8388608;
    L86:
        r5 = r5 | r218;
        goto L88
    L85:
        r218 = 4194304;
        goto L86
    L70:
        r7 = r42;
        if ((r48 & 1572864) != 0) goto L77;
        if (r4.changed(r7) == false) goto L75;
        int r219 = 1048576;
    L76:
        r5 = r5 | r219;
        goto L77
    L75:
        r219 = 524288;
        goto L76
    L61:
        if ((r48 & 196608) != 0) goto L67;
        if (r4.changed(r41) == false) goto L65;
        int r123 = 131072;
    L66:
        r5 = r5 | r123;
        goto L67
    L65:
        r123 = 65536;
        goto L66
    L50:
        if ((r48 & 24576) != 0) goto L56;
        r6 = r40;
        if (r4.changed(r6) == false) goto L54;
        int r124 = 16384;
    L55:
        r5 = r5 | r124;
        goto L57
    L54:
        r124 = 8192;
        goto L55
    L39:
        if ((r48 & 3072) != 0) goto L45;
        r13 = r39;
        if (r4.changedInstance(r13) == false) goto L43;
        int r125 = 2048;
    L44:
        r5 = r5 | r125;
        goto L46
    L43:
        r125 = 1024;
        goto L44
    L28:
        if ((r48 & 384) != 0) goto L34;
        r11 = r38;
        if (r4.changed(r11) == false) goto L32;
        int r126 = 256;
    L33:
        r5 = r5 | r126;
        goto L35
    L32:
        r126 = 128;
        goto L33
    L17:
        if ((r48 & 48) != 0) goto L24;
        if (r4.changed(r37) == false) goto L21;
        int r127 = 32;
    L22:
        r5 = r5 | r127;
        goto L24
    L21:
        r127 = 16;
        goto L22
    L6:
        if ((r48 & 6) == 0) goto L8;
        r5 = r48;
        goto L13
    L8:
        if (r4.changed(r36) == false) goto L10;
        int r84 = 4;
    L11:
        r5 = r84 | r48;
        goto L13
    L10:
        r84 = 2;
        goto L11
    }

    private static final long BasicText_CL7eQgs$lambda$5$lambda$4(SelectionRegistrar r2) {
        return r2.nextSelectableId();
    }

    private static final AnnotatedString BasicText_CL7eQgs$lambda$8(MutableState<AnnotatedString> r0) {
        return (AnnotatedString) ((State) r0).getValue();
    }

    private static final Unit BasicText_CL7eQgs$lambda$11$lambda$10(MutableState r1, TextAnnotatedStringNode.TextSubstitutionValue r2) {
        if (r2.isShowingSubstitution() == false) goto L5;
        AnnotatedString r3 = r2.getSubstitution();
    L6:
        BasicText_CL7eQgs$lambda$9(r1, r3);
        return Unit.INSTANCE;
    L5:
        r3 = r2.getOriginal();
        goto L6
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: BasicText-VhcvRP8, reason: not valid java name */
    public static final /* synthetic */ void m1495BasicTextVhcvRP8(final String r26, Modifier r27, TextStyle r28, Function1 r29, int r30, boolean r31, int r32, int r33, ColorProducer r34, Composer r35, final int r36, final int r37) {
        Composer r1 = r35.startRestartGroup(-1186827822);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,color)318@15279L93:BasicText.kt#423gt5");
        if ((r37 & 1) == 0) goto L5;
        int r2 = r36 | 6;
        String r12 = r26;
    L13:
        int r3 = r37 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r27;
    L24:
        int r5 = r37 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r28;
    L35:
        int r7 = r37 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function1 r8 = r29;
    L46:
        int r9 = r37 & 16;
        if (r9 == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        int r14 = r37 & 32;
        if (r14 == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        int r16 = r37 & 64;
        if (r16 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        int r0 = r37 & 128;
        if (r0 == 0) goto L82;
        r2 = r2 | 12582912;
    L89:
        int r10 = r37 & 256;
        if (r10 == 0) goto L93;
        r2 = r2 | 100663296;
    L101:
        if ((r2 & 38347923) == 38347922) goto L103;
        boolean r11 = true;
    L105:
        if (r1.shouldExecute(r11, r2 & 1) == false) goto L139;
        if (r3 == 0) goto L108;
        Modifier r13 = (Modifier) Modifier.Companion;
    L109:
        if (r5 == 0) goto L111;
        TextStyle r15 = TextStyle.Companion.getDefault();
        int r17 = r14;
    L113:
        if (r7 == 0) goto L115;
        Function1 r18 = null;
    L116:
        if (r9 == 0) goto L118;
        int r19 = TextOverflow.Companion.getClip-gIe3tQ8();
        int r20 = r16;
    L119:
        if (r17 == 0) goto L121;
        boolean r110 = true;
    L123:
        if (r20 == 0) goto L125;
        int r111 = Integer.MAX_VALUE;
        int r21 = r0;
    L126:
        if (r21 == 0) goto L128;
        int r112 = 1;
    L129:
        if (r10 == 0) goto L131;
        ColorProducer r22 = null;
    L133:
        if (ComposerKt.isTraceInProgress() == false) goto L135;
        ComposerKt.traceEventStart(-1186827822, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:317)");
    L135:
        Composer r23 = r1;
        m1493BasicTextRWo7tUw(r12, r13, r15, r18, r19, r110, r111, r112, r22, null, r23, r2 & 268435454, 512);
        if (ComposerKt.isTraceInProgress() == false) goto L138;
        ComposerKt.traceEventEnd();
    L138:
        final Modifier r24 = r13;
        final TextStyle r25 = r15;
        final Function1 r38 = r18;
        final int r39 = r19;
        final boolean r40 = r110;
        final int r41 = r111;
        final int r42 = r112;
        final ColorProducer r43 = r22;
    L140:
        ScopeUpdateScope r113 = r23.endRestartGroup();
        if (r113 == null) goto L144;
        r113.updateScope(new BasicTextKt$$ExternalSyntheticLambda16(r26, r24, r25, r38, r39, r40, r41, r42, r43, r36, r37));
        return;
    L144:
        return;
    L131:
        r22 = r34;
        goto L133
    L128:
        r112 = r33;
        goto L129
    L125:
        r21 = r0;
        r111 = r32;
        goto L126
    L121:
        r110 = r31;
        goto L123
    L118:
        r20 = r16;
        r19 = r30;
        goto L119
    L115:
        r18 = r8;
        goto L116
    L111:
        r17 = r14;
        r15 = r6;
        goto L113
    L108:
        r13 = r4;
        goto L109
    L139:
        r23 = r1;
        r23.skipToGroupEnd();
        r39 = r30;
        r41 = r32;
        r43 = r34;
        r24 = r4;
        r25 = r6;
        r38 = r8;
        r40 = r31;
        r42 = r33;
        goto L140
    L103:
        r11 = false;
        goto L105
    L93:
        if ((r36 & 100663296) != 0) goto L101;
        if (r1.changedInstance(r34) == false) goto L97;
        int r210 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r2 = r2 | r210;
        goto L101
    L97:
        r210 = 33554432;
        goto L98
    L82:
        if ((r36 & 12582912) != 0) goto L89;
        if (r1.changed(r33) == false) goto L86;
        int r114 = 8388608;
    L87:
        r2 = r2 | r114;
        goto L89
    L86:
        r114 = 4194304;
        goto L87
    L72:
        if ((r36 & 1572864) != 0) goto L78;
        if (r1.changed(r32) == false) goto L76;
        int r115 = 1048576;
    L77:
        r2 = r2 | r115;
        goto L78
    L76:
        r115 = 524288;
        goto L77
    L61:
        if ((196608 & r36) != 0) goto L68;
        if (r1.changed(r31) == false) goto L65;
        int r116 = 131072;
    L66:
        r2 = r2 | r116;
        goto L68
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r36 & 24576) != 0) goto L57;
        if (r1.changed(r30) == false) goto L54;
        int r117 = 16384;
    L55:
        r2 = r2 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r36 & 3072) != 0) goto L45;
        r8 = r29;
        if (r1.changedInstance(r8) == false) goto L43;
        int r44 = 2048;
    L44:
        r2 = r2 | r44;
        goto L46
    L43:
        r44 = 1024;
        goto L44
    L28:
        if ((r36 & 384) != 0) goto L34;
        r6 = r28;
        if (r1.changed(r6) == false) goto L32;
        int r45 = 256;
    L33:
        r2 = r2 | r45;
        goto L35
    L32:
        r45 = 128;
        goto L33
    L17:
        if ((r36 & 48) != 0) goto L23;
        r4 = r27;
        if (r1.changed(r4) == false) goto L21;
        int r46 = 32;
    L22:
        r2 = r2 | r46;
        goto L24
    L21:
        r46 = 16;
        goto L22
    L5:
        r12 = r26;
        if ((r36 & 6) == 0) goto L8;
        r2 = r36;
        goto L13
    L8:
        if (r1.changed(r12) == false) goto L10;
        int r47 = 4;
    L11:
        r2 = r47 | r36;
        goto L13
    L10:
        r47 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: BasicText-RWo7tUw, reason: not valid java name */
    public static final /* synthetic */ void m1492BasicTextRWo7tUw(final AnnotatedString r29, Modifier r30, TextStyle r31, Function1 r32, int r33, boolean r34, int r35, int r36, Map r37, ColorProducer r38, Composer r39, final int r40, final int r41) {
        Composer r1 = r39.startRestartGroup(-1064305212);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,inlineContent,color)360@17696L195:BasicText.kt#423gt5");
        if ((r41 & 1) == 0) goto L5;
        int r2 = r40 | 6;
        AnnotatedString r13 = r29;
    L13:
        int r3 = r41 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r30;
    L24:
        int r5 = r41 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r31;
    L35:
        int r7 = r41 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function1 r8 = r32;
    L46:
        int r9 = r41 & 16;
        if (r9 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        int r10 = r33;
    L57:
        int r14 = r41 & 32;
        if (r14 == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        int r16 = r41 & 64;
        if (r16 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        int r0 = r41 & 128;
        if (r0 == 0) goto L82;
        r2 = r2 | 12582912;
    L89:
        int r11 = r41 & 256;
        if (r11 == 0) goto L93;
        r2 = r2 | 100663296;
    L100:
        int r12 = r41 & 512;
        if (r12 == 0) goto L104;
        r2 = r2 | 805306368;
    L112:
        if ((r2 & 306783379) == 306783378) goto L114;
        boolean r15 = true;
    L116:
        if (r1.shouldExecute(r15, r2 & 1) == false) goto L153;
        if (r3 == 0) goto L119;
        Modifier r17 = (Modifier) Modifier.Companion;
        int r18 = r14;
    L120:
        if (r5 == 0) goto L122;
        TextStyle r19 = TextStyle.Companion.getDefault();
    L124:
        if (r7 == 0) goto L126;
        Function1 r110 = null;
    L127:
        if (r9 == 0) goto L129;
        int r111 = TextOverflow.Companion.getClip-gIe3tQ8();
    L131:
        if (r18 == 0) goto L133;
        boolean r112 = true;
    L134:
        if (r16 == 0) goto L136;
        int r113 = Integer.MAX_VALUE;
        int r20 = r11;
    L137:
        if (r0 == 0) goto L139;
        int r21 = 1;
    L140:
        if (r20 == 0) goto L142;
        Map r22 = MapsKt.emptyMap();
    L143:
        if (r12 == 0) goto L145;
        ColorProducer r23 = null;
    L147:
        if (ComposerKt.isTraceInProgress() == false) goto L149;
        ComposerKt.traceEventStart(-1064305212, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:359)");
    L149:
        Composer r24 = r1;
        m1491BasicTextCL7eQgs(r13, r17, r19, r110, r111, r112, r113, r21, r22, r23, null, r24, r2 & 2147483646, 0, 1024);
        if (ComposerKt.isTraceInProgress() == false) goto L152;
        ComposerKt.traceEventEnd();
    L152:
        final Modifier r25 = r17;
        final TextStyle r26 = r19;
        final Function1 r27 = r110;
        final int r28 = r111;
        final boolean r42 = r112;
        final int r43 = r113;
        final int r44 = r21;
        final Map r45 = r22;
        final ColorProducer r114 = r23;
    L154:
        ScopeUpdateScope r115 = r24.endRestartGroup();
        if (r115 == null) goto L158;
        r115.updateScope(new BasicTextKt$$ExternalSyntheticLambda11(r29, r25, r26, r27, r28, r42, r43, r44, r45, r114, r40, r41));
        return;
    L158:
        return;
    L145:
        r23 = r38;
        goto L147
    L142:
        r22 = r37;
        goto L143
    L139:
        r21 = r36;
        goto L140
    L136:
        r20 = r11;
        r113 = r35;
        goto L137
    L133:
        r112 = r34;
        goto L134
    L129:
        r111 = r10;
        goto L131
    L126:
        r110 = r8;
        goto L127
    L122:
        r19 = r6;
        goto L124
    L119:
        r18 = r14;
        r17 = r4;
        goto L120
    L153:
        r24 = r1;
        r24.skipToGroupEnd();
        r43 = r35;
        r45 = r37;
        r25 = r4;
        r26 = r6;
        r27 = r8;
        r28 = r10;
        r42 = r34;
        r44 = r36;
        r114 = r38;
        goto L154
    L114:
        r15 = false;
        goto L116
    L104:
        if ((r40 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r38) == false) goto L108;
        int r210 = 536870912;
    L109:
        r2 = r2 | r210;
        goto L112
    L108:
        r210 = 268435456;
        goto L109
    L93:
        if ((r40 & 100663296) != 0) goto L100;
        if (r1.changedInstance(r37) == false) goto L97;
        int r211 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r2 = r2 | r211;
        goto L100
    L97:
        r211 = 33554432;
        goto L98
    L82:
        if ((r40 & 12582912) != 0) goto L89;
        if (r1.changed(r36) == false) goto L86;
        int r116 = 8388608;
    L87:
        r2 = r2 | r116;
        goto L89
    L86:
        r116 = 4194304;
        goto L87
    L72:
        if ((r40 & 1572864) != 0) goto L78;
        if (r1.changed(r35) == false) goto L76;
        int r117 = 1048576;
    L77:
        r2 = r2 | r117;
        goto L78
    L76:
        r117 = 524288;
        goto L77
    L61:
        if ((196608 & r40) != 0) goto L68;
        if (r1.changed(r34) == false) goto L65;
        int r118 = 131072;
    L66:
        r2 = r2 | r118;
        goto L68
    L65:
        r118 = 65536;
        goto L66
    L50:
        if ((r40 & 24576) != 0) goto L56;
        r10 = r33;
        if (r1.changed(r10) == false) goto L54;
        int r119 = 16384;
    L55:
        r2 = r2 | r119;
        goto L57
    L54:
        r119 = 8192;
        goto L55
    L39:
        if ((r40 & 3072) != 0) goto L45;
        r8 = r32;
        if (r1.changedInstance(r8) == false) goto L43;
        int r46 = 2048;
    L44:
        r2 = r2 | r46;
        goto L46
    L43:
        r46 = 1024;
        goto L44
    L28:
        if ((r40 & 384) != 0) goto L34;
        r6 = r31;
        if (r1.changed(r6) == false) goto L32;
        int r47 = 256;
    L33:
        r2 = r2 | r47;
        goto L35
    L32:
        r47 = 128;
        goto L33
    L17:
        if ((r40 & 48) != 0) goto L23;
        r4 = r30;
        if (r1.changed(r4) == false) goto L21;
        int r48 = 32;
    L22:
        r2 = r2 | r48;
        goto L24
    L21:
        r48 = 16;
        goto L22
    L5:
        r13 = r29;
        if ((r40 & 6) == 0) goto L8;
        r2 = r40;
        goto L13
    L8:
        if (r1.changed(r13) == false) goto L10;
        int r49 = 4;
    L11:
        r2 = r49 | r40;
        goto L13
    L10:
        r49 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: BasicText-BpD7jsM, reason: not valid java name */
    public static final /* synthetic */ void m1490BasicTextBpD7jsM(final String r23, Modifier r24, TextStyle r25, Function1 r26, int r27, boolean r28, int r29, Composer r30, final int r31, final int r32) {
        Composer r1 = r30.startRestartGroup(1022429478);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines)385@18278L235:BasicText.kt#423gt5");
        if ((r32 & 1) == 0) goto L5;
        int r2 = r31 | 6;
        String r9 = r23;
    L13:
        int r3 = r32 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r24;
    L24:
        int r5 = r32 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r25;
    L35:
        int r7 = r32 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L46:
        int r11 = r32 & 16;
        if (r11 == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        int r13 = r32 & 32;
        if (r13 == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        boolean r14 = r28;
    L68:
        int r15 = r32 & 64;
        if (r15 == 0) goto L72;
        r2 = r2 | 1572864;
    L79:
        if ((r2 & 599187) == 599186) goto L81;
        boolean r0 = true;
    L83:
        if (r1.shouldExecute(r0, r2 & 1) == false) goto L108;
        if (r3 == 0) goto L86;
        Modifier r10 = (Modifier) Modifier.Companion;
    L87:
        if (r5 == 0) goto L89;
        TextStyle r12 = TextStyle.Companion.getDefault();
        int r8 = r11;
    L90:
        if (r7 == 0) goto L92;
        Function1 r16 = null;
    L93:
        if (r8 == 0) goto L95;
        int r17 = TextOverflow.Companion.getClip-gIe3tQ8();
        int r18 = r13;
    L96:
        if (r18 == 0) goto L98;
        r14 = true;
    L98:
        if (r15 == 0) goto L100;
        int r19 = Integer.MAX_VALUE;
    L102:
        if (ComposerKt.isTraceInProgress() == false) goto L104;
        ComposerKt.traceEventStart(1022429478, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:384)");
    L104:
        Composer r110 = r1;
        m1493BasicTextRWo7tUw(r9, r10, r12, r16, r17, r14, r19, 1, null, null, r110, (((((((r2 & 14) | 12582912) | (r2 & 112)) | (r2 & 896)) | (r2 & 7168)) | (57344 & r2)) | (458752 & r2)) | (r2 & 3670016), 768);
        if (ComposerKt.isTraceInProgress() == false) goto L107;
        ComposerKt.traceEventEnd();
    L107:
        final Modifier r20 = r10;
        final TextStyle r21 = r12;
        final Function1 r22 = r16;
        final int r33 = r17;
        final int r34 = r19;
    L109:
        final boolean r35 = r14;
        ScopeUpdateScope r111 = r110.endRestartGroup();
        if (r111 == null) goto L113;
        r111.updateScope(new BasicTextKt$$ExternalSyntheticLambda10(r23, r20, r21, r22, r33, r35, r34, r31, r32));
        return;
    L113:
        return;
    L100:
        r19 = r29;
        goto L102
    L95:
        r18 = r13;
        r17 = r27;
        goto L96
    L92:
        r16 = r26;
        goto L93
    L89:
        r8 = r11;
        r12 = r6;
        goto L90
    L86:
        r10 = r4;
        goto L87
    L108:
        r110 = r1;
        r110.skipToGroupEnd();
        r33 = r27;
        r34 = r29;
        r20 = r4;
        r21 = r6;
        r22 = r26;
        goto L109
    L81:
        r0 = false;
        goto L83
    L72:
        if ((r31 & 1572864) != 0) goto L79;
        if (r1.changed(r29) == false) goto L76;
        int r112 = 1048576;
    L77:
        r2 = r2 | r112;
        goto L79
    L76:
        r112 = 524288;
        goto L77
    L61:
        if ((196608 & r31) != 0) goto L67;
        r14 = r28;
        if (r1.changed(r14) == false) goto L65;
        int r113 = 131072;
    L66:
        r2 = r2 | r113;
        goto L68
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r31 & 24576) != 0) goto L57;
        if (r1.changed(r27) == false) goto L54;
        int r114 = 16384;
    L55:
        r2 = r2 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r31 & 3072) != 0) goto L46;
        if (r1.changedInstance(r26) == false) goto L43;
        int r115 = 2048;
    L44:
        r2 = r2 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r31 & 384) != 0) goto L34;
        r6 = r25;
        if (r1.changed(r6) == false) goto L32;
        int r36 = 256;
    L33:
        r2 = r2 | r36;
        goto L35
    L32:
        r36 = 128;
        goto L33
    L17:
        if ((r31 & 48) != 0) goto L23;
        r4 = r24;
        if (r1.changed(r4) == false) goto L21;
        int r37 = 32;
    L22:
        r2 = r2 | r37;
        goto L24
    L21:
        r37 = 16;
        goto L22
    L5:
        r9 = r23;
        if ((r31 & 6) == 0) goto L8;
        r2 = r31;
        goto L13
    L8:
        if (r1.changed(r9) == false) goto L10;
        int r38 = 4;
    L11:
        r2 = r38 | r31;
        goto L13
    L10:
        r38 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: BasicText-4YKlhWE, reason: not valid java name */
    public static final /* synthetic */ void m1488BasicText4YKlhWE(final AnnotatedString r27, Modifier r28, TextStyle r29, Function1 r30, int r31, boolean r32, int r33, Map r34, Composer r35, final int r36, final int r37) {
        Composer r1 = r35.startRestartGroup(-648605928);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,inlineContent)409@18970L274:BasicText.kt#423gt5");
        if ((r37 & 1) == 0) goto L5;
        int r2 = r36 | 6;
        AnnotatedString r11 = r27;
    L13:
        int r3 = r37 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r28;
    L24:
        int r5 = r37 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r29;
    L35:
        int r7 = r37 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function1 r8 = r30;
    L46:
        int r12 = r37 & 16;
        if (r12 == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        int r14 = r37 & 32;
        if (r14 == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        int r16 = r37 & 64;
        if (r16 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        int r0 = r37 & 128;
        if (r0 == 0) goto L82;
        r2 = r2 | 12582912;
    L90:
        if ((r2 & 4793491) == 4793490) goto L92;
        boolean r9 = true;
    L94:
        if (r1.shouldExecute(r9, r2 & 1) == false) goto L125;
        if (r3 == 0) goto L97;
        Modifier r13 = (Modifier) Modifier.Companion;
        int r10 = r12;
    L98:
        if (r5 == 0) goto L100;
        TextStyle r15 = TextStyle.Companion.getDefault();
    L101:
        if (r7 == 0) goto L103;
        Function1 r17 = null;
        int r18 = r14;
    L104:
        if (r10 == 0) goto L106;
        int r19 = TextOverflow.Companion.getClip-gIe3tQ8();
    L108:
        if (r18 == 0) goto L110;
        boolean r110 = true;
    L111:
        if (r16 == 0) goto L113;
        int r111 = Integer.MAX_VALUE;
    L115:
        if (r0 == 0) goto L117;
        Map r112 = MapsKt.emptyMap();
    L119:
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventStart(-648605928, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:408)");
    L121:
        Composer r22 = r1;
        m1491BasicTextCL7eQgs(r11, r13, r15, r17, r19, r110, r111, 1, r112, null, null, r22, ((((((((r2 & 14) | 12582912) | (r2 & 112)) | (r2 & 896)) | (r2 & 7168)) | (57344 & r2)) | (458752 & r2)) | (3670016 & r2)) | ((r2 << 3) & 234881024), 0, 1536);
        if (ComposerKt.isTraceInProgress() == false) goto L124;
        ComposerKt.traceEventEnd();
    L124:
        final Modifier r20 = r13;
        final TextStyle r21 = r15;
        final Function1 r23 = r17;
        final int r24 = r19;
        final boolean r25 = r110;
        final int r26 = r111;
        final Map r38 = r112;
    L126:
        ScopeUpdateScope r113 = r22.endRestartGroup();
        if (r113 == null) goto L130;
        r113.updateScope(new BasicTextKt$$ExternalSyntheticLambda12(r27, r20, r21, r23, r24, r25, r26, r38, r36, r37));
        return;
    L130:
        return;
    L117:
        r112 = r34;
        goto L119
    L113:
        r111 = r33;
        goto L115
    L110:
        r110 = r32;
        goto L111
    L106:
        r19 = r31;
        goto L108
    L103:
        r18 = r14;
        r17 = r8;
        goto L104
    L100:
        r15 = r6;
        goto L101
    L97:
        r10 = r12;
        r13 = r4;
        goto L98
    L125:
        r22 = r1;
        r22.skipToGroupEnd();
        r24 = r31;
        r26 = r33;
        r20 = r4;
        r21 = r6;
        r23 = r8;
        r25 = r32;
        r38 = r34;
        goto L126
    L92:
        r9 = false;
        goto L94
    L82:
        if ((r36 & 12582912) != 0) goto L90;
        if (r1.changedInstance(r34) == false) goto L86;
        int r210 = 8388608;
    L87:
        r2 = r2 | r210;
        goto L90
    L86:
        r210 = 4194304;
        goto L87
    L72:
        if ((r36 & 1572864) != 0) goto L78;
        if (r1.changed(r33) == false) goto L76;
        int r114 = 1048576;
    L77:
        r2 = r2 | r114;
        goto L78
    L76:
        r114 = 524288;
        goto L77
    L61:
        if ((196608 & r36) != 0) goto L68;
        if (r1.changed(r32) == false) goto L65;
        int r115 = 131072;
    L66:
        r2 = r2 | r115;
        goto L68
    L65:
        r115 = 65536;
        goto L66
    L50:
        if ((r36 & 24576) != 0) goto L57;
        if (r1.changed(r31) == false) goto L54;
        int r116 = 16384;
    L55:
        r2 = r2 | r116;
        goto L57
    L54:
        r116 = 8192;
        goto L55
    L39:
        if ((r36 & 3072) != 0) goto L45;
        r8 = r30;
        if (r1.changedInstance(r8) == false) goto L43;
        int r117 = 2048;
    L44:
        r2 = r2 | r117;
        goto L46
    L43:
        r117 = 1024;
        goto L44
    L28:
        if ((r36 & 384) != 0) goto L34;
        r6 = r29;
        if (r1.changed(r6) == false) goto L32;
        int r39 = 256;
    L33:
        r2 = r2 | r39;
        goto L35
    L32:
        r39 = 128;
        goto L33
    L17:
        if ((r36 & 48) != 0) goto L23;
        r4 = r28;
        if (r1.changed(r4) == false) goto L21;
        int r40 = 32;
    L22:
        r2 = r2 | r40;
        goto L24
    L21:
        r40 = 16;
        goto L22
    L5:
        r11 = r27;
        if ((r36 & 6) == 0) goto L8;
        r2 = r36;
        goto L13
    L8:
        if (r1.changed(r11) == false) goto L10;
        int r41 = 4;
    L11:
        r2 = r41 | r36;
        goto L13
    L10:
        r41 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    /* JADX INFO: renamed from: BasicText-4YKlhWE, reason: not valid java name */
    public static final /* synthetic */ void m1489BasicText4YKlhWE(final String r25, Modifier r26, TextStyle r27, Function1 r28, int r29, boolean r30, int r31, int r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(1542716361);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines)433@19643L86:BasicText.kt#423gt5");
        if ((r35 & 1) == 0) goto L5;
        int r2 = r34 | 6;
        String r11 = r25;
    L13:
        int r3 = r35 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r26;
    L24:
        int r5 = r35 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r27;
    L35:
        int r7 = r35 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function1 r8 = r28;
    L46:
        int r12 = r35 & 16;
        if (r12 == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        int r14 = r35 & 32;
        if (r14 == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        int r16 = r35 & 64;
        if (r16 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        int r0 = r35 & 128;
        if (r0 == 0) goto L82;
        r2 = r2 | 12582912;
    L90:
        if ((r2 & 4793491) == 4793490) goto L92;
        boolean r9 = true;
    L94:
        if (r1.shouldExecute(r9, r2 & 1) == false) goto L125;
        if (r3 == 0) goto L97;
        Modifier r13 = (Modifier) Modifier.Companion;
        int r10 = r12;
    L98:
        if (r5 == 0) goto L100;
        TextStyle r15 = TextStyle.Companion.getDefault();
    L101:
        if (r7 == 0) goto L103;
        Function1 r17 = null;
        int r18 = r14;
    L104:
        if (r10 == 0) goto L106;
        int r19 = TextOverflow.Companion.getClip-gIe3tQ8();
    L108:
        if (r18 == 0) goto L110;
        boolean r110 = true;
    L111:
        if (r16 == 0) goto L113;
        int r111 = Integer.MAX_VALUE;
    L115:
        if (r0 == 0) goto L117;
        int r112 = 1;
    L119:
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventStart(1542716361, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:433)");
    L121:
        Composer r21 = r1;
        m1493BasicTextRWo7tUw(r11, r13, r15, r17, r19, r110, r111, r112, null, null, r21, r2 & 33554430, 768);
        if (ComposerKt.isTraceInProgress() == false) goto L124;
        ComposerKt.traceEventEnd();
    L124:
        final Modifier r20 = r13;
        final TextStyle r22 = r15;
        final Function1 r23 = r17;
        final int r24 = r19;
        final boolean r36 = r110;
        final int r37 = r111;
        final int r38 = r112;
    L126:
        ScopeUpdateScope r113 = r21.endRestartGroup();
        if (r113 == null) goto L130;
        r113.updateScope(new BasicTextKt$$ExternalSyntheticLambda0(r25, r20, r22, r23, r24, r36, r37, r38, r34, r35));
        return;
    L130:
        return;
    L117:
        r112 = r32;
        goto L119
    L113:
        r111 = r31;
        goto L115
    L110:
        r110 = r30;
        goto L111
    L106:
        r19 = r29;
        goto L108
    L103:
        r18 = r14;
        r17 = r8;
        goto L104
    L100:
        r15 = r6;
        goto L101
    L97:
        r10 = r12;
        r13 = r4;
        goto L98
    L125:
        r21 = r1;
        r21.skipToGroupEnd();
        r24 = r29;
        r37 = r31;
        r20 = r4;
        r22 = r6;
        r23 = r8;
        r36 = r30;
        r38 = r32;
        goto L126
    L92:
        r9 = false;
        goto L94
    L82:
        if ((r34 & 12582912) != 0) goto L90;
        if (r1.changed(r32) == false) goto L86;
        int r114 = 8388608;
    L87:
        r2 = r2 | r114;
        goto L90
    L86:
        r114 = 4194304;
        goto L87
    L72:
        if ((r34 & 1572864) != 0) goto L78;
        if (r1.changed(r31) == false) goto L76;
        int r115 = 1048576;
    L77:
        r2 = r2 | r115;
        goto L78
    L76:
        r115 = 524288;
        goto L77
    L61:
        if ((196608 & r34) != 0) goto L68;
        if (r1.changed(r30) == false) goto L65;
        int r116 = 131072;
    L66:
        r2 = r2 | r116;
        goto L68
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r34 & 24576) != 0) goto L57;
        if (r1.changed(r29) == false) goto L54;
        int r117 = 16384;
    L55:
        r2 = r2 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r34 & 3072) != 0) goto L45;
        r8 = r28;
        if (r1.changedInstance(r8) == false) goto L43;
        int r118 = 2048;
    L44:
        r2 = r2 | r118;
        goto L46
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r34 & 384) != 0) goto L34;
        r6 = r27;
        if (r1.changed(r6) == false) goto L32;
        int r39 = 256;
    L33:
        r2 = r2 | r39;
        goto L35
    L32:
        r39 = 128;
        goto L33
    L17:
        if ((r34 & 48) != 0) goto L23;
        r4 = r26;
        if (r1.changed(r4) == false) goto L21;
        int r40 = 32;
    L22:
        r2 = r2 | r40;
        goto L24
    L21:
        r40 = 16;
        goto L22
    L5:
        r11 = r25;
        if ((r34 & 6) == 0) goto L8;
        r2 = r34;
        goto L13
    L8:
        if (r1.changed(r11) == false) goto L10;
        int r41 = 4;
    L11:
        r2 = r41 | r34;
        goto L13
    L10:
        r41 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    /* JADX INFO: renamed from: BasicText-VhcvRP8, reason: not valid java name */
    public static final /* synthetic */ void m1494BasicTextVhcvRP8(final AnnotatedString r28, Modifier r29, TextStyle r30, Function1 r31, int r32, boolean r33, int r34, int r35, Map r36, Composer r37, final int r38, final int r39) {
        Composer r1 = r37.startRestartGroup(851408699);
        ComposerKt.sourceInformation(r1, "C(BasicText)N(text,modifier,style,onTextLayout,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,inlineContent)448@20200L281:BasicText.kt#423gt5");
        if ((r39 & 1) == 0) goto L5;
        int r2 = r38 | 6;
        AnnotatedString r12 = r28;
    L13:
        int r3 = r39 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r29;
    L24:
        int r5 = r39 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r6 = r30;
    L35:
        int r7 = r39 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function1 r8 = r31;
    L46:
        int r9 = r39 & 16;
        if (r9 == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        int r14 = r39 & 32;
        if (r14 == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        int r16 = r39 & 64;
        if (r16 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        int r0 = r39 & 128;
        if (r0 == 0) goto L82;
        r2 = r2 | 12582912;
    L89:
        int r10 = r39 & 256;
        if (r10 == 0) goto L93;
        r2 = r2 | 100663296;
    L101:
        if ((r2 & 38347923) == 38347922) goto L103;
        boolean r11 = true;
    L105:
        if (r1.shouldExecute(r11, r2 & 1) == false) goto L138;
        if (r3 == 0) goto L108;
        Modifier r13 = (Modifier) Modifier.Companion;
    L109:
        if (r5 == 0) goto L111;
        TextStyle r15 = TextStyle.Companion.getDefault();
        int r17 = r14;
    L112:
        if (r7 == 0) goto L114;
        Function1 r18 = null;
    L115:
        if (r9 == 0) goto L117;
        int r19 = TextOverflow.Companion.getClip-gIe3tQ8();
        int r20 = r16;
    L118:
        if (r17 == 0) goto L120;
        boolean r110 = true;
    L122:
        if (r20 == 0) goto L124;
        int r111 = Integer.MAX_VALUE;
        int r21 = r0;
    L125:
        if (r21 == 0) goto L127;
        int r112 = 1;
    L128:
        if (r10 == 0) goto L130;
        Map r22 = MapsKt.emptyMap();
    L132:
        if (ComposerKt.isTraceInProgress() == false) goto L134;
        ComposerKt.traceEventStart(851408699, r2, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:448)");
    L134:
        Composer r23 = r1;
        m1491BasicTextCL7eQgs(r12, r13, r15, r18, r19, r110, r111, r112, r22, null, null, r23, r2 & 268435454, 0, 1536);
        if (ComposerKt.isTraceInProgress() == false) goto L137;
        ComposerKt.traceEventEnd();
    L137:
        final Modifier r24 = r13;
        final TextStyle r25 = r15;
        final Function1 r26 = r18;
        final int r27 = r19;
        final boolean r40 = r110;
        final int r41 = r111;
        final int r42 = r112;
        final Map r43 = r22;
    L139:
        ScopeUpdateScope r113 = r23.endRestartGroup();
        if (r113 == null) goto L143;
        r113.updateScope(new BasicTextKt$$ExternalSyntheticLambda13(r28, r24, r25, r26, r27, r40, r41, r42, r43, r38, r39));
        return;
    L143:
        return;
    L130:
        r22 = r36;
        goto L132
    L127:
        r112 = r35;
        goto L128
    L124:
        r21 = r0;
        r111 = r34;
        goto L125
    L120:
        r110 = r33;
        goto L122
    L117:
        r20 = r16;
        r19 = r32;
        goto L118
    L114:
        r18 = r8;
        goto L115
    L111:
        r17 = r14;
        r15 = r6;
        goto L112
    L108:
        r13 = r4;
        goto L109
    L138:
        r23 = r1;
        r23.skipToGroupEnd();
        r27 = r32;
        r41 = r34;
        r43 = r36;
        r24 = r4;
        r25 = r6;
        r26 = r8;
        r40 = r33;
        r42 = r35;
        goto L139
    L103:
        r11 = false;
        goto L105
    L93:
        if ((r38 & 100663296) != 0) goto L101;
        if (r1.changedInstance(r36) == false) goto L97;
        int r210 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r2 = r2 | r210;
        goto L101
    L97:
        r210 = 33554432;
        goto L98
    L82:
        if ((r38 & 12582912) != 0) goto L89;
        if (r1.changed(r35) == false) goto L86;
        int r114 = 8388608;
    L87:
        r2 = r2 | r114;
        goto L89
    L86:
        r114 = 4194304;
        goto L87
    L72:
        if ((r38 & 1572864) != 0) goto L78;
        if (r1.changed(r34) == false) goto L76;
        int r115 = 1048576;
    L77:
        r2 = r2 | r115;
        goto L78
    L76:
        r115 = 524288;
        goto L77
    L61:
        if ((196608 & r38) != 0) goto L68;
        if (r1.changed(r33) == false) goto L65;
        int r116 = 131072;
    L66:
        r2 = r2 | r116;
        goto L68
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r38 & 24576) != 0) goto L57;
        if (r1.changed(r32) == false) goto L54;
        int r117 = 16384;
    L55:
        r2 = r2 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r38 & 3072) != 0) goto L45;
        r8 = r31;
        if (r1.changedInstance(r8) == false) goto L43;
        int r44 = 2048;
    L44:
        r2 = r2 | r44;
        goto L46
    L43:
        r44 = 1024;
        goto L44
    L28:
        if ((r38 & 384) != 0) goto L34;
        r6 = r30;
        if (r1.changed(r6) == false) goto L32;
        int r45 = 256;
    L33:
        r2 = r2 | r45;
        goto L35
    L32:
        r45 = 128;
        goto L33
    L17:
        if ((r38 & 48) != 0) goto L23;
        r4 = r29;
        if (r1.changed(r4) == false) goto L21;
        int r46 = 32;
    L22:
        r2 = r2 | r46;
        goto L24
    L21:
        r46 = 16;
        goto L22
    L5:
        r12 = r28;
        if ((r38 & 6) == 0) goto L8;
        r2 = r38;
        goto L13
    L8:
        if (r1.changed(r12) == false) goto L10;
        int r47 = 4;
    L11:
        r2 = r47 | r38;
        goto L13
    L10:
        r47 = 2;
        goto L11
    }

    private static final Saver<Long, Long> selectionIdSaver(final SelectionRegistrar r1) {
        return SaverKt.Saver(new BasicTextKt$$ExternalSyntheticLambda17(r1), new BasicTextKt$$ExternalSyntheticLambda18());
    }

    private static final Long selectionIdSaver$lambda$19(SelectionRegistrar r0, SaverScope r1, long r2) {
        if (SelectionRegistrarKt.hasSelection(r0, r2) == true) goto L5;
        return null;
    L5:
        return Long.valueOf(r2);
    }

    private static final Long selectionIdSaver$lambda$20(long r0) {
        return Long.valueOf(r0);
    }

    private static final List<Pair<Placeable, Function0<IntOffset>>> measureWithTextRangeMeasureConstraints(List<? extends Measurable> r10, Function0<Boolean> r11) {
        if (((Boolean) r11.invoke()).booleanValue() == false) goto L9;
        TextRangeLayoutMeasureScope r12 = new TextRangeLayoutMeasureScope();
        ArrayList r0 = new ArrayList(r10.size());
        int r1 = r10.size();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L8;
        Measurable r3 = r10.get(r2);
        Object r4 = r3.getParentData();
        Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
        TextRangeLayoutMeasureResult r5 = ((TextRangeLayoutModifier) r4).getMeasurePolicy().measure(r12);
        Pair r6 = new Pair(r3.measure-BRTryo0(Constraints.Companion.fitPrioritizingWidth-Zbe2FdA(r5.getWidth(), r5.getWidth(), r5.getHeight(), r5.getHeight())), r5.getPlace());
        r0.add(r6);
        r2 = r2 + 1;
        goto L5
    L8:
        return r0;
    L9:
        return null;
    }

    /* JADX INFO: renamed from: textModifier-CL7eQgs, reason: not valid java name */
    private static final Modifier m1497textModifierCL7eQgs(Modifier r17, AnnotatedString r18, TextStyle r19, Function1<? super TextLayoutResult, Unit> r20, int r21, boolean r22, int r23, int r24, FontFamily.Resolver r25, List<AnnotatedString.Range<Placeholder>> r26, Function1<? super List<Rect>, Unit> r27, SelectionController r28, ColorProducer r29, Function1<? super TextAnnotatedStringNode.TextSubstitutionValue, Unit> r30, TextAutoSize r31) {
        if (r28 != null) goto L6;
        Modifier r1 = new TextAnnotatedStringElement(r18, r19, r25, r20, r21, r22, r23, r24, r26, r27, null, r29, r31, r30, null);
        return r17.then(Modifier.Companion).then(r1);
    L6:
        Modifier r2 = new SelectableTextAnnotatedStringElement(r18, r19, r25, r20, r21, r22, r23, r24, r26, r27, r28, r29, r31, null);
        return r17.then(r28.getModifier()).then(r2);
    }

    /* JADX INFO: renamed from: LayoutWithLinksAndInlineContent-11Od_4g, reason: not valid java name */
    private static final void m1496LayoutWithLinksAndInlineContent11Od_4g(final Modifier r31, final AnnotatedString r32, final Function1<? super TextLayoutResult, Unit> r33, final boolean r34, Map<String, InlineTextContent> r35, final TextStyle r36, final int r37, final boolean r38, final int r39, final int r40, final FontFamily.Resolver r41, final SelectionController r42, final ColorProducer r43, final Function1<? super TextAnnotatedStringNode.TextSubstitutionValue, Unit> r44, final TextAutoSize r45, Composer r46, final int r47, final int r48, final int r49) {
        Composer r4 = r46.startRestartGroup(-2118572703);
        ComposerKt.sourceInformation(r4, "C(LayoutWithLinksAndInlineContent)N(modifier,text,onTextLayout,hasInlineContent,inlineContent,style,overflow:c#ui.text.style.TextOverflow,softWrap,maxLines,minLines,fontFamilyResolver,selectionController,color,onShowTranslation,autoSize)678@28236L162,694@28726L117,685@28404L1429:BasicText.kt#423gt5");
        if ((r49 & 1) == 0) goto L5;
        int r2 = r47 | 6;
        Modifier r11 = r31;
    L14:
        if ((r49 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L23:
        int r16 = 128;
        if ((r49 & 4) == 0) goto L27;
        r2 = r2 | 384;
    L33:
        int r17 = 2048;
        if ((r49 & 8) == 0) goto L37;
        r2 = r2 | 3072;
    L43:
        int r12 = r49 & 16;
        int r19 = 16384;
        if (r12 == 0) goto L47;
        r2 = r2 | 24576;
    L55:
        if ((r49 & 32) == 0) goto L57;
        r2 = r2 | 196608;
        TextStyle r13 = r36;
    L65:
        if ((r49 & 64) == 0) goto L68;
        r2 = r2 | 1572864;
    L75:
        if ((r49 & 128) == 0) goto L78;
        r2 = r2 | 12582912;
    L84:
        boolean r14 = r38;
    L86:
        if ((r49 & 256) == 0) goto L89;
        r2 = r2 | 100663296;
    L97:
        if ((r49 & 512) == 0) goto L100;
        r2 = r2 | 805306368;
    L108:
        if ((r49 & 1024) == 0) goto L111;
        int r21 = r48 | 6;
    L119:
        if ((r49 & 2048) == 0) goto L122;
        r21 = r21 | 48;
    L129:
        int r1 = r21;
        if ((r49 & 4096) == 0) goto L133;
        r1 = r1 | 384;
    L140:
        if ((r49 & 8192) == 0) goto L143;
        r1 = r1 | 3072;
    L151:
        if ((r49 & 16384) == 0) goto L154;
        r1 = r1 | 24576;
    L163:
        boolean r18 = true;
        if ((306783379 & r2) == 306783378) goto L166;
    L169:
        boolean r3 = true;
    L171:
        if (r4.shouldExecute(r3, r2 & 1) == false) goto L287;
        if (r12 == 0) goto L174;
        Map<String, InlineTextContent> r15 = MapsKt.emptyMap();
    L176:
        if (ComposerKt.isTraceInProgress() == false) goto L179;
        ComposerKt.traceEventStart(-2118572703, r2, r1, "androidx.compose.foundation.text.LayoutWithLinksAndInlineContent (BasicText.kt:646)");
    L179:
        if (TextAnnotatedStringNodeKt.hasLinks(r32) == false) goto L190;
        r4.startReplaceGroup(145661411);
        ComposerKt.sourceInformation(r4, "650@27301L38");
        ComposerKt.sourceInformationMarkerStart(r4, -133848153, "CC(remember):BasicText.kt#9igjgp");
        if ((r2 & 112) != 32) goto L183;
        boolean r5 = true;
    L184:
        Object r6 = r4.rememberedValue();
        if (r5 == false) goto L187;
    L188:
        r6 = new TextLinkScope(r32);
        r4.updateRememberedValue(r6);
    L189:
        final TextLinkScope r7 = (TextLinkScope) r6;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L192:
        if (TextAnnotatedStringNodeKt.hasLinks(r32) == false) goto L203;
        r4.startReplaceGroup(145925283);
        ComposerKt.sourceInformation(r4, "657@27566L70");
        ComposerKt.sourceInformationMarkerStart(r4, -133839641, "CC(remember):BasicText.kt#9igjgp");
        if ((r2 & 112) != 32) goto L196;
        boolean r8 = true;
    L197:
        boolean r9 = r8 | r4.changed(r7);
        Object r10 = r4.rememberedValue();
        if (r9 == false) goto L200;
    L201:
        r10 = new BasicTextKt$$ExternalSyntheticLambda2(r7, r32);
        r4.updateRememberedValue(r10);
    L202:
        Function0 r20 = (Function0) r10;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L213:
        Function0 r110 = r20;
        if (r34 == false) goto L216;
        Pair<List<AnnotatedString.Range<Placeholder>>, List<AnnotatedString.Range<Function3<String, Composer, Integer, Unit>>>> r22 = AnnotatedStringResolveInlineContentKt.resolveInlineContent(r32, r15);
    L217:
        List r23 = (List) r22.component1();
        List r24 = (List) r22.component2();
        if (r34 == false) goto L224;
        r4.startReplaceGroup(146338668);
        ComposerKt.sourceInformation(r4, "670@27983L61");
        ComposerKt.sourceInformationMarkerStart(r4, -133826306, "CC(remember):BasicText.kt#9igjgp");
        Object r0 = r4.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L222;
        Function1 r25 = null;
        r0 = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        r4.updateRememberedValue(r0);
    L223:
        final MutableState r26 = (MutableState) r0;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L225:
        if (r34 == false) goto L234;
        r4.startReplaceGroup(146519677);
        ComposerKt.sourceInformation(r4, "675@28166L44");
        ComposerKt.sourceInformationMarkerStart(r4, -133820467, "CC(remember):BasicText.kt#9igjgp");
        boolean r27 = r4.changed(r26);
        Object r28 = r4.rememberedValue();
        if (r27 == true) goto L231;
        int r29 = r2;
        if (r28 == Composer.Companion.getEmpty()) goto L232;
    L233:
        r25 = (Function1) r28;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L235:
        Function1 r111 = r25;
        int r30 = (r29 >> 3) & 14;
        final MutableState r210 = r26;
        int r50 = ((r1 << 6) & 896) | (((r29 >> 12) & 112) | r30);
        final TextLinkScope r51 = r7;
        BasicText_androidKt.BackgroundTextMeasurement(r32, r13, r41, r23, r4, r50);
        AnnotatedString r52 = (AnnotatedString) r110.invoke();
        ComposerKt.sourceInformationMarkerStart(r4, -133802474, "CC(remember):BasicText.kt#9igjgp");
        boolean r53 = r4.changedInstance(r51);
        if ((r29 & 896) == 256) goto L239;
        r18 = false;
    L239:
        boolean r54 = r53 | r18;
        Object r55 = r4.rememberedValue();
        if (r54 == false) goto L242;
    L243:
        r55 = new BasicTextKt$$ExternalSyntheticLambda5(r51, r33);
        r4.updateRememberedValue(r55);
    L244:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Map<String, InlineTextContent> r56 = r15;
        Modifier r57 = m1497textModifierCL7eQgs(r11, r52, r36, (Function1) r55, r37, r14, r39, r40, r41, r23, r111, r42, r43, r44, r45);
        if (r34 == true) goto L252;
        r4.startReplaceGroup(147770775);
        ComposerKt.sourceInformation(r4, "713@29493L55");
        ComposerKt.sourceInformationMarkerStart(r4, -133777992, "CC(remember):BasicText.kt#9igjgp");
        boolean r58 = r4.changedInstance(r51);
        Object r59 = r4.rememberedValue();
        if (r58 == false) goto L249;
    L250:
        r59 = new BasicTextKt$$ExternalSyntheticLambda6(r51);
        r4.updateRememberedValue(r59);
    L251:
        ComposerKt.sourceInformationMarkerEnd(r4);
        LinksTextMeasurePolicy r60 = new LinksTextMeasurePolicy((Function0) r59);
        r4.endReplaceGroup();
        TextMeasurePolicy r61 = r60;
    L263:
        ComposerKt.sourceInformationMarkerStart(r4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r62 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, 0));
        CompositionLocalMap r63 = r4.getCurrentCompositionLocalMap();
        Modifier r64 = ComposedModifierKt.materializeModifier(r4, r57);
        Function0 r65 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L266;
        ComposablesKt.invalidApplier();
    L266:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L269;
        r4.createNode(r65);
    L270:
        Composer r66 = Updater.constructor-impl(r4);
        Updater.set-impl(r66, r61, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r66, r63, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r67 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r66.getInserting() == false) goto L273;
    L274:
        r66.updateRememberedValue(Integer.valueOf(r62));
        r66.apply(Integer.valueOf(r62), r67);
    L275:
        Updater.set-impl(r66, r64, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -433564842, "C:BasicText.kt#423gt5");
        if (r51 != null) goto L278;
        r4.startReplaceGroup(-433557001);
        r4.endReplaceGroup();
    L280:
        if (r24 != null) goto L282;
        r4.startReplaceGroup(-433506223);
        r4.endReplaceGroup();
    L283:
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L286;
        ComposerKt.traceEventEnd();
    L286:
        final Map<String, InlineTextContent> r68 = r56;
    L288:
        ScopeUpdateScope r69 = r4.endRestartGroup();
        if (r69 == null) goto L292;
        r69.updateScope(new BasicTextKt$$ExternalSyntheticLambda9(r31, r32, r33, r34, r68, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r47, r48, r49));
        return;
    L292:
        return;
    L282:
        r4.startReplaceGroup(-433506222);
        ComposerKt.sourceInformation(r4, "*688@28511L48");
        AnnotatedStringResolveInlineContentKt.InlineChildren(r32, r24, r4, r30);
        Unit r70 = Unit.INSTANCE;
        r4.endReplaceGroup();
        Unit r71 = Unit.INSTANCE;
        goto L283
    L278:
        r4.startReplaceGroup(-291080374);
        ComposerKt.sourceInformation(r4, "687@28455L18");
        r51.LinksComposables(r4, 0);
        r4.endReplaceGroup();
        Unit r72 = Unit.INSTANCE;
        goto L280
    L273:
        if (Intrinsics.areEqual(r66.rememberedValue(), Integer.valueOf(r62)) == true) goto L275;
    L269:
        r4.useNode();
        goto L270
    L249:
        if (r59 != Composer.Companion.getEmpty()) goto L251;
    L252:
        r4.startReplaceGroup(147947537);
        ComposerKt.sourceInformation(r4, "717@29664L55,718@29754L39");
        ComposerKt.sourceInformationMarkerStart(r4, -133772520, "CC(remember):BasicText.kt#9igjgp");
        boolean r73 = r4.changedInstance(r51);
        Object r74 = r4.rememberedValue();
        if (r73 == false) goto L255;
    L256:
        r74 = new BasicTextKt$$ExternalSyntheticLambda7(r51);
        r4.updateRememberedValue(r74);
    L257:
        Function0 r75 = (Function0) r74;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -133769656, "CC(remember):BasicText.kt#9igjgp");
        boolean r76 = r4.changed(r210);
        Object r77 = r4.rememberedValue();
        if (r76 == false) goto L260;
    L261:
        r77 = new BasicTextKt$$ExternalSyntheticLambda8(r210);
        r4.updateRememberedValue(r77);
    L262:
        ComposerKt.sourceInformationMarkerEnd(r4);
        TextMeasurePolicy r78 = new TextMeasurePolicy(r75, (Function0) r77);
        r4.endReplaceGroup();
        r61 = r78;
        goto L263
    L260:
        if (r77 != Composer.Companion.getEmpty()) goto L262;
    L255:
        if (r74 != Composer.Companion.getEmpty()) goto L257;
    L242:
        if (r55 != Composer.Companion.getEmpty()) goto L244;
    L232:
        r28 = new BasicTextKt$$ExternalSyntheticLambda4(r26);
        r4.updateRememberedValue(r28);
        goto L233
    L231:
        r29 = r2;
        goto L232
    L234:
        r29 = r2;
        r4.startReplaceGroup(146591100);
        r4.endReplaceGroup();
        goto L235
    L222:
        r25 = null;
        goto L223
    L224:
        r25 = null;
        r4.startReplaceGroup(146426428);
        r4.endReplaceGroup();
        r26 = null;
        goto L225
    L216:
        r22 = new Pair(null, null);
        goto L217
    L200:
        if (r10 != Composer.Companion.getEmpty()) goto L202;
    L196:
        r8 = false;
        goto L197
    L203:
        r4.startReplaceGroup(146022561);
        ComposerKt.sourceInformation(r4, "659@27666L8");
        ComposerKt.sourceInformationMarkerStart(r4, -133836503, "CC(remember):BasicText.kt#9igjgp");
        if ((r2 & 112) != 32) goto L206;
        boolean r79 = true;
    L207:
        Object r80 = r4.rememberedValue();
        if (r79 == false) goto L210;
    L211:
        r80 = new BasicTextKt$$ExternalSyntheticLambda3(r32);
        r4.updateRememberedValue(r80);
    L212:
        r20 = (Function0) r80;
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
        goto L213
    L210:
        if (r80 != Composer.Companion.getEmpty()) goto L212;
    L206:
        r79 = false;
        goto L207
    L187:
        if (r6 != Composer.Companion.getEmpty()) goto L189;
    L183:
        r5 = false;
        goto L184
    L190:
        r4.startReplaceGroup(145727068);
        r4.endReplaceGroup();
        r7 = null;
        goto L192
    L174:
        r15 = r35;
        goto L176
    L287:
        r4.skipToGroupEnd();
        r68 = r35;
        goto L288
    L166:
        if ((r1 & 9363) != 9362) goto L169;
        r3 = false;
        goto L171
    L154:
        if ((r48 & 24576) != 0) goto L163;
        if ((32768 & r48) != 0) goto L158;
        boolean r81 = r4.changed(r45);
    L159:
        if (r81 == true) goto L162;
        r19 = 8192;
    L162:
        r1 = r1 | r19;
        goto L163
    L158:
        r81 = r4.changedInstance(r45);
        goto L159
    L143:
        if ((r48 & 3072) != 0) goto L151;
        if (r4.changedInstance(r44) == true) goto L148;
        r17 = 1024;
    L148:
        r1 = r1 | r17;
        goto L151
    L133:
        if ((r48 & 384) != 0) goto L140;
        if (r4.changedInstance(r43) == false) goto L137;
        r16 = 256;
    L137:
        r1 = r1 | r16;
        goto L140
    L122:
        if ((r48 & 48) != 0) goto L129;
        if (r4.changedInstance(r42) == false) goto L126;
        int r211 = 32;
    L127:
        r21 = r21 | r211;
        goto L129
    L126:
        r211 = 16;
        goto L127
    L111:
        if ((r48 & 6) == 0) goto L113;
        r21 = r48;
        goto L119
    L113:
        if (r4.changedInstance(r41) == false) goto L115;
        int r212 = 4;
    L116:
        r21 = r48 | r212;
        goto L119
    L115:
        r212 = 2;
        goto L116
    L100:
        if ((805306368 & r47) != 0) goto L108;
        if (r4.changed(r40) == false) goto L104;
        int r213 = 536870912;
    L105:
        r2 = r2 | r213;
        goto L108
    L104:
        r213 = 268435456;
        goto L105
    L89:
        if ((100663296 & r47) != 0) goto L97;
        if (r4.changed(r39) == false) goto L93;
        int r214 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L94:
        r2 = r2 | r214;
        goto L97
    L93:
        r214 = 33554432;
        goto L94
    L78:
        if ((12582912 & r47) != 0) goto L84;
        r14 = r38;
        if (r4.changed(r14) == false) goto L82;
        int r215 = 8388608;
    L83:
        r2 = r2 | r215;
        goto L86
    L82:
        r215 = 4194304;
        goto L83
    L68:
        if ((r47 & 1572864) != 0) goto L75;
        if (r4.changed(r37) == false) goto L72;
        int r216 = 1048576;
    L73:
        r2 = r2 | r216;
        goto L75
    L72:
        r216 = 524288;
        goto L73
    L57:
        r13 = r36;
        if ((r47 & 196608) != 0) goto L65;
        if (r4.changed(r13) == false) goto L62;
        int r217 = 131072;
    L63:
        r2 = r2 | r217;
        goto L65
    L62:
        r217 = 65536;
        goto L63
    L47:
        if ((r47 & 24576) != 0) goto L55;
        if (r4.changedInstance(r35) == false) goto L51;
        int r218 = 16384;
    L52:
        r2 = r2 | r218;
        goto L55
    L51:
        r218 = 8192;
        goto L52
    L37:
        if ((r47 & 3072) != 0) goto L43;
        if (r4.changed(r34) == false) goto L41;
        int r112 = 2048;
    L42:
        r2 = r2 | r112;
        goto L43
    L41:
        r112 = 1024;
        goto L42
    L27:
        if ((r47 & 384) != 0) goto L33;
        if (r4.changedInstance(r33) == false) goto L31;
        int r113 = 256;
    L32:
        r2 = r2 | r113;
        goto L33
    L31:
        r113 = 128;
        goto L32
    L17:
        if ((r47 & 48) != 0) goto L23;
        if (r4.changed(r32) == false) goto L21;
        int r114 = 32;
    L22:
        r2 = r2 | r114;
        goto L23
    L21:
        r114 = 16;
        goto L22
    L5:
        r11 = r31;
        if ((r47 & 6) == 0) goto L8;
        r2 = r47;
        goto L14
    L8:
        if (r4.changed(r11) == false) goto L10;
        int r82 = 4;
    L11:
        r2 = r82 | r47;
        goto L14
    L10:
        r82 = 2;
        goto L11
    }

    private static final AnnotatedString LayoutWithLinksAndInlineContent_11Od_4g$lambda$25$lambda$24(TextLinkScope r0, AnnotatedString r1) {
        if (r0 == null) goto L7;
        AnnotatedString r2 = r0.applyAnnotators$foundation_release();
        if (r2 == null) goto L7;
        return r2;
    L7:
        return r1;
    }

    private static final Unit LayoutWithLinksAndInlineContent_11Od_4g$lambda$30$lambda$29(MutableState r0, List r1) {
        if (r0 == null) goto L5;
        r0.setValue(r1);
    L5:
        return Unit.INSTANCE;
    }

    private static final Unit LayoutWithLinksAndInlineContent_11Od_4g$lambda$34$lambda$33(TextLinkScope r0, Function1 r1, TextLayoutResult r2) {
        if (r0 == null) goto L4;
        r0.setTextLayoutResult(r2);
    L4:
        if (r1 == null) goto L7;
        r1.invoke(r2);
    L7:
        return Unit.INSTANCE;
    }

    private static final boolean LayoutWithLinksAndInlineContent_11Od_4g$lambda$37$lambda$36(TextLinkScope r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        return ((Boolean) r0.getShouldMeasureLinks().invoke()).booleanValue();
    }

    private static final boolean LayoutWithLinksAndInlineContent_11Od_4g$lambda$40$lambda$39(TextLinkScope r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        return ((Boolean) r0.getShouldMeasureLinks().invoke()).booleanValue();
    }

    private static final List LayoutWithLinksAndInlineContent_11Od_4g$lambda$42$lambda$41(MutableState r0) {
        if (r0 != null) goto L4;
        return null;
    L4:
        return (List) r0.getValue();
    }

    private static final void BasicText_CL7eQgs$lambda$9(MutableState<AnnotatedString> r0, AnnotatedString r1) {
        r0.setValue(r1);
    }
}
