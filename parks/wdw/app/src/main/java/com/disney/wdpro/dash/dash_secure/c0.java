package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.facility.dto.DashboardDTO;
import com.disney.wdpro.facility.dto.DashboardItemDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B5\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/c0;", "", "Loo/f;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "dashSecureRepository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/dash/dash_secure/d0;", "channelHelper", "<init>", "(Loo/f;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/d0;)V", "Lpo0/i;", "", "", "d", "()Lpo0/i;", "Loo/f;", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/d0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c0 {

    @Nullable
    private final d0<DashboardDTO> channelHelper;

    @NotNull
    private final Optional<k> dashSecureManager;

    @NotNull
    private final oo.f<DashboardDTO> dashSecureRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Loo0/v;", "", "", "", "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashboardChannelRepository$getDashboardOrder$1", f = "DashboardChannelRepository.kt", i = {0, 0}, l = {46}, m = "invokeSuspend", n = {"$this$callbackFlow", "dao"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDashboardChannelRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardChannelRepository.kt\ncom/disney/wdpro/dash/dash_secure/DashboardChannelRepository$getDashboardOrder$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n774#2:52\n865#2,2:53\n1563#2:55\n1634#2,3:56\n*S KotlinDebug\n*F\n+ 1 DashboardChannelRepository.kt\ncom/disney/wdpro/dash/dash_secure/DashboardChannelRepository$getDashboardOrder$1\n*L\n27#1:52\n27#1:53,2\n28#1:55\n28#1:56,3\n*E\n"})
    static final class a extends SuspendLambda implements Function2<oo0.v<? super List<? extends String>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.dash_secure.c0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashboardChannelRepository$getDashboardOrder$1$1$1", f = "DashboardChannelRepository.kt", i = {}, l = {HybridUtilities.READY_MESSAGE_TIMEOUT_SEC}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0026a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ oo0.v<List<String>> $$this$callbackFlow;
            final /* synthetic */ List<String> $listOfIds;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0026a(oo0.v<? super List<String>> vVar, List<String> list, Continuation<? super C0026a> continuation) {
                super(2, continuation);
                this.$$this$callbackFlow = vVar;
                this.$listOfIds = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0026a(this.$$this$callbackFlow, this.$listOfIds, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    oo0.v<List<String>> vVar = this.$$this$callbackFlow;
                    List<String> list = this.$listOfIds;
                    this.label = 1;
                    if (vVar.r(list, this) == coroutine_suspended) {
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

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit m(oo0.v vVar, DashboardDTO dashboardDTO, String str) {
            ArrayList arrayList;
            List modules;
            if (dashboardDTO == null || (modules = dashboardDTO.getModules()) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : modules) {
                    if (((DashboardItemDTO) obj).getId() != null) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String id = ((DashboardItemDTO) it.next()).getId();
                    Intrinsics.checkNotNull(id);
                    arrayList.add(id);
                }
            }
            if (arrayList != null) {
                arrayList.toString();
                kotlinx.coroutines.i.d(vVar, (CoroutineContext) null, (r0) null, new C0026a(vVar, arrayList, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(e0 e0Var, DashboardDTO dashboardDTO) {
            e0Var.clearListeners();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o() {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit p(e0 e0Var) {
            e0Var.clearListeners();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = c0.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            final oo0.v vVar = (oo0.v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final e0 e0Var = new e0(c0.this.dashSecureRepository, c0.this.dashSecureManager, c0.this.channelHelper);
                e0Var.onInit(new Function2() { // from class: com.disney.wdpro.dash.dash_secure.y
                    public final Object invoke(Object obj2, Object obj3) {
                        return c0.a.m(vVar, (DashboardDTO) obj2, (String) obj3);
                    }
                }, new Function1() { // from class: com.disney.wdpro.dash.dash_secure.z
                    public final Object invoke(Object obj2) {
                        return c0.a.n(e0Var, (DashboardDTO) obj2);
                    }
                }, new Function0() { // from class: com.disney.wdpro.dash.dash_secure.a0
                    public final Object invoke() {
                        return c0.a.o();
                    }
                });
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.dash.dash_secure.b0
                    public final Object invoke() {
                        return c0.a.p(e0Var);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e0Var);
                this.label = 1;
                if (oo0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(oo0.v<? super List<String>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public c0(@NotNull oo.f<DashboardDTO> fVar, @NotNull Optional<k> optional, @Nullable d0<DashboardDTO> d0Var) {
        Intrinsics.checkNotNullParameter(fVar, "dashSecureRepository");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        this.dashSecureRepository = fVar;
        this.dashSecureManager = optional;
        this.channelHelper = d0Var;
    }

    @NotNull
    public final po0.i<List<String>> d() {
        return po0.k.f(new a(null));
    }
}
