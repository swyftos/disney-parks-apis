package androidx.compose.foundation;

import android.view.View;
import androidx.collection.SieveCacheKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u008f\u0001\u0010S\u001a\u00020\u000e2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00122\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\bT\u0010UJ\b\u0010V\u001a\u00020\u000eH\u0016J\b\u0010W\u001a\u00020\u000eH\u0016J\b\u0010X\u001a\u00020\u000eH\u0016J\b\u0010Y\u001a\u00020\u000eH\u0002J\b\u0010Z\u001a\u00020\u000eH\u0002J\b\u0010[\u001a\u00020\u000eH\u0002J\f\u0010\\\u001a\u00020\u000e*\u00020]H\u0016J\u0010\u0010^\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020BH\u0016J\f\u0010`\u001a\u00020\u000e*\u00020aH\u0016R+\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR-\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R\u001c\u0010\u0016\u001a\u00020\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010C\u001a\u0004\u0018\u00010B2\b\u0010A\u001a\u0004\u0018\u00010B8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010J\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010-R\u0010\u0010N\u001a\u00020\tX\u0082\u000e¢\u0006\u0004\n\u0002\u00100R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "sourceCenter", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "magnifierCenter", "onSizeChanged", "Landroidx/compose/ui/unit/DpSize;", "", "zoom", "", "useTextDefault", "", "size", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "platformMagnifierFactory", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getSourceCenter", "()Lkotlin/jvm/functions/Function1;", "setSourceCenter", "(Lkotlin/jvm/functions/Function1;)V", "getMagnifierCenter", "setMagnifierCenter", "getOnSizeChanged", "setOnSizeChanged", "getZoom", "()F", "setZoom", "(F)V", "getUseTextDefault", "()Z", "setUseTextDefault", "(Z)V", "getSize-MYxV2XQ", "()J", "setSize-EaSLcWc", "(J)V", "J", "getCornerRadius-D9Ej5fM", "setCornerRadius-0680j_4", "F", "getElevation-D9Ej5fM", "setElevation-0680j_4", "getClippingEnabled", "setClippingEnabled", "getPlatformMagnifierFactory", "()Landroidx/compose/foundation/PlatformMagnifierFactory;", "setPlatformMagnifierFactory", "(Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "view", "Landroid/view/View;", "density", "magnifier", "Landroidx/compose/foundation/PlatformMagnifier;", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layoutCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "anchorPositionInRootState", "Landroidx/compose/runtime/State;", "anchorPositionInRoot", "getAnchorPositionInRoot-F1C5BW0", "sourceCenterInRoot", "previousSize", "Landroidx/compose/ui/unit/IntSize;", "drawSignalChannel", "Lkotlinx/coroutines/channels/Channel;", "update", "update-5F03MCQ", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "onAttach", "onDetach", "onObservedReadsChanged", "recreateMagnifier", "updateMagnifier", "updateSizeIfNecessary", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "onGloballyPositioned", "coordinates", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MagnifierNode extends Modifier.Node implements GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {
    public static final int $stable = 8;
    private State<Offset> anchorPositionInRootState;
    private boolean clippingEnabled;
    private float cornerRadius;
    private Density density;
    private Channel<Unit> drawSignalChannel;
    private float elevation;
    private final MutableState layoutCoordinates$delegate;
    private PlatformMagnifier magnifier;
    private Function1<? super Density, Offset> magnifierCenter;
    private Function1<? super DpSize, Unit> onSizeChanged;
    private PlatformMagnifierFactory platformMagnifierFactory;
    private IntSize previousSize;
    private long size;
    private Function1<? super Density, Offset> sourceCenter;
    private long sourceCenterInRoot;
    private boolean useTextDefault;
    private View view;
    private float zoom;

    /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: Magnifier.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", i = {}, l = {382, 386}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MagnifierNode this$0;

        public static /* synthetic */ Unit $r8$lambda$_jZ0_67BBSUCaA8IpbikHcj8QBc(long r0) {
            return invokeSuspend$lambda$0(r0);
        }

        AnonymousClass1(MagnifierNode r1, Continuation<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
            return new AnonymousClass1(this.this$0, r2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003c -> B:11:0x0022). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004c -> B:21:0x004f). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r5) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            ResultKt.throwOnFailure(r5);
        L21:
            PlatformMagnifier r6 = MagnifierNode.access$getMagnifier$p(this.this$0);
            if (r6 != null) goto L23;
        L11:
            Channel r7 = MagnifierNode.access$getDrawSignalChannel$p(this.this$0);
            if (r7 == null) goto L17;
            this.label = 1;
            if (r7.receive((Continuation) this) != r0) goto L17;
        L20:
            return r0;
        L17:
            if (MagnifierNode.access$getMagnifier$p(this.this$0) == null) goto L11;
            this.label = 2;
            if (MonotonicFrameClockKt.withFrameMillis(new MagnifierNode$onAttach$1$$ExternalSyntheticLambda0(), (Continuation) this) != r0) goto L21;
        L23:
            r6.updateContent();
            goto L11
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            ResultKt.throwOnFailure(r5);
            goto L17
        L10:
            ResultKt.throwOnFailure(r5);
            goto L11
        }

        private static final Unit invokeSuspend$lambda$0(long r0) {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-omi9oRadRNLpNavr9D8ctPC66g, reason: not valid java name */
    public static /* synthetic */ Unit m430$r8$lambda$omi9oRadRNLpNavr9D8ctPC66g(MagnifierNode r0) {
        return onObservedReadsChanged$lambda$1(r0);
    }

    public static /* synthetic */ Offset $r8$lambda$MfbMF52ZouTQMe3j4isX6Xyvxws(MagnifierNode r0) {
        return applySemantics$lambda$8(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$_GYZLKefGXM-5T7uDywDG7fUzvY, reason: not valid java name */
    public static /* synthetic */ Offset m431$r8$lambda$_GYZLKefGXM5T7uDywDG7fUzvY(MagnifierNode r0) {
        return getAnchorPositionInRoot_F1C5BW0$lambda$0(r0);
    }

    static {
    }

    public /* synthetic */ MagnifierNode(Function1 r1, Function1 r2, Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, PlatformMagnifierFactory r11, DefaultConstructorMarker r12) {
        this(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11);
    }

    public static final /* synthetic */ Channel access$getDrawSignalChannel$p(MagnifierNode r0) {
        return r0.drawSignalChannel;
    }

    public static final /* synthetic */ PlatformMagnifier access$getMagnifier$p(MagnifierNode r0) {
        return r0.magnifier;
    }

    public final Function1<Density, Offset> getSourceCenter() {
        return this.sourceCenter;
    }

    public final void setSourceCenter(Function1<? super Density, Offset> r1) {
        this.sourceCenter = r1;
    }

    public final Function1<Density, Offset> getMagnifierCenter() {
        return this.magnifierCenter;
    }

    public final void setMagnifierCenter(Function1<? super Density, Offset> r1) {
        this.magnifierCenter = r1;
    }

    public final Function1<DpSize, Unit> getOnSizeChanged() {
        return this.onSizeChanged;
    }

    public final void setOnSizeChanged(Function1<? super DpSize, Unit> r1) {
        this.onSizeChanged = r1;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public final void setZoom(float r1) {
        this.zoom = r1;
    }

    public final boolean getUseTextDefault() {
        return this.useTextDefault;
    }

    public final void setUseTextDefault(boolean r1) {
        this.useTextDefault = r1;
    }

    public /* synthetic */ MagnifierNode(Function1 r2, Function1 r3, Function1 r4, float r5, boolean r6, long r7, float r9, float r10, boolean r11, PlatformMagnifierFactory r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r13 & 8) == 0) goto L12;
        r5 = Float.NaN;
    L12:
        if ((r13 & 16) == 0) goto L15;
        r6 = false;
    L15:
        if ((r13 & 32) == 0) goto L18;
        r7 = DpSize.Companion.getUnspecified-MYxV2XQ();
    L18:
        if ((r13 & 64) == 0) goto L21;
        r9 = Dp.Companion.getUnspecified-D9Ej5fM();
    L21:
        if ((r13 & 128) == 0) goto L24;
        r10 = Dp.Companion.getUnspecified-D9Ej5fM();
    L24:
        if ((r13 & 256) == 0) goto L27;
        r11 = true;
    L27:
        if ((r13 & 512) == 0) goto L29;
        r12 = PlatformMagnifierFactory.Companion.getForCurrentPlatform();
    L29:
        this(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, null);
    }

    /* JADX INFO: renamed from: getSize-MYxV2XQ, reason: not valid java name */
    public final long m435getSizeMYxV2XQ() {
        return this.size;
    }

    /* JADX INFO: renamed from: setSize-EaSLcWc, reason: not valid java name */
    public final void m438setSizeEaSLcWc(long r1) {
        this.size = r1;
    }

    /* JADX INFO: renamed from: getCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m433getCornerRadiusD9Ej5fM() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: setCornerRadius-0680j_4, reason: not valid java name */
    public final void m436setCornerRadius0680j_4(float r1) {
        this.cornerRadius = r1;
    }

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m434getElevationD9Ej5fM() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: setElevation-0680j_4, reason: not valid java name */
    public final void m437setElevation0680j_4(float r1) {
        this.elevation = r1;
    }

    public final boolean getClippingEnabled() {
        return this.clippingEnabled;
    }

    public final void setClippingEnabled(boolean r1) {
        this.clippingEnabled = r1;
    }

    public final PlatformMagnifierFactory getPlatformMagnifierFactory() {
        return this.platformMagnifierFactory;
    }

    public final void setPlatformMagnifierFactory(PlatformMagnifierFactory r1) {
        this.platformMagnifierFactory = r1;
    }

    private MagnifierNode(Function1<? super Density, Offset> r1, Function1<? super Density, Offset> r2, Function1<? super DpSize, Unit> r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, PlatformMagnifierFactory r11) {
        this.sourceCenter = r1;
        this.magnifierCenter = r2;
        this.onSizeChanged = r3;
        this.zoom = r4;
        this.useTextDefault = r5;
        this.size = r6;
        this.cornerRadius = r8;
        this.elevation = r9;
        this.clippingEnabled = r10;
        this.platformMagnifierFactory = r11;
        this.layoutCoordinates$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
        this.sourceCenterInRoot = Offset.Companion.getUnspecified-F1C5BW0();
    }

    private final LayoutCoordinates getLayoutCoordinates() {
        return (LayoutCoordinates) this.layoutCoordinates$delegate.getValue();
    }

    private final void setLayoutCoordinates(LayoutCoordinates r1) {
        this.layoutCoordinates$delegate.setValue(r1);
    }

    /* JADX INFO: renamed from: getAnchorPositionInRoot-F1C5BW0, reason: not valid java name */
    private final long m432getAnchorPositionInRootF1C5BW0() {
        if (this.anchorPositionInRootState != null) goto L5;
        this.anchorPositionInRootState = SnapshotStateKt.derivedStateOf(new MagnifierNode$$ExternalSyntheticLambda2(this));
    L5:
        State<Offset> r2 = this.anchorPositionInRootState;
        if (r2 == null) goto L10;
        return ((Offset) r2.getValue()).unbox-impl();
    L10:
        return Offset.Companion.getUnspecified-F1C5BW0();
    }

    private static final Offset getAnchorPositionInRoot_F1C5BW0$lambda$0(MagnifierNode r2) {
        LayoutCoordinates r3 = r2.getLayoutCoordinates();
        if (r3 == null) goto L5;
        long r0 = LayoutCoordinatesKt.positionInRoot(r3);
    L7:
        return Offset.box-impl(r0);
    L5:
        r0 = Offset.Companion.getUnspecified-F1C5BW0();
        goto L7
    }

    /* JADX INFO: renamed from: update-5F03MCQ, reason: not valid java name */
    public final void m439update5F03MCQ(Function1<? super Density, Offset> r21, Function1<? super Density, Offset> r22, float r23, boolean r24, long r25, float r27, float r28, boolean r29, Function1<? super DpSize, Unit> r30, PlatformMagnifierFactory r31) {
        float r9 = this.zoom;
        long r10 = this.size;
        float r12 = this.cornerRadius;
        boolean r13 = this.useTextDefault;
        float r14 = this.elevation;
        boolean r15 = this.clippingEnabled;
        PlatformMagnifierFactory r16 = this.platformMagnifierFactory;
        View r17 = this.view;
        Density r18 = this.density;
        this.sourceCenter = r21;
        this.magnifierCenter = r22;
        this.zoom = r23;
        this.useTextDefault = r24;
        this.size = r25;
        this.cornerRadius = r27;
        this.elevation = r28;
        this.clippingEnabled = r29;
        this.onSizeChanged = r30;
        this.platformMagnifierFactory = r31;
        DelegatableNode r19 = (DelegatableNode) this;
        View r110 = DelegatableNode_androidKt.requireView(r19);
        Density r111 = DelegatableNodeKt.requireDensity(r19);
        if (this.magnifier != null) goto L5;
    L24:
        updateMagnifier();
        return;
    L5:
        if (Magnifier_androidKt.equalsIncludingNaN(r23, r9) == true) goto L9;
        if (r31.getCanUpdateZoom() == true) goto L9;
    L23:
        recreateMagnifier();
    L9:
        if (DpSize.equals-impl0(r25, r10) == false) goto L23;
        if (Dp.equals-impl0(r27, r12) == false) goto L23;
        if (Dp.equals-impl0(r28, r14) == false) goto L23;
        if (r24 != r13) goto L23;
        if (r29 != r15) goto L23;
        if (Intrinsics.areEqual(r31, r16) == false) goto L23;
        if (Intrinsics.areEqual(r110, r17) == false) goto L23;
        if (Intrinsics.areEqual(r111, r18) == true) goto L24;
        goto L23
    }

    public void onAttach() {
        onObservedReadsChanged();
        this.drawSignalChannel = ChannelKt.Channel$default(0, null, null, 7, null);
        BuildersKt.launch$default(getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this, null), 1, null);
    }

    public void onDetach() {
        PlatformMagnifier r0 = this.magnifier;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.magnifier = null;
    }

    private static final Unit onObservedReadsChanged$lambda$1(MagnifierNode r0) {
        r0.updateMagnifier();
        return Unit.INSTANCE;
    }

    public void onObservedReadsChanged() {
        ObserverModifierNodeKt.observeReads(this, new MagnifierNode$$ExternalSyntheticLambda0(this));
    }

    private final void recreateMagnifier() {
        PlatformMagnifier r0 = this.magnifier;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        View r1 = this.view;
        if (r1 != null) goto L8;
        r1 = DelegatableNode_androidKt.requireView((DelegatableNode) this);
    L8:
        View r2 = r1;
        this.view = r2;
        Density r3 = this.density;
        if (r3 != null) goto L11;
        r3 = DelegatableNodeKt.requireDensity((DelegatableNode) this);
    L11:
        Density r9 = r3;
        this.density = r9;
        this.magnifier = this.platformMagnifierFactory.mo469createnHHXs2Y(r2, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, r9, this.zoom);
        updateSizeIfNecessary();
    }

    private final void updateMagnifier() {
        Density r0 = this.density;
        if (r0 != null) goto L5;
        r0 = DelegatableNodeKt.requireDensity((DelegatableNode) this);
        this.density = r0;
    L5:
        long r1 = ((Offset) this.sourceCenter.invoke(r0)).unbox-impl();
        if ((r1 & SieveCacheKt.InvalidMapping) != 9205357640488583168L) goto L8;
    L26:
        this.sourceCenterInRoot = Offset.Companion.getUnspecified-F1C5BW0();
        PlatformMagnifier r9 = this.magnifier;
        if (r9 == null) goto L30;
        r9.dismiss();
        return;
    L30:
        return;
    L8:
        if ((m432getAnchorPositionInRootF1C5BW0() & SieveCacheKt.InvalidMapping) == 9205357640488583168L) goto L26;
        this.sourceCenterInRoot = Offset.plus-MK-Hz9U(m432getAnchorPositionInRootF1C5BW0(), r1);
        Function1<? super Density, Offset> r2 = this.magnifierCenter;
        if (r2 == null) goto L17;
        Offset r3 = Offset.box-impl(((Offset) r2.invoke(r0)).unbox-impl());
        if ((r3.unbox-impl() & SieveCacheKt.InvalidMapping) != 9205357640488583168L) goto L15;
        r3 = null;
    L15:
        if (r3 == null) goto L17;
        long r4 = r3.unbox-impl();
        long r5 = Offset.plus-MK-Hz9U(m432getAnchorPositionInRootF1C5BW0(), r4);
    L18:
        long r6 = r5;
        if (this.magnifier != null) goto L21;
        recreateMagnifier();
    L21:
        PlatformMagnifier r7 = this.magnifier;
        if (r7 == null) goto L24;
        r7.mo468updateWko1d7g(this.sourceCenterInRoot, r6, this.zoom);
    L24:
        updateSizeIfNecessary();
        return;
    L17:
        r5 = Offset.Companion.getUnspecified-F1C5BW0();
        goto L18
    }

    private final void updateSizeIfNecessary() {
        PlatformMagnifier r0 = this.magnifier;
        if (r0 == null) goto L16;
        Density r1 = this.density;
        if (r1 != null) goto L9;
        return;
    L9:
        if (IntSize.equals-impl(r0.mo467getSizeYbymL2g(), this.previousSize) == true) goto L15;
        Function1<? super DpSize, Unit> r2 = this.onSizeChanged;
        if (r2 == null) goto L13;
        r2.invoke(DpSize.box-impl(r1.toDpSize-k-rfVVM(IntSizeKt.toSize-ozmzZPI(r0.mo467getSizeYbymL2g()))));
    L13:
        this.previousSize = IntSize.box-impl(r0.mo467getSizeYbymL2g());
        return;
    L15:
        return;
    }

    public void draw(ContentDrawScope r1) {
        r1.drawContent();
        Channel<Unit> r0 = this.drawSignalChannel;
        if (r0 == null) goto L6;
        ChannelResult.box-impl(r0.trySend-JP2dKIU(Unit.INSTANCE));
        return;
    }

    public void onGloballyPositioned(LayoutCoordinates r1) {
        setLayoutCoordinates(r1);
    }

    private static final Offset applySemantics$lambda$8(MagnifierNode r2) {
        return Offset.box-impl(r2.sourceCenterInRoot);
    }

    public void applySemantics(SemanticsPropertyReceiver r3) {
        r3.set(Magnifier_androidKt.getMagnifierPositionInRoot(), new MagnifierNode$$ExternalSyntheticLambda1(this));
    }
}
