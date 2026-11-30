package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.facility.dto.HubPreferenceGuestSelectionDTO;
import com.disney.wdpro.facility.dto.HubPreferenceSummaryListDTO;
import com.disney.wdpro.facility.dto.HubPreferencesResponseDTO;
import com.disney.wdpro.facility.dto.request.PreferenceRequestBody;
import com.disney.wdpro.facility.dto.request.PreferenceRequestSelection;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R&\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/hubcampaign/c0;", "hubEnvironment", "Lun/m;", "preferencesApiClient", "Lkotlinx/coroutines/l0;", "ioDispatcher", "mainDispatcher", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/hubcampaign/c0;Lun/m;Lkotlinx/coroutines/l0;Lkotlinx/coroutines/l0;)V", "Landroidx/lifecycle/m0;", "Lkotlin/Pair;", "", "k", "()Landroidx/lifecycle/m0;", "key", "", "g", "(Ljava/lang/String;)V", "j", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "module", "h", "(Lcom/disney/wdpro/facility/flex/ModuleDTO;)Ljava/lang/String;", "e", "()V", "prefName", "", "f", "(Ljava/lang/String;)Z", "preValue", "i", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "Lcom/disney/wdpro/park/hubcampaign/c0;", "Lun/m;", "Lkotlinx/coroutines/l0;", "Landroidx/lifecycle/r0;", "userPreferences", "Landroidx/lifecycle/r0;", "", "mPrefCallList", "Ljava/util/Map;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubCampaignUserPreferencesManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignUserPreferencesManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
public final class HubCampaignUserPreferencesManager {

    @NotNull
    public static final String HUB_ENVIRONMENT_LATEST = "latest";

    @NotNull
    public static final String HUB_ENVIRONMENT_PRODUCTION = "production";

    @NotNull
    public static final String HUB_ENVIRONMENT_STAGE = "stage";

    @NotNull
    public static final String HUB_PREFERENCE_KEYS = "HUB_PREFERENCE_KEYS";

    @NotNull
    private static final Type TYPE;

    @NotNull
    private final Context context;

    @NotNull
    private final c0 hubEnvironment;

    @NotNull
    private final l0 ioDispatcher;

    @NotNull
    private final Map<String, Boolean> mPrefCallList;

    @NotNull
    private final l0 mainDispatcher;

    @NotNull
    private final un.m preferencesApiClient;

    @NotNull
    private final p0 scope;

    @NotNull
    private final r0<Pair<String, Object>> userPreferences;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$refreshUserPreference$1", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHubCampaignUserPreferencesManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubCampaignUserPreferencesManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager$refreshUserPreference$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n295#2,2:168\n*S KotlinDebug\n*F\n+ 1 HubCampaignUserPreferencesManager.kt\ncom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager$refreshUserPreference$1\n*L\n71#1:168,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$refreshUserPreference$1$1$1$1", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $key;
            final /* synthetic */ Boolean $optInValue;
            int label;
            final /* synthetic */ HubCampaignUserPreferencesManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Boolean bool, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$optInValue = bool;
                this.this$0 = hubCampaignUserPreferencesManager;
                this.$key = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$optInValue, this.this$0, this.$key, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Boolean bool;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.$optInValue, Boxing.boxBoolean(this.this$0.f(this.$key))) && (bool = this.$optInValue) != null) {
                    HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager = this.this$0;
                    String str = this.$key;
                    boolean zBooleanValue = bool.booleanValue();
                    hubCampaignUserPreferencesManager.userPreferences.setValue(new Pair(str, Boxing.boxBoolean(zBooleanValue)));
                    hubCampaignUserPreferencesManager.i(str, zBooleanValue);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = HubCampaignUserPreferencesManager.this.new b(this.$key, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object next;
            HubPreferencesResponseDTO hubPreferencesResponseDTO;
            HubPreferenceGuestSelectionDTO hubPreferenceGuestSelection;
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager = HubCampaignUserPreferencesManager.this;
            String str = this.$key;
            try {
                Result.Companion companion = Result.Companion;
                com.disney.wdpro.httpclient.f0 f0VarB = hubCampaignUserPreferencesManager.preferencesApiClient.b();
                f2 f2VarD = null;
                List preferenceSummaryList = (f0VarB == null || (hubPreferencesResponseDTO = (HubPreferencesResponseDTO) f0VarB.c()) == null || (hubPreferenceGuestSelection = hubPreferencesResponseDTO.getHubPreferenceGuestSelection()) == null) ? null : hubPreferenceGuestSelection.getPreferenceSummaryList();
                if (preferenceSummaryList != null) {
                    Iterator it = preferenceSummaryList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((HubPreferenceSummaryListDTO) next).getPreferenceId(), str));
                    HubPreferenceSummaryListDTO hubPreferenceSummaryListDTO = (HubPreferenceSummaryListDTO) next;
                    f2VarD = kotlinx.coroutines.i.d(p0Var, hubCampaignUserPreferencesManager.mainDispatcher, (kotlinx.coroutines.r0) null, new a(hubPreferenceSummaryListDTO != null ? Boxing.boxBoolean(hubPreferenceSummaryListDTO.getPreferenceBooleanValue()) : null, hubCampaignUserPreferencesManager, str, null), 2, (Object) null);
                }
                obj2 = Result.constructor-impl(f2VarD);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager2 = HubCampaignUserPreferencesManager.this;
            String str2 = this.$key;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                hubCampaignUserPreferencesManager2.mPrefCallList.put(str2, Boxing.boxBoolean(false));
                th2.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$updateBooleanUserPreference$1", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $oldValue;
        final /* synthetic */ boolean $updatedValue;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$updateBooleanUserPreference$1$1$1", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $key;
            final /* synthetic */ boolean $updatedValue;
            int label;
            final /* synthetic */ HubCampaignUserPreferencesManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, String str, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = hubCampaignUserPreferencesManager;
                this.$key = str;
                this.$updatedValue = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$key, this.$updatedValue, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.userPreferences.setValue(new Pair(this.$key, Boxing.boxBoolean(this.$updatedValue)));
                this.this$0.i(this.$key, this.$updatedValue);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$updateBooleanUserPreference$1$1$2", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $key;
            final /* synthetic */ boolean $oldValue;
            int label;
            final /* synthetic */ HubCampaignUserPreferencesManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, String str, boolean z, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = hubCampaignUserPreferencesManager;
                this.$key = str;
                this.$oldValue = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$key, this.$oldValue, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.userPreferences.setValue(new Pair(this.$key, Boxing.boxBoolean(this.$oldValue)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$updateBooleanUserPreference$1$2$1", f = "HubCampaignUserPreferencesManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0016c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $key;
            final /* synthetic */ boolean $oldValue;
            int label;
            final /* synthetic */ HubCampaignUserPreferencesManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0016c(HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, String str, boolean z, Continuation<? super C0016c> continuation) {
                super(2, continuation);
                this.this$0 = hubCampaignUserPreferencesManager;
                this.$key = str;
                this.$oldValue = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0016c(this.this$0, this.$key, this.$oldValue, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.userPreferences.setValue(new Pair(this.$key, Boxing.boxBoolean(this.$oldValue)));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, boolean z, boolean z2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$updatedValue = z;
            this.$oldValue = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = HubCampaignUserPreferencesManager.this.new c(this.$key, this.$updatedValue, this.$oldValue, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0071 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:5:0x0018, B:7:0x003c, B:9:0x004a, B:14:0x0054, B:16:0x0060, B:18:0x0081, B:17:0x0071), top: B:28:0x0018 }] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            f2 f2VarD;
            List errors;
            p0 p0Var = (p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager = HubCampaignUserPreferencesManager.this;
            String str = this.$key;
            boolean z = this.$updatedValue;
            boolean z2 = this.$oldValue;
            try {
                Result.Companion companion = Result.Companion;
                com.disney.wdpro.httpclient.f0 f0VarD = hubCampaignUserPreferencesManager.preferencesApiClient.d(new PreferenceRequestBody(CollectionsKt.listOf(new PreferenceRequestSelection(str, (String) null, (String) null, (String) null, z, 14, (DefaultConstructorMarker) null))));
                if (f0VarD.c() == null || !((errors = ((HubPreferencesResponseDTO) f0VarD.c()).getErrors()) == null || errors.isEmpty())) {
                    f2VarD = kotlinx.coroutines.i.d(p0Var, hubCampaignUserPreferencesManager.mainDispatcher, (kotlinx.coroutines.r0) null, new b(hubCampaignUserPreferencesManager, str, z2, null), 2, (Object) null);
                } else if (((HubPreferencesResponseDTO) f0VarD.c()).getHubPreferenceGuestSelection() != null) {
                    f2VarD = kotlinx.coroutines.i.d(p0Var, hubCampaignUserPreferencesManager.mainDispatcher, (kotlinx.coroutines.r0) null, new a(hubCampaignUserPreferencesManager, str, z, null), 2, (Object) null);
                } else {
                    f2VarD = kotlinx.coroutines.i.d(p0Var, hubCampaignUserPreferencesManager.mainDispatcher, (kotlinx.coroutines.r0) null, new b(hubCampaignUserPreferencesManager, str, z2, null), 2, (Object) null);
                }
                obj2 = Result.constructor-impl(f2VarD);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager2 = HubCampaignUserPreferencesManager.this;
            String str2 = this.$key;
            boolean z3 = this.$oldValue;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                kotlinx.coroutines.i.d(p0Var, hubCampaignUserPreferencesManager2.mainDispatcher, (kotlinx.coroutines.r0) null, new C0016c(hubCampaignUserPreferencesManager2, str2, z3, null), 2, (Object) null);
                th2.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Type type = new TypeToken<Set<String>>() { // from class: com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager$Companion$TYPE$1
        }.getType();
        Intrinsics.checkNotNull(type);
        TYPE = type;
    }

    @Inject
    public HubCampaignUserPreferencesManager(@NotNull Context context, @NotNull c0 c0Var, @NotNull un.m mVar, @Named("ioDispatcher") @NotNull l0 l0Var, @Named("mainDispatcher") @NotNull l0 l0Var2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c0Var, "hubEnvironment");
        Intrinsics.checkNotNullParameter(mVar, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(l0Var2, "mainDispatcher");
        this.context = context;
        this.hubEnvironment = c0Var;
        this.preferencesApiClient = mVar;
        this.ioDispatcher = l0Var;
        this.mainDispatcher = l0Var2;
        this.userPreferences = new r0<>();
        this.mPrefCallList = new LinkedHashMap();
        this.scope = q0.a(l0Var);
    }

    public final void e() {
        Set set = (Set) com.disney.wdpro.commons.utils.x.j(this.context, HUB_PREFERENCE_KEYS, (String) null, TYPE);
        if (set == null || set.isEmpty()) {
            return;
        }
        com.disney.wdpro.commons.utils.x.u(this.context, HUB_PREFERENCE_KEYS);
        this.mPrefCallList.clear();
    }

    public final boolean f(@NotNull String prefName) {
        Intrinsics.checkNotNullParameter(prefName, "prefName");
        return com.disney.wdpro.commons.utils.x.c(this.context, prefName, false);
    }

    public final void g(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Context context = this.context;
        Type type = TYPE;
        Set set = (Set) com.disney.wdpro.commons.utils.x.j(context, HUB_PREFERENCE_KEYS, (String) null, type);
        Set set2 = set;
        if (set2 == null || set2.isEmpty()) {
            com.disney.wdpro.commons.utils.x.q(this.context, HUB_PREFERENCE_KEYS, SetsKt.mutableSetOf(new String[]{key}), type);
        } else if (!set.contains(key)) {
            set.add(key);
            com.disney.wdpro.commons.utils.x.q(this.context, HUB_PREFERENCE_KEYS, set, type);
        }
        this.userPreferences.postValue(new Pair(key, Boolean.valueOf(f(key))));
        if (this.mPrefCallList.getOrDefault(key, Boolean.FALSE).booleanValue()) {
            return;
        }
        this.mPrefCallList.put(key, Boolean.TRUE);
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(key, null), 3, (Object) null);
    }

    @Nullable
    public final String h(@NotNull ModuleDTO module) {
        Intrinsics.checkNotNullParameter(module, "module");
        String hubPreferenceEnvironment = this.hubEnvironment.getHubPreferenceEnvironment();
        int iHashCode = hubPreferenceEnvironment.hashCode();
        if (iHashCode == -1109880953) {
            if (!hubPreferenceEnvironment.equals(HUB_ENVIRONMENT_LATEST)) {
                return null;
            }
            String preferenceIdLatest = module.getPreferenceIdLatest();
            if (preferenceIdLatest != null) {
                if (StringsKt.isBlank(preferenceIdLatest)) {
                    preferenceIdLatest = module.getPreferenceIdProduction();
                }
                if (preferenceIdLatest != null) {
                    return preferenceIdLatest;
                }
            }
            return module.getPreferenceIdProduction();
        }
        if (iHashCode != 109757182) {
            if (iHashCode == 1753018553 && hubPreferenceEnvironment.equals(HUB_ENVIRONMENT_PRODUCTION)) {
                return module.getPreferenceIdProduction();
            }
            return null;
        }
        if (!hubPreferenceEnvironment.equals(HUB_ENVIRONMENT_STAGE)) {
            return null;
        }
        String preferenceIdStage = module.getPreferenceIdStage();
        if (preferenceIdStage != null) {
            if (StringsKt.isBlank(preferenceIdStage)) {
                preferenceIdStage = module.getPreferenceIdProduction();
            }
            if (preferenceIdStage != null) {
                return preferenceIdStage;
            }
        }
        return module.getPreferenceIdProduction();
    }

    public final void i(@NotNull String prefName, boolean preValue) {
        Intrinsics.checkNotNullParameter(prefName, "prefName");
        com.disney.wdpro.commons.utils.x.n(this.context, prefName, preValue);
    }

    public final synchronized void j(@NotNull String key) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(key, "key");
                boolean zF = f(key);
                boolean z = !zF;
                this.userPreferences.setValue(new Pair(key, Boolean.valueOf(z)));
                kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(key, z, zF, null), 3, (Object) null);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @NotNull
    public final m0<Pair<String, Object>> k() {
        return this.userPreferences;
    }
}
