package androidx.compose.foundation.text.selection;

import androidx.autofill.HintConstants;
import androidx.collection.LongIntMapKt;
import androidx.collection.LongObjectMap;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongIntMap;
import androidx.collection.MutableLongObjectMap;
import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutHelperKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGesturesModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequester;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelectionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0097\u0001\u001a\u00020\u0017H\u0082@¢\u0006\u0003\u0010\u0098\u0001J\t\u0010\u0099\u0001\u001a\u00020\u0017H\u0002J\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0000¢\u0006\u0003\b\u009e\u0001J\t\u0010\u009f\u0001\u001a\u00020\u0017H\u0002J\u000f\u0010 \u0001\u001a\u00020PH\u0000¢\u0006\u0003\b¡\u0001J:\u0010¢\u0001\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\b0¤\u00010£\u00012\b\u0010¥\u0001\u001a\u00030¦\u00012\t\u0010§\u0001\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0003\b¨\u0001J\u000f\u0010©\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\bª\u0001J\u000f\u0010«\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b¬\u0001J\u000f\u0010\u00ad\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b®\u0001J\u000f\u0010¯\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b°\u0001J\u0011\u0010±\u0001\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0003\b²\u0001J\u001f\u0010³\u0001\u001a\u0012\u0012\u0004\u0012\u00020$\u0012\u0005\u0012\u00030´\u0001\u0018\u00010£\u0001H\u0000¢\u0006\u0003\bµ\u0001J\u0083\u0001\u0010¶\u0001\u001a\u00020\u00172q\b\u0004\u0010·\u0001\u001aj\u0012\u0017\u0012\u00150¦\u0001¢\u0006\u000f\b¹\u0001\u0012\n\bº\u0001\u0012\u0005\b\b(¥\u0001\u0012\u0016\u0012\u00140$¢\u0006\u000f\b¹\u0001\u0012\n\bº\u0001\u0012\u0005\b\b(»\u0001\u0012\u0016\u0012\u00140´\u0001¢\u0006\u000e\b¹\u0001\u0012\t\bº\u0001\u0012\u0004\b\b(\n\u0012\u0016\u0012\u00140\u0010¢\u0006\u000f\b¹\u0001\u0012\n\bº\u0001\u0012\u0005\b\b(¼\u0001\u0012\u0004\u0012\u00020\u00100¸\u0001H\u0080\b¢\u0006\u0003\b½\u0001J\u000f\u0010¾\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b¿\u0001J\t\u0010Ã\u0001\u001a\u00020\u0017H\u0002J\t\u0010Ä\u0001\u001a\u00020\u0017H\u0002J\t\u0010Å\u0001\u001a\u00020\u0017H\u0002J\u000b\u0010Æ\u0001\u001a\u0004\u0018\u00010GH\u0002J\u0007\u0010Ç\u0001\u001a\u00020\u0017J\u0011\u0010È\u0001\u001a\u00030É\u00012\u0007\u0010Ê\u0001\u001a\u00020\u0010J\r\u0010Ë\u0001\u001a\u00020C*\u00020CH\u0002J\u001d\u0010Ì\u0001\u001a\u00020C*\u00020C2\u000e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170Í\u0001H\u0002J$\u0010Î\u0001\u001a\u00020O2\u0007\u0010Ï\u0001\u001a\u00020P2\u0007\u0010Ð\u0001\u001a\u00020OH\u0002¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J.\u0010Ó\u0001\u001a\u00020\u00172\u0007\u0010Ô\u0001\u001a\u00020O2\u0007\u0010Ê\u0001\u001a\u00020\u00102\b\u0010Õ\u0001\u001a\u00030Ö\u0001H\u0002¢\u0006\u0006\b×\u0001\u0010Ø\u0001J8\u0010Ù\u0001\u001a\u00020\u00102\t\u0010Ú\u0001\u001a\u0004\u0018\u00010O2\u0006\u0010N\u001a\u00020O2\u0007\u0010Ê\u0001\u001a\u00020\u00102\b\u0010Õ\u0001\u001a\u00030Ö\u0001H\u0000¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J7\u0010Ù\u0001\u001a\u00020\u00102\u0007\u0010Ô\u0001\u001a\u00020O2\u0007\u0010Ý\u0001\u001a\u00020O2\u0007\u0010Ê\u0001\u001a\u00020\u00102\b\u0010Õ\u0001\u001a\u00030Ö\u0001H\u0000¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J0\u0010à\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0007\u0010Ô\u0001\u001a\u00020O2\u0007\u0010Ý\u0001\u001a\u00020O2\u0007\u0010Ê\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001c\u0010ã\u0001\u001a\u00020\u00172\b\u0010ä\u0001\u001a\u00030\u0084\u00012\u0007\u0010å\u0001\u001a\u00020\bH\u0002J\u000f\u0010æ\u0001\u001a\u00020\u0010H\u0001¢\u0006\u0003\bç\u0001J\u0018\u0010è\u0001\u001a\u00020\u00172\u0007\u0010Ô\u0001\u001a\u00020O¢\u0006\u0005\bé\u0001\u0010`R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R@\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00170\u00162\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00170\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010#\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u00020.8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R+\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b=\u0010\u0012\"\u0004\b>\u0010\u0014R\u0014\u0010A\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0012R\u0011\u0010B\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001d\u0010F\u001a\u0004\u0018\u00010G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bH\u0010IR\u0011\u0010L\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bM\u0010ER\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010\t\u001a\u0004\u0018\u00010P@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR+\u0010V\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010@\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010\\\u001a\u00020O2\u0006\u0010;\u001a\u00020O8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010@\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R+\u0010b\u001a\u00020O2\u0006\u0010;\u001a\u00020O8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\be\u0010@\u001a\u0004\bc\u0010^\"\u0004\bd\u0010`R/\u0010f\u001a\u0004\u0018\u00010O2\b\u0010;\u001a\u0004\u0018\u00010O8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010@\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR/\u0010l\u001a\u0004\u0018\u00010O2\b\u0010;\u001a\u0004\u0018\u00010O8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010@\u001a\u0004\bm\u0010h\"\u0004\bn\u0010jR/\u0010q\u001a\u0004\u0018\u00010p2\b\u0010;\u001a\u0004\u0018\u00010p8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010@\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0011\u0010w\u001a\u00020x8F¢\u0006\u0006\u001a\u0004\by\u0010zR\u0011\u0010{\u001a\u00020x8F¢\u0006\u0006\u001a\u0004\b|\u0010zR0\u0010}\u001a\u0004\u0018\u00010O2\b\u0010;\u001a\u0004\u0018\u00010O8F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010@\u001a\u0004\b~\u0010h\"\u0004\b\u007f\u0010jR\u0016\u0010\u0081\u0001\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0012R-\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u0085\u0001\u00100\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u000f\u0010\u008a\u0001\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\"\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010À\u0001\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010@@X\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010\u0012\"\u0005\bÂ\u0001\u0010\u0014¨\u0006ê\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionManager;", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "<init>", "(Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;)V", "_selection", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/selection/Selection;", "value", "selection", "getSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "setSelection", "(Landroidx/compose/foundation/text/selection/Selection;)V", "_isInTouchMode", "", "isInTouchMode", "()Z", "setInTouchMode", "(Z)V", "newOnSelectionChange", "Lkotlin/Function1;", "", "onSelectionChange", "getOnSelectionChange", "()Lkotlin/jvm/functions/Function1;", "setOnSelectionChange", "(Lkotlin/jvm/functions/Function1;)V", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setHapticFeedBack", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "onCopyHandler", "Landroidx/compose/ui/text/AnnotatedString;", "getOnCopyHandler", "setOnCopyHandler", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "setTextToolbar", "(Landroidx/compose/ui/platform/TextToolbar;)V", "toolbarRequester", "Landroidx/compose/foundation/text/contextmenu/modifier/ToolbarRequester;", "getToolbarRequester$foundation_release$annotations", "()V", "getToolbarRequester$foundation_release", "()Landroidx/compose/foundation/text/contextmenu/modifier/ToolbarRequester;", "setToolbarRequester$foundation_release", "(Landroidx/compose/foundation/text/contextmenu/modifier/ToolbarRequester;)V", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "<set-?>", "hasFocus", "getHasFocus", "setHasFocus", "hasFocus$delegate", "Landroidx/compose/runtime/MutableState;", "isDraggingInProgress", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "derivedContentRect", "Landroidx/compose/ui/geometry/Rect;", "getDerivedContentRect", "()Landroidx/compose/ui/geometry/Rect;", "derivedContentRect$delegate", "Landroidx/compose/runtime/State;", "contextMenuAreaModifier", "getContextMenuAreaModifier", "previousPosition", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "containerLayoutCoordinates", "getContainerLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setContainerLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "positionChangeState", "getPositionChangeState", "()Lkotlin/Unit;", "setPositionChangeState", "(Lkotlin/Unit;)V", "positionChangeState$delegate", "dragBeginPosition", "getDragBeginPosition-F1C5BW0$foundation_release", "()J", "setDragBeginPosition-k-4lQ0M", "(J)V", "dragBeginPosition$delegate", "dragTotalDistance", "getDragTotalDistance-F1C5BW0$foundation_release", "setDragTotalDistance-k-4lQ0M", "dragTotalDistance$delegate", "startHandlePosition", "getStartHandlePosition-_m7T9-E", "()Landroidx/compose/ui/geometry/Offset;", "setStartHandlePosition-_kEHs6E", "(Landroidx/compose/ui/geometry/Offset;)V", "startHandlePosition$delegate", "endHandlePosition", "getEndHandlePosition-_m7T9-E", "setEndHandlePosition-_kEHs6E", "endHandlePosition$delegate", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "startHandleLineHeight", "", "getStartHandleLineHeight", "()F", "endHandleLineHeight", "getEndHandleLineHeight", "currentDragPosition", "getCurrentDragPosition-_m7T9-E", "setCurrentDragPosition-_kEHs6E", "currentDragPosition$delegate", "shouldShowMagnifier", "getShouldShowMagnifier", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "getPreviousSelectionLayout$foundation_release$annotations", "getPreviousSelectionLayout$foundation_release", "()Landroidx/compose/foundation/text/selection/SelectionLayout;", "setPreviousSelectionLayout$foundation_release", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)V", "isLongPressOrClickSelection", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope$foundation_release", "()Lkotlinx/coroutines/CoroutineScope;", "setCoroutineScope$foundation_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "platformSelectionBehaviors", "Landroidx/compose/foundation/text/selection/PlatformSelectionBehaviors;", "getPlatformSelectionBehaviors$foundation_release", "()Landroidx/compose/foundation/text/selection/PlatformSelectionBehaviors;", "setPlatformSelectionBehaviors$foundation_release", "(Landroidx/compose/foundation/text/selection/PlatformSelectionBehaviors;)V", "notifyPlatformSelectionBehaviorsOnShowContextMenu", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suggestSelectionForLongPressOrDoubleClick", "getAnchorSelectable", "Landroidx/compose/foundation/text/selection/Selectable;", "anchor", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "getAnchorSelectable$foundation_release", "updateHandleOffsets", "requireContainerCoordinates", "requireContainerCoordinates$foundation_release", "selectAllInSelectable", "Lkotlin/Pair;", "Landroidx/collection/LongObjectMap;", "selectableId", "", "previousSelection", "selectAllInSelectable$foundation_release", "isEntireContainerSelected", "isEntireContainerSelected$foundation_release", "selectAll", "selectAll$foundation_release", "isTriviallyCollapsedSelection", "isTriviallyCollapsedSelection$foundation_release", "isNonEmptySelection", "isNonEmptySelection$foundation_release", "getSelectedText", "getSelectedText$foundation_release", "getContextTextAndSelection", "Landroidx/compose/ui/text/TextRange;", "getContextTextAndSelection$foundation_release", "forEachSelectableWithSelection", "block", "Lkotlin/Function4;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "text", "isLastSelectable", "forEachSelectableWithSelection$foundation_release", "copy", "copy$foundation_release", "showToolbar", "getShowToolbar$foundation_release", "setShowToolbar$foundation_release", "toolbarCopy", "updateSelectionToolbar", "updateSelectionTextToolbar", "getContentRect", "onRelease", "handleDragObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "isStartHandle", "addContextMenuComponents", "onClearSelectionRequested", "Lkotlin/Function0;", "convertToContainerCoordinates", "layoutCoordinates", "offset", "convertToContainerCoordinates-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "startSelection", "position", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "startSelection-9KIMszo", "(JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)V", "updateSelection", "newPosition", "updateSelection-qNKwrvQ$foundation_release", "(Landroidx/compose/ui/geometry/Offset;JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "previousHandlePosition", "updateSelection-jyLRC_s$foundation_release", "(JJZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "getSelectionLayout", "getSelectionLayout-Wko1d7g", "(JJZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "selectionChanged", "selectionLayout", "newSelection", "shouldPerformHaptics", "shouldPerformHaptics$foundation_release", "selectWordAtPositionIfNotAlreadySelected", "selectWordAtPositionIfNotAlreadySelected-k-4lQ0M", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectionManager {
    public static final int $stable = 8;
    private final MutableState<Boolean> _isInTouchMode;
    private final MutableState<Selection> _selection;
    private LayoutCoordinates containerLayoutCoordinates;
    private CoroutineScope coroutineScope;
    private final MutableState currentDragPosition$delegate;
    private final State derivedContentRect$delegate;
    private final MutableState dragBeginPosition$delegate;
    private final MutableState dragTotalDistance$delegate;
    private final MutableState draggingHandle$delegate;
    private final MutableState endHandlePosition$delegate;
    private FocusRequester focusRequester;
    private HapticFeedback hapticFeedBack;
    private final MutableState hasFocus$delegate;
    private boolean isLongPressOrClickSelection;
    private Function1<? super AnnotatedString, Unit> onCopyHandler;
    private Function1<? super Selection, Unit> onSelectionChange;
    private PlatformSelectionBehaviors platformSelectionBehaviors;
    private final MutableState positionChangeState$delegate;
    private Offset previousPosition;
    private SelectionLayout previousSelectionLayout;
    private final SelectionRegistrarImpl selectionRegistrar;
    private boolean showToolbar;
    private final MutableState startHandlePosition$delegate;
    private TextToolbar textToolbar;
    private ToolbarRequester toolbarRequester;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2", f = "SelectionManager.kt", i = {}, l = {436}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<TextRange> $selectionInSelectable;
        final /* synthetic */ Ref.LongRef $targetSelectableId;
        final /* synthetic */ Ref.ObjectRef<CharSequence> $textInSelectable;
        int label;
        final /* synthetic */ SelectionManager this$0;

        AnonymousClass2(SelectionManager r1, Ref.ObjectRef<CharSequence> r2, Ref.ObjectRef<TextRange> r3, Ref.LongRef r4, Continuation<? super AnonymousClass2> r5) {
            this.this$0 = r1;
            this.$textInSelectable = r2;
            this.$selectionInSelectable = r3;
            this.$targetSelectableId = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            return new AnonymousClass2(this.this$0, this.$textInSelectable, this.$selectionInSelectable, this.$targetSelectableId, r8);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r10) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r10);
        L13:
            TextRange r11 = (TextRange) r10;
        L15:
            if (r11 == null) goto L28;
            if (Intrinsics.areEqual(r11, this.$selectionInSelectable.element) == true) goto L28;
            Selectable r2 = SelectionManager.access$getSelectionRegistrar$p(this.this$0).getSelectableMap$foundation_release().get(this.$targetSelectableId.element);
            if (r2 == null) goto L28;
            if (r2.getText() != this.$textInSelectable.element) goto L28;
            TextLayoutResult r3 = r2.textLayoutResult();
            if (r3 == null) goto L25;
            Selection r4 = new Selection(new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(r3, TextRange.getStart-impl(r11.unbox-impl())), TextRange.getStart-impl(r11.unbox-impl()), this.$targetSelectableId.element), new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(r3, TextRange.getEnd-impl(r11.unbox-impl())), TextRange.getEnd-impl(r11.unbox-impl()), this.$targetSelectableId.element), false, 4, null);
            SelectionManager.access$getSelectionRegistrar$p(this.this$0).setSubselections(LongObjectMapKt.mutableLongObjectMapOf(this.$targetSelectableId.element, r4));
            this.this$0.getOnSelectionChange().invoke(r4);
            this.this$0.setPreviousSelectionLayout$foundation_release(null);
            goto L28
        L25:
            return Unit.INSTANCE;
        L28:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r10);
            PlatformSelectionBehaviors r12 = this.this$0.getPlatformSelectionBehaviors$foundation_release();
            if (r12 == null) goto L14;
            this.label = 1;
            r10 = r12.mo2048suggestSelectionForLongPressOrDoubleClickpYaCww((CharSequence) this.$textInSelectable.element, ((TextRange) this.$selectionInSelectable.element).unbox-impl(), (Continuation) this);
            if (r10 != r0) goto L13;
            return r0;
        L14:
            r11 = null;
            goto L15
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionManager$updateSelectionTextToolbar$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class C02121 extends FunctionReferenceImpl implements Function0<Unit> {
        C02121(Object r8) {
            super(0, r8, SelectionManager.class, "toolbarCopy", "toolbarCopy()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m2103invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2103invoke() {
            SelectionManager.access$toolbarCopy((SelectionManager) this.receiver);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionManager$updateSelectionTextToolbar$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class C02132 extends FunctionReferenceImpl implements Function0<Unit> {
        C02132(Object r8) {
            super(0, r8, SelectionManager.class, "selectAll", "selectAll$foundation_release()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m2104invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m2104invoke() {
            ((SelectionManager) this.receiver).selectAll$foundation_release();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$1FOzySl-2QleetY9FWdyFCr-f-s, reason: not valid java name */
    public static /* synthetic */ Rect m2077$r8$lambda$1FOzySl2QleetY9FWdyFCrfs(SelectionManager r0) {
        return derivedContentRect_delegate$lambda$6(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$7xTdWQ5-J-NX8V5pe1CYnV00P7s, reason: not valid java name */
    public static /* synthetic */ Unit m2078$r8$lambda$7xTdWQ5JNX8V5pe1CYnV00P7s(SelectionManager r0, LayoutCoordinates r1) {
        return _get_modifier_$lambda$3(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$Bvb50ctwlPMia-C-YipO9BzbbrE, reason: not valid java name */
    public static /* synthetic */ Unit m2079$r8$lambda$Bvb50ctwlPMiaCYipO9BzbbrE(SelectionManager r0, boolean r1) {
        return _get_modifier_$lambda$5(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$KbtPDYQs701zVPQYwA1sSdnNGoA(SelectionManager r0, long r1) {
        return _init_$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$NsK8R37CvwfnEw0-8hdkajPpc88, reason: not valid java name */
    public static /* synthetic */ boolean m2080$r8$lambda$NsK8R37CvwfnEw08hdkajPpc88(SelectionManager r0, boolean r1, LayoutCoordinates r2, Offset r3, Offset r4, boolean r5, SelectionAdjustment r6) {
        return _init_$lambda$13(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$Q97ZbAGKfc6LtnJEH7UWz4A6sKQ(SelectionManager r0) {
        return _get_modifier_$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Xu1E9VWH334J0zhdFerPEfRHa7U(SelectionManager r0, boolean r1, long r2) {
        return _init_$lambda$12(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$e-u1vXUS6czhWgWxU_Z32o3uyes, reason: not valid java name */
    public static /* synthetic */ Unit m2081$r8$lambda$eu1vXUS6czhWgWxU_Z32o3uyes(SelectionManager r0) {
        return _init_$lambda$14(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$ePSwCtvDxGKb9XdYMGuam2l_xQc(SelectionManager r0, boolean r1, LayoutCoordinates r2, Offset r3, SelectionAdjustment r4) {
        return _init_$lambda$11(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$kSL8Z0hAk3Hb99wi8zAQwSleTRs(SelectionManager r0, Function1 r1, Selection r2) {
        return _set_onSelectionChange_$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ Rect $r8$lambda$n_y6cMyFR06BIPIXROYVeFLEjEU(SelectionManager r0, LayoutCoordinates r1) {
        return _get_contextMenuAreaModifier_$lambda$7(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$ny1_x0k-I8MSuXXKEQRzmL6noIs, reason: not valid java name */
    public static /* synthetic */ Unit m2082$r8$lambda$ny1_x0kI8MSuXXKEQRzmL6noIs(SelectionManager r0, long r1) {
        return _init_$lambda$15(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$pIrY7Stl5gC3OL2Pp8yZowO3G8w(SelectionManager r0, FocusState r1) {
        return _get_modifier_$lambda$4(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$wOTCM9VpnAUty9kGamPxRDLx6Iw(SelectionManager r0, long r1) {
        return _init_$lambda$16(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$xOG9ZguvC1lBDLekxob3bgsgLac(SelectionManager r0, Selection r1) {
        return onSelectionChange$lambda$0(r0, r1);
    }

    static {
    }

    public static /* synthetic */ void getPreviousSelectionLayout$foundation_release$annotations() {
    }

    public static /* synthetic */ void getToolbarRequester$foundation_release$annotations() {
    }

    public SelectionManager(SelectionRegistrarImpl r5) {
        this.selectionRegistrar = r5;
        this._selection = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this._isInTouchMode = SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
        this.onSelectionChange = new SelectionManager$$ExternalSyntheticLambda10(this);
        this.toolbarRequester = new ToolbarRequesterImpl();
        this.focusRequester = new FocusRequester();
        this.hasFocus$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.derivedContentRect$delegate = SnapshotStateKt.derivedStateOf(new SelectionManager$$ExternalSyntheticLambda11(this));
        this.positionChangeState$delegate = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
        this.dragBeginPosition$delegate = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
        this.dragTotalDistance$delegate = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
        this.startHandlePosition$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.endHandlePosition$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.draggingHandle$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.currentDragPosition$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        r5.setOnPositionChangeCallback$foundation_release(new SelectionManager$$ExternalSyntheticLambda12(this));
        r5.setOnSelectionUpdateStartCallback$foundation_release(new SelectionManager$$ExternalSyntheticLambda13(this));
        r5.setOnSelectionUpdateSelectAll$foundation_release(new SelectionManager$$ExternalSyntheticLambda14(this));
        r5.setOnSelectionUpdateCallback$foundation_release(new SelectionManager$$ExternalSyntheticLambda1(this));
        r5.setOnSelectionUpdateEndCallback$foundation_release(new SelectionManager$$ExternalSyntheticLambda2(this));
        r5.setOnSelectableChangeCallback$foundation_release(new SelectionManager$$ExternalSyntheticLambda3(this));
        r5.setAfterSelectableUnsubscribe$foundation_release(new SelectionManager$$ExternalSyntheticLambda4(this));
    }

    public static final /* synthetic */ SelectionRegistrarImpl access$getSelectionRegistrar$p(SelectionManager r0) {
        return r0.selectionRegistrar;
    }

    public static final /* synthetic */ boolean access$isDraggingInProgress(SelectionManager r0) {
        return r0.isDraggingInProgress();
    }

    public static final /* synthetic */ Object access$notifyPlatformSelectionBehaviorsOnShowContextMenu(SelectionManager r0, Continuation r1) {
        return r0.notifyPlatformSelectionBehaviorsOnShowContextMenu(r1);
    }

    /* JADX INFO: renamed from: access$setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    public static final /* synthetic */ void m2083access$setCurrentDragPosition_kEHs6E(SelectionManager r0, Offset r1) {
        r0.m2088setCurrentDragPosition_kEHs6E(r1);
    }

    /* JADX INFO: renamed from: access$setDragBeginPosition-k-4lQ0M, reason: not valid java name */
    public static final /* synthetic */ void m2084access$setDragBeginPositionk4lQ0M(SelectionManager r0, long r1) {
        r0.m2089setDragBeginPositionk4lQ0M(r1);
    }

    /* JADX INFO: renamed from: access$setDragTotalDistance-k-4lQ0M, reason: not valid java name */
    public static final /* synthetic */ void m2085access$setDragTotalDistancek4lQ0M(SelectionManager r0, long r1) {
        r0.m2090setDragTotalDistancek4lQ0M(r1);
    }

    public static final /* synthetic */ void access$setDraggingHandle(SelectionManager r0, Handle r1) {
        r0.setDraggingHandle(r1);
    }

    public static final /* synthetic */ void access$toolbarCopy(SelectionManager r0) {
        r0.toolbarCopy();
    }

    public final Selection getSelection() {
        return (Selection) this._selection.getValue();
    }

    public final void setSelection(Selection r2) {
        this._selection.setValue(r2);
        if (r2 == null) goto L6;
        updateHandleOffsets();
        return;
    }

    public final boolean isInTouchMode() {
        return ((Boolean) this._isInTouchMode.getValue()).booleanValue();
    }

    public final void setInTouchMode(boolean r2) {
        if (((Boolean) this._isInTouchMode.getValue()).booleanValue() == r2) goto L6;
        this._isInTouchMode.setValue(Boolean.valueOf(r2));
        updateSelectionToolbar();
        return;
    }

    private static final Unit onSelectionChange$lambda$0(SelectionManager r0, Selection r1) {
        r0.setSelection(r1);
        return Unit.INSTANCE;
    }

    public final Function1<Selection, Unit> getOnSelectionChange() {
        return this.onSelectionChange;
    }

    public final void setOnSelectionChange(final Function1<? super Selection, Unit> r2) {
        this.onSelectionChange = new SelectionManager$$ExternalSyntheticLambda5(this, r2);
    }

    private static final Unit _set_onSelectionChange_$lambda$1(SelectionManager r0, Function1 r1, Selection r2) {
        r0.setSelection(r2);
        r1.invoke(r2);
        return Unit.INSTANCE;
    }

    public final HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public final void setHapticFeedBack(HapticFeedback r1) {
        this.hapticFeedBack = r1;
    }

    public final Function1<AnnotatedString, Unit> getOnCopyHandler() {
        return this.onCopyHandler;
    }

    public final void setOnCopyHandler(Function1<? super AnnotatedString, Unit> r1) {
        this.onCopyHandler = r1;
    }

    public final TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public final void setTextToolbar(TextToolbar r1) {
        this.textToolbar = r1;
    }

    public final ToolbarRequester getToolbarRequester$foundation_release() {
        return this.toolbarRequester;
    }

    public final void setToolbarRequester$foundation_release(ToolbarRequester r1) {
        this.toolbarRequester = r1;
    }

    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    public final void setFocusRequester(FocusRequester r1) {
        this.focusRequester = r1;
    }

    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final void setHasFocus(boolean r1) {
        this.hasFocus$delegate.setValue(Boolean.valueOf(r1));
    }

    private final boolean isDraggingInProgress() {
        if (getDraggingHandle() == null) goto L6;
        return true;
    L6:
        return false;
    }

    private static final Unit _get_modifier_$lambda$2(SelectionManager r0) {
        r0.onRelease();
        return Unit.INSTANCE;
    }

    public final Modifier getModifier() {
        Modifier r0 = KeyInputModifierKt.onKeyEvent(SelectionGesturesKt.updateSelectionTouchMode(FocusableKt.focusable$default(FocusChangedModifierKt.onFocusChanged(FocusRequesterModifierKt.focusRequester(OnGloballyPositionedModifierKt.onGloballyPositioned(onClearSelectionRequested((Modifier) Modifier.Companion, new SelectionManager$$ExternalSyntheticLambda0(this)), new SelectionManager$$ExternalSyntheticLambda6(this)), this.focusRequester), new SelectionManager$$ExternalSyntheticLambda7(this)), false, null, 3, null), new SelectionManager$$ExternalSyntheticLambda8(this)), new SelectionManager$modifier$5(this));
        if (getShouldShowMagnifier() == false) goto L5;
        Modifier r1 = SelectionManager_androidKt.selectionMagnifier(Modifier.Companion, this);
    L7:
        return addContextMenuComponents(r0.then(r1));
    L5:
        r1 = Modifier.Companion;
        goto L7
    }

    private static final Unit _get_modifier_$lambda$3(SelectionManager r0, LayoutCoordinates r1) {
        r0.setContainerLayoutCoordinates(r1);
        return Unit.INSTANCE;
    }

    private static final Unit _get_modifier_$lambda$4(SelectionManager r1, FocusState r2) {
        if (r2.getHasFocus() == false) goto L5;
    L7:
        r1.setHasFocus(r2.getHasFocus());
        return Unit.INSTANCE;
    L5:
        if (r1.getHasFocus() == false) goto L7;
        r1.onRelease();
        goto L7
    }

    private static final Unit _get_modifier_$lambda$5(SelectionManager r0, boolean r1) {
        r0.setInTouchMode(r1);
        return Unit.INSTANCE;
    }

    private static final Rect derivedContentRect_delegate$lambda$6(SelectionManager r0) {
        return r0.getContentRect();
    }

    private final Rect getDerivedContentRect() {
        return (Rect) this.derivedContentRect$delegate.getValue();
    }

    public final Modifier getContextMenuAreaModifier() {
        return TextContextMenuToolbarHandlerModifierKt.textContextMenuToolbarHandler$default(TextContextMenuGesturesModifierKt.textContextMenuGestures(Modifier.Companion, new SelectionManager$contextMenuAreaModifier$1(this, null)), this.toolbarRequester, new SelectionManager$contextMenuAreaModifier$2(this, null), null, new SelectionManager$$ExternalSyntheticLambda9(this), 4, null);
    }

    private static final Rect _get_contextMenuAreaModifier_$lambda$7(SelectionManager r1, LayoutCoordinates r2) {
        Rect r0 = r1.getDerivedContentRect();
        if (r0 != null) goto L6;
        return null;
    L6:
        LayoutCoordinates r3 = r1.containerLayoutCoordinates;
        if (r3 != null) goto L9;
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
        throw new KotlinNothingValueException();
    L9:
        return TextContextMenuToolbarHandlerModifierKt.translateRootToDestination(r0, r3, r2);
    }

    public final LayoutCoordinates getContainerLayoutCoordinates() {
        return this.containerLayoutCoordinates;
    }

    public final void setContainerLayoutCoordinates(LayoutCoordinates r3) {
        this.containerLayoutCoordinates = r3;
        if (getHasFocus() == true) goto L5;
        return;
    L5:
        if (getSelection() == null) goto L14;
        if (r3 == null) goto L8;
        Offset r4 = Offset.box-impl(LayoutCoordinatesKt.positionInWindow(r3));
    L10:
        if (Intrinsics.areEqual(this.previousPosition, r4) == true) goto L15;
        this.previousPosition = r4;
        updateHandleOffsets();
        updateSelectionToolbar();
        return;
    L15:
        return;
    L8:
        r4 = null;
        goto L10
    }

    private final Unit getPositionChangeState() {
        this.positionChangeState$delegate.getValue();
        return Unit.INSTANCE;
    }

    private final void setPositionChangeState(Unit r1) {
        this.positionChangeState$delegate.setValue(r1);
    }

    /* JADX INFO: renamed from: setDragBeginPosition-k-4lQ0M, reason: not valid java name */
    private final void m2089setDragBeginPositionk4lQ0M(long r1) {
        this.dragBeginPosition$delegate.setValue(Offset.box-impl(r1));
    }

    /* JADX INFO: renamed from: getDragBeginPosition-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m2095getDragBeginPositionF1C5BW0$foundation_release() {
        return ((Offset) this.dragBeginPosition$delegate.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: setDragTotalDistance-k-4lQ0M, reason: not valid java name */
    private final void m2090setDragTotalDistancek4lQ0M(long r1) {
        this.dragTotalDistance$delegate.setValue(Offset.box-impl(r1));
    }

    /* JADX INFO: renamed from: getDragTotalDistance-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m2096getDragTotalDistanceF1C5BW0$foundation_release() {
        return ((Offset) this.dragTotalDistance$delegate.getValue()).unbox-impl();
    }

    /* JADX INFO: renamed from: setStartHandlePosition-_kEHs6E, reason: not valid java name */
    private final void m2092setStartHandlePosition_kEHs6E(Offset r1) {
        this.startHandlePosition$delegate.setValue(r1);
    }

    /* JADX INFO: renamed from: getStartHandlePosition-_m7T9-E, reason: not valid java name */
    public final Offset m2098getStartHandlePosition_m7T9E() {
        return (Offset) this.startHandlePosition$delegate.getValue();
    }

    /* JADX INFO: renamed from: setEndHandlePosition-_kEHs6E, reason: not valid java name */
    private final void m2091setEndHandlePosition_kEHs6E(Offset r1) {
        this.endHandlePosition$delegate.setValue(r1);
    }

    /* JADX INFO: renamed from: getEndHandlePosition-_m7T9-E, reason: not valid java name */
    public final Offset m2097getEndHandlePosition_m7T9E() {
        return (Offset) this.endHandlePosition$delegate.getValue();
    }

    private final void setDraggingHandle(Handle r1) {
        this.draggingHandle$delegate.setValue(r1);
    }

    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    public final float getStartHandleLineHeight() {
        Selection r0 = getSelection();
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        Selectable r3 = getAnchorSelectable$foundation_release(r0.getStart());
        if (r3 != null) goto L9;
        return 0.0f;
    L9:
        return r3.getLineHeight(r0.getStart().getOffset());
    }

    public final float getEndHandleLineHeight() {
        Selection r0 = getSelection();
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        Selectable r3 = getAnchorSelectable$foundation_release(r0.getEnd());
        if (r3 != null) goto L9;
        return 0.0f;
    L9:
        return r3.getLineHeight(r0.getEnd().getOffset());
    }

    /* JADX INFO: renamed from: setCurrentDragPosition-_kEHs6E, reason: not valid java name */
    private final void m2088setCurrentDragPosition_kEHs6E(Offset r1) {
        this.currentDragPosition$delegate.setValue(r1);
    }

    /* JADX INFO: renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final Offset m2094getCurrentDragPosition_m7T9E() {
        return (Offset) this.currentDragPosition$delegate.getValue();
    }

    private final boolean getShouldShowMagnifier() {
        if (isDraggingInProgress() == true) goto L5;
        return false;
    L5:
        if (isInTouchMode() == true) goto L7;
        return false;
    L7:
        if (isTriviallyCollapsedSelection$foundation_release() == true) goto L13;
        return true;
    L13:
        return false;
    }

    public final SelectionLayout getPreviousSelectionLayout$foundation_release() {
        return this.previousSelectionLayout;
    }

    public final void setPreviousSelectionLayout$foundation_release(SelectionLayout r1) {
        this.previousSelectionLayout = r1;
    }

    public final CoroutineScope getCoroutineScope$foundation_release() {
        return this.coroutineScope;
    }

    public final void setCoroutineScope$foundation_release(CoroutineScope r1) {
        this.coroutineScope = r1;
    }

    public final PlatformSelectionBehaviors getPlatformSelectionBehaviors$foundation_release() {
        return this.platformSelectionBehaviors;
    }

    public final void setPlatformSelectionBehaviors$foundation_release(PlatformSelectionBehaviors r1) {
        this.platformSelectionBehaviors = r1;
    }

    private static final Unit _init_$lambda$9(SelectionManager r1, long r2) {
        if (r1.selectionRegistrar.getSubselections().containsKey(r2) == false) goto L6;
        r1.setPositionChangeState(Unit.INSTANCE);
        r1.updateHandleOffsets();
        r1.updateSelectionToolbar();
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$11(SelectionManager r6, boolean r7, LayoutCoordinates r8, Offset r9, SelectionAdjustment r10) {
        long r0 = r8.getSize-YbymL2g();
        Rect r2 = new Rect(0.0f, 0.0f, (int) (r0 >> 32), (int) (r0 & 4294967295L));
        if (SelectionManagerKt.m2106containsInclusiveUv8p0NA(r2, r9.unbox-impl()) == false) goto L5;
        long r1 = r9.unbox-impl();
    L6:
        long r11 = r6.m2086convertToContainerCoordinatesR5De75A(r8, r1);
        if ((SieveCacheKt.InvalidMapping & r11) == 9205357640488583168L) goto L10;
        r6.setInTouchMode(r7);
        r6.m2093startSelection9KIMszo(r11, false, r10);
        FocusRequester.requestFocus-3ESFkO8$default(r6.focusRequester, 0, 1, null);
        r6.setShowToolbar$foundation_release(false);
        r6.isLongPressOrClickSelection = true;
    L10:
        return Unit.INSTANCE;
    L5:
        r1 = TextLayoutStateKt.m1878coerceIn3MmeM6k(r9.unbox-impl(), r2);
        goto L6
    }

    private static final Unit _init_$lambda$12(SelectionManager r1, boolean r2, long r3) {
        Pair<Selection, LongObjectMap<Selection>> r4 = r1.selectAllInSelectable$foundation_release(r3, r1.getSelection());
        Selection r5 = (Selection) r4.component1();
        LongObjectMap<Selection> r6 = (LongObjectMap) r4.component2();
        if (Intrinsics.areEqual(r5, r1.getSelection()) == true) goto L5;
        r1.selectionRegistrar.setSubselections(r6);
        r1.onSelectionChange.invoke(r5);
    L5:
        r1.setInTouchMode(r2);
        FocusRequester.requestFocus-3ESFkO8$default(r1.focusRequester, 0, 1, null);
        r1.setShowToolbar$foundation_release(false);
        return Unit.INSTANCE;
    }

    private static final boolean _init_$lambda$13(SelectionManager r8, boolean r9, LayoutCoordinates r10, Offset r11, Offset r12, boolean r13, SelectionAdjustment r14) {
        long r0 = r8.m2086convertToContainerCoordinatesR5De75A(r10, r11.unbox-impl());
        long r4 = r8.m2086convertToContainerCoordinatesR5De75A(r10, r12.unbox-impl());
        r8.setInTouchMode(r9);
        return r8.m2101updateSelectionqNKwrvQ$foundation_release(Offset.box-impl(r0), r4, r13, r14);
    }

    private static final Unit _init_$lambda$14(SelectionManager r1) {
        r1.setShowToolbar$foundation_release(true);
        r1.setDraggingHandle(null);
        r1.m2088setCurrentDragPosition_kEHs6E(null);
        if (r1.isLongPressOrClickSelection == true) goto L5;
    L7:
        r1.isLongPressOrClickSelection = false;
        return Unit.INSTANCE;
    L5:
        if (r1.isNonEmptySelection$foundation_release() == false) goto L7;
        r1.suggestSelectionForLongPressOrDoubleClick();
        goto L7
    }

    private static final Unit _init_$lambda$15(SelectionManager r1, long r2) {
        if (r1.selectionRegistrar.getSubselections().containsKey(r2) == false) goto L6;
        r1.onRelease();
        r1.setSelection(null);
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$16(SelectionManager r4, long r5) {
        Selection r0 = r4.getSelection();
        if (r0 == null) goto L9;
        Selection.AnchorInfo r1 = r0.getStart();
        if (r1 == null) goto L9;
        if (r5 != r1.getSelectableId()) goto L9;
        r4.m2092setStartHandlePosition_kEHs6E(null);
    L9:
        Selection r2 = r4.getSelection();
        if (r2 == null) goto L17;
        Selection.AnchorInfo r3 = r2.getEnd();
        if (r3 == null) goto L17;
        if (r5 != r3.getSelectableId()) goto L17;
        r4.m2091setEndHandlePosition_kEHs6E(null);
    L17:
        if (r4.selectionRegistrar.getSubselections().containsKey(r5) == false) goto L20;
        r4.updateSelectionToolbar();
    L20:
        return Unit.INSTANCE;
    }

    private final Object notifyPlatformSelectionBehaviorsOnShowContextMenu(Continuation<? super Unit> r5) {
        Pair<AnnotatedString, TextRange> r0 = getContextTextAndSelection$foundation_release();
        if (r0 == null) goto L5;
        CharSequence r1 = (AnnotatedString) r0.component1();
        long r2 = ((TextRange) r0.component2()).unbox-impl();
        PlatformSelectionBehaviors r4 = this.platformSelectionBehaviors;
        if (r4 == null) goto L14;
        Object r6 = r4.mo2047onShowContextMenuSbBc2M(r1, r2, r5);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L12;
        return r6;
    L12:
        return Unit.INSTANCE;
    L14:
        return Unit.INSTANCE;
    L5:
        return Unit.INSTANCE;
    }

    private final void suggestSelectionForLongPressOrDoubleClick() {
        Ref.ObjectRef r2 = new Ref.ObjectRef();
        Ref.ObjectRef r3 = new Ref.ObjectRef();
        Ref.LongRef r4 = new Ref.LongRef();
        List<Selectable> r0 = access$getSelectionRegistrar$p(this).sort(requireContainerCoordinates$foundation_release());
        ListIterator<Selectable> r1 = r0.listIterator(r0.size());
    L4:
        if (r1.hasPrevious() == false) goto L10;
        Selection r5 = access$getSelectionRegistrar$p(this).getSubselections().get(r1.previous().getSelectableId());
        if (r5 == null) goto L4;
        if (r5.getStart().getOffset() == r5.getEnd().getOffset()) goto L4;
        int r6 = r1.nextIndex();
    L11:
        if (r6 == (-1)) goto L24;
        int r7 = r0.size();
        boolean r8 = false;
        int r9 = 0;
    L13:
        if (r9 >= r7) goto L24;
        Selectable r10 = r0.get(r9);
        Selection r11 = access$getSelectionRegistrar$p(this).getSubselections().get(r10.getSelectableId());
        if (r11 != null) goto L16;
        r9 = r9 + 1;
        goto L13
    L16:
        AnnotatedString r12 = r10.getText();
        long r13 = TextRangeKt.TextRange(r11.getStart().getOffset(), r11.getEnd().getOffset());
        if (r9 < r6) goto L19;
        r8 = true;
    L19:
        long r14 = r10.getSelectableId();
        if (r8 == false) goto L24;
        r2.element = r12;
        r3.element = TextRange.box-impl(r13);
        r4.element = r14;
    L24:
        if (r2.element != null) goto L26;
        return;
    L26:
        if (r3.element != null) goto L28;
        return;
    L28:
        if (r4.element != 0) goto L30;
        return;
    L30:
        if (((CharSequence) r2.element).length() <= 0) goto L46;
        CoroutineScope r15 = this.coroutineScope;
        if (r15 == null) goto L47;
        BuildersKt.launch$default(r15, null, null, new AnonymousClass2(this, r2, r3, r4, null), 3, null);
        return;
    L47:
        return;
    L46:
        return;
    L10:
        r6 = -1;
        goto L11
    }

    public final Selectable getAnchorSelectable$foundation_release(Selection.AnchorInfo r3) {
        return this.selectionRegistrar.getSelectableMap$foundation_release().get(r3.getSelectableId());
    }

    private final void updateHandleOffsets() {
        Selection r1 = getSelection();
        LayoutCoordinates r2 = this.containerLayoutCoordinates;
        Offset r3 = null;
        if (r1 == null) goto L7;
        Selection.AnchorInfo r4 = r1.getStart();
        if (r4 == null) goto L7;
        Selectable r5 = getAnchorSelectable$foundation_release(r4);
    L8:
        if (r1 == null) goto L12;
        Selection.AnchorInfo r6 = r1.getEnd();
        if (r6 == null) goto L12;
        Selectable r7 = getAnchorSelectable$foundation_release(r6);
    L13:
        if (r5 == null) goto L15;
        LayoutCoordinates r8 = r5.getLayoutCoordinates();
    L16:
        if (r7 == null) goto L18;
        LayoutCoordinates r9 = r7.getLayoutCoordinates();
    L19:
        if (r1 == null) goto L49;
        if (r2 == null) goto L49;
        if (r2.isAttached() == false) goto L49;
        if (r8 != null) goto L26;
        if (r9 == null) goto L49;
    L26:
        Rect r10 = SelectionManagerKt.visibleBounds(r2);
        if (r8 == null) goto L36;
        long r13 = r5.mo2041getHandlePositiondBAh8RU(r1, true);
        if ((r13 & SieveCacheKt.InvalidMapping) == 9205357640488583168L) goto L36;
        Offset r11 = Offset.box-impl(r2.localPositionOf-R5De75A(r8, r13));
        long r14 = r11.unbox-impl();
        if (getDraggingHandle() != Handle.SelectionStart) goto L34;
    L37:
        m2092setStartHandlePosition_kEHs6E(r11);
        if (r9 == null) goto L47;
        long r12 = r7.mo2041getHandlePositiondBAh8RU(r1, false);
        if ((SieveCacheKt.InvalidMapping & r12) == 9205357640488583168L) goto L47;
        Offset r15 = Offset.box-impl(r2.localPositionOf-R5De75A(r9, r12));
        long r16 = r15.unbox-impl();
        if (getDraggingHandle() != Handle.SelectionEnd) goto L45;
    L46:
        r3 = r15;
        goto L47
    L45:
        if (SelectionManagerKt.m2106containsInclusiveUv8p0NA(r10, r16) == true) goto L46;
    L47:
        m2091setEndHandlePosition_kEHs6E(r3);
        return;
    L34:
        if (SelectionManagerKt.m2106containsInclusiveUv8p0NA(r10, r14) == true) goto L37;
    L36:
        r11 = null;
    L49:
        m2092setStartHandlePosition_kEHs6E(null);
        m2091setEndHandlePosition_kEHs6E(null);
        return;
    L18:
        r9 = null;
        goto L19
    L15:
        r8 = null;
    L12:
        r7 = null;
    L7:
        r5 = null;
        goto L8
    }

    public final LayoutCoordinates requireContainerCoordinates$foundation_release() {
        LayoutCoordinates r1 = this.containerLayoutCoordinates;
        if (r1 != null) goto L5;
        InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("null coordinates");
        throw new KotlinNothingValueException();
    L5:
        if (r1.isAttached() == true) goto L7;
        InlineClassHelperKt.throwIllegalArgumentException("unattached coordinates");
    L7:
        return r1;
    }

    public final Pair<Selection, LongObjectMap<Selection>> selectAllInSelectable$foundation_release(long r11, Selection r13) {
        MutableLongObjectMap r0 = LongObjectMapKt.mutableLongObjectMapOf();
        List<Selectable> r1 = this.selectionRegistrar.sort(requireContainerCoordinates$foundation_release());
        int r2 = r1.size();
        int r4 = 0;
        Selection r5 = null;
    L3:
        if (r4 >= r2) goto L12;
        Selectable r6 = r1.get(r4);
        if (r6.getSelectableId() != r11) goto L7;
        Selection r7 = r6.getSelectAllSelection();
    L8:
        if (r7 == null) goto L10;
        r0.set(r6.getSelectableId(), r7);
    L10:
        r5 = SelectionManagerKt.merge(r5, r7);
        r4 = r4 + 1;
        goto L3
    L7:
        r7 = null;
        goto L8
    L12:
        if (isInTouchMode() == false) goto L19;
        if (Intrinsics.areEqual(r5, r13) == true) goto L19;
        HapticFeedback r10 = this.hapticFeedBack;
        if (r10 == null) goto L19;
        r10.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getTextHandleMove-5zf0vsI());
    L19:
        return new Pair(r5, r0);
    }

    public final boolean isEntireContainerSelected$foundation_release() {
        List<Selectable> r0 = this.selectionRegistrar.sort(requireContainerCoordinates$foundation_release());
        if (r0.isEmpty() == false) goto L5;
        return true;
    L5:
        int r1 = r0.size();
        int r4 = 0;
    L6:
        if (r4 >= r1) goto L17;
        Selectable r5 = r0.get(r4);
        CharSequence r6 = r5.getText();
        if (r6.length() == 0) goto L15;
        Selection r7 = this.selectionRegistrar.getSubselections().get(r5.getSelectableId());
        if (r7 == null) goto L16;
        if (Math.abs(r7.getStart().getOffset() - r7.getEnd().getOffset()) == r6.length()) goto L15;
    L16:
        return false;
    L15:
        r4 = r4 + 1;
        goto L6
    L17:
        return true;
    }

    public final void selectAll$foundation_release() {
        List<Selectable> r0 = this.selectionRegistrar.sort(requireContainerCoordinates$foundation_release());
        if (r0.isEmpty() == true) goto L25;
        MutableLongObjectMap r1 = LongObjectMapKt.mutableLongObjectMapOf();
        int r2 = r0.size();
        int r5 = 0;
        Selection r6 = null;
        Selection r7 = null;
    L6:
        if (r5 >= r2) goto L15;
        Selectable r8 = r0.get(r5);
        Selection r9 = r8.getSelectAllSelection();
        if (r9 == null) goto L13;
        if (r6 != null) goto L12;
        r6 = r9;
    L12:
        r1.put(r8.getSelectableId(), r9);
        r7 = r9;
    L13:
        r5 = r5 + 1;
        goto L6
    L15:
        if (r1.isEmpty() == false) goto L17;
        return;
    L17:
        if (r6 == r7) goto L20;
        Intrinsics.checkNotNull(r6);
        Selection.AnchorInfo r3 = r6.getStart();
        Intrinsics.checkNotNull(r7);
        r6 = new Selection(r3, r7.getEnd(), false);
    L20:
        this.selectionRegistrar.setSubselections(r1);
        this.onSelectionChange.invoke(r6);
        this.previousSelectionLayout = null;
        return;
    }

    public final boolean isTriviallyCollapsedSelection$foundation_release() {
        Selection r1 = getSelection();
        if (r1 != null) goto L7;
        return true;
    L7:
        return Intrinsics.areEqual(r1.getStart(), r1.getEnd());
    }

    public final boolean isNonEmptySelection$foundation_release() {
        Selection r0 = getSelection();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (Intrinsics.areEqual(r0.getStart(), r0.getEnd()) == false) goto L9;
        return false;
    L9:
        if (r0.getStart().getSelectableId() != r0.getEnd().getSelectableId()) goto L11;
        return true;
    L11:
        List<Selectable> r1 = this.selectionRegistrar.sort(requireContainerCoordinates$foundation_release());
        int r3 = r1.size();
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L19;
        Selection r5 = this.selectionRegistrar.getSubselections().get(r1.get(r4).getSelectableId());
        if (r5 == null) goto L18;
        if (r5.getStart().getOffset() == r5.getEnd().getOffset()) goto L18;
        return true;
    L18:
        r4 = r4 + 1;
        goto L12
    L19:
        return false;
    }

    public final AnnotatedString getSelectedText$foundation_release() {
        if (getSelection() != null) goto L5;
    L31:
        return null;
    L5:
        if (this.selectionRegistrar.getSubselections().isEmpty() == true) goto L31;
        AnnotatedString.Builder r0 = new AnnotatedString.Builder(0, 1, null);
        List<Selectable> r1 = access$getSelectionRegistrar$p(this).sort(requireContainerCoordinates$foundation_release());
        ListIterator<Selectable> r4 = r1.listIterator(r1.size());
    L9:
        if (r4.hasPrevious() == false) goto L15;
        Selection r5 = access$getSelectionRegistrar$p(this).getSubselections().get(r4.previous().getSelectableId());
        if (r5 == null) goto L9;
        if (r5.getStart().getOffset() == r5.getEnd().getOffset()) goto L9;
        int r6 = r4.nextIndex();
    L16:
        if (r6 == (-1)) goto L30;
        int r7 = r1.size();
        int r8 = 0;
    L18:
        if (r8 >= r7) goto L30;
        Selectable r9 = r1.get(r8);
        Selection r10 = access$getSelectionRegistrar$p(this).getSubselections().get(r9.getSelectableId());
        if (r10 == null) goto L28;
        AnnotatedString r11 = r9.getText();
        long r12 = TextRangeKt.TextRange(r10.getStart().getOffset(), r10.getEnd().getOffset());
        if (r8 < r6) goto L24;
        boolean r13 = true;
    L25:
        r9.getSelectableId();
        r0.append(r11, TextRange.getMin-impl(r12), TextRange.getMax-impl(r12));
        if (r13 == true) goto L28;
        r0.append('\n');
        goto L28
    L24:
        r13 = false;
    L28:
        r8 = r8 + 1;
    L30:
        return r0.toAnnotatedString();
    L15:
        r6 = -1;
        goto L16
    }

    public final Pair<AnnotatedString, TextRange> getContextTextAndSelection$foundation_release() {
        Pair<AnnotatedString, TextRange> r1 = null;
        if (getSelection() == null) goto L43;
        if (this.selectionRegistrar.getSelectables$foundation_release().isEmpty() == true) goto L43;
        AnnotatedString.Builder r2 = new AnnotatedString.Builder(0, 1, null);
        List<Selectable> r5 = access$getSelectionRegistrar$p(this).sort(requireContainerCoordinates$foundation_release());
        ListIterator<Selectable> r6 = r5.listIterator(r5.size());
    L9:
        if (r6.hasPrevious() == false) goto L15;
        Selection r7 = access$getSelectionRegistrar$p(this).getSubselections().get(r6.previous().getSelectableId());
        if (r7 == null) goto L9;
        if (r7.getStart().getOffset() == r7.getEnd().getOffset()) goto L9;
        int r8 = r6.nextIndex();
    L16:
        if (r8 == (-1)) goto L34;
        int r9 = r5.size();
        int r10 = 0;
        int r11 = -1;
        int r12 = -1;
    L18:
        if (r10 >= r9) goto L35;
        Selectable r13 = r5.get(r10);
        Selection r14 = access$getSelectionRegistrar$p(this).getSubselections().get(r13.getSelectableId());
        if (r14 == null) goto L32;
        AnnotatedString r15 = r13.getText();
        long r16 = TextRangeKt.TextRange(r14.getStart().getOffset(), r14.getEnd().getOffset());
        if (r10 < r8) goto L24;
        boolean r17 = true;
    L25:
        r13.getSelectableId();
        if (r11 != (-1)) goto L28;
        r11 = TextRange.getMin-impl(r16);
        r2.append(r15, 0, TextRange.getMin-impl(r16));
    L28:
        Pair<AnnotatedString, TextRange> r18 = r1;
        r2.append(r15, TextRange.getMin-impl(r16), TextRange.getMax-impl(r16));
        if (r17 == true) goto L31;
        r2.append('\n');
    L33:
        r10 = r10 + 1;
        r1 = r18;
        goto L18
    L31:
        r12 = r2.getLength();
        r2.append(r15, TextRange.getMax-impl(r16), r15.length());
        goto L33
    L24:
        r17 = false;
        goto L25
    L32:
        r18 = r1;
    L35:
        Pair<AnnotatedString, TextRange> r19 = r1;
        AnnotatedString r0 = r2.toAnnotatedString();
        if (r11 == (-1)) goto L41;
        if (r12 == (-1)) goto L41;
        return new Pair(r0, TextRange.box-impl(TextRangeKt.TextRange(r11, r12)));
    L41:
        return r19;
    L34:
        r11 = -1;
        r12 = -1;
        goto L35
    L15:
        r8 = -1;
    L43:
        return null;
    }

    public final void forEachSelectableWithSelection$foundation_release(Function4<? super Long, ? super AnnotatedString, ? super TextRange, ? super Boolean, Boolean> r13) {
        List<Selectable> r0 = access$getSelectionRegistrar$p(this).sort(requireContainerCoordinates$foundation_release());
        ListIterator<Selectable> r1 = r0.listIterator(r0.size());
    L4:
        if (r1.hasPrevious() == false) goto L10;
        Selection r2 = access$getSelectionRegistrar$p(this).getSubselections().get(r1.previous().getSelectableId());
        if (r2 == null) goto L4;
        if (r2.getStart().getOffset() == r2.getEnd().getOffset()) goto L4;
        int r3 = r1.nextIndex();
    L11:
        if (r3 == (-1)) goto L25;
        int r4 = r0.size();
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L37;
        Selectable r6 = r0.get(r5);
        Selection r7 = access$getSelectionRegistrar$p(this).getSubselections().get(r6.getSelectableId());
        if (r7 == null) goto L24;
        AnnotatedString r8 = r6.getText();
        long r9 = TextRangeKt.TextRange(r7.getStart().getOffset(), r7.getEnd().getOffset());
        if (r5 < r3) goto L20;
        boolean r10 = true;
    L22:
        if (((Boolean) r13.invoke(Long.valueOf(r6.getSelectableId()), r8, TextRange.box-impl(r9), Boolean.valueOf(r10))).booleanValue() == true) goto L24;
        return;
    L20:
        r10 = false;
    L24:
        r5 = r5 + 1;
        goto L14
    L37:
        return;
    L25:
        return;
    L10:
        r3 = -1;
        goto L11
    }

    public final void copy$foundation_release() {
        AnnotatedString r0 = getSelectedText$foundation_release();
        if (r0 != null) goto L5;
        return;
    L5:
        if (((CharSequence) r0).length() > 0) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L14;
        Function1<? super AnnotatedString, Unit> r2 = this.onCopyHandler;
        if (r2 == null) goto L15;
        r2.invoke(r0);
        return;
    L15:
        return;
    }

    public final boolean getShowToolbar$foundation_release() {
        return this.showToolbar;
    }

    public final void setShowToolbar$foundation_release(boolean r1) {
        this.showToolbar = r1;
        updateSelectionToolbar();
    }

    private final void toolbarCopy() {
        copy$foundation_release();
        onRelease();
    }

    private final void updateSelectionToolbar() {
        if (getHasFocus() == true) goto L6;
        return;
    L6:
        if (ComposeFoundationFlags.isNewContextMenuEnabled == true) goto L8;
        updateSelectionTextToolbar();
        return;
    L8:
        if (this.showToolbar == true) goto L10;
    L16:
        this.toolbarRequester.hide();
        return;
    L10:
        if (isInTouchMode() == false) goto L16;
        if (getDerivedContentRect() != null) goto L14;
        return;
    L14:
        this.toolbarRequester.show();
    }

    private final void updateSelectionTextToolbar() {
        TextToolbar r0 = this.textToolbar;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.showToolbar == false) goto L23;
        if (isInTouchMode() == false) goto L23;
        Rect r1 = getContentRect();
        if (r1 == null) goto L28;
        KFunction r3 = null;
        if (isNonEmptySelection$foundation_release() == false) goto L15;
        KFunction r2 = new C02121(this);
    L16:
        Function0 r4 = (Function0) r2;
        if (isEntireContainerSelected$foundation_release() == true) goto L20;
        r3 = new C02132(this);
    L20:
        TextToolbar.showMenu$default(r0, r1, r4, null, null, (Function0) r3, null, 12, null);
        return;
    L15:
        r2 = null;
        goto L16
    L28:
        return;
    L23:
        if (r0.getStatus() != TextToolbarStatus.Shown) goto L26;
        r0.hide();
        return;
    }

    private final Rect getContentRect() {
        getPositionChangeState();
        if (getSelection() != null) goto L5;
        return null;
    L5:
        LayoutCoordinates r0 = this.containerLayoutCoordinates;
        if (r0 != null) goto L9;
        return null;
    L9:
        if (r0.isAttached() == true) goto L11;
        return null;
    L11:
        List<Selectable> r2 = this.selectionRegistrar.sort(requireContainerCoordinates$foundation_release());
        ArrayList r3 = new ArrayList(r2.size());
        int r4 = r2.size();
        int r5 = 0;
    L12:
        if (r5 >= r4) goto L20;
        Selectable r6 = r2.get(r5);
        Selection r7 = this.selectionRegistrar.getSubselections().get(r6.getSelectableId());
        if (r7 == null) goto L16;
        Pair r8 = TuplesKt.to(r6, r7);
    L17:
        if (r8 == null) goto L19;
        r3.add(r8);
    L19:
        r5 = r5 + 1;
        goto L12
    L16:
        r8 = null;
        goto L17
    L20:
        List r10 = SelectionManagerKt.access$firstAndLast(r3);
        if (r10.isEmpty() == false) goto L23;
        return null;
    L23:
        Rect r11 = SelectionManagerKt.getSelectedRegionRect(r10, r0);
        if (Intrinsics.areEqual(r11, SelectionManagerKt.access$getInvertedInfiniteRect$p()) == false) goto L26;
        return null;
    L26:
        Rect r12 = SelectionManagerKt.visibleBounds(r0).intersect(r11);
        if ((r12.getRight() - r12.getLeft()) >= 0.0f) goto L29;
    L33:
        return null;
    L29:
        if ((r12.getBottom() - r12.getTop()) < 0.0f) goto L33;
        Rect r9 = r12.translate-k-4lQ0M(LayoutCoordinatesKt.positionInRoot(r0));
        return Rect.copy$default(r9, 0.0f, 0.0f, 0.0f, r9.getBottom() + (SelectionHandlesKt.getHandleHeight() * 4), 7, null);
    }

    public final void onRelease() {
        this.selectionRegistrar.setSubselections(LongObjectMapKt.emptyLongObjectMap());
        setShowToolbar$foundation_release(false);
        if (getSelection() == null) goto L10;
        this.onSelectionChange.invoke(null);
        if (isInTouchMode() == false) goto L11;
        HapticFeedback r2 = this.hapticFeedBack;
        if (r2 == null) goto L12;
        r2.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getTextHandleMove-5zf0vsI());
        return;
    L12:
        return;
    L11:
        return;
    }

    public final TextDragObserver handleDragObserver(final boolean r2) {
        return new AnonymousClass1(r2, this);
    }

    private final Modifier addContextMenuComponents(Modifier r2) {
        if (ComposeFoundationFlags.isNewContextMenuEnabled == true) goto L5;
        return r2;
    L5:
        return SelectionManager_androidKt.addSelectionContainerTextContextMenuComponents(r2, this);
    }

    private final Modifier onClearSelectionRequested(Modifier r3, final Function0<Unit> r4) {
        return SuspendingPointerInputFilterKt.pointerInput(r3, Unit.INSTANCE, new C02111(this, r4));
    }

    /* JADX INFO: renamed from: convertToContainerCoordinates-R5De75A, reason: not valid java name */
    private final long m2086convertToContainerCoordinatesR5De75A(LayoutCoordinates r2, long r3) {
        LayoutCoordinates r0 = this.containerLayoutCoordinates;
        if (r0 == null) goto L10;
        if (r0.isAttached() == false) goto L10;
        return requireContainerCoordinates$foundation_release().localPositionOf-R5De75A(r2, r3);
    L10:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }

    /* JADX INFO: renamed from: startSelection-9KIMszo, reason: not valid java name */
    private final void m2093startSelection9KIMszo(long r9, boolean r11, SelectionAdjustment r12) {
        this.previousSelectionLayout = null;
        m2100updateSelectionjyLRC_s$foundation_release(r9, Offset.Companion.getUnspecified-F1C5BW0(), r11, r12);
    }

    /* JADX INFO: renamed from: updateSelection-qNKwrvQ$foundation_release, reason: not valid java name */
    public final boolean m2101updateSelectionqNKwrvQ$foundation_release(Offset r8, long r9, boolean r11, SelectionAdjustment r12) {
        if (r8 != null) goto L6;
        return false;
    L6:
        return m2100updateSelectionjyLRC_s$foundation_release(r8.unbox-impl(), r9, r11, r12);
    }

    /* JADX INFO: renamed from: updateSelection-jyLRC_s$foundation_release, reason: not valid java name */
    public final boolean m2100updateSelectionjyLRC_s$foundation_release(long r2, long r4, boolean r6, SelectionAdjustment r7) {
        if (r6 == false) goto L4;
        Handle r0 = Handle.SelectionStart;
    L5:
        setDraggingHandle(r0);
        m2088setCurrentDragPosition_kEHs6E(Offset.box-impl(r2));
        SelectionLayout r3 = m2087getSelectionLayoutWko1d7g(r2, r4, r6);
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.shouldRecomputeSelection(this.previousSelectionLayout) == true) goto L11;
        return false;
    L11:
        Selection r5 = r7.adjust(r3);
        if (Intrinsics.areEqual(r5, getSelection()) == true) goto L14;
        selectionChanged(r3, r5);
        this.isLongPressOrClickSelection = false;
    L14:
        this.previousSelectionLayout = r3;
        return true;
    L4:
        r0 = Handle.SelectionEnd;
        goto L5
    }

    /* JADX INFO: renamed from: getSelectionLayout-Wko1d7g, reason: not valid java name */
    private final SelectionLayout m2087getSelectionLayoutWko1d7g(long r14, long r16, boolean r18) {
        LayoutCoordinates r5 = requireContainerCoordinates$foundation_release();
        List<Selectable> r10 = this.selectionRegistrar.sort(r5);
        final MutableLongIntMap r0 = LongIntMapKt.mutableLongIntMapOf();
        List<Selectable> r11 = r10;
        int r1 = r11.size();
        int r12 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.set(r10.get(r2).getSelectableId(), r2);
        r2 = r2 + 1;
        goto L3
    L5:
        Comparator r8 = new SelectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1(r0);
        if ((r16 & SieveCacheKt.InvalidMapping) != 9205357640488583168L) goto L8;
        Selection r13 = null;
    L9:
        SelectionLayoutBuilder r3 = new SelectionLayoutBuilder(r14, r16, r5, r18, r13, r8, null);
        int r15 = r11.size();
    L10:
        if (r12 >= r15) goto L13;
        r10.get(r12).appendSelectableInfoToBuilder(r3);
        r12 = r12 + 1;
        goto L10
    L13:
        return r3.build();
    L8:
        r13 = getSelection();
        goto L9
    }

    private final void selectionChanged(SelectionLayout r3, Selection r4) {
        if (shouldPerformHaptics$foundation_release() == false) goto L7;
        HapticFeedback r0 = this.hapticFeedBack;
        if (r0 == null) goto L7;
        r0.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getTextHandleMove-5zf0vsI());
    L7:
        this.selectionRegistrar.setSubselections(r3.createSubSelections(r4));
        this.onSelectionChange.invoke(r4);
    }

    public final boolean shouldPerformHaptics$foundation_release() {
        if (isInTouchMode() == false) goto L11;
        List<Selectable> r4 = this.selectionRegistrar.getSelectables$foundation_release();
        int r0 = r4.size();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L11;
        if (r4.get(r2).getText().length() > 0) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return true;
    L11:
        return false;
    }

    /* JADX INFO: renamed from: selectWordAtPositionIfNotAlreadySelected-k-4lQ0M, reason: not valid java name */
    public final void m2099selectWordAtPositionIfNotAlreadySelectedk4lQ0M(long r12) {
        LayoutCoordinates r0 = this.containerLayoutCoordinates;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.isAttached() == true) goto L8;
        return;
    L8:
        List<Selectable> r1 = this.selectionRegistrar.getSelectables$foundation_release();
        int r2 = r1.size();
        int r4 = 0;
    L9:
        if (r4 >= r2) goto L23;
        Selectable r5 = r1.get(r4);
        Selection r6 = this.selectionRegistrar.getSubselections().get(r5.getSelectableId());
        if (r6 != null) goto L13;
    L12:
        boolean r7 = false;
    L20:
        if (r7 == true) goto L21;
        r4 = r4 + 1;
        goto L9
    L21:
        return;
    L13:
        LayoutCoordinates r8 = r5.getLayoutCoordinates();
        if (r8 == null) goto L12;
        long r9 = r8.localPositionOf-R5De75A(r0, r12);
        TextLayoutResult r10 = r5.textLayoutResult();
        if (r10 == null) goto L12;
        r7 = TextLayoutHelperKt.m1641isPositionInsideSelectionuaM50fQ(r10, r9, TextRange.box-impl(r6.m2057toTextRanged9O1mEE()));
        goto L20
    L23:
        m2093startSelection9KIMszo(r12, true, SelectionAdjustment.Companion.getWord());
    }
}
