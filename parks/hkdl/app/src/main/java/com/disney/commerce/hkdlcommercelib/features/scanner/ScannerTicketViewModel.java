package com.disney.commerce.hkdlcommercelib.features.scanner;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.StoreTypeUseCase;
import com.disney.hkdlcore.domain.entity.StoreType;
import com.disney.hkdlcore.models.ui.ManualInputDisplayModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel;", "Landroidx/lifecycle/r1;", C4Constants.LogDomain.DEFAULT, "poiLocationConfigUrl", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "translationUseCase", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "storeTypeUseCase", "<init>", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;Lcom/disney/hkdlcore/domain/StoreTypeUseCase;)V", "Ljava/lang/String;", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "Lcom/disney/hkdlcore/domain/StoreTypeUseCase;", "Lln0/d0;", "Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;", "_manualInputDisplayModel", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "manualInputDisplayModel", "Lkotlinx/coroutines/flow/StateFlow;", "getManualInputDisplayModel", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScannerTicketViewModel extends r1 {
    private final d0<ManualInputDisplayModel> _manualInputDisplayModel;
    private final StateFlow<ManualInputDisplayModel> manualInputDisplayModel;
    private final String poiLocationConfigUrl;
    private final StoreTypeUseCase storeTypeUseCase;
    private final TranslationUseCase translationUseCase;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketViewModel$1", f = "ScannerTicketViewModel.kt", i = {0, 0, 0}, l = {55}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-ScannerTicketViewModel$1$storeType$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ScannerTicketViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScannerTicketViewModel scannerTicketViewModel = ScannerTicketViewModel.this;
                    Result.Companion companion = Result.Companion;
                    StoreTypeUseCase storeTypeUseCase = scannerTicketViewModel.storeTypeUseCase;
                    String str = scannerTicketViewModel.poiLocationConfigUrl;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = storeTypeUseCase.getStoreTypeFromPoiLocation(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((StoreType) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            StoreType storeType = (StoreType) obj2;
            if (storeType != null) {
                String code = storeType.getCode();
                ScannerTicketViewModel.this._manualInputDisplayModel.h(new ManualInputDisplayModel(ScannerTicketViewModel.this.translationUseCase.localize("scanner.title." + code + "_manual_input.text"), ScannerTicketViewModel.this.translationUseCase.localize("scanner.description." + code + "_manual_input.text"), ScannerTicketViewModel.this.translationUseCase.localize("scanner.label." + code + "_manual_input_field.text"), ScannerTicketViewModel.this.translationUseCase.localize("scanner.label." + code + "_manual_input_invalid.text"), null, ScannerTicketViewModel.this.translationUseCase.localize("scanner.cta." + code + "_manual_input.text"), 0, null, 208, null));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "poiLocationConfigUrl", "Landroidx/lifecycle/u1$c;", "Factory", "(Ljava/lang/String;)Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nScannerTicketViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerTicketViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,73:1\n32#2:74\n69#2,2:75\n*S KotlinDebug\n*F\n+ 1 ScannerTicketViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel$Companion\n*L\n26#1:74\n27#1:75,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ScannerTicketViewModel Factory$lambda$0$0(String str, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            Object objA = aVar.a(u1.a.e);
            if (objA == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Application application = (Application) objA;
            Object applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
            HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
            Object applicationContext2 = application.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
            return new ScannerTicketViewModel(str, hKDLCommerceComponent.getCommerceResourceManager().getTranslationUseCase(), ((HKDLCoreComponentProvider) applicationContext2).getHKDLCoreComponent().manager().getStoreTypeUseCase());
        }

        public final u1.c Factory(final String poiLocationConfigUrl) {
            Intrinsics.checkNotNullParameter(poiLocationConfigUrl, "poiLocationConfigUrl");
            t5.c cVar = new t5.c();
            cVar.a(Reflection.getOrCreateKotlinClass(ScannerTicketViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.n
                public final Object invoke(Object obj) {
                    return ScannerTicketViewModel.Companion.Factory$lambda$0$0(poiLocationConfigUrl, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    @Inject
    public ScannerTicketViewModel(String str, TranslationUseCase translationUseCase, StoreTypeUseCase storeTypeUseCase) {
        Intrinsics.checkNotNullParameter(str, "poiLocationConfigUrl");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(storeTypeUseCase, "storeTypeUseCase");
        this.poiLocationConfigUrl = str;
        this.translationUseCase = translationUseCase;
        this.storeTypeUseCase = storeTypeUseCase;
        d0<ManualInputDisplayModel> d0VarA = s0.a(new ManualInputDisplayModel(null, null, null, null, null, null, 0, null, 255, null));
        this._manualInputDisplayModel = d0VarA;
        this.manualInputDisplayModel = ln0.k.c(d0VarA);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final StateFlow<ManualInputDisplayModel> getManualInputDisplayModel() {
        return this.manualInputDisplayModel;
    }
}
