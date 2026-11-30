package androidx.compose.animation;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0003H\u0080\u0004\u001a\"\u0010\u0005\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\bH\u0007\u001a\"\u0010\n\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0007\u001a;\u0010\f\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0007\u001a;\u0010\u0014\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0007\u001a3\u0010\u0016\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aQ\u0010 \u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00100\u000fH\u0007\u001aQ\u0010&\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010'\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00100\u000fH\u0007\u001aQ\u0010)\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010!\u001a\u00020*2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u0010+\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001aQ\u0010.\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010!\u001a\u00020/2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u00100\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001aQ\u00102\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010'\u001a\u00020*2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u00103\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001aQ\u00104\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0002\u0010'\u001a\u00020/2\b\b\u0002\u0010#\u001a\u00020$2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001a=\u00106\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001a=\u00108\u001a\u00020\u00012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072#\b\u0002\u00109\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001a=\u0010:\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072#\b\u0002\u0010;\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001a=\u0010<\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u00072#\b\u0002\u0010=\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020,0\u000fH\u0007\u001a\f\u0010>\u001a\u00020\"*\u00020*H\u0002\u001a\f\u0010>\u001a\u00020\"*\u00020/H\u0002\u001a,\u0010?\u001a\u0004\u0018\u0001H@\"\b\b\u0000\u0010@*\u00020\u0003*\u00020\u00012\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H@0BH\u0080\u0002¢\u0006\u0002\u0010C\u001a,\u0010?\u001a\u0004\u0018\u0001H@\"\b\b\u0000\u0010@*\u00020\u0003*\u00020\u00042\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H@0BH\u0080\u0002¢\u0006\u0002\u0010D\u001a?\u0010E\u001a\u00020F*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00042\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020$0L2\u0006\u0010M\u001a\u00020NH\u0001¢\u0006\u0002\u0010O\u001a\u001f\u0010P\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010Q\u001a\u001f\u0010R\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010J\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010S\u001a/\u0010T\u001a\u00020U*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00042\u0006\u0010M\u001a\u00020NH\u0003¢\u0006\u0002\u0010V\"\u001a\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020Y0XX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\b0[X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00020\r0[X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00100[X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006^²\u0006\n\u0010_\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010`\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"withEffect", "Landroidx/compose/animation/EnterTransition;", "effect", "Landroidx/compose/animation/TransitionEffect;", "Landroidx/compose/animation/ExitTransition;", "fadeIn", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "initialAlpha", "fadeOut", "targetAlpha", "slideIn", "Landroidx/compose/ui/unit/IntOffset;", "initialOffset", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "fullSize", "slideOut", "targetOffset", "scaleIn", "initialScale", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "scaleIn-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/EnterTransition;", "scaleOut", "targetScale", "scaleOut-L8ZKh-E", "(Landroidx/compose/animation/core/FiniteAnimationSpec;FJ)Landroidx/compose/animation/ExitTransition;", "expandIn", "expandFrom", "Landroidx/compose/ui/Alignment;", "clip", "", "initialSize", "shrinkOut", "shrinkTowards", "targetSize", "expandHorizontally", "Landroidx/compose/ui/Alignment$Horizontal;", "initialWidth", "", "fullWidth", "expandVertically", "Landroidx/compose/ui/Alignment$Vertical;", "initialHeight", "fullHeight", "shrinkHorizontally", "targetWidth", "shrinkVertically", "targetHeight", "slideInHorizontally", "initialOffsetX", "slideInVertically", "initialOffsetY", "slideOutHorizontally", "targetOffsetX", "slideOutVertically", "targetOffsetY", "toAlignment", "get", "T", "key", "Landroidx/compose/animation/TransitionEffectKey;", "(Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/TransitionEffectKey;)Landroidx/compose/animation/TransitionEffect;", "(Landroidx/compose/animation/ExitTransition;Landroidx/compose/animation/TransitionEffectKey;)Landroidx/compose/animation/TransitionEffect;", "createModifier", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "enter", "exit", "isEnabled", "Lkotlin/Function0;", "label", "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "trackActiveEnter", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterTransition;", "trackActiveExit", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/ExitTransition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/ExitTransition;", "createGraphicsLayerBlock", "Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/GraphicsLayerBlockForEnterExit;", "TransformOriginVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/animation/core/AnimationVector2D;", "DefaultAlphaAndScaleSpring", "Landroidx/compose/animation/core/SpringSpec;", "DefaultOffsetAnimationSpec", "DefaultSizeAnimationSpec", "animation", "activeEnter", "activeExit"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnterExitTransitionKt {
    private static final SpringSpec<Float> DefaultAlphaAndScaleSpring = null;
    private static final SpringSpec<IntOffset> DefaultOffsetAnimationSpec = null;
    private static final SpringSpec<IntSize> DefaultSizeAnimationSpec = null;
    private static final TwoWayConverter<TransformOrigin, AnimationVector2D> TransformOriginVectorConverter = null;

    public static /* synthetic */ Function1 $r8$lambda$coELgvm36nynZZRZQz62jrri_lI(Transition.DeferredAnimation r0, Transition.DeferredAnimation r1, Transition r2, EnterTransition r3, ExitTransition r4, Transition.DeferredAnimation r5) {
        return createGraphicsLayerBlock$lambda$14$lambda$13(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ SpringSpec access$getDefaultAlphaAndScaleSpring$p() {
        return DefaultAlphaAndScaleSpring;
    }

    public static final /* synthetic */ SpringSpec access$getDefaultOffsetAnimationSpec$p() {
        return DefaultOffsetAnimationSpec;
    }

    public static final /* synthetic */ SpringSpec access$getDefaultSizeAnimationSpec$p() {
        return DefaultSizeAnimationSpec;
    }

    public static final EnterTransition withEffect(EnterTransition r9, TransitionEffect r10) {
        Fade r1 = null;
        Slide r2 = null;
        ChangeSize r3 = null;
        Scale r4 = null;
        boolean r5 = false;
        return new EnterTransitionImpl(new TransitionData(r1, r2, r3, r4, r5, MapsKt.mapOf(TuplesKt.to(r10.getKey$animation(), r10)), 31, null));
    }

    public static final ExitTransition withEffect(ExitTransition r9, TransitionEffect r10) {
        Fade r1 = null;
        Slide r2 = null;
        ChangeSize r3 = null;
        Scale r4 = null;
        boolean r5 = false;
        return new ExitTransitionImpl(new TransitionData(r1, r2, r3, r4, r5, MapsKt.mapOf(TuplesKt.to(r10.getKey$animation(), r10)), 31, null));
    }

    public static /* synthetic */ EnterTransition fadeIn$default(SpringSpec r2, float r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null);
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = 0.0f;
    L9:
        return fadeIn(r2, r3);
    }

    public static final EnterTransition fadeIn(FiniteAnimationSpec<Float> r10, float r11) {
        Slide r3 = null;
        ChangeSize r4 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new EnterTransitionImpl(new TransitionData(new Fade(r11, r10), r3, r4, r5, r6, r7, 62, null));
    }

    public static /* synthetic */ ExitTransition fadeOut$default(SpringSpec r2, float r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null);
    L6:
        if ((r4 & 2) == 0) goto L9;
        r3 = 0.0f;
    L9:
        return fadeOut(r2, r3);
    }

    public static final ExitTransition fadeOut(FiniteAnimationSpec<Float> r10, float r11) {
        Slide r3 = null;
        ChangeSize r4 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new ExitTransitionImpl(new TransitionData(new Fade(r11, r10), r3, r4, r5, r6, r7, 62, null));
    }

    public static /* synthetic */ EnterTransition slideIn$default(SpringSpec r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        return slideIn(r2, r3);
    }

    public static final EnterTransition slideIn(FiniteAnimationSpec<IntOffset> r10, Function1<? super IntSize, IntOffset> r11) {
        Fade r2 = null;
        ChangeSize r4 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new EnterTransitionImpl(new TransitionData(r2, new Slide(r11, r10), r4, r5, r6, r7, 61, null));
    }

    public static /* synthetic */ ExitTransition slideOut$default(SpringSpec r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        return slideOut(r2, r3);
    }

    public static final ExitTransition slideOut(FiniteAnimationSpec<IntOffset> r10, Function1<? super IntSize, IntOffset> r11) {
        Fade r2 = null;
        ChangeSize r4 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new ExitTransitionImpl(new TransitionData(r2, new Slide(r11, r10), r4, r5, r6, r7, 61, null));
    }

    /* JADX INFO: renamed from: scaleIn-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ EnterTransition m156scaleInL8ZKhE$default(SpringSpec r2, float r3, long r4, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null);
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = 0.0f;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = TransformOrigin.Companion.getCenter-SzJe1aQ();
    L12:
        return m155scaleInL8ZKhE(r2, r3, r4);
    }

    /* JADX INFO: renamed from: scaleIn-L8ZKh-E, reason: not valid java name */
    public static final EnterTransition m155scaleInL8ZKhE(FiniteAnimationSpec<Float> r10, float r11, long r12) {
        Scale r2 = new Scale(r11, r12, r10, null);
        Fade r3 = null;
        Slide r4 = null;
        ChangeSize r5 = null;
        boolean r6 = false;
        return new EnterTransitionImpl(new TransitionData(r3, r4, r5, r2, r6, null, 55, null));
    }

    /* JADX INFO: renamed from: scaleOut-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ ExitTransition m158scaleOutL8ZKhE$default(SpringSpec r2, float r3, long r4, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null);
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = 0.0f;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = TransformOrigin.Companion.getCenter-SzJe1aQ();
    L12:
        return m157scaleOutL8ZKhE(r2, r3, r4);
    }

    /* JADX INFO: renamed from: scaleOut-L8ZKh-E, reason: not valid java name */
    public static final ExitTransition m157scaleOutL8ZKhE(FiniteAnimationSpec<Float> r10, float r11, long r12) {
        Scale r2 = new Scale(r11, r12, r10, null);
        Fade r3 = null;
        Slide r4 = null;
        ChangeSize r5 = null;
        boolean r6 = false;
        return new ExitTransitionImpl(new TransitionData(r3, r4, r5, r2, r6, null, 55, null));
    }

    public static /* synthetic */ EnterTransition expandIn$default(SpringSpec r3, Alignment r4, boolean r5, C00641 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getBottomEnd();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = C00641.INSTANCE;
    L15:
        return expandIn(r3, r4, r5, r6);
    }

    public static final EnterTransition expandIn(FiniteAnimationSpec<IntSize> r10, Alignment r11, boolean r12, Function1<? super IntSize, IntSize> r13) {
        Fade r2 = null;
        Slide r3 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new EnterTransitionImpl(new TransitionData(r2, r3, new ChangeSize(r11, r13, r10, r12), r5, r6, r7, 59, null));
    }

    public static /* synthetic */ ExitTransition shrinkOut$default(SpringSpec r3, Alignment r4, boolean r5, C00691 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getBottomEnd();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = C00691.INSTANCE;
    L15:
        return shrinkOut(r3, r4, r5, r6);
    }

    public static final ExitTransition shrinkOut(FiniteAnimationSpec<IntSize> r10, Alignment r11, boolean r12, Function1<? super IntSize, IntSize> r13) {
        Fade r2 = null;
        Slide r3 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        return new ExitTransitionImpl(new TransitionData(r2, r3, new ChangeSize(r11, r13, r10, r12), r5, r6, r7, 59, null));
    }

    public static /* synthetic */ EnterTransition expandHorizontally$default(SpringSpec r3, Alignment.Horizontal r4, boolean r5, AnonymousClass1 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getEnd();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = AnonymousClass1.INSTANCE;
    L15:
        return expandHorizontally(r3, r4, r5, r6);
    }

    public static final EnterTransition expandHorizontally(FiniteAnimationSpec<IntSize> r1, Alignment.Horizontal r2, boolean r3, final Function1<? super Integer, Integer> r4) {
        return expandIn(r1, toAlignment(r2), r3, new AnonymousClass2(r4));
    }

    public static /* synthetic */ EnterTransition expandVertically$default(SpringSpec r3, Alignment.Vertical r4, boolean r5, C00651 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getBottom();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = C00651.INSTANCE;
    L15:
        return expandVertically(r3, r4, r5, r6);
    }

    public static final EnterTransition expandVertically(FiniteAnimationSpec<IntSize> r1, Alignment.Vertical r2, boolean r3, final Function1<? super Integer, Integer> r4) {
        return expandIn(r1, toAlignment(r2), r3, new C00662(r4));
    }

    public static /* synthetic */ ExitTransition shrinkHorizontally$default(SpringSpec r3, Alignment.Horizontal r4, boolean r5, C00671 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getEnd();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = C00671.INSTANCE;
    L15:
        return shrinkHorizontally(r3, r4, r5, r6);
    }

    public static final ExitTransition shrinkHorizontally(FiniteAnimationSpec<IntSize> r1, Alignment.Horizontal r2, boolean r3, final Function1<? super Integer, Integer> r4) {
        return shrinkOut(r1, toAlignment(r2), r3, new C00682(r4));
    }

    public static /* synthetic */ ExitTransition shrinkVertically$default(SpringSpec r3, Alignment.Vertical r4, boolean r5, C00701 r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    L6:
        if ((r7 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getBottom();
    L9:
        if ((r7 & 4) == 0) goto L12;
        r5 = true;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r6 = C00701.INSTANCE;
    L15:
        return shrinkVertically(r3, r4, r5, r6);
    }

    public static final ExitTransition shrinkVertically(FiniteAnimationSpec<IntSize> r1, Alignment.Vertical r2, boolean r3, final Function1<? super Integer, Integer> r4) {
        return shrinkOut(r1, toAlignment(r2), r3, new C00712(r4));
    }

    public static /* synthetic */ EnterTransition slideInHorizontally$default(SpringSpec r3, C00721 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = C00721.INSTANCE;
    L9:
        return slideInHorizontally(r3, r4);
    }

    public static final EnterTransition slideInHorizontally(FiniteAnimationSpec<IntOffset> r1, final Function1<? super Integer, Integer> r2) {
        return slideIn(r1, new C00732(r2));
    }

    public static /* synthetic */ EnterTransition slideInVertically$default(SpringSpec r3, C00741 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = C00741.INSTANCE;
    L9:
        return slideInVertically(r3, r4);
    }

    public static final EnterTransition slideInVertically(FiniteAnimationSpec<IntOffset> r1, final Function1<? super Integer, Integer> r2) {
        return slideIn(r1, new C00752(r2));
    }

    public static /* synthetic */ ExitTransition slideOutHorizontally$default(SpringSpec r3, C00761 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = C00761.INSTANCE;
    L9:
        return slideOutHorizontally(r3, r4);
    }

    public static final ExitTransition slideOutHorizontally(FiniteAnimationSpec<IntOffset> r1, final Function1<? super Integer, Integer> r2) {
        return slideOut(r1, new C00772(r2));
    }

    public static /* synthetic */ ExitTransition slideOutVertically$default(SpringSpec r3, C00781 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
    L6:
        if ((r5 & 2) == 0) goto L9;
        r4 = C00781.INSTANCE;
    L9:
        return slideOutVertically(r3, r4);
    }

    public static final ExitTransition slideOutVertically(FiniteAnimationSpec<IntOffset> r1, final Function1<? super Integer, Integer> r2) {
        return slideOut(r1, new C00792(r2));
    }

    private static final Alignment toAlignment(Alignment.Horizontal r1) {
        if (Intrinsics.areEqual(r1, Alignment.Companion.getStart()) == false) goto L7;
        return Alignment.Companion.getCenterStart();
    L7:
        if (Intrinsics.areEqual(r1, Alignment.Companion.getEnd()) == false) goto L11;
        return Alignment.Companion.getCenterEnd();
    L11:
        return Alignment.Companion.getCenter();
    }

    private static final Alignment toAlignment(Alignment.Vertical r1) {
        if (Intrinsics.areEqual(r1, Alignment.Companion.getTop()) == false) goto L7;
        return Alignment.Companion.getTopCenter();
    L7:
        if (Intrinsics.areEqual(r1, Alignment.Companion.getBottom()) == false) goto L11;
        return Alignment.Companion.getBottomCenter();
    L11:
        return Alignment.Companion.getCenter();
    }

    public static final <T extends TransitionEffect> T get(EnterTransition r0, TransitionEffectKey<T> r1) {
        TransitionEffect r2 = r0.getData$animation().getEffectsMap().get(r1);
        if ((r2 instanceof TransitionEffect) == true) goto L5;
        return null;
    L5:
        return (T) r2;
    }

    public static final <T extends TransitionEffect> T get(ExitTransition r0, TransitionEffectKey<T> r1) {
        TransitionEffect r2 = r0.getData$animation().getEffectsMap().get(r1);
        if ((r2 instanceof TransitionEffect) == true) goto L5;
        return null;
    L5:
        return (T) r2;
    }

    public static final Modifier createModifier(Transition<EnterExitState> r20, EnterTransition r21, ExitTransition r22, Function0<Boolean> r23, String r24, Composer r25, int r26, int r27) {
        ComposerKt.sourceInformationMarkerStart(r25, 28261782, "C(createModifier)858@38395L8,861@38460L31,862@38513L28,891@39566L56,892@39657L38:EnterExitTransition.kt#xbi5r1");
        if ((r27 & 4) == 0) goto L8;
        ComposerKt.sourceInformationMarkerStart(r25, 1389777310, "CC(remember):EnterExitTransition.kt#9igjgp");
        EnterExitTransitionKt$createModifier$1$1 r1 = r25.rememberedValue();
        if (r1 != Composer.Companion.getEmpty()) goto L7;
        r1 = EnterExitTransitionKt$createModifier$1$1.INSTANCE;
        r25.updateRememberedValue(r1);
    L7:
        ComposerKt.sourceInformationMarkerEnd(r25);
        final Function0<Boolean> r9 = (Function0) r1;
    L10:
        if (ComposerKt.isTraceInProgress() == false) goto L12;
        ComposerKt.traceEventStart(28261782, r26, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:860)");
    L12:
        int r10 = r26 & 14;
        EnterTransition r11 = trackActiveEnter(r20, r21, r25, r26 & 126);
        int r12 = r26 >> 3;
        ExitTransition r13 = trackActiveExit(r20, r22, r25, (r12 & 112) | r10);
        boolean r14 = false;
        if (r11.getData$animation().getSlide() == null) goto L15;
    L18:
        boolean r2 = true;
    L20:
        if (r11.getData$animation().getChangeSize() == null) goto L22;
    L25:
        boolean r16 = true;
    L26:
        Transition.DeferredAnimation r17 = null;
        if (r2 == false) goto L32;
        r25.startReplaceGroup(133838277);
        ComposerKt.sourceInformation(r25, "870@38875L27,870@38824L79");
        TwoWayConverter<IntOffset, AnimationVector2D> r3 = VectorConvertersKt.getVectorConverter(IntOffset.Companion);
        ComposerKt.sourceInformationMarkerStart(r25, 1389792689, "CC(remember):EnterExitTransition.kt#9igjgp");
        Object r4 = r25.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L31;
        r4 = r24 + " slide";
        r25.updateRememberedValue(r4);
    L31:
        ComposerKt.sourceInformationMarkerEnd(r25);
        Transition.DeferredAnimation r5 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, r3, (String) r4, r25, r10 | 384, 0);
        r25.endReplaceGroup();
        Transition.DeferredAnimation r18 = r5;
    L33:
        if (r16 == false) goto L38;
        r25.startReplaceGroup(134035871);
        ComposerKt.sourceInformation(r25, "876@39072L35,876@39023L85");
        TwoWayConverter<IntSize, AnimationVector2D> r6 = VectorConvertersKt.getVectorConverter(IntSize.Companion);
        ComposerKt.sourceInformationMarkerStart(r25, 1389799001, "CC(remember):EnterExitTransition.kt#9igjgp");
        Object r0 = r25.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L37;
        r0 = r24 + " shrink/expand";
        r25.updateRememberedValue(r0);
    L37:
        ComposerKt.sourceInformationMarkerEnd(r25);
        Transition.DeferredAnimation r7 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, r6, (String) r0, r25, r10 | 384, 0);
        r25.endReplaceGroup();
        Transition.DeferredAnimation r19 = r7;
    L39:
        if (r16 == false) goto L44;
        r25.startReplaceGroup(134220321);
        ComposerKt.sourceInformation(r25, "883@39291L48,881@39207L147");
        TwoWayConverter<IntOffset, AnimationVector2D> r8 = VectorConvertersKt.getVectorConverter(IntOffset.Companion);
        ComposerKt.sourceInformationMarkerStart(r25, 1389806022, "CC(remember):EnterExitTransition.kt#9igjgp");
        Object r15 = r25.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L43;
        r15 = r24 + " InterruptionHandlingOffset";
        r25.updateRememberedValue(r15);
    L43:
        ComposerKt.sourceInformationMarkerEnd(r25);
        r17 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, r8, (String) r15, r25, r10 | 384, 0);
        r25.endReplaceGroup();
    L45:
        ChangeSize r28 = r11.getData$animation().getChangeSize();
        if (r28 != null) goto L48;
    L50:
        ChangeSize r29 = r13.getData$animation().getChangeSize();
        if (r29 != null) goto L53;
    L55:
        if (r16 == true) goto L57;
    L56:
        boolean r30 = true;
    L58:
        final boolean r31 = r30;
        GraphicsLayerBlockForEnterExit r32 = createGraphicsLayerBlock(r20, r11, r13, r24, r25, r10 | (r12 & 7168));
        Modifier r33 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r25, 1389817724, "CC(remember):EnterExitTransition.kt#9igjgp");
        boolean r34 = r25.changed(r31);
        if (((r26 & 7168) ^ 3072) <= 2048) goto L63;
        if (r25.changed(r9) == false) goto L63;
    L64:
        r14 = true;
    L65:
        boolean r35 = r34 | r14;
        Object r36 = r25.rememberedValue();
        if (r35 == false) goto L68;
    L69:
        r36 = (Function1) new EnterExitTransitionKt$createModifier$2$1(r31, r9);
        r25.updateRememberedValue(r36);
    L70:
        ComposerKt.sourceInformationMarkerEnd(r25);
        Transition.DeferredAnimation r37 = r19;
        Modifier r38 = GraphicsLayerModifierKt.graphicsLayer(r33, (Function1) r36).then(new EnterExitTransitionElement(r20, r37, r17, r18, r11, r13, r9, r32));
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
    L73:
        ComposerKt.sourceInformationMarkerEnd(r25);
        return r38;
    L68:
        if (r36 != Composer.Companion.getEmpty()) goto L70;
    L63:
        if ((r26 & 3072) != 2048) goto L65;
    L57:
        r30 = false;
        goto L58
    L53:
        if (r29.getClip() == true) goto L55;
    L48:
        if (r28.getClip() == true) goto L50;
    L44:
        r25.startReplaceGroup(134390727);
        r25.endReplaceGroup();
        goto L45
    L38:
        r25.startReplaceGroup(134146695);
        r25.endReplaceGroup();
        r19 = null;
        goto L39
    L32:
        r25.startReplaceGroup(133944080);
        r25.endReplaceGroup();
        r18 = null;
        goto L33
    L22:
        if (r13.getData$animation().getChangeSize() != null) goto L25;
        r16 = false;
        goto L26
    L15:
        if (r13.getData$animation().getSlide() != null) goto L18;
        r2 = false;
        goto L20
    L8:
        r9 = r23;
        goto L10
    }

    public static final EnterTransition trackActiveEnter(Transition<EnterExitState> r3, EnterTransition r4, Composer r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r5, 21614502, "C(trackActiveEnter)913@40534L40:EnterExitTransition.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(21614502, r6, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:908)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r5, -703283442, "CC(remember):EnterExitTransition.kt#9igjgp");
        if (((r6 & 14) ^ 6) <= 4) goto L10;
        if (r5.changed(r3) == false) goto L10;
    L11:
        boolean r7 = true;
    L13:
        Object r0 = r5.rememberedValue();
        if (r7 == false) goto L16;
    L17:
        r0 = SnapshotStateKt.mutableStateOf$default(r4, null, 2, null);
        r5.updateRememberedValue(r0);
    L18:
        MutableState r1 = (MutableState) r0;
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (r3.getCurrentState() != r3.getTargetState()) goto L27;
        if (r3.getCurrentState() != EnterExitState.Visible) goto L27;
        if (r3.isSeeking() == false) goto L25;
        trackActiveEnter$lambda$7(r1, r4);
    L29:
        EnterTransition r8 = trackActiveEnter$lambda$6(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L32;
        ComposerKt.traceEventEnd();
    L32:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r8;
    L25:
        trackActiveEnter$lambda$7(r1, EnterTransition.Companion.getNone());
    L27:
        if (r3.getTargetState() != EnterExitState.Visible) goto L29;
        trackActiveEnter$lambda$7(r1, trackActiveEnter$lambda$6(r1).plus(r4));
        goto L29
    L16:
        if (r0 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r6 & 6) == 4) goto L11;
        r7 = false;
        goto L13
    }

    private static final EnterTransition trackActiveEnter$lambda$6(MutableState<EnterTransition> r0) {
        return (EnterTransition) ((State) r0).getValue();
    }

    public static final ExitTransition trackActiveExit(Transition<EnterExitState> r3, ExitTransition r4, Composer r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r5, -1363864804, "C(trackActiveExit)933@41515L39:EnterExitTransition.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1363864804, r6, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:928)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r5, -709034909, "CC(remember):EnterExitTransition.kt#9igjgp");
        if (((r6 & 14) ^ 6) <= 4) goto L10;
        if (r5.changed(r3) == false) goto L10;
    L11:
        boolean r7 = true;
    L13:
        Object r0 = r5.rememberedValue();
        if (r7 == false) goto L16;
    L17:
        r0 = SnapshotStateKt.mutableStateOf$default(r4, null, 2, null);
        r5.updateRememberedValue(r0);
    L18:
        MutableState r1 = (MutableState) r0;
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (r3.getCurrentState() != r3.getTargetState()) goto L27;
        if (r3.getCurrentState() != EnterExitState.Visible) goto L27;
        if (r3.isSeeking() == false) goto L25;
        trackActiveExit$lambda$10(r1, r4);
    L29:
        ExitTransition r8 = trackActiveExit$lambda$9(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L32;
        ComposerKt.traceEventEnd();
    L32:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r8;
    L25:
        trackActiveExit$lambda$10(r1, ExitTransition.Companion.getNone());
    L27:
        if (r3.getTargetState() == EnterExitState.Visible) goto L29;
        trackActiveExit$lambda$10(r1, trackActiveExit$lambda$9(r1).plus(r4));
        goto L29
    L16:
        if (r0 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r6 & 6) == 4) goto L11;
        r7 = false;
        goto L13
    }

    private static final ExitTransition trackActiveExit$lambda$9(MutableState<ExitTransition> r0) {
        return (ExitTransition) ((State) r0).getValue();
    }

    private static final GraphicsLayerBlockForEnterExit createGraphicsLayerBlock(Transition<EnterExitState> r20, EnterTransition r21, ExitTransition r22, String r23, Composer r24, int r25) {
        Composer r3 = r24;
        ComposerKt.sourceInformationMarkerStart(r3, 642253525, "C(createGraphicsLayerBlock)988@43445L3043:EnterExitTransition.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(642253525, r25, -1, "androidx.compose.animation.createGraphicsLayerBlock (EnterExitTransition.kt:956)");
    L5:
        boolean r8 = false;
        if (r21.getData$animation().getFade() == null) goto L8;
    L11:
        boolean r1 = true;
    L13:
        if (r21.getData$animation().getScale() == null) goto L15;
    L18:
        boolean r10 = true;
    L19:
        Transition.DeferredAnimation r12 = null;
        if (r1 == false) goto L25;
        r3.startReplaceGroup(-703859581);
        ComposerKt.sourceInformation(r3, "968@42879L27,966@42775L146");
        TwoWayConverter<Float, AnimationVector1D> r2 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r3, -1269627504, "CC(remember):EnterExitTransition.kt#9igjgp");
        Object r4 = r3.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L24;
        r4 = r23 + " alpha";
        r3.updateRememberedValue(r4);
    L24:
        ComposerKt.sourceInformationMarkerEnd(r3);
        Transition.DeferredAnimation r5 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, r2, (String) r4, r3, (r25 & 14) | 384, 0);
        r3 = r3;
        r3.endReplaceGroup();
        final Transition.DeferredAnimation r14 = r5;
    L26:
        if (r10 == false) goto L31;
        r3.startReplaceGroup(-703622493);
        ComposerKt.sourceInformation(r3, "976@43118L27,974@43014L146");
        TwoWayConverter<Float, AnimationVector1D> r6 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r3, -1269619856, "CC(remember):EnterExitTransition.kt#9igjgp");
        Object r7 = r3.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L30;
        r7 = r23 + " scale";
        r3.updateRememberedValue(r7);
    L30:
        ComposerKt.sourceInformationMarkerEnd(r3);
        Transition.DeferredAnimation r9 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, r6, (String) r7, r3, (r25 & 14) | 384, 0);
        r3.endReplaceGroup();
        final Transition.DeferredAnimation r15 = r9;
    L32:
        if (r10 == false) goto L34;
        r3.startReplaceGroup(-703375392);
        ComposerKt.sourceInformation(r3, "982@43263L149");
        r12 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r20, TransformOriginVectorConverter, "TransformOriginInterruptionHandling", r3, (r25 & 14) | 384, 0);
        r3.endReplaceGroup();
    L35:
        ComposerKt.sourceInformationMarkerStart(r3, -1269606376, "CC(remember):EnterExitTransition.kt#9igjgp");
        boolean r0 = r3.changedInstance(r14);
        if (((r25 & 112) ^ 48) <= 32) goto L40;
        EnterTransition r11 = r21;
        if (r3.changed(r11) == false) goto L42;
    L43:
        boolean r13 = true;
    L45:
        boolean r16 = r0 | r13;
        if (((r25 & 896) ^ 384) <= 256) goto L50;
        ExitTransition r17 = r22;
        if (r3.changed(r17) == false) goto L52;
    L53:
        boolean r18 = true;
    L55:
        boolean r19 = (r16 | r18) | r3.changedInstance(r15);
        if (((r25 & 14) ^ 6) <= 4) goto L60;
        Transition<EnterExitState> r26 = r20;
        if (r3.changed(r26) == false) goto L62;
    L63:
        r8 = true;
    L64:
        boolean r27 = (r19 | r8) | r3.changedInstance(r12);
        Object r28 = r3.rememberedValue();
        if (r27 == false) goto L67;
    L68:
        final EnterTransition r110 = r11;
        final ExitTransition r111 = r17;
        final Transition<EnterExitState> r112 = r26;
        final Transition.DeferredAnimation r113 = r12;
        GraphicsLayerBlockForEnterExit r114 = new EnterExitTransitionKt$$ExternalSyntheticLambda0(r14, r15, r112, r110, r111, r113);
        r3.updateRememberedValue(r114);
        r28 = r114;
    L69:
        GraphicsLayerBlockForEnterExit r29 = (GraphicsLayerBlockForEnterExit) r28;
        ComposerKt.sourceInformationMarkerEnd(r3);
        if (ComposerKt.isTraceInProgress() == false) goto L72;
        ComposerKt.traceEventEnd();
    L72:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r29;
    L67:
        if (r28 != Composer.Companion.getEmpty()) goto L69;
    L62:
        if ((r25 & 6) != 4) goto L64;
    L60:
        r26 = r20;
    L52:
        if ((r25 & 384) == 256) goto L53;
        r18 = false;
        goto L55
    L50:
        r17 = r22;
    L42:
        if ((r25 & 48) == 32) goto L43;
        r13 = false;
        goto L45
    L40:
        r11 = r21;
        goto L42
    L34:
        r3.startReplaceGroup(-703203064);
        r3.endReplaceGroup();
        goto L35
    L31:
        r3.startReplaceGroup(-703453048);
        r3.endReplaceGroup();
        r15 = null;
        goto L32
    L25:
        r3.startReplaceGroup(-703690136);
        r3.endReplaceGroup();
        r14 = null;
        goto L26
    L15:
        if (r22.getData$animation().getScale() != null) goto L18;
        r10 = false;
        goto L19
    L8:
        if (r22.getData$animation().getFade() != null) goto L11;
        r1 = false;
        goto L13
    }

    private static final Function1 createGraphicsLayerBlock$lambda$14$lambda$13(Transition.DeferredAnimation r3, Transition.DeferredAnimation r4, Transition r5, final EnterTransition r6, final ExitTransition r7, Transition.DeferredAnimation r8) {
        final State r0 = null;
        if (r3 == null) goto L5;
        final State r9 = r3.animate(new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1(r6, r7), new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$2(r6, r7));
    L6:
        if (r4 == null) goto L8;
        final State r10 = r4.animate(new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$1(r6, r7), new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2(r6, r7));
    L10:
        if (r5.getCurrentState() != EnterExitState.PreEnter) goto L17;
        Scale r11 = r6.getData$animation().getScale();
        if (r11 == null) goto L14;
    L13:
        final TransformOrigin r12 = TransformOrigin.box-impl(r11.m186getTransformOriginSzJe1aQ());
    L24:
        if (r8 == null) goto L27;
        r0 = r8.animate(EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$1.INSTANCE, new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2(r12, r6, r7));
    L27:
        return new EnterExitTransitionKt$createGraphicsLayerBlock$1$1$block$1(r9, r10, r0);
    L14:
        r11 = r7.getData$animation().getScale();
        if (r11 != null) goto L13;
    L23:
        r12 = null;
        goto L24
    L17:
        Scale r13 = r7.getData$animation().getScale();
        if (r13 == null) goto L20;
    L19:
        r12 = TransformOrigin.box-impl(r13.m186getTransformOriginSzJe1aQ());
        goto L24
    L20:
        r13 = r6.getData$animation().getScale();
        if (r13 == null) goto L23;
    L8:
        r10 = null;
        goto L10
    L5:
        r9 = null;
        goto L6
    }

    static {
        TransformOriginVectorConverter = VectorConvertersKt.TwoWayConverter(EnterExitTransitionKt$TransformOriginVectorConverter$1.INSTANCE, EnterExitTransitionKt$TransformOriginVectorConverter$2.INSTANCE);
        DefaultAlphaAndScaleSpring = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null);
        DefaultOffsetAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1, null);
        DefaultSizeAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1, null);
    }

    private static final void trackActiveEnter$lambda$7(MutableState<EnterTransition> r0, EnterTransition r1) {
        r0.setValue(r1);
    }

    private static final void trackActiveExit$lambda$10(MutableState<ExitTransition> r0, ExitTransition r1) {
        r0.setValue(r1);
    }
}
