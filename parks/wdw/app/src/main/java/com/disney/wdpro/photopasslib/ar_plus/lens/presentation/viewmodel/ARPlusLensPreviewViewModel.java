package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel;

import android.content.Intent;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasscommons.ext.q;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensPreviewNavigation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensPreviewScreenStateAnalytics;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import com.disney.wdpro.photopasslib.ui.util.ARPlusPreviewAnalytics;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001bJ\u001d\u0010!\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0015¢\u0006\u0004\b#\u0010\u001dJ=\u0010+\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u0002080;8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "fileManager", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/lambdareportinglib/a;", "lambdaReportingManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/google/gson/Gson;Lcom/disney/wdpro/lambdareportinglib/a;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Landroid/content/Intent;", "state", "", "manageResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "", "uriFile", "initFlow", "(Ljava/lang/String;)V", "navigateBack", "()V", "fileType", "createSortIntent", "fileName", "saveMediaFile", "(Ljava/lang/String;Ljava/lang/String;)V", "deleteTemporaryFile", "", "duration", "fileDate", ARPlusLensActivity.LENS_ID, "", "fileSaved", "fileShared", "sendScreenStateAnalytics", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/lambdareportinglib/a;", "Lcom/disney/wdpro/analytics/o;", "Ljava/io/File;", "temporaryFile", "Ljava/io/File;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensPreviewNavigation;", "_previewNavigation", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getPreviewNavigation", "()Landroidx/lifecycle/m0;", "previewNavigation", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nARPlusLensPreviewViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensPreviewViewModel.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
public final class ARPlusLensPreviewViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ARPlusLensPreviewNavigation> _previewNavigation;

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final FileManager fileManager;

    @NotNull
    private final Gson gson;

    @NotNull
    private final com.disney.wdpro.lambdareportinglib.a lambdaReportingManager;

    @NotNull
    private final PhotoPassServicesConfig servicesConfig;
    private File temporaryFile;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$createSortIntent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$createSortIntent$1", f = "ARPlusLensPreviewViewModel.kt", i = {0, 0}, l = {58}, m = "invokeSuspend", n = {"$this$launch", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fileType;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$createSortIntent$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$createSortIntent$1$1", f = "ARPlusLensPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ m<Intent> $result;
            int label;
            final /* synthetic */ ARPlusLensPreviewViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00051(ARPlusLensPreviewViewModel aRPlusLensPreviewViewModel, m<? extends Intent> mVar, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusLensPreviewViewModel;
                this.$result = mVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00051(this.this$0, this.$result, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.manageResponse(this.$result);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fileType = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ARPlusLensPreviewViewModel.this.new AnonymousClass1(this.$fileType, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            File file;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileManager fileManager = ARPlusLensPreviewViewModel.this.fileManager;
                File file2 = ARPlusLensPreviewViewModel.this.temporaryFile;
                if (file2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("temporaryFile");
                    file = null;
                } else {
                    file = file2;
                }
                m shareIntentFromFile$default = FileManager.getShareIntentFromFile$default(fileManager, file, this.$fileType, null, 4, null);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00051 c00051 = new C00051(ARPlusLensPreviewViewModel.this, shareIntentFromFile$default, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(shareIntentFromFile$default);
                this.label = 1;
                if (i.g(coroutineContext, c00051, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$deleteTemporaryFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$deleteTemporaryFile$1", f = "ARPlusLensPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00551 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00551(Continuation<? super C00551> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ARPlusLensPreviewViewModel.this.new C00551(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ARPlusLensPreviewViewModel.this.temporaryFile != null) {
                File file = ARPlusLensPreviewViewModel.this.temporaryFile;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("temporaryFile");
                    file = null;
                }
                file.delete();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$saveMediaFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$saveMediaFile$1", f = "ARPlusLensPreviewViewModel.kt", i = {0, 0}, l = {67}, m = "invokeSuspend", n = {"$this$launch", "result"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00561 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $fileType;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$saveMediaFile$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel$saveMediaFile$1$1", f = "ARPlusLensPreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ m<Boolean> $result;
            int label;
            final /* synthetic */ ARPlusLensPreviewViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00061(ARPlusLensPreviewViewModel aRPlusLensPreviewViewModel, m<Boolean> mVar, Continuation<? super C00061> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusLensPreviewViewModel;
                this.$result = mVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00061(this.this$0, this.$result, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, NotImplementedError {
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                r0 r0Var = this.this$0._previewNavigation;
                m<Boolean> mVar = this.$result;
                if (mVar instanceof m.c) {
                    obj2 = ARPlusLensPreviewNavigation.ShowConfirmationFileSaved.INSTANCE;
                } else {
                    if (!(mVar instanceof m.a)) {
                        if (mVar instanceof m.b) {
                            throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    q.a(this.this$0.crashHelper, "AR+ - saveMediaFile()", this.$result.a());
                    Throwable thA = this.$result.a();
                    if (thA != null) {
                        thA.getMessage();
                    }
                    obj2 = ARPlusLensPreviewNavigation.ShowError.INSTANCE;
                }
                r0Var.setValue(obj2);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00561(String str, String str2, Continuation<? super C00561> continuation) {
            super(2, continuation);
            this.$fileType = str;
            this.$fileName = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00561 c00561 = ARPlusLensPreviewViewModel.this.new C00561(this.$fileType, this.$fileName, continuation);
            c00561.L$0 = obj;
            return c00561;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileManager fileManager = ARPlusLensPreviewViewModel.this.fileManager;
                File file = ARPlusLensPreviewViewModel.this.temporaryFile;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("temporaryFile");
                    file = null;
                }
                m<Boolean> mVarSaveFile = fileManager.saveFile(file, this.$fileType, this.$fileName);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00061 c00061 = new C00061(ARPlusLensPreviewViewModel.this, mVarSaveFile, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mVarSaveFile);
                this.label = 1;
                if (i.g(coroutineContext, c00061, this) == coroutine_suspended) {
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

    @Inject
    public ARPlusLensPreviewViewModel(@NotNull FileManager fileManager, @NotNull CoroutineContext coroutineContext, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull AuthenticationManager authenticationManager, @NotNull Gson gson, @NotNull com.disney.wdpro.lambdareportinglib.a aVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(aVar, "lambdaReportingManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.fileManager = fileManager;
        this.coroutineContext = coroutineContext;
        this.servicesConfig = photoPassServicesConfig;
        this.authManager = authenticationManager;
        this.gson = gson;
        this.lambdaReportingManager = aVar;
        this.crashHelper = oVar;
        this._previewNavigation = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public final void manageResponse(m<? extends Intent> state) throws NoWhenBranchMatchedException, NotImplementedError {
        Object showShareIntent;
        r0<ARPlusLensPreviewNavigation> r0Var = this._previewNavigation;
        if (state instanceof m.c) {
            showShareIntent = new ARPlusLensPreviewNavigation.ShowShareIntent((Intent) ((m.c) state).a());
        } else {
            if (!(state instanceof m.a)) {
                if (!(state instanceof m.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
            }
            Throwable thA = ((m.a) state).a();
            if (thA != null) {
                thA.getMessage();
            }
            showShareIntent = ARPlusLensPreviewNavigation.ShowError.INSTANCE;
        }
        r0Var.setValue(showShareIntent);
    }

    public final void createSortIntent(@NotNull String fileType) {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(fileType, null), 3, (Object) null);
    }

    public final void deleteTemporaryFile() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00551(null), 3, (Object) null);
    }

    @NotNull
    public final m0<ARPlusLensPreviewNavigation> getPreviewNavigation() {
        return this._previewNavigation;
    }

    public final void initFlow(@NotNull String uriFile) {
        Intrinsics.checkNotNullParameter(uriFile, "uriFile");
        this.temporaryFile = new File(uriFile);
    }

    public final void navigateBack() {
        this._previewNavigation.setValue(ARPlusLensPreviewNavigation.NavigateBack.INSTANCE);
    }

    public final void saveMediaFile(@NotNull String fileType, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00561(fileType, fileName, null), 3, (Object) null);
    }

    public final void sendScreenStateAnalytics(int duration, @NotNull String fileType, @NotNull String fileDate, @NotNull String lensId, boolean fileSaved, boolean fileShared) {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(fileDate, "fileDate");
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        String str = Intrinsics.areEqual(fileType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4) ? ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_VIDEO : ARPlusPreviewAnalytics.CAPTURE_TYPE_AR_PLUS_PHOTO;
        String userSwid = this.authManager.getUserSwid();
        if (userSwid == null || (strReplace$default2 = StringsKt.replace$default(userSwid, "}", "", false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, "{", "", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        ARPlusLensPreviewScreenStateAnalytics aRPlusLensPreviewScreenStateAnalytics = new ARPlusLensPreviewScreenStateAnalytics(strReplace$default, ARPlusPreviewAnalytics.PRODUCT_TYPE_AR_PLUS, str, StringsKt.isBlank(lensId) ? ARPlusPreviewAnalytics.DEFAULT_LENS_ID : lensId, fileDate, duration, fileSaved, fileShared);
        com.disney.wdpro.lambdareportinglib.a aVar = this.lambdaReportingManager;
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(aRPlusLensPreviewScreenStateAnalytics) : GsonInstrumentation.toJson(gson, aRPlusLensPreviewScreenStateAnalytics);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        com.disney.wdpro.lambdareportinglib.a.e(aVar, json, (e0) null, (s0) null, 6, (Object) null);
    }
}
