package z2;

import android.view.View;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.p3;
import androidx.compose.ui.platform.q2;
import androidx.compose.ui.platform.v2;
import androidx.compose.ui.platform.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u0000 Ò\u00012\u00020\u0001:\u0004Ó\u0001Ô\u0001J5\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\"Jc\u0010/\u001a\u00020.28\u0010*\u001a4\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010(¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\b0#2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b3\u0010\u000eJ\u0017\u00104\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b4\u0010\u000eJ\u001f\u00107\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b9\u00108J\u001b\u0010=\u001a\u00020\b2\n\u0010<\u001a\u00060:j\u0002`;H'¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020\b2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0+H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH&¢\u0006\u0004\bB\u00102J\u0017\u0010D\u001a\u00020\b2\u0006\u0010?\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ9\u0010L\u001a\u00020H2'\u0010K\u001a#\b\u0001\u0012\u0004\u0012\u00020F\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G\u0012\u0006\u0012\u0004\u0018\u00010I0#¢\u0006\u0002\bJH¦@¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8&X¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010o\u001a\u00020l8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0014\u0010s\u001a\u00020p8&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u0004\u0018\u00010|8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u001a\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010£\u0001\u001a\u00030 \u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001f\u0010¨\u0001\u001a\u00030¤\u00018&X§\u0004¢\u0006\u000f\u0012\u0005\b§\u0001\u00102\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R)\u0010µ\u0001\u001a\u00020\u00042\u0007\u0010±\u0001\u001a\u00020\u00048&@gX¦\u000e¢\u0006\u000f\u001a\u0006\b²\u0001\u0010³\u0001\"\u0005\b´\u0001\u0010\u001cR\u0018\u0010¹\u0001\u001a\u00030¶\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010½\u0001\u001a\u00030º\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0018\u0010É\u0001\u001a\u00030Æ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0018\u0010Í\u0001\u001a\u00030Ê\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u001a\u0010Ñ\u0001\u001a\u0005\u0018\u00010Î\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006Õ\u0001À\u0006\u0001"}, d2 = {"Lz2/r1;", "Lt2/p0;", "Lz2/j0;", "layoutNode", "", "affectsLookahead", "forceRequest", "scheduleMeasureAndLayout", "", "G", "(Lz2/j0;ZZZ)V", "L", "(Lz2/j0;ZZ)V", "y", "(Lz2/j0;)V", "node", "I", "f", "A", "Lh2/e;", "localPosition", "v", "(J)J", "positionInWindow", "o", "s", "sendPointerUpdate", "c", "(Z)V", "Lx3/b;", "constraints", "i", "(Lz2/j0;J)V", "r", "(Lz2/j0;Z)V", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/c0;", "Lkotlin/ParameterName;", "name", "canvas", "Lk2/c;", "parentLayer", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "explicitLayer", "Lz2/q1;", "h", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lk2/c;)Lz2/q1;", "J", "()V", "e", "D", "", "oldSemanticsId", "C", "(Lz2/j0;I)V", "m", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "view", "d", "(Landroid/view/View;)V", "listener", "H", "(Lkotlin/jvm/functions/Function0;)V", "t", "Lz2/r1$b;", "F", "(Lz2/r1$b;)V", "Landroidx/compose/ui/platform/q2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "session", "B", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameRate", "E", "(F)V", "delta", "z", "(J)V", "getRoot", "()Lz2/j0;", "root", "Lz2/l0;", "getSharedDrawScope", "()Lz2/l0;", "sharedDrawScope", "Lo2/a;", "getHapticFeedBack", "()Lo2/a;", "hapticFeedBack", "Lp2/b;", "getInputModeManager", "()Lp2/b;", "inputModeManager", "Landroidx/compose/ui/platform/e1;", "getClipboardManager", "()Landroidx/compose/ui/platform/e1;", "clipboardManager", "Landroidx/compose/ui/platform/d1;", "getClipboard", "()Landroidx/compose/ui/platform/d1;", "clipboard", "Landroidx/compose/ui/platform/h;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/h;", "accessibilityManager", "Landroidx/compose/ui/graphics/v0;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/v0;", "graphicsContext", "Landroidx/compose/ui/platform/z2;", "getTextToolbar", "()Landroidx/compose/ui/platform/z2;", "textToolbar", "Lc2/o;", "getAutofillTree", "()Lc2/o;", "autofillTree", "Lc2/h;", "getAutofill", "()Lc2/h;", "autofill", "Lc2/m;", "getAutofillManager", "()Lc2/m;", "autofillManager", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "Lo3/v0;", "getTextInputService", "()Lo3/v0;", "textInputService", "Landroidx/compose/ui/platform/v2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/v2;", "softwareKeyboardController", "Lt2/x;", "getPointerIconService", "()Lt2/x;", "pointerIconService", "Lg3/y;", "getSemanticsOwner", "()Lg3/y;", "semanticsOwner", "Lg2/l;", "getFocusOwner", "()Lg2/l;", "focusOwner", "Landroidx/compose/ui/platform/p3;", "getWindowInfo", "()Landroidx/compose/ui/platform/p3;", "windowInfo", "Lh3/b;", "getRectManager", "()Lh3/b;", "rectManager", "Ln3/l$b;", "getFontLoader", "()Ln3/l$b;", "getFontLoader$annotations", "fontLoader", "Ln3/m$b;", "getFontFamilyResolver", "()Ln3/m$b;", "fontFamilyResolver", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "value", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "showLayoutBounds", "Landroidx/compose/ui/platform/j3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/j3;", "viewConfiguration", "Lz2/t1;", "getSnapshotObserver", "()Lz2/t1;", "snapshotObserver", "Ly2/f;", "getModifierLocalManager", "()Ly2/f;", "modifierLocalManager", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/ui/layout/v$a;", "getPlacementScope", "()Landroidx/compose/ui/layout/v$a;", "placementScope", "Le2/c;", "getDragAndDropManager", "()Le2/c;", "dragAndDropManager", "Lz2/p1;", "getOutOfFrameExecutor", "()Lz2/p1;", "outOfFrameExecutor", "l0", "a", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface r1 extends t2.p0 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f23446a;

    /* JADX INFO: renamed from: z2.r1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lz2/r1$a;", "", "<init>", "()V", "", "b", "Z", "a", "()Z", "setEnableExtraAssertions", "(Z)V", "enableExtraAssertions", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f23446a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static boolean enableExtraAssertions;

        private Companion() {
        }

        public final boolean a() {
            return enableExtraAssertions;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lz2/r1$b;", "", "", "q", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void q();
    }

    static /* synthetic */ void K(r1 r1Var, j0 j0Var, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        r1Var.r(j0Var, z5);
    }

    static /* synthetic */ q1 l(r1 r1Var, Function2 function2, Function0 function0, k2.c cVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i6 & 4) != 0) {
            cVar = null;
        }
        return r1Var.h(function2, function0, cVar);
    }

    static /* synthetic */ void p(r1 r1Var, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        r1Var.c(z5);
    }

    static /* synthetic */ void q(r1 r1Var, j0 j0Var, boolean z5, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        r1Var.L(j0Var, z5, z6);
    }

    static /* synthetic */ void w(r1 r1Var, j0 j0Var, boolean z5, boolean z6, boolean z7, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        if ((i6 & 8) != 0) {
            z7 = true;
        }
        r1Var.G(j0Var, z5, z6, z7);
    }

    void A(@NotNull j0 node);

    @Nullable
    Object B(@NotNull Function2<? super q2, ? super Continuation<?>, ? extends Object> function2, @NotNull Continuation<?> continuation);

    default void C(@NotNull j0 layoutNode, int oldSemanticsId) {
    }

    void D(@NotNull j0 layoutNode);

    default void E(float frameRate) {
    }

    void F(@NotNull b listener);

    void G(@NotNull j0 layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout);

    void H(@NotNull Function0<Unit> listener);

    void I(@NotNull j0 node);

    void J();

    void L(@NotNull j0 layoutNode, boolean affectsLookahead, boolean forceRequest);

    void c(boolean sendPointerUpdate);

    void d(@NotNull View view);

    void e(@NotNull j0 layoutNode);

    void f(@NotNull j0 node);

    @NotNull
    androidx.compose.ui.platform.h getAccessibilityManager();

    @Nullable
    c2.h getAutofill();

    @Nullable
    c2.m getAutofillManager();

    @NotNull
    c2.o getAutofillTree();

    @NotNull
    androidx.compose.ui.platform.d1 getClipboard();

    @NotNull
    androidx.compose.ui.platform.e1 getClipboardManager();

    @NotNull
    CoroutineContext getCoroutineContext();

    @NotNull
    x3.d getDensity();

    @NotNull
    e2.c getDragAndDropManager();

    @NotNull
    g2.l getFocusOwner();

    @NotNull
    n3.m.b getFontFamilyResolver();

    @NotNull
    n3.l.b getFontLoader();

    @NotNull
    androidx.compose.ui.graphics.v0 getGraphicsContext();

    @NotNull
    o2.a getHapticFeedBack();

    @NotNull
    p2.b getInputModeManager();

    @NotNull
    x3.t getLayoutDirection();

    @NotNull
    y2.f getModifierLocalManager();

    @Nullable
    default p1 getOutOfFrameExecutor() {
        return null;
    }

    @NotNull
    default androidx.compose.ui.layout.v.a getPlacementScope() {
        return androidx.compose.ui.layout.w.b(this);
    }

    @NotNull
    t2.x getPointerIconService();

    @NotNull
    h3.b getRectManager();

    @NotNull
    j0 getRoot();

    @NotNull
    p002g3.y getSemanticsOwner();

    @NotNull
    l0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    @NotNull
    t1 getSnapshotObserver();

    @NotNull
    v2 getSoftwareKeyboardController();

    @NotNull
    o3.v0 getTextInputService();

    @NotNull
    z2 getTextToolbar();

    @NotNull
    j3 getViewConfiguration();

    @NotNull
    p3 getWindowInfo();

    @NotNull
    q1 h(@NotNull Function2<? super androidx.compose.ui.graphics.c0, ? super k2.c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer, @Nullable k2.c explicitLayer);

    void i(@NotNull j0 layoutNode, long constraints);

    default void m(@NotNull j0 layoutNode, int oldSemanticsId) {
    }

    long o(long positionInWindow);

    void r(@NotNull j0 layoutNode, boolean affectsLookahead);

    void s(@NotNull j0 node);

    void setShowLayoutBounds(boolean z5);

    void t();

    long v(long localPosition);

    void y(@NotNull j0 layoutNode);

    default void z(long delta) {
    }
}
