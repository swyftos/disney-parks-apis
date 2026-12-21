package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ComposeFoundationFlags.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003R\u001c\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\b\u0010\u0006\u0012\u0004\b\t\u0010\u0003R\u001c\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/ComposeFoundationFlags;", "", "<init>", "()V", "", "NewNestedFlingPropagationEnabled", "Z", "getNewNestedFlingPropagationEnabled$annotations", "DragGesturePickUpEnabled", "getDragGesturePickUpEnabled$annotations", "isDetectTapGesturesImmediateCoroutineDispatchEnabled", "isDetectTapGesturesImmediateCoroutineDispatchEnabled$annotations", "foundation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ComposeFoundationFlags {
    public static final ComposeFoundationFlags INSTANCE = new ComposeFoundationFlags();

    @JvmField
    public static boolean NewNestedFlingPropagationEnabled = true;

    @JvmField
    public static boolean DragGesturePickUpEnabled = true;

    @JvmField
    public static boolean isDetectTapGesturesImmediateCoroutineDispatchEnabled = true;
    public static final int $stable = 8;

    private ComposeFoundationFlags() {
    }
}
