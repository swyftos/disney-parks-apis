package c0;

import android.view.View;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import bb.u;
import bb.y;
import bb.z;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import d3.f0;
import e0.m;
import e2.e;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import q2.a0;
import q2.j0;
import q2.t0;
import rx.j;
import u2.h;
import z.e0;
import z.l;
import z.o;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aÃ\u0001\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "url", "imageContentDescription", "errorLoadUrl", "", "currentStep", "totalSteps", "Lz/b;", "", "Lz/o;", "offsetX", "Lk1/o1;", "offsetY", "Lkotlinx/coroutines/p0;", "coroutineScope", "", "dragTapTime", "", "isProgressPaused", "displayStoryDetails", "Lkotlin/Function0;", "", "errorPlaceHolder", "touchEvent", "onPreviousArrow", "onNextArrow", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILz/b;Lk1/o1;Lkotlinx/coroutines/p0;JLk1/o1;Lk1/o1;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "Lbb/e$c;", "state", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,166:1\n1282#2,6:167\n1282#2,6:210\n1282#2,6:216\n1282#2,6:222\n1282#2,6:228\n1282#2,6:239\n1282#2,6:245\n70#3:173\n67#3,9:174\n77#3:237\n80#4,6:183\n87#4,3:198\n90#4,2:207\n94#4:236\n391#5,9:189\n400#5:209\n401#5,2:234\n4360#6,6:201\n75#7:238\n85#8:251\n*S KotlinDebug\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt\n*L\n59#1:167,6\n67#1:210,6\n75#1:216,6\n89#1:222,6\n101#1:228,6\n117#1:239,6\n149#1:245,6\n61#1:173\n61#1:174,9\n61#1:237\n61#1:183,6\n61#1:198,3\n61#1:207,2\n61#1:236\n61#1:189,9\n61#1:209\n61#1:234,2\n61#1:201,6\n103#1:238\n104#1:251\n*E\n"})
public final class w {

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaStoryImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt$MediaStoryImage$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,166:1\n69#2:167\n70#3:168\n22#4:169\n*S KotlinDebug\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt$MediaStoryImage$1$1$1\n*L\n70#1:167\n70#1:168\n70#1:169\n*E\n"})
    static final class a implements PointerInputEventHandler {
        final /* synthetic */ o1<Float> $offsetY;

        a(o1<Float> o1Var) {
            this.$offsetY = o1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(o1 o1Var, a0 a0Var, e2.e eVar) {
            Intrinsics.checkNotNullParameter(a0Var, "change");
            a0Var.a();
            o1Var.setValue(Float.valueOf(Float.intBitsToFloat((int) (eVar.t() & 4294967295L))));
            return Unit.INSTANCE;
        }

        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final o1<Float> o1Var = this.$offsetY;
            Object objP = l0.p(j0Var, (Function1) null, (Function0) null, (Function0) null, new Function2() { // from class: oz.v
                public final Object invoke(Object obj, Object obj2) {
                    return w.a.b(o1Var, (a0) obj, (e) obj2);
                }
            }, continuation, 7, (Object) null);
            return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$2$1$1", f = "MediaStoryImage.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $delta;
        final /* synthetic */ long $dragTapTime;
        final /* synthetic */ z.b<Float, o> $offsetX;
        final /* synthetic */ o1<Float> $offsetY;
        final /* synthetic */ Function0<Unit> $onNextArrow;
        final /* synthetic */ Function0<Unit> $onPreviousArrow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z.b<Float, o> bVar, float f, o1<Float> o1Var, long j, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$offsetX = bVar;
            this.$delta = f;
            this.$offsetY = o1Var;
            this.$dragTapTime = j;
            this.$onPreviousArrow = function0;
            this.$onNextArrow = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$offsetX, this.$delta, this.$offsetY, this.$dragTapTime, this.$onPreviousArrow, this.$onNextArrow, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z.b<Float, o> bVar = this.$offsetX;
                Float fBoxFloat = Boxing.boxFloat(((Number) bVar.m()).floatValue() + this.$delta);
                this.label = 1;
                if (bVar.t(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Number) this.$offsetY.getValue()).floatValue() < 0.0f && this.$dragTapTime <= 130) {
                if (((Number) this.$offsetX.m()).floatValue() + this.$delta > 0.0f) {
                    this.$onPreviousArrow.invoke();
                } else {
                    this.$onNextArrow.invoke();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/p0;F)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$3$1", f = "MediaStoryImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class c extends SuspendLambda implements Function3<p0, Float, Continuation<? super Unit>, Object> {
        final /* synthetic */ p0 $coroutineScope;
        final /* synthetic */ z.b<Float, o> $offsetX;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$3$1$1", f = "MediaStoryImage.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ z.b<Float, o> $offsetX;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z.b<Float, o> bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$offsetX = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$offsetX, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    z.b<Float, o> bVar = this.$offsetX;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    u2 u2VarL = l.l(200, 0, (e0) null, 4, (Object) null);
                    this.label = 1;
                    if (z.b.f(bVar, fBoxFloat, u2VarL, (Object) null, (Function1) null, this, 12, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p0 p0Var, z.b<Float, o> bVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.$coroutineScope = p0Var;
            this.$offsetX = bVar;
        }

        public final Object a(p0 p0Var, float f, Continuation<? super Unit> continuation) {
            return new c(this.$coroutineScope, this.$offsetX, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((p0) obj, ((Number) obj2).floatValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i.d(this.$coroutineScope, (CoroutineContext) null, (r0) null, new a(this.$offsetX, null), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$5$1$1", f = "MediaStoryImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contentDescriptionError;
        final /* synthetic */ o1<Boolean> $mediaStoryWasLaunched;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(o1<Boolean> o1Var, View view, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$mediaStoryWasLaunched = o1Var;
            this.$view = view;
            this.$contentDescriptionError = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$mediaStoryWasLaunched, this.$view, this.$contentDescriptionError, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) this.$mediaStoryWasLaunched.getValue()).booleanValue()) {
                this.$view.announceForAccessibility(this.$contentDescriptionError);
            }
            this.$mediaStoryWasLaunched.setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageKt$MediaStoryImage$1$5$3$1", f = "MediaStoryImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contentDescriptionImage;
        final /* synthetic */ o1<Boolean> $mediaStoryWasLaunched;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(o1<Boolean> o1Var, View view, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$mediaStoryWasLaunched = o1Var;
            this.$view = view;
            this.$contentDescriptionImage = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$mediaStoryWasLaunched, this.$view, this.$contentDescriptionImage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) this.$mediaStoryWasLaunched.getValue()).booleanValue()) {
                this.$view.announceForAccessibility(this.$contentDescriptionImage);
            }
            this.$mediaStoryWasLaunched.setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void e(Modifier modifier, final String str, final String str2, final String str3, final int i, final int i2, final z.b<Float, o> bVar, final o1<Float> o1Var, final p0 p0Var, final long j, final o1<Boolean> o1Var2, final o1<Boolean> o1Var3, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i3, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        int i7;
        int i8;
        int i9;
        Composer composer2;
        final Modifier modifier3;
        Composer composer3;
        Object obj;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str3, "errorLoadUrl");
        Intrinsics.checkNotNullParameter(bVar, "offsetX");
        Intrinsics.checkNotNullParameter(o1Var, "offsetY");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(o1Var2, "isProgressPaused");
        Intrinsics.checkNotNullParameter(o1Var3, "displayStoryDetails");
        Intrinsics.checkNotNullParameter(function2, "errorPlaceHolder");
        Intrinsics.checkNotNullParameter(function0, "onPreviousArrow");
        Intrinsics.checkNotNullParameter(function1, "onNextArrow");
        Composer composerD = composer.D(-483720687);
        int i11 = i5 & 1;
        if (i11 != 0) {
            modifier2 = modifier;
            i6 = i3 | 6;
        } else {
            modifier2 = modifier;
            if ((i3 & 6) == 0) {
                i6 = i3 | (composerD.changed(modifier2) ? 4 : 2);
            } else {
                i6 = i3;
            }
        }
        if ((i3 & 48) == 0) {
            i6 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= composerD.changed(str2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= composerD.changed(str3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= composerD.z(i) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= composerD.z(i2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= (i3 & 2097152) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= composerD.changed(o1Var) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= composerD.R(p0Var) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= composerD.A(j) ? 536870912 : 268435456;
        }
        int i12 = i6;
        if ((i4 & 6) == 0) {
            i7 = i4 | (composerD.changed(o1Var2) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= composerD.changed(o1Var3) ? 32 : 16;
        }
        int i13 = i7;
        if ((i4 & 384) == 0) {
            i8 = i13 | (composerD.R(function2) ? 256 : 128);
        } else {
            i8 = i13;
        }
        int i14 = i8;
        if ((i4 & 3072) == 0) {
            i9 = i14 | (composerD.w(z) ? 2048 : 1024);
        } else {
            i9 = i14;
        }
        if ((i4 & 24576) == 0) {
            i9 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i9 |= composerD.R(function1) ? 131072 : 65536;
        }
        int i15 = i9;
        if (composerD.g(((i12 & 306783379) == 306783378 && (74899 & i15) == 74898) ? false : true, i12 & 1)) {
            Modifier modifier4 = i11 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-483720687, i12, i15, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImage (MediaStoryImage.kt:57)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var4 = (o1) objO;
            u2.d0 d0VarI = p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier4);
            w2.g.a aVar2 = w2.g.y0;
            Modifier modifier5 = modifier4;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            Modifier modifierD = g3.d(Modifier.a, 0.0f, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
            int i16 = i12 & 29360128;
            boolean z2 = i16 == 8388608;
            Object objO2 = composerD.O();
            if (z2 || objO2 == aVar.a()) {
                objO2 = new a(o1Var);
                composerD.I(objO2);
            }
            Modifier modifierC = t0.c(modifierD, unit, (PointerInputEventHandler) objO2);
            j1 j1Var = j1.Horizontal;
            int i17 = i12 & 3670016;
            boolean zR = composerD.R(p0Var) | (i17 == 1048576 || ((i12 & 2097152) != 0 && composerD.R(bVar))) | (i16 == 8388608) | ((i12 & 1879048192) == 536870912) | ((i15 & 57344) == 16384) | ((i15 & 458752) == 131072);
            Object objO3 = composerD.O();
            if (zR || objO3 == aVar.a()) {
                composer3 = composerD;
                continuation = null;
                obj = new Function1() { // from class: oz.r
                    public final Object invoke(Object obj2) {
                        return w.f(p0Var, bVar, o1Var, j, function0, function1, ((Float) obj2).floatValue());
                    }
                };
                composer3.I(obj);
            } else {
                composer3 = composerD;
                obj = objO3;
                continuation = null;
            }
            boolean z3 = false;
            v0 v0VarJ = u0.j((Function1) obj, composer3, 0);
            boolean zR2 = composer3.R((Object) r6);
            if (i17 == 1048576 || ((i12 & 2097152) != 0 && composer3.R(bVar))) {
                z3 = true;
            }
            boolean z4 = zR2 | z3;
            Object objO4 = composer3.O();
            if (z4 || objO4 == aVar.a()) {
                objO4 = new c(p0Var, r7, continuation);
                composer3.I(objO4);
            }
            Modifier modifierI = u0.i(modifierC, v0VarJ, j1Var, false, (m) null, false, (Function3) null, (Function3) objO4, false, 188, (Object) null);
            Object objO5 = composer3.O();
            if (objO5 == aVar.a()) {
                objO5 = new Function1() { // from class: oz.s
                    public final Object invoke(Object obj2) {
                        return w.g((f0) obj2);
                    }
                };
                composer3.I(objO5);
            }
            Composer composer4 = composer3;
            u.a(str, (String) null, d3.u.c(modifierI, (Function1) objO5), (Function1) null, (Function1) null, (y1.e) null, (h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, s1.v.e(-125818550, true, new Function3() { // from class: oz.t
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return w.h(o1Var2, o1Var3, function2, str3, i, i2, o1Var4, z, str2, (z) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer3, 54), composer4, ((i12 >> 3) & 14) | 48, 48, 2040);
            composer2 = composer4;
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.u
                public final Object invoke(Object obj2, Object obj3) {
                    return w.j(modifier3, str, str2, str3, i, i2, bVar, o1Var, p0Var, j, o1Var2, o1Var3, function2, z, function0, function1, i3, i4, i5, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(p0 p0Var, z.b bVar, o1 o1Var, long j, Function0 function0, Function0 function1, float f) {
        i.d(p0Var, (CoroutineContext) null, (r0) null, new b(bVar, f, o1Var, j, function0, function1, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(o1 o1Var, o1 o1Var2, Function2 function2, String str, int i, int i2, o1 o1Var3, boolean z, String str2, z zVar, Composer composer, int i3) throws NoWhenBranchMatchedException {
        int i4;
        View view;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(zVar, "$this$SubcomposeAsyncImage");
        if ((i3 & 6) == 0) {
            i4 = i3 | (composer.changed(zVar) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if (composer.g((i4 & 19) != 18, i4 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-125818550, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImage.<anonymous>.<anonymous> (MediaStoryImage.kt:102)");
            }
            View view2 = (View) composer.p(AndroidCompositionLocals_androidKt.k());
            n3 n3VarA = d0.a(zVar.b().x(), (CoroutineContext) null, composer, 0, 1);
            bb.e.c cVarI = i(n3VarA);
            if (cVarI instanceof bb.e.c.a) {
                composer.v(1246202998);
                composer.t();
            } else if (cVarI instanceof bb.e.c.b) {
                composer.v(1246280684);
                o1Var.setValue(Boolean.TRUE);
                o1Var2.setValue(Boolean.FALSE);
                function2.invoke(composer, 0);
                String strB = b3.h.b(j.mobile_order_media_story_count_images, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}, composer, 0);
                Object value = o1Var3.getValue();
                boolean zR = composer.R(view2) | composer.changed(strB);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new d(o1Var3, view2, strB, null);
                    composer.I(objO);
                }
                q0.g(value, (Function2) objO, composer, 0);
                composer.t();
            } else if (cVarI instanceof bb.e.c.c) {
                composer.v(1247063248);
                o1Var.setValue(Boolean.TRUE);
                o1Var2.setValue(Boolean.FALSE);
                yu.b.b(kotlin.Function0.e(), i0.b.j(), composer, 54);
                composer.t();
            } else {
                if (!(cVarI instanceof bb.e.c.d)) {
                    composer.v(-652536358);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(1247435186);
                if (!z) {
                    o1Var.setValue(Boolean.FALSE);
                }
                o1Var2.setValue(Boolean.TRUE);
                i2.d dVarB = i(n3VarA).b();
                if (dVarB == null) {
                    composer.v(1247618705);
                    composer.t();
                    view = view2;
                    continuation = null;
                } else {
                    composer.v(1247618706);
                    view = view2;
                    continuation = null;
                    y.f(zVar, (Modifier) null, dVarB, (String) null, (y1.e) null, h.a.d(), 0.0f, (androidx.compose.ui.graphics.j0) null, false, composer, (i4 & 14) | 196608, 237);
                    composer.t();
                }
                String strB2 = b3.h.b(j.mobile_order_media_story_count_images, new Object[]{str2 == null ? "" : str2, Integer.valueOf(i), Integer.valueOf(i2)}, composer, 0);
                Object value2 = o1Var3.getValue();
                boolean zR2 = composer.R(view) | composer.changed(strB2);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new e(o1Var3, view, strB2, continuation);
                    composer.I(objO2);
                }
                q0.g(value2, (Function2) objO2, composer, 0);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    private static final bb.e.c i(n3<? extends bb.e.c> n3Var) {
        return (bb.e.c) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Modifier modifier, String str, String str2, String str3, int i, int i2, z.b bVar, o1 o1Var, p0 p0Var, long j, o1 o1Var2, o1 o1Var3, Function2 function2, boolean z, Function0 function0, Function0 function1, int i3, int i4, int i5, Composer composer, int i6) {
        e(modifier, str, str2, str3, i, i2, bVar, o1Var, p0Var, j, o1Var2, o1Var3, function2, z, function0, function1, composer, k2.a(i3 | 1), k2.a(i4), i5);
        return Unit.INSTANCE;
    }
}
