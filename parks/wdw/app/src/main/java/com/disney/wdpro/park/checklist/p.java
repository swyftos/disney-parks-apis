package com.disney.wdpro.park.checklist;

import android.content.Context;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.park.z6;
import d40.TabDataDto;
import d40.TabDto;
import d40.UiDto;
import e40.ChecklistModel;
import e40.Group;
import e40.Item;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 g2\u00020\u0001:\u0001hB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001a¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010'0%0$¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001a¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u001a¢\u0006\u0004\b/\u0010.J\u0017\u00101\u001a\u00020\u001a2\b\u00100\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u001a2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u001a2\b\u00100\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b7\u00102J\u0017\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b9\u0010:J\u001d\u0010>\u001a\u00020!2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u000203¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u00020!2\u0006\u00100\u001a\u00020\u001a2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020;0@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020!¢\u0006\u0004\bD\u0010EJ\u0013\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001a0F¢\u0006\u0004\bG\u0010HJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001a0F¢\u0006\u0004\bI\u0010HJ%\u0010M\u001a\u00020!2\u0006\u00100\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u000203¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020!¢\u0006\u0004\bO\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010UR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010VR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010WR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010XR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010YR*\u0010Z\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010'0%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001a0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001a0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010]R\u0016\u0010_\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010f¨\u0006i"}, d2 = {"Lcom/disney/wdpro/park/checklist/p;", "Landroidx/lifecycle/r1;", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "<init>", "(Lkotlinx/coroutines/l0;Landroid/content/Context;Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dash/dash_secure/k;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/dash/util/d;)V", "Ld40/r;", "tab", "", "y", "(Ld40/r;)Ljava/lang/String;", "id", "C", "(Ljava/lang/String;)Ld40/r;", d40.a.SAMPLE_ID_KEY, "", "I", "(Ljava/lang/String;)V", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "Le40/a;", "Lcom/disney/wdpro/park/checklist/c;", "t", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/checklist/b;", "u", "()Lcom/disney/wdpro/park/checklist/b;", "w", "()Ljava/lang/String;", "A", HubCampaignActivity.TAB_ID, "D", "(Ljava/lang/String;)Ljava/lang/String;", "", com.disney.wdpro.park.analytics.a.STATUS, "E", "(Z)Ljava/lang/String;", "x", "", "B", "(Ljava/lang/String;)Ljava/lang/Integer;", "Le40/d;", "item", "checked", "F", "(Le40/d;Z)V", "", "visibleItems", "J", "(Ljava/lang/String;Ljava/util/List;)V", "onStop", "()V", "", "z", "()Ljava/util/Set;", "v", "Le40/c;", "group", "isExpanded", "G", "(Ljava/lang/String;Le40/c;Z)V", "H", "Lkotlinx/coroutines/l0;", "Landroid/content/Context;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/dash/dash_secure/e;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dash/dash_secure/k;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/dash/util/d;", d40.a.DOC_TYPE_VALUE, "Landroidx/lifecycle/r0;", "exploreSelections", "Ljava/util/Set;", "completeSelections", "checklistAnalytics", "Lcom/disney/wdpro/park/checklist/b;", "Ld40/e;", "repo", "Ld40/e;", "Lcom/disney/wdpro/park/checklist/n;", "checklistMapper", "Lcom/disney/wdpro/park/checklist/n;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistViewModel.kt\ncom/disney/wdpro/park/checklist/ChecklistViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
public final class p extends r1 {

    @NotNull
    public static final String CHECKBOX_ACTION = "checkbox:action";

    @NotNull
    public static final String COMPLETED_TAB_ID = "completed";

    @NotNull
    public static final String CONTENT_ACTION = "content:action";

    @NotNull
    public static final String CTA_ACTION = "cta:action";

    @NotNull
    public static final String ERROR_ACTION = "error:action";

    @NotNull
    public static final String EXPLORE_TAB_ID = "explore";

    @NotNull
    public static final String IMPRESSION_ACTION = "impression:action";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final com.disney.wdpro.dash.util.d cbAuthStorage;

    @NotNull
    private final r0<Pair<ChecklistModel, ChecklistError>> checklist;

    @NotNull
    private com.disney.wdpro.park.checklist.b checklistAnalytics;
    private n checklistMapper;

    @NotNull
    private final Set<String> completeSelections;

    @NotNull
    private final Context context;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.e dashSecureConfig;

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.k dashSecureManager;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.m dbManager;

    @NotNull
    private final Set<String> exploreSelections;

    @NotNull
    private final w publicDB;
    private d40.e repo;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistViewModel$onCheckedStatusChange$1", f = "ChecklistViewModel.kt", i = {}, l = {137, 139}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $checked;
        final /* synthetic */ Item $item;
        int label;
        final /* synthetic */ p this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, p pVar, Item item, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$checked = z;
            this.this$0 = pVar;
            this.$item = item;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$checked, this.this$0, this.$item, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            if (r6 == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
        
            if (r6 == r0) goto L26;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                n nVar = null;
                if (this.$checked) {
                    n nVar2 = this.this$0.checklistMapper;
                    if (nVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("checklistMapper");
                    } else {
                        nVar = nVar2;
                    }
                    String id = this.$item.getId();
                    this.label = 1;
                    obj = nVar.o(id, this);
                } else {
                    n nVar3 = this.this$0.checklistMapper;
                    if (nVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("checklistMapper");
                    } else {
                        nVar = nVar3;
                    }
                    String id2 = this.$item.getId();
                    this.label = 2;
                    obj = nVar.C(id2, this);
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                ((Boolean) obj).getClass();
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Boolean) obj).getClass();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistViewModel$onStop$1", f = "ChecklistViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p.this.checklistAnalytics.m();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistViewModel$setSampleId$1", f = "ChecklistViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                n nVar = p.this.checklistMapper;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistMapper");
                    nVar = null;
                }
                this.label = 1;
                if (nVar.x(this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistViewModel$setSampleId$2", f = "ChecklistViewModel.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                n nVar = p.this.checklistMapper;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistMapper");
                    nVar = null;
                }
                this.label = 1;
                if (nVar.F(this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistViewModel$trackCardsImpression$1", f = "ChecklistViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tabId;
        final /* synthetic */ List<Item> $visibleItems;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, List<Item> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$tabId = str;
            this.$visibleItems = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new f(this.$tabId, this.$visibleItems, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p.this.checklistAnalytics.B(this.$tabId, this.$visibleItems);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public p(@NotNull l0 l0Var, @NotNull Context context, @Named("finderDB") @NotNull w wVar, @NotNull com.disney.wdpro.dash.couchbase.m mVar, @NotNull com.disney.wdpro.dash.dash_secure.e eVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.dash.dash_secure.k kVar, @NotNull com.disney.wdpro.analytics.k kVar2, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.dash.util.d dVar) {
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wVar, "publicDB");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(eVar, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(kVar, "dashSecureManager");
        Intrinsics.checkNotNullParameter(kVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dVar, "cbAuthStorage");
        this.coroutineDispatcher = l0Var;
        this.context = context;
        this.publicDB = wVar;
        this.dbManager = mVar;
        this.dashSecureConfig = eVar;
        this.authenticationManager = authenticationManager;
        this.dashSecureManager = kVar;
        this.analyticsHelper = kVar2;
        this.appVersionUtils = aVar;
        this.cbAuthStorage = dVar;
        r0<Pair<ChecklistModel, ChecklistError>> r0Var = new r0<>();
        this.checklist = r0Var;
        this.exploreSelections = new LinkedHashSet();
        this.completeSelections = new LinkedHashSet();
        this.checklistAnalytics = new com.disney.wdpro.park.checklist.b(kVar2, r0Var);
    }

    private final TabDto C(String id) {
        ChecklistModel checklistModel;
        UiDto ui;
        TabDataDto tabData;
        List<TabDto> listC;
        Pair pair = (Pair) this.checklist.getValue();
        Object obj = null;
        if (pair == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (ui = checklistModel.getUi()) == null || (tabData = ui.getTabData()) == null || (listC = tabData.c()) == null) {
            return null;
        }
        for (Object obj2 : listC) {
            if (Intrinsics.areEqual(((TabDto) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (TabDto) obj;
    }

    private final String y(TabDto tab) {
        String counterFormat;
        String id;
        Integer numB;
        String str = null;
        if (tab != null && (counterFormat = tab.getCounterFormat()) != null && (id = tab.getId()) != null && (numB = B(id)) != null) {
            int iIntValue = numB.intValue();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(counterFormat, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return str == null ? "" : str;
    }

    @NotNull
    public final String A() {
        return "explore";
    }

    @Nullable
    public final Integer B(@NotNull String id) {
        Pair pair;
        ChecklistModel checklistModel;
        List<Group> listA;
        ChecklistModel checklistModel2;
        List<Group> listB;
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, "explore")) {
            Pair pair2 = (Pair) this.checklist.getValue();
            if (pair2 == null || (checklistModel2 = (ChecklistModel) pair2.getFirst()) == null || (listB = checklistModel2.b()) == null) {
                return null;
            }
            return Integer.valueOf(e40.b.a(listB));
        }
        if (!Intrinsics.areEqual(id, "completed") || (pair = (Pair) this.checklist.getValue()) == null || (checklistModel = (ChecklistModel) pair.getFirst()) == null || (listA = checklistModel.a()) == null) {
            return null;
        }
        return Integer.valueOf(e40.b.a(listA));
    }

    @NotNull
    public final String D(@Nullable String tabId) {
        TextDTO title;
        String text = null;
        TabDto tabDtoC = tabId != null ? C(tabId) : null;
        String strY = y(tabDtoC);
        if (tabDtoC != null && (title = tabDtoC.getTitle()) != null) {
            text = title.getText();
        }
        if (text == null) {
            text = "";
        }
        return text + " " + strY;
    }

    @NotNull
    public final String E(boolean status) {
        TextDTO title;
        TabDto tabDtoC = C(status ? w() : A());
        String text = (tabDtoC == null || (title = tabDtoC.getTitle()) == null) ? null : title.getText();
        return text == null ? "" : text;
    }

    public final void F(@NotNull Item item, boolean checked) {
        Intrinsics.checkNotNullParameter(item, "item");
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new b(checked, this, item, null), 2, (Object) null);
    }

    public final void G(@NotNull String tabId, @NotNull Group group, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(group, "group");
        String id = group.getId();
        if (id != null) {
            Set<String> set = Intrinsics.areEqual(tabId, "explore") ? this.exploreSelections : this.completeSelections;
            if (isExpanded) {
                set.add(id);
            } else {
                set.remove(id);
            }
        }
        com.disney.wdpro.park.checklist.b checklistAnalytics = getChecklistAnalytics();
        String id2 = group.getId();
        if (id2 == null) {
            id2 = "MISSING GROUP ID";
        }
        checklistAnalytics.k(tabId, id2, isExpanded);
    }

    public final void H() {
        this.checklistAnalytics.C();
    }

    public final void I(@NotNull String sampleId) {
        d40.e eVar;
        Intrinsics.checkNotNullParameter(sampleId, d40.a.SAMPLE_ID_KEY);
        this.repo = new d40.e(new d40.d().a(sampleId, this.publicDB, this.dbManager, this.dashSecureConfig, this.authenticationManager, this.cbAuthStorage));
        l0 l0Var = this.coroutineDispatcher;
        d40.e eVar2 = this.repo;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repo");
            eVar = null;
        } else {
            eVar = eVar2;
        }
        this.checklistMapper = new n(l0Var, eVar, this.context, this.dashSecureManager, this.checklist, this.appVersionUtils);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(null), 3, (Object) null);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
    }

    public final void J(@NotNull String tabId, @NotNull List<Item> visibleItems) {
        Intrinsics.checkNotNullParameter(tabId, HubCampaignActivity.TAB_ID);
        Intrinsics.checkNotNullParameter(visibleItems, "visibleItems");
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new f(tabId, visibleItems, null), 2, (Object) null);
    }

    public final void onStop() {
        n nVar = null;
        kotlinx.coroutines.i.d(s1.a(this), this.coroutineDispatcher, (kotlinx.coroutines.r0) null, new c(null), 2, (Object) null);
        n nVar2 = this.checklistMapper;
        if (nVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistMapper");
        } else {
            nVar = nVar2;
        }
        nVar.G();
    }

    @NotNull
    public final r0<Pair<ChecklistModel, ChecklistError>> t() {
        return this.checklist;
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final com.disney.wdpro.park.checklist.b getChecklistAnalytics() {
        return this.checklistAnalytics;
    }

    @NotNull
    public final Set<String> v() {
        return this.completeSelections;
    }

    @NotNull
    public final String w() {
        return "completed";
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0048  */
    @NotNull
    public final String x(@Nullable String tabId) {
        String str;
        String string = this.context.getResources().getString(z6.tab_empty_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (tabId != null) {
            String strD = D(tabId);
            Integer numB = B(tabId);
            if (numB != null) {
                String quantityString = this.context.getResources().getQuantityString(y6.items, numB.intValue());
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                str = strD + " " + quantityString;
                if (str == null) {
                    str = string;
                }
            } else {
                str = string;
            }
            if (str != null) {
                return str;
            }
        }
        return string;
    }

    @NotNull
    public final Set<String> z() {
        return this.exploreSelections;
    }
}
