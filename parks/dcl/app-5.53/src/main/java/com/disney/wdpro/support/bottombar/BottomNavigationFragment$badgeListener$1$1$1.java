package com.disney.wdpro.support.bottombar;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.views.BottomBarImageView;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: BottomNavigationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1", f = "BottomNavigationFragment.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
final class BottomNavigationFragment$badgeListener$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSet;
    final /* synthetic */ View $tab;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BottomNavigationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomNavigationFragment$badgeListener$1$1$1(View view, BottomNavigationFragment bottomNavigationFragment, boolean z, Continuation<? super BottomNavigationFragment$badgeListener$1$1$1> continuation) {
        super(2, continuation);
        this.$tab = view;
        this.this$0 = bottomNavigationFragment;
        this.$isSet = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BottomNavigationFragment$badgeListener$1$1$1 bottomNavigationFragment$badgeListener$1$1$1 = new BottomNavigationFragment$badgeListener$1$1$1(this.$tab, this.this$0, this.$isSet, continuation);
        bottomNavigationFragment$badgeListener$1$1$1.L$0 = obj;
        return bottomNavigationFragment$badgeListener$1$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.$tab instanceof BottomBarImageView) {
                MutableStateFlow mutableStateFlow = this.this$0.wasBadgeSet;
                final BottomNavigationFragment bottomNavigationFragment = this.this$0;
                final boolean z = this.$isSet;
                final View view = this.$tab;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: BottomNavigationFragment.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1$1$1", f = "BottomNavigationFragment.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ boolean $isSet;
                        final /* synthetic */ View $tab;
                        Object L$0;
                        int label;
                        final /* synthetic */ BottomNavigationFragment this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00401(boolean z, View view, BottomNavigationFragment bottomNavigationFragment, Continuation<? super C00401> continuation) {
                            super(2, continuation);
                            this.$isSet = z;
                            this.$tab = view;
                            this.this$0 = bottomNavigationFragment;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C00401(this.$isSet, this.$tab, this.this$0, continuation);
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object obj) {
                            AppCompatImageView appCompatImageView;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                if (this.$isSet && !((BottomBarImageView) this.$tab).isSelected()) {
                                    AppCompatImageView appCompatImageView2 = (BottomBarImageView) this.$tab;
                                    BottomNavigationFragment bottomNavigationFragment = this.this$0;
                                    this.L$0 = appCompatImageView2;
                                    this.label = 1;
                                    Object badgeMessageForAccessibility = bottomNavigationFragment.getBadgeMessageForAccessibility(this);
                                    if (badgeMessageForAccessibility == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    appCompatImageView = appCompatImageView2;
                                    obj = badgeMessageForAccessibility;
                                }
                                ((BottomBarImageView) this.$tab).setBadged(this.$isSet);
                                return Unit.INSTANCE;
                            }
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            appCompatImageView = (BottomBarImageView) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            appCompatImageView.announceForAccessibility((CharSequence) obj);
                            BottomBarViewModel bottomBarViewModel = this.this$0.viewModel;
                            if (bottomBarViewModel == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                bottomBarViewModel = null;
                            }
                            bottomBarViewModel.trackNotificationBadgeImpression();
                            ((BottomBarImageView) this.$tab).setBadged(this.$isSet);
                            return Unit.INSTANCE;
                        }
                    }

                    public final Object emit(boolean z2, Continuation<? super Unit> continuation) {
                        if (z2) {
                            BuildersKt.launch$default(coroutineScope, LifecycleOwnerKt.getLifecycleScope(bottomNavigationFragment).getCoroutineContext(), (CoroutineStart) null, new C00401(z, view, bottomNavigationFragment, null), 2, (Object) null);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
