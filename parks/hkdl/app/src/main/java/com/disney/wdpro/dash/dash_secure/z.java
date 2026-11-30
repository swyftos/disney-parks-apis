package com.disney.wdpro.dash.dash_secure;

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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B5\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/z;", "", "Ljs/e;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "dashSecureRepository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "Lcom/disney/wdpro/dash/dash_secure/a0;", "channelHelper", "<init>", "(Ljs/e;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/a0;)V", "Lln0/i;", "", "", "d", "()Lln0/i;", "Ljs/e;", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/a0;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class z {
    private final a0<DashboardDTO> channelHelper;
    private final Optional<h> dashSecureManager;
    private final js.e<DashboardDTO> dashSecureRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkn0/v;", "", "", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashboardChannelRepository$getDashboardOrder$1", f = "DashboardChannelRepository.kt", i = {0, 0}, l = {46}, m = "invokeSuspend", n = {"$this$callbackFlow", "dao"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDashboardChannelRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardChannelRepository.kt\ncom/disney/wdpro/dash/dash_secure/DashboardChannelRepository$getDashboardOrder$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n774#2:52\n865#2,2:53\n1563#2:55\n1634#2,3:56\n*S KotlinDebug\n*F\n+ 1 DashboardChannelRepository.kt\ncom/disney/wdpro/dash/dash_secure/DashboardChannelRepository$getDashboardOrder$1\n*L\n27#1:52\n27#1:53,2\n28#1:55\n28#1:56,3\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kn0.v<? super List<? extends String>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dash.dash_secure.z$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dash.dash_secure.DashboardChannelRepository$getDashboardOrder$1$1$1", f = "DashboardChannelRepository.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0039a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ kn0.v<List<String>> $$this$callbackFlow;
            final /* synthetic */ List<String> $listOfIds;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0039a(kn0.v<? super List<String>> vVar, List<String> list, Continuation<? super C0039a> continuation) {
                super(2, continuation);
                this.$$this$callbackFlow = vVar;
                this.$listOfIds = list;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0039a(this.$$this$callbackFlow, this.$listOfIds, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kn0.v<List<String>> vVar = this.$$this$callbackFlow;
                    List<String> list = this.$listOfIds;
                    this.label = 1;
                    if (vVar.o(list, this) == coroutine_suspended) {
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
        public static final Unit m(kn0.v vVar, DashboardDTO dashboardDTO, String str) {
            ArrayList arrayList;
            List<DashboardItemDTO> modules;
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
                kotlinx.coroutines.i.d(vVar, (CoroutineContext) null, (r0) null, new C0039a(vVar, arrayList, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(b0 b0Var, DashboardDTO dashboardDTO) {
            b0Var.clearListeners();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o() {
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit p(b0 b0Var) {
            b0Var.clearListeners();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = z.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            final kn0.v vVar = (kn0.v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final b0 b0Var = new b0(z.this.dashSecureRepository, z.this.dashSecureManager, z.this.channelHelper);
                b0Var.onInit(new Function2() { // from class: com.disney.wdpro.dash.dash_secure.v
                    public final Object invoke(Object obj2, Object obj3) {
                        return z.a.m(vVar, (DashboardDTO) obj2, (String) obj3);
                    }
                }, new Function1() { // from class: com.disney.wdpro.dash.dash_secure.w
                    public final Object invoke(Object obj2) {
                        return z.a.n(b0Var, (DashboardDTO) obj2);
                    }
                }, new Function0() { // from class: com.disney.wdpro.dash.dash_secure.x
                    public final Object invoke() {
                        return z.a.o();
                    }
                });
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.dash.dash_secure.y
                    public final Object invoke() {
                        return z.a.p(b0Var);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(b0Var);
                this.label = 1;
                if (kn0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(kn0.v<? super List<String>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public z(js.e<DashboardDTO> eVar, Optional<h> optional, a0<DashboardDTO> a0Var) {
        Intrinsics.checkNotNullParameter(eVar, "dashSecureRepository");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        this.dashSecureRepository = eVar;
        this.dashSecureManager = optional;
        this.channelHelper = a0Var;
    }

    public final ln0.i<List<String>> d() {
        return ln0.k.f(new a(null));
    }
}
