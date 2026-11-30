package com.disney.commerce.hkdlcommercelib.features.collectable;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.navigation.n0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;
import com.disney.commerce.hkdlcommercelib.features.collectable.adapter.CollectableListAdapter;
import com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragment;
import com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel;
import com.disney.hkdlcore.extensions.LoadingXKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableListFragment;", "Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "<init>", "()V", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "model", C4Constants.LogDomain.DEFAULT, "goToExperience", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;)V", "openSignInDialog", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/activity/result/ActivityResult;", "result", C4Constants.LogDomain.DEFAULT, "requestCode", "onIntentLauncherResult", "(Landroidx/activity/result/ActivityResult;I)V", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel;", "collectableViewModel$delegate", "Lkotlin/Lazy;", "getCollectableViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel;", "collectableViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter;", "adapter", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter;", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/adapter/CollectableListAdapter;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "refreshListener$delegate", "getRefreshListener", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "refreshListener", "IntentRequest", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableListFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/CollectableListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
public final class CollectableListFragment extends BaseRecyclerViewFragment {
    public static final int $stable = 8;
    private final CollectableListAdapter adapter;

    /* JADX INFO: renamed from: collectableViewModel$delegate, reason: from kotlin metadata */
    private final Lazy collectableViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.j
        public final Object invoke() {
            return CollectableListFragment.collectableViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: refreshListener$delegate, reason: from kotlin metadata */
    private final Lazy refreshListener;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/CollectableListFragment$IntentRequest;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "LOGIN", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum IntentRequest {
        LOGIN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<IntentRequest> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1", f = "CollectableListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$1", f = "CollectableListFragment.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00391 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableListFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$1$1", f = "CollectableListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00401 extends SuspendLambda implements Function2<List<? extends CollectableListItem>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ CollectableListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00401(CollectableListFragment collectableListFragment, Continuation<? super C00401> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00401 c00401 = new C00401(this.this$0, continuation);
                    c00401.L$0 = obj;
                    return c00401;
                }

                public final Object invokeSuspend(Object obj) {
                    List list = (List) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getAdapter().submit(list);
                    return Unit.INSTANCE;
                }

                public final Object invoke(List<CollectableListItem> list, Continuation<? super Unit> continuation) {
                    return create(list, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00391(CollectableListFragment collectableListFragment, Continuation<? super C00391> continuation) {
                super(2, continuation);
                this.this$0 = collectableListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00391(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<List<CollectableListItem>> collectableList = this.this$0.getCollectableViewModel().getCollectableList();
                    C00401 c00401 = new C00401(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(collectableList, c00401, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$2", f = "CollectableListFragment.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableListFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$2$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$2$1", f = "CollectableListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00411 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ CollectableListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00411(CollectableListFragment collectableListFragment, Continuation<? super C00411> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00411 c00411 = new C00411(this.this$0, continuation);
                    c00411.Z$0 = ((Boolean) obj).booleanValue();
                    return c00411;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    boolean z = this.Z$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        LoadingXKt.setLoading(this.this$0, LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                    } else {
                        LoadingXKt.setLoading(this.this$0, LoadingState.Completed.INSTANCE);
                    }
                    this.this$0.getBinding().refresher.setRefreshing(z);
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(CollectableListFragment collectableListFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = collectableListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> loading = this.this$0.getCollectableViewModel().getLoading();
                    C00411 c00411 = new C00411(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(loading, c00411, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$3", f = "CollectableListFragment.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CollectableListFragment this$0;

            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$3$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$onViewCreated$1$3$1", f = "CollectableListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00421 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ CollectableListFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00421(CollectableListFragment collectableListFragment, Continuation<? super C00421> continuation) {
                    super(2, continuation);
                    this.this$0 = collectableListFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00421 c00421 = new C00421(this.this$0, continuation);
                    c00421.Z$0 = ((Boolean) obj).booleanValue();
                    return c00421;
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
                        this.this$0.getCollectableViewModel().consumeFailedState();
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(CollectableListFragment collectableListFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = collectableListFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> succeed = this.this$0.getCollectableViewModel().getSucceed();
                    C00421 c00421 = new C00421(this.this$0, null);
                    this.label = 1;
                    if (ln0.k.l(succeed, c00421, this) == coroutine_suspended) {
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CollectableListFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00391(CollectableListFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(CollectableListFragment.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(CollectableListFragment.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CollectableListFragment() {
        final Function1 function1 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.k
            public final Object invoke(Object obj) {
                return CollectableListFragment.adapter$lambda$0(this.a, (CollectableListItem) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.l
            public final Object invoke(Object obj) {
                return CollectableListFragment.adapter$lambda$1(this.a, (CollectableListItem) obj);
            }
        };
        this.adapter = new CollectableListAdapter(function1, function2) { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$adapter$1
            @Override // com.disney.hkdlcore.views.bases.HKDLBaseAdapter
            public void onClickRoot(HKDLViewHolder hKDLViewHolder, CollectableListItem collectableListItem) {
                Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
                Intrinsics.checkNotNullParameter(collectableListItem, "model");
                n0 n0VarA = androidx.navigation.fragment.c.a(this.this$0);
                CollectableListFragmentDirections.ActionCollectibleListFragmentToCollectableDetailFragment actionCollectibleListFragmentToCollectableDetailFragment = CollectableListFragmentDirections.actionCollectibleListFragmentToCollectableDetailFragment(collectableListItem);
                Intrinsics.checkNotNullExpressionValue(actionCollectibleListFragmentToCollectableDetailFragment, "actionCollectibleListFra…ctableDetailFragment(...)");
                n0VarA.M(actionCollectibleListFragmentToCollectableDetailFragment);
            }
        };
        this.refreshListener = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.m
            public final Object invoke() {
                return CollectableListFragment.refreshListener_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit adapter$lambda$0(CollectableListFragment collectableListFragment, CollectableListItem collectableListItem) {
        Intrinsics.checkNotNullParameter(collectableListItem, "it");
        collectableListFragment.goToExperience(collectableListItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit adapter$lambda$1(CollectableListFragment collectableListFragment, CollectableListItem collectableListItem) {
        Intrinsics.checkNotNullParameter(collectableListItem, "it");
        n0 n0VarA = androidx.navigation.fragment.c.a(collectableListFragment);
        CollectableListFragmentDirections.ActionCollectibleListFragmentToCollectableDetailFragment actionCollectibleListFragmentToCollectableDetailFragment = CollectableListFragmentDirections.actionCollectibleListFragmentToCollectableDetailFragment(collectableListItem);
        Intrinsics.checkNotNullExpressionValue(actionCollectibleListFragmentToCollectableDetailFragment, "actionCollectibleListFra…ctableDetailFragment(...)");
        n0VarA.M(actionCollectibleListFragmentToCollectableDetailFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectableListViewModel collectableViewModel_delegate$lambda$0(CollectableListFragment collectableListFragment) {
        t5.d dVar = new t5.d((t5.a) null, 1, (DefaultConstructorMarker) null);
        dVar.c(u1.a.e, collectableListFragment.requireActivity().getApplication());
        return (CollectableListViewModel) CollectableListViewModel.INSTANCE.getFactory().create(CollectableListViewModel.class, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CollectableListViewModel getCollectableViewModel() {
        return (CollectableListViewModel) this.collectableViewModel.getValue();
    }

    private final void goToExperience(CollectableListItem model) {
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

    private final void openSignInDialog(final CollectableListItem model) {
        FragmentManager supportFragmentManager;
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        new CollectableSignInDialogFragment(model, new CollectableSignInDialogFragmentListener() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment$openSignInDialog$1$1
            @Override // com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener
            public void signIn(CollectableListItem section) {
                Intrinsics.checkNotNullParameter(section, "section");
                this.this$0.getCollectableViewModel().setPendingModel(model);
                Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(this.this$0.requireContext(), (LightBoxNavigationEntry) null).getTarget();
                intent.putExtra("KEY_LOGIN_CHANNEL", CommerceConstants.CHANNEL_CODE_COLLECTABLES);
                CollectableListFragment collectableListFragment = this.this$0;
                Intrinsics.checkNotNull(intent);
                collectableListFragment.launchForResult(intent, CollectableListFragment.IntentRequest.LOGIN.ordinal());
            }

            @Override // com.disney.commerce.hkdlcommercelib.features.collectable.dialog.CollectableSignInDialogFragmentListener
            public void skip(CollectableListItem section) {
                Intrinsics.checkNotNullParameter(section, "section");
                try {
                    this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(model.getActionLink())));
                } catch (ActivityNotFoundException e) {
                    model.getActionLink();
                    e.getLocalizedMessage();
                }
            }
        }).show(supportFragmentManager, CollectableSignInDialogFragment.INSTANCE.getTAG());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwipeRefreshLayout.j refreshListener_delegate$lambda$0(final CollectableListFragment collectableListFragment) {
        return new SwipeRefreshLayout.j() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.n
            public final void onRefresh() {
                CollectableListFragment.refreshListener_delegate$lambda$0$0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshListener_delegate$lambda$0$0(CollectableListFragment collectableListFragment) {
        CollectableListViewModel collectableViewModel = collectableListFragment.getCollectableViewModel();
        Context contextRequireContext = collectableListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        collectableViewModel.fetch(contextRequireContext);
    }

    public String getAnalyticsPageName() {
        return "CollectibleListFragment";
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment
    public SwipeRefreshLayout.j getRefreshListener() {
        return (SwipeRefreshLayout.j) this.refreshListener.getValue();
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onIntentLauncherResult(ActivityResult result, int requestCode) {
        CollectableListItem pendingModel;
        Intrinsics.checkNotNullParameter(result, "result");
        super.onIntentLauncherResult(result, requestCode);
        if (requestCode == IntentRequest.LOGIN.ordinal()) {
            if (result.b() == -1 && (pendingModel = getCollectableViewModel().getPendingModel()) != null) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(pendingModel.getActionLink())));
            }
            getCollectableViewModel().setPendingModel(null);
        }
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().toolBar.setNavbarType(new NavbarType.Back(ViewKt.localize((Fragment) this, "collectible_listing.title.text"), false, null, 6, null));
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        getCollectableViewModel().fetchIfReady(this);
    }

    @Override // com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment
    public CollectableListAdapter getAdapter() {
        return this.adapter;
    }
}
