package com.disney.ix.container.unity;

import android.content.Context;
import android.content.Intent;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.ix.container.core.BaseNativeContainer;
import com.disney.ix.container.unity.core.LifecycleEvent;
import com.disney.ix.container.unity.core.UnityContainerActivity;
import com.disney.ix.container.unity.core.client.UnityCommunicator;
import com.disney.ix.container.unity.core.config.UnityContainerData;
import com.disney.ix.container.unity.core.service.NotificationServiceInfo;
import com.disney.ix.container.unity.core.service.UnityNotificationService;
import com.disney.ix.container.unity.core.service.UnityService;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: UnityContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/ix/container/unity/UnityContainer;", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "HC", "Lcom/disney/ix/container/core/BaseNativeContainer;", "Lcom/disney/ix/container/unity/core/config/UnityContainerData;", "Lcom/disney/ix/container/unity/NativeUnityContainerConfig;", "Landroid/content/Context;", "context", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "apiManager", "<init>", "(Landroid/content/Context;Lcom/disney/ix/sdk/api/core/ContainerApiManager;)V", "", "id", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "start", "(Ljava/lang/String;Lcom/disney/ix/container/unity/NativeUnityContainerConfig;)V", "data", "respondToContainer", "(Ljava/lang/String;)V", "eventToContainer", "onCloseExperience", "()V", "Landroid/content/Context;", "Lcom/disney/ix/container/unity/core/client/UnityCommunicator;", "communicator", "Lcom/disney/ix/container/unity/core/client/UnityCommunicator;", "Landroid/content/Intent;", "activeService", "Landroid/content/Intent;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/ix/container/unity/core/LifecycleEvent;", "_lifecycleEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/Flow;", "lifecycleEvents", "Lkotlinx/coroutines/flow/Flow;", "getLifecycleEvents", "()Lkotlinx/coroutines/flow/Flow;", "ix-container-unity-android_dclWithMavenRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnityContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnityContainer.kt\ncom/disney/ix/container/unity/UnityContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
public class UnityContainer<HC extends HandlerContext> extends BaseNativeContainer<HC, UnityContainerData, NativeUnityContainerConfig<HC>> {
    private MutableSharedFlow<LifecycleEvent> _lifecycleEvents;
    private Intent activeService;
    private UnityCommunicator communicator;
    private final Context context;
    private final Flow<LifecycleEvent> lifecycleEvents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityContainer(Context context, ContainerApiManager apiManager) {
        super(apiManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.context = context;
        MutableSharedFlow<LifecycleEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._lifecycleEvents = mutableSharedFlowMutableSharedFlow$default;
        this.lifecycleEvents = FlowKt.distinctUntilChanged(FlowKt__ShareKt.shareIn$default(mutableSharedFlowMutableSharedFlow$default, CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), 0, 4, null));
    }

    public void start(String id, final NativeUnityContainerConfig<HC> config) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(config, "config");
        this.context.startService(new Intent(this.context, (Class<?>) UnityService.class));
        UnityCommunicator unityCommunicator = new UnityCommunicator(this.context);
        this.communicator = unityCommunicator;
        unityCommunicator.register();
        UnityCommunicator unityCommunicator2 = this.communicator;
        if (unityCommunicator2 != null) {
            unityCommunicator2.setIncomingRequestHandler(new Function1<String, Unit>(this) { // from class: com.disney.ix.container.unity.UnityContainer.start.2
                final /* synthetic */ UnityContainer<HC> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX INFO: renamed from: com.disney.ix.container.unity.UnityContainer$start$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: UnityContainer.kt */
                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.ix.container.unity.UnityContainer$start$2$1", f = "UnityContainer.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ NativeUnityContainerConfig<HC> $config;
                    final /* synthetic */ String $it;
                    int label;
                    final /* synthetic */ UnityContainer<HC> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(UnityContainer<HC> unityContainer, String str, NativeUnityContainerConfig<HC> nativeUnityContainerConfig, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = unityContainer;
                        this.$it = str;
                        this.$config = nativeUnityContainerConfig;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$it, this.$config, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            UnityContainer<HC> unityContainer = this.this$0;
                            String str = this.$it;
                            HC handlerContext = this.$config.getHandlerContext();
                            this.label = 1;
                            if (unityContainer.handleRequest(str, handlerContext, this) == coroutine_suspended) {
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
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new AnonymousClass1(this.this$0, it, config, null), 3, null);
                }
            });
        }
        UnityCommunicator unityCommunicator3 = this.communicator;
        if (unityCommunicator3 != null) {
            unityCommunicator3.setLifecycleHandler(new Function1<LifecycleEvent, Unit>(this) { // from class: com.disney.ix.container.unity.UnityContainer.start.3
                final /* synthetic */ UnityContainer<HC> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX INFO: renamed from: com.disney.ix.container.unity.UnityContainer$start$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: UnityContainer.kt */
                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.ix.container.unity.UnityContainer$start$3$1", f = "UnityContainer.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ LifecycleEvent $event;
                    int label;
                    final /* synthetic */ UnityContainer<HC> this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(UnityContainer<HC> unityContainer, LifecycleEvent lifecycleEvent, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = unityContainer;
                        this.$event = lifecycleEvent;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$event, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableSharedFlow mutableSharedFlow = ((UnityContainer) this.this$0)._lifecycleEvents;
                            LifecycleEvent lifecycleEvent = this.$event;
                            this.label = 1;
                            if (mutableSharedFlow.emit(lifecycleEvent, this) == coroutine_suspended) {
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
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LifecycleEvent lifecycleEvent) {
                    invoke2(lifecycleEvent);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LifecycleEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), null, null, new AnonymousClass1(this.this$0, event, null), 3, null);
                }
            });
        }
        this.context.startActivity(UnityContainerActivity.INSTANCE.create(this.context, id));
        NotificationServiceInfo notificationServiceInfo = config.getData().getNotificationServiceInfo();
        if (notificationServiceInfo != null) {
            this.activeService = UnityNotificationService.INSTANCE.start(this.context, notificationServiceInfo.getTitle(), notificationServiceInfo.getContentTitle(), notificationServiceInfo.getIcon());
        }
    }

    @Override // com.disney.ix.container.core.BaseContainer
    protected void respondToContainer(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        UnityCommunicator unityCommunicator = this.communicator;
        if (unityCommunicator != null) {
            unityCommunicator.sendResponse(data);
        }
    }

    @Override // com.disney.ix.container.core.BaseContainer
    protected void eventToContainer(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        UnityCommunicator unityCommunicator = this.communicator;
        if (unityCommunicator != null) {
            unityCommunicator.sendEvent(data);
        }
    }

    @Override // com.disney.ix.container.core.BaseNativeContainer
    protected void onCloseExperience() {
        super.onCloseExperience();
        this.context.sendBroadcast(new Intent("KEY_FINISH_UNITY"));
        UnityCommunicator unityCommunicator = this.communicator;
        if (unityCommunicator != null) {
            unityCommunicator.unregister();
        }
        this.communicator = null;
        Intent intent = this.activeService;
        if (intent != null) {
            this.context.stopService(intent);
        }
        this.activeService = null;
    }
}
