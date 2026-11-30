package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.content.MediaType;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTargetModifierNode;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.ClipMetadata;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldDragAndDropNode.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÒ\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000326\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102%\b\u0002\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010H\u0000¨\u0006\u001c"}, d2 = {"textFieldDragAndDropNode", "Landroidx/compose/ui/draganddrop/DragAndDropTargetModifierNode;", "hintMediaTypes", "Lkotlin/Function0;", "", "Landroidx/compose/foundation/content/MediaType;", "onDrop", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/ClipEntry;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "clipEntry", "Landroidx/compose/ui/platform/ClipMetadata;", "clipMetadata", "", "dragAndDropRequestPermission", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "", "onStarted", "event", "onEntered", "onMoved", "Landroidx/compose/ui/geometry/Offset;", "position", "onChanged", "onExited", "onEnded", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldDragAndDropNode_androidKt {
    /* JADX INFO: renamed from: $r8$lambda$Lqr-2hgMOsXgZ7Dy6KSm_XU9yj8, reason: not valid java name */
    public static /* synthetic */ boolean m1856$r8$lambda$Lqr2hgMOsXgZ7Dy6KSm_XU9yj8(Function0 r0, DragAndDropEvent r1) {
        return textFieldDragAndDropNode$lambda$1(r0, r1);
    }

    public static /* synthetic */ DragAndDropTargetModifierNode textFieldDragAndDropNode$default(Function0 r1, Function2 r2, Function1 r3, Function1 r4, Function1 r5, Function1 r6, Function1 r7, Function1 r8, Function1 r9, int r10, Object r11) {
        if ((r10 & 8) == 0) goto L6;
        r4 = null;
    L6:
        if ((r10 & 16) == 0) goto L9;
        r5 = null;
    L9:
        if ((r10 & 32) == 0) goto L12;
        r6 = null;
    L12:
        if ((r10 & 64) == 0) goto L15;
        r7 = null;
    L15:
        if ((r10 & 128) == 0) goto L18;
        r8 = null;
    L18:
        if ((r10 & 256) == 0) goto L21;
        r9 = null;
    L21:
        return textFieldDragAndDropNode(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static final DragAndDropTargetModifierNode textFieldDragAndDropNode(final Function0<? extends Set<MediaType>> r2, final Function2<? super ClipEntry, ? super ClipMetadata, Boolean> r3, final Function1<? super DragAndDropEvent, Unit> r4, final Function1<? super DragAndDropEvent, Unit> r5, final Function1<? super DragAndDropEvent, Unit> r6, final Function1<? super Offset, Unit> r7, final Function1<? super DragAndDropEvent, Unit> r8, final Function1<? super DragAndDropEvent, Unit> r9, final Function1<? super DragAndDropEvent, Unit> r10) {
        return DragAndDropNodeKt.DragAndDropTargetModifierNode(new TextFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0(r2), new AnonymousClass2(r4, r3, r5, r6, r7, r9, r8, r10));
    }

    private static final boolean textFieldDragAndDropNode$lambda$1(Function0 r3, DragAndDropEvent r4) {
        ClipDescription r5 = DragAndDrop_androidKt.toAndroidDragEvent(r4).getClipDescription();
        Iterable r6 = (Iterable) r3.invoke();
        if ((r6 instanceof Collection) == true) goto L5;
    L7:
        Iterator r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L16;
        MediaType r0 = (MediaType) r7.next();
        if (Intrinsics.areEqual(r0, MediaType.Companion.getAll()) == true) goto L14;
        if (r5.hasMimeType(r0.getRepresentation()) == false) goto L9;
        return true;
    L14:
        return true;
    L16:
        return false;
    L5:
        if (((Collection) r6).isEmpty() == false) goto L7;
        return false;
    }
}
