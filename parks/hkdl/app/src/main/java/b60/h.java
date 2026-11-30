package b60;

import android.animation.Animator;
import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.r;
import com.disney.wdpro.service.business.APIConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ud.b0;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 -2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002&\u000eJG\u0010\u000e\u001a\u00020\r28\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010)\u001a\u0004\u0018\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lb60/h;", "Landroid/animation/Animator$AnimatorListener;", "Lud/b0;", "", "Lkotlin/Function2;", "Lb60/h$a;", "Lkotlin/ParameterName;", APIConstants.JsonKeys.NAME, "state", "Landroid/animation/Animator;", "animation", "", "action", "", "a", "(Lkotlin/jvm/functions/Function2;)V", "c", "()V", "e", "result", "d", "(Ljava/lang/Throwable;)V", "onAnimationCancel", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "lottieFile", "Ljava/lang/String;", "Lcom/airbnb/lottie/LottieAnimationView;", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "b", "()Lcom/airbnb/lottie/LottieAnimationView;", "Lb60/j;", "lottieAnimationInterface", "Lb60/j;", "isLoaded", "Z", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h implements Animator.AnimatorListener, b0<Throwable> {
    private final Context context;
    private boolean isLoaded;
    private final j lottieAnimationInterface;
    private final String lottieFile;
    private final LottieAnimationView view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lb60/h$a;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "End", "Cancel", "Repeat", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Start,
        End,
        Cancel,
        Repeat;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: b60.h$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lb60/h$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "filePath", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieView", "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lud/b0;", "", "failureListener", "", "pauseOnLoad", "Lb60/h;", "animation", "Lb60/j;", "lottieAnimationInterface", "", "b", "(Landroid/content/Context;Ljava/lang/String;Lcom/airbnb/lottie/LottieAnimationView;Landroid/animation/Animator$AnimatorListener;Lud/b0;ZLb60/h;Lb60/j;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(LottieAnimationView lottieAnimationView, Animator.AnimatorListener animatorListener, boolean z, h hVar, j jVar, ud.j jVar2) {
            lottieAnimationView.setComposition(jVar2);
            if (animatorListener != null) {
                lottieAnimationView.i(animatorListener);
            }
            lottieAnimationView.t();
            if (z) {
                lottieAnimationView.setFrame(0);
                lottieAnimationView.s();
            }
            hVar.c();
            if (jVar != null) {
                jVar.a(hVar);
            }
        }

        public final void b(Context context, String filePath, final LottieAnimationView lottieView, final Animator.AnimatorListener listener, b0<Throwable> failureListener, final boolean pauseOnLoad, final h animation, final j lottieAnimationInterface) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(lottieView, "lottieView");
            Intrinsics.checkNotNullParameter(animation, "animation");
            r rVarJ = v.J(context, filePath);
            rVarJ.d(new b0() { // from class: b60.i
                public final void onResult(Object obj) {
                    h.Companion.c(lottieView, listener, pauseOnLoad, animation, lottieAnimationInterface, (ud.j) obj);
                }
            });
            if (failureListener != null) {
                rVarJ.c(failureListener);
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"b60/h$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ Function2<a, Animator, Boolean> $action;
        final /* synthetic */ h this$0;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super a, ? super Animator, Boolean> function2, h hVar) {
            this.$action = function2;
            this.this$0 = hVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (((Boolean) this.$action.invoke(a.Cancel, animation)).booleanValue()) {
                this.this$0.getView().v(this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (((Boolean) this.$action.invoke(a.End, animation)).booleanValue()) {
                this.this$0.getView().v(this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (((Boolean) this.$action.invoke(a.Repeat, animation)).booleanValue()) {
                this.this$0.getView().v(this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (((Boolean) this.$action.invoke(a.Start, animation)).booleanValue()) {
                this.this$0.getView().v(this);
            }
        }
    }

    public final void a(Function2<? super a, ? super Animator, Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.view.i(new c(action, this));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LottieAnimationView getView() {
        return this.view;
    }

    public void c() {
        this.isLoaded = true;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onResult(Throwable result) {
    }

    public void e() {
        this.view.setRepeatMode(1);
        INSTANCE.b(this.context, this.lottieFile, this.view, this, this, false, this, this.lottieAnimationInterface);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }
}
