package com.disney.commerce.hkdlcommercelib.features.collectable;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.navigation.n0;
import androidx.navigation.v1;
import androidx.navigation.z;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceCollectableDetailFragmentBinding;
import com.disney.commerce.hkdlcommercelib.features.collectable.adapter.CollectableDetailBadgeAdapter;
import com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragment;
import com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableItem;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0005*\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCollectableDetailFragmentBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "handleScroll", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "model", "goToExperience", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;)V", "openSignInDialog", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCollectableDetailFragmentBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceCollectableDetailFragmentBinding;)V", "Landroidx/activity/result/ActivityResult;", "result", C4Constants.LogDomain.DEFAULT, "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragmentArgs;", "args", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel;", "collectableDetailViewModel$delegate", "Lkotlin/Lazy;", "getCollectableDetailViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel;", "collectableDetailViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter;", "collectableAdapter", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableDetailBadgeAdapter;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n42#2,3:213\n1#3:216\n*S KotlinDebug\n*F\n+ 1 CollectableDetailFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/CollectableDetailFragment\n*L\n38#1:213,3\n*E\n"})
public final class CollectableDetailFragment extends HKDLBaseFragment<CommerceCollectableDetailFragmentBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(CollectableDetailFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m166invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: collectableDetailViewModel$delegate, reason: from kotlin metadata */
    private final Lazy collectableDetailViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.a
        public final Object invoke() {
            return CollectableDetailFragment.collectableDetailViewModel_delegate$lambda$0(this.a);
        }
    });
    private final CollectableDetailBadgeAdapter collectableAdapter = new CollectableDetailBadgeAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.b
        public final Object invoke(Object obj) {
            return CollectableDetailFragment.collectableAdapter$lambda$0(this.a, (CollectableItem) obj);
        }
    });

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3", f = "CollectableDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$1", f = "CollectableDetailFragment.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$1$1", f = "CollectableDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @Instrumented
            static final class C00371 extends SuspendLambda implements Function2<CollectableListItem, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CollectableDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00371(CollectableDetailFragment collectableDetailFragment, Continuation<? super C00371> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableDetailFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invokeSuspend$lambda$0$0(CollectableDetailFragment collectableDetailFragment, View view) {
                    v1 v1VarA = androidx.navigation.fragment.c.a(collectableDetailFragment);
                    if (v1VarA instanceof v1) {
                        NavigationController.popBackStack(v1VarA);
                    } else {
                        v1VarA.S();
                    }
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00371 c00371 = new C00371(this.this$0, continuation);
                    c00371.L$0 = obj;
                    return c00371;
                }

                public final Object invoke(CollectableListItem collectableListItem, Continuation<? super Unit> continuation) {
                    return create(collectableListItem, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    final CollectableListItem collectableListItem = (CollectableListItem) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (collectableListItem != null) {
                        final CollectableDetailFragment collectableDetailFragment = this.this$0;
                        collectableDetailFragment.getBinding().toolBar.setNavbarType(new NavbarType.Back(collectableListItem.getTitle(), false, null, 6, null));
                        collectableDetailFragment.getBinding().toolBar.setVisibility(8);
                        String detailImageUrl = collectableListItem.getDetailImageUrl();
                        ImageView imageView = collectableDetailFragment.getBinding().imageViewBackground;
                        Intrinsics.checkNotNullExpressionValue(imageView, "imageViewBackground");
                        v80.k.b(detailImageUrl, imageView, (Integer) null, 4, (Object) null);
                        collectableDetailFragment.getBinding().imageViewBack.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.e
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CollectableDetailFragment.AnonymousClass3.AnonymousClass1.C00371.invokeSuspend$lambda$0$0(collectableDetailFragment, view);
                            }
                        });
                        collectableDetailFragment.getBinding().buttonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CollectableDetailFragment.access$goToExperience(collectableDetailFragment, collectableListItem);
                            }
                        });
                        collectableDetailFragment.getBinding().buttonBottom.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.g
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CollectableDetailFragment.access$goToExperience(collectableDetailFragment, collectableListItem);
                            }
                        });
                        collectableDetailFragment.collectableAdapter.setCollectables(collectableListItem.getCollectables());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CollectableDetailFragment collectableDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = collectableDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<CollectableListItem> collectableListItem = this.this$0.getCollectableDetailViewModel().getCollectableListItem();
                    C00371 c00371 = new C00371(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(collectableListItem, c00371, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$2", f = "CollectableDetailFragment.kt", i = {}, l = {C4Constants.HttpError.SWITCH_PROTOCOL}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$2$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$2$1", f = "CollectableDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ CollectableDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CollectableDetailFragment collectableDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getBinding().refresher.setRefreshing(z);
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(CollectableDetailFragment collectableDetailFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = collectableDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> loading = this.this$0.getCollectableDetailViewModel().getLoading();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(loading, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$3, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$3", f = "CollectableDetailFragment.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00383 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$3$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment$onViewCreated$3$3$1", f = "CollectableDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ CollectableDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(CollectableDetailFragment collectableDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!z) {
                        r activity = this.this$0.getActivity();
                        if (activity != null) {
                            HKDLCoreApiErrorHelper.INSTANCE.showErrorDialog(activity, ViewKt.localize((Context) activity, "RUNTIME_EXCEPTION"));
                        }
                        this.this$0.getCollectableDetailViewModel().consumeFailedState();
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00383(CollectableDetailFragment collectableDetailFragment, Continuation<? super C00383> continuation) {
                super(2, continuation);
                this.this$0 = collectableDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00383(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> succeed = this.this$0.getCollectableDetailViewModel().getSucceed();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(succeed, anonymousClass1, this) == coroutine_suspended) {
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

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = CollectableDetailFragment.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(CollectableDetailFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(CollectableDetailFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00383(CollectableDetailFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ void access$goToExperience(CollectableDetailFragment collectableDetailFragment, CollectableListItem collectableListItem) {
        collectableDetailFragment.goToExperience(collectableListItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit collectableAdapter$lambda$0(CollectableDetailFragment collectableDetailFragment, CollectableItem collectableItem) {
        Intrinsics.checkNotNullParameter(collectableItem, "it");
        n0 n0VarA = androidx.navigation.fragment.c.a(collectableDetailFragment);
        CollectableDetailFragmentDirections.ActionCollectableDetailFragmentToCollectableRewardFragment actionCollectableDetailFragmentToCollectableRewardFragment = CollectableDetailFragmentDirections.actionCollectableDetailFragmentToCollectableRewardFragment(collectableItem.getCollectableId(), collectableItem.getCreatedDateTime());
        Intrinsics.checkNotNullExpressionValue(actionCollectableDetailFragmentToCollectableRewardFragment, "actionCollectableDetailF…ctableRewardFragment(...)");
        n0VarA.M(actionCollectableDetailFragmentToCollectableRewardFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectableDetailViewModel collectableDetailViewModel_delegate$lambda$0(CollectableDetailFragment collectableDetailFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, collectableDetailFragment.requireActivity().getApplication());
        return (CollectableDetailViewModel) CollectableDetailViewModel.INSTANCE.getFactory().create(CollectableDetailViewModel.class, dVar);
    }

    private final CollectableDetailFragmentArgs getArgs() {
        return (CollectableDetailFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectableDetailViewModel getCollectableDetailViewModel() {
        return (CollectableDetailViewModel) this.collectableDetailViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToExperience(CollectableListItem model) {
        if (StringsKt.isBlank(model.getActionLink())) {
            return;
        }
        if (!HKDLProfileUtils.isLoggedIn(requireContext()).booleanValue()) {
            openSignInDialog(model);
            return;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(model.getActionLink())));
            Unit unit = Unit.INSTANCE;
        } catch (ActivityNotFoundException e) {
            String actionLink = model.getActionLink();
            String localizedMessage = e.getLocalizedMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot start action link ");
            sb.append(actionLink);
            sb.append(", error: ");
            sb.append(localizedMessage);
        }
    }

    private final void handleScroll() {
        getBinding().scrollViewMain.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.c
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                CollectableDetailFragment.handleScroll$lambda$0(this.a, view, i, i2, i3, i4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void handleScroll$lambda$0(CollectableDetailFragment collectableDetailFragment, View view, int i, int i2, int i3, int i4) {
        float f = i2;
        if (f >= 730.0f) {
            collectableDetailFragment.getBinding().toolBar.setVisibility(0);
            collectableDetailFragment.getBinding().imageViewBack.setVisibility(8);
            collectableDetailFragment.getBinding().layoutBottom.setVisibility(0);
        } else {
            collectableDetailFragment.getBinding().toolBar.setVisibility(8);
            collectableDetailFragment.getBinding().imageViewBack.setVisibility(0);
            collectableDetailFragment.getBinding().layoutBottom.setVisibility(8);
        }
        if (f >= 730.0f) {
            collectableDetailFragment.getBinding().toolBar.setVisibility(0);
            collectableDetailFragment.getBinding().layoutBottom.setVisibility(0);
            collectableDetailFragment.getBinding().imageViewBack.setVisibility(8);
            collectableDetailFragment.getBinding().toolBar.setAlpha(1.0f);
            collectableDetailFragment.getBinding().layoutBottom.setAlpha(1.0f);
            collectableDetailFragment.getBinding().imageViewBack.setAlpha(BitmapDescriptorFactory.HUE_RED);
            return;
        }
        if (680.0f > f || f > 730.0f) {
            collectableDetailFragment.getBinding().toolBar.setVisibility(8);
            collectableDetailFragment.getBinding().imageViewBack.setVisibility(0);
            collectableDetailFragment.getBinding().layoutBottom.setVisibility(8);
            collectableDetailFragment.getBinding().toolBar.setAlpha(BitmapDescriptorFactory.HUE_RED);
            collectableDetailFragment.getBinding().layoutBottom.setAlpha(BitmapDescriptorFactory.HUE_RED);
            collectableDetailFragment.getBinding().imageViewBack.setAlpha(1.0f);
            return;
        }
        collectableDetailFragment.getBinding().toolBar.setVisibility(0);
        collectableDetailFragment.getBinding().layoutBottom.setVisibility(0);
        collectableDetailFragment.getBinding().imageViewBack.setVisibility(0);
        float f2 = (f - 680.0f) / 50.0f;
        collectableDetailFragment.getBinding().toolBar.setAlpha(f2);
        collectableDetailFragment.getBinding().layoutBottom.setAlpha(f2);
        collectableDetailFragment.getBinding().imageViewBack.setAlpha(1.0f - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(CollectableDetailFragment collectableDetailFragment) {
        CollectableDetailViewModel collectableDetailViewModel = collectableDetailFragment.getCollectableDetailViewModel();
        Context contextRequireContext = collectableDetailFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        collectableDetailViewModel.fetch(contextRequireContext);
    }

    private final void openSignInDialog(final CollectableListItem model) {
        FragmentManager supportFragmentManager;
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        new CollectableSignInDialogFragment(model, new CollectableSignInDialogFragmentListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment.openSignInDialog.1
            @Override // com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener
            public void signIn(CollectableListItem section) {
                Intrinsics.checkNotNullParameter(section, "section");
                CollectableDetailFragment.this.getCollectableDetailViewModel().setPendingModel(section);
                Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(CollectableDetailFragment.this.requireContext(), (LightBoxNavigationEntry) null).getTarget();
                intent.putExtra("KEY_LOGIN_CHANNEL", CommerceConstants.CHANNEL_CODE_COLLECTABLES);
                CollectableDetailFragment collectableDetailFragment = CollectableDetailFragment.this;
                Intrinsics.checkNotNull(intent);
                collectableDetailFragment.launchForResult(intent, CollectableListFragment.IntentRequest.LOGIN.ordinal());
            }

            @Override // com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener
            public void skip(CollectableListItem section) {
                Intrinsics.checkNotNullParameter(section, "section");
                try {
                    CollectableDetailFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(model.getActionLink())));
                } catch (ActivityNotFoundException e) {
                    model.getActionLink();
                    e.getLocalizedMessage();
                }
            }
        }).show(supportFragmentManager, CollectableSignInDialogFragment.INSTANCE.getTAG());
    }

    public String getAnalyticsPageName() {
        return "CollectableDetailFragment";
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        CollectableListItem pendingModel;
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        if (requestCode == CollectableListFragment.IntentRequest.LOGIN.ordinal()) {
            if (result.b() == -1 && (pendingModel = getCollectableDetailViewModel().getPendingModel()) != null) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(pendingModel.getActionLink())));
            }
            getCollectableDetailViewModel().setPendingModel(null);
        }
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceCollectableDetailFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceCollectableDetailFragmentBinding commerceCollectableDetailFragmentBindingInflate = CommerceCollectableDetailFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceCollectableDetailFragmentBindingInflate, "inflate(...)");
        return commerceCollectableDetailFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceCollectableDetailFragmentBinding commerceCollectableDetailFragmentBinding) {
        Intrinsics.checkNotNullParameter(commerceCollectableDetailFragmentBinding, "<this>");
        getBinding().buttonBottom.setText(ViewKt.localize((Fragment) this, "collectible_detail.action_button.text"));
        getBinding().buttonPlay.setText(ViewKt.localize((Fragment) this, "collectible_detail.action_button.text"));
        getBinding().textViewMemories.setText(ViewKt.localize((Fragment) this, "collectible_detail.collectible_list.title.text"));
        getBinding().textViewCompletion.setText(ViewKt.localize((Fragment) this, "collectible_detail.collectible_list.progress.text"));
        getBinding().recyclerViewBadge.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        getBinding().recyclerViewBadge.setAdapter(this.collectableAdapter);
        getBinding().recyclerViewBadge.s(new RecyclerView.p() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment.onViewCreated.1
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.b0 state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(outRect.left, outRect.top, outRect.right, (int) ((8 * Resources.getSystem().getDisplayMetrics().density) + 0.5f));
            }
        });
        handleScroll();
        CollectableListItem model = getArgs().getModel();
        if (model == null) {
            model = null;
        }
        if (model != null) {
            getCollectableDetailViewModel().setCollectableListItem(model);
            commerceCollectableDetailFragmentBinding.refresher.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.d
                public final void onRefresh() {
                    CollectableDetailFragment.onViewCreated$lambda$0$0(this.a);
                }
            });
        }
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass3(null), 3, (Object) null);
        getCollectableDetailViewModel().fetchIfReady(this);
    }
}
