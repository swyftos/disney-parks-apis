package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopass.services.dto.arplus.CBARPlusConsentScreenDocument;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManager;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.ARPlusConsentUIData;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.model.BipaConsentAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0%8F¢\u0006\u0006\u001a\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "Landroidx/lifecycle/r1;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManager;", "consentManager", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/arplus/CBARPlusConsentScreenDocument;", "cbConsentScreen", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManager;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "", "sendBipaConsent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "bipaResult", "manageBipaConsentResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "isBipaConsentApprove", "setBipaConsent", "(Z)V", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManager;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/ARPlusConsentUIData;", "_arPlusConsentUIData", "Landroidx/lifecycle/r0;", "_bipaConsentApprove", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/model/BipaConsentAnalytics;", "bipaConsentAnalytics", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/model/BipaConsentAnalytics;", "getBipaConsentAnalytics", "()Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/model/BipaConsentAnalytics;", "setBipaConsentAnalytics", "(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/model/BipaConsentAnalytics;)V", "Landroidx/lifecycle/m0;", "getArPlusConsentUIData", "()Landroidx/lifecycle/m0;", "arPlusConsentUIData", "getBipaConsentApprove", "bipaConsentApprove", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusConsentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<ARPlusConsentUIData> _arPlusConsentUIData;

    @NotNull
    private final r0<Boolean> _bipaConsentApprove;

    @Nullable
    private BipaConsentAnalytics bipaConsentAnalytics;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> cbConsentScreen;

    @NotNull
    private final ARPlusBipaConsentManager consentManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel$sendBipaConsent$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel", f = "ARPlusConsentViewModel.kt", i = {0}, l = {53}, m = "sendBipaConsent", n = {"bipaConsentCall"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ARPlusConsentViewModel.this.sendBipaConsent(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel$setBipaConsent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel$setBipaConsent$1", f = "ARPlusConsentViewModel.kt", i = {0}, l = {71}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00451 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel$setBipaConsent$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel$setBipaConsent$1$1", f = "ARPlusConsentViewModel.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00021 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ARPlusConsentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00021(ARPlusConsentViewModel aRPlusConsentViewModel, Continuation<? super C00021> continuation) {
                super(2, continuation);
                this.this$0 = aRPlusConsentViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00021(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ARPlusConsentViewModel aRPlusConsentViewModel = this.this$0;
                    this.label = 1;
                    if (aRPlusConsentViewModel.sendBipaConsent(this) == coroutine_suspended) {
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

        C00451(Continuation<? super C00451> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00451 c00451 = ARPlusConsentViewModel.this.new C00451(continuation);
            c00451.L$0 = obj;
            return c00451;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00021 c00021 = new C00021(ARPlusConsentViewModel.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (i.g(coroutineContext, c00021, this) == coroutine_suspended) {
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
    public ARPlusConsentViewModel(@NotNull CoroutineContext coroutineContext, @NotNull ARPlusBipaConsentManager aRPlusBipaConsentManager, @NotNull CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> cBPhotoPassDocumentRepository) {
        String str;
        String str2;
        CBCta termsCTA;
        CBCta declineCTA;
        CBCta acceptCTA;
        CBCta declineCTA2;
        CBText title;
        CBCta acceptCTA2;
        CBText title2;
        CBCta termsCTA2;
        CBText title3;
        CBText body;
        CBText title4;
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(aRPlusBipaConsentManager, "consentManager");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbConsentScreen");
        this.coroutineContext = coroutineContext;
        this.consentManager = aRPlusBipaConsentManager;
        this.cbConsentScreen = cBPhotoPassDocumentRepository;
        r0<ARPlusConsentUIData> r0Var = new r0<>();
        this._arPlusConsentUIData = r0Var;
        this._bipaConsentApprove = new r0<>();
        CBARPlusConsentScreenDocument document = cBPhotoPassDocumentRepository.getDocument();
        CBAnalytics analytics = null;
        String text = (document == null || (title4 = document.getTitle()) == null) ? null : title4.getText();
        text = text == null ? "" : text;
        String text2 = (document == null || (body = document.getBody()) == null) ? null : body.getText();
        text2 = text2 == null ? "" : text2;
        String text3 = (document == null || (termsCTA2 = document.getTermsCTA()) == null || (title3 = termsCTA2.getTitle()) == null) ? null : title3.getText();
        text3 = text3 == null ? "" : text3;
        String text4 = (document == null || (acceptCTA2 = document.getAcceptCTA()) == null || (title2 = acceptCTA2.getTitle()) == null) ? null : title2.getText();
        text4 = text4 == null ? "" : text4;
        String text5 = (document == null || (declineCTA2 = document.getDeclineCTA()) == null || (title = declineCTA2.getTitle()) == null) ? null : title.getText();
        if (text5 == null) {
            String str3 = text4;
            str2 = "";
            str = str3;
        } else {
            str = text4;
            str2 = text5;
        }
        r0Var.setValue(new ARPlusConsentUIData(text, text2, text3, str, str2));
        CBAnalytics analytics2 = (document == null || (acceptCTA = document.getAcceptCTA()) == null) ? null : acceptCTA.getAnalytics();
        CBAnalytics analytics3 = (document == null || (declineCTA = document.getDeclineCTA()) == null) ? null : declineCTA.getAnalytics();
        if (document != null && (termsCTA = document.getTermsCTA()) != null) {
            analytics = termsCTA.getAnalytics();
        }
        this.bipaConsentAnalytics = new BipaConsentAnalytics(analytics2, analytics3, analytics);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void manageBipaConsentResponse(m<Boolean> bipaResult) throws NoWhenBranchMatchedException {
        if (bipaResult instanceof m.c) {
            this._bipaConsentApprove.setValue(((m.c) bipaResult).a());
            return;
        }
        if (!(bipaResult instanceof m.a)) {
            if (!(bipaResult instanceof m.b)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Throwable thA = ((m.a) bipaResult).a();
            if (thA != null) {
                thA.getMessage();
            }
            this._bipaConsentApprove.setValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendBipaConsent(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new ARPlusConsentViewModel$sendBipaConsent$bipaConsentCall$1(this, null), 2, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(w0VarB);
            anonymousClass1.L$1 = this;
            anonymousClass1.label = 1;
            objAwait = w0VarB.await(anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ARPlusConsentViewModel) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objAwait);
        }
        this.manageBipaConsentResponse((m) objAwait);
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<ARPlusConsentUIData> getArPlusConsentUIData() {
        return this._arPlusConsentUIData;
    }

    @Nullable
    public final BipaConsentAnalytics getBipaConsentAnalytics() {
        return this.bipaConsentAnalytics;
    }

    @NotNull
    public final m0<Boolean> getBipaConsentApprove() {
        return this._bipaConsentApprove;
    }

    public final void setBipaConsent(boolean isBipaConsentApprove) {
        if (isBipaConsentApprove) {
            i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00451(null), 3, (Object) null);
        } else {
            if (isBipaConsentApprove) {
                return;
            }
            this._bipaConsentApprove.setValue(Boolean.FALSE);
        }
    }

    public final void setBipaConsentAnalytics(@Nullable BipaConsentAnalytics bipaConsentAnalytics) {
        this.bipaConsentAnalytics = bipaConsentAnalytics;
    }
}
