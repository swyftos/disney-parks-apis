package com.amplitude.android.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.amplitude.android.internal.locators.ViewTargetLocator;
import com.amplitude.common.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J@\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/amplitude/android/internal/ViewHierarchyScanner;", "", "()V", "findTarget", "Lcom/amplitude/android/internal/ViewTarget;", "Landroid/view/View;", "targetPosition", "Lkotlin/Pair;", "", "viewTargetLocators", "", "Lcom/amplitude/android/internal/locators/ViewTargetLocator;", "targetType", "Lcom/amplitude/android/internal/ViewTarget$Type;", "logger", "Lcom/amplitude/common/Logger;", "findTargetWithLocators", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewHierarchyScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewHierarchyScanner.kt\ncom/amplitude/android/internal/ViewHierarchyScanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1#2:97\n1747#3,3:98\n*S KotlinDebug\n*F\n+ 1 ViewHierarchyScanner.kt\ncom/amplitude/android/internal/ViewHierarchyScanner\n*L\n78#1:98,3\n*E\n"})
public final class ViewHierarchyScanner {

    @NotNull
    public static final ViewHierarchyScanner INSTANCE = new ViewHierarchyScanner();

    private ViewHierarchyScanner() {
    }

    /* JADX INFO: renamed from: com.amplitude.android.internal.ViewHierarchyScanner$findTarget$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Logger $logger;
        final /* synthetic */ Pair $targetPosition;
        final /* synthetic */ ViewTarget.Type $targetType;
        final /* synthetic */ View $this_findTarget;
        final /* synthetic */ List $viewTargetLocators;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(View view, Logger logger, Pair pair, ViewTarget.Type type, List list, Continuation continuation) {
            super(2, continuation);
            this.$this_findTarget = view;
            this.$logger = logger;
            this.$targetPosition = pair;
            this.$targetType = type;
            this.$viewTargetLocators = list;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_findTarget, this.$logger, this.$targetPosition, this.$targetType, this.$viewTargetLocators, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Looper mainLooper;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Handler handler = this.$this_findTarget.getHandler();
                if ((handler == null || (mainLooper = handler.getLooper()) == null) && (mainLooper = Looper.getMainLooper()) == null) {
                    this.$logger.error("Unable to get main looper");
                    return null;
                }
                if (Intrinsics.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                    return ViewHierarchyScanner.INSTANCE.findTargetWithLocators(this.$this_findTarget, this.$targetPosition, this.$targetType, this.$viewTargetLocators, this.$logger);
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C00191 c00191 = new C00191(this.$this_findTarget, this.$targetPosition, this.$targetType, this.$viewTargetLocators, this.$logger, null);
                this.label = 1;
                obj = BuildersKt.withContext(main, c00191, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (ViewTarget) obj;
        }

        /* JADX INFO: renamed from: com.amplitude.android.internal.ViewHierarchyScanner$findTarget$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00191 extends SuspendLambda implements Function2 {
            final /* synthetic */ Logger $logger;
            final /* synthetic */ Pair $targetPosition;
            final /* synthetic */ ViewTarget.Type $targetType;
            final /* synthetic */ View $this_findTarget;
            final /* synthetic */ List $viewTargetLocators;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00191(View view, Pair pair, ViewTarget.Type type, List list, Logger logger, Continuation continuation) {
                super(2, continuation);
                this.$this_findTarget = view;
                this.$targetPosition = pair;
                this.$targetType = type;
                this.$viewTargetLocators = list;
                this.$logger = logger;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new C00191(this.$this_findTarget, this.$targetPosition, this.$targetType, this.$viewTargetLocators, this.$logger, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return ViewHierarchyScanner.INSTANCE.findTargetWithLocators(this.$this_findTarget, this.$targetPosition, this.$targetType, this.$viewTargetLocators, this.$logger);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @JvmStatic
    @Nullable
    public static final ViewTarget findTarget(@NotNull View view, @NotNull Pair<Float, Float> pair, @NotNull List<? extends ViewTargetLocator> list, @NotNull ViewTarget.Type type, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(pair, "targetPosition");
        Intrinsics.checkNotNullParameter(list, "viewTargetLocators");
        Intrinsics.checkNotNullParameter(type, "targetType");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return (ViewTarget) BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(view, logger, pair, type, list, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTarget findTargetWithLocators(View view, Pair pair, ViewTarget.Type type, List list, Logger logger) {
        boolean z;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(view);
        ViewTarget viewTarget = null;
        while (!arrayDeque.isEmpty()) {
            try {
                View view2 = (View) arrayDeque.removeFirst();
                if (view2 instanceof ViewGroup) {
                    CollectionsKt.addAll(arrayDeque, ViewGroupKt.getChildren((ViewGroup) view2));
                }
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ViewTarget viewTargetLocate = ((ViewTargetLocator) it.next()).locate(view2, pair, type);
                        if (viewTargetLocate == null) {
                            viewTargetLocate = viewTarget;
                            z = false;
                        } else {
                            if (type != ViewTarget.Type.Clickable) {
                                return viewTargetLocate;
                            }
                            z = true;
                        }
                        if (z) {
                            viewTarget = viewTargetLocate;
                            break;
                        }
                        viewTarget = viewTargetLocate;
                    }
                }
            } catch (NoSuchElementException unused) {
                logger.error("Unable to get view from queue");
            }
        }
        return viewTarget;
    }
}
