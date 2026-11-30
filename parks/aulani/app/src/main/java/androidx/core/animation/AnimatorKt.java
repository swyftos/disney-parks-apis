package androidx.core.animation;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Animator.kt */
/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\t\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\n\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u000b\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a-\u0010\f\u001a\u00020\r*\u00020\u00022!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u001a-\u0010\u000e\u001a\u00020\r*\u00020\u00022!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004\u001a¡\u0001\u0010\u000f\u001a\u00020\u0001*\u00020\u00022#\b\u0006\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001aT\u0010\u0014\u001a\u00020\r*\u00020\u00022#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004¨\u0006\u0017"}, d2 = {"doOnEnd", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animator", "", "doOnStart", "doOnCancel", "doOnRepeat", "doOnResume", "Landroid/animation/Animator$AnimatorPauseListener;", "doOnPause", "addListener", "onEnd", "onStart", "onCancel", "onRepeat", "addPauseListener", "onResume", "onPause", "core-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class AnimatorKt {
    public static final android.animation.Animator.AnimatorPauseListener doOnResume(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1) {
        return addPauseListener$default(animator, function1, null, 2, null);
    }

    public static final android.animation.Animator.AnimatorPauseListener doOnPause(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1) {
        return addPauseListener$default(animator, null, function1, 1, null);
    }

    public static /* synthetic */ android.animation.Animator.AnimatorListener addListener$default(android.animation.Animator animator, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<android.animation.Animator, Unit>() { // from class: androidx.core.animation.AnimatorKt.addListener.1
                public final void invoke(android.animation.Animator animator2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((android.animation.Animator) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function2 = new Function1<android.animation.Animator, Unit>() { // from class: androidx.core.animation.AnimatorKt.addListener.2
                public final void invoke(android.animation.Animator animator2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((android.animation.Animator) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function3 = new Function1<android.animation.Animator, Unit>() { // from class: androidx.core.animation.AnimatorKt.addListener.3
                public final void invoke(android.animation.Animator animator2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((android.animation.Animator) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function4 = new Function1<android.animation.Animator, Unit>() { // from class: androidx.core.animation.AnimatorKt.addListener.4
                public final void invoke(android.animation.Animator animator2) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((android.animation.Animator) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(function4, function1, function3, function2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static final android.animation.Animator.AnimatorListener addListener(android.animation.Animator animator, Function1<? super android.animation.Animator, Unit> function1, Function1<? super android.animation.Animator, Unit> function2, Function1<? super android.animation.Animator, Unit> function3, Function1<? super android.animation.Animator, Unit> function4) {
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(function4, function1, function3, function2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static /* synthetic */ android.animation.Animator.AnimatorPauseListener addPauseListener$default(android.animation.Animator animator, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: androidx.core.animation.AnimatorKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return AnimatorKt.addPauseListener$lambda$0((android.animation.Animator) obj2);
                }
            };
        }
        if ((i & 2) != 0) {
            function2 = new Function1() { // from class: androidx.core.animation.AnimatorKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return AnimatorKt.addPauseListener$lambda$1((android.animation.Animator) obj2);
                }
            };
        }
        return addPauseListener(animator, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPauseListener$lambda$0(android.animation.Animator animator) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPauseListener$lambda$1(android.animation.Animator animator) {
        return Unit.INSTANCE;
    }

    public static final android.animation.Animator.AnimatorPauseListener addPauseListener(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1, final Function1<? super android.animation.Animator, Unit> function2) {
        android.animation.Animator.AnimatorPauseListener animatorPauseListener = new android.animation.Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(android.animation.Animator animator2) {
                function2.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(android.animation.Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addPauseListener(animatorPauseListener);
        return animatorPauseListener;
    }

    public static final android.animation.Animator.AnimatorListener doOnEnd(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(android.animation.Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorListener doOnStart(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(android.animation.Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorListener doOnCancel(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(android.animation.Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final android.animation.Animator.AnimatorListener doOnRepeat(android.animation.Animator animator, final Function1<? super android.animation.Animator, Unit> function1) {
        android.animation.Animator.AnimatorListener animatorListener = new android.animation.Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(android.animation.Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(android.animation.Animator animator2) {
                function1.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
