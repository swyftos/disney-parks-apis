package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentIsOntarioAddressUseCase;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.GuestContactInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.PaymentCardInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$cardsReadyToProcess$1$3", f = "OrionPamOneClickViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {607, 619, 620}, m = "invokeSuspend", n = {"$this$any$iv", "element$iv", "it", "$i$f$any", "$i$a$-any-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$isOntario$1", "it", "isOntario", "$i$a$-let-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1", "it", "email", "isOntario", "$i$a$-let-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1"}, s = {"L$0", "L$3", "L$4", "I$0", "I$1", "L$3", "I$0", "I$1", "L$3", "L$4", "I$0", "I$1"}, v = 1)
@SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$cardsReadyToProcess$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,967:1\n1761#2,3:968\n1573#2:971\n1604#2,4:972\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$cardsReadyToProcess$1$3\n*L\n606#1:968,3\n642#1:971\n642#1:972,4\n*E\n"})
final class OrionPamOneClickViewModel$cardsReadyToProcess$1$3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<BasicCardDetails> $cards;
    final /* synthetic */ OrionPamOneClickPaymentScreenContent $content;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ OrionPamOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPamOneClickViewModel$cardsReadyToProcess$1$3(List<BasicCardDetails> list, OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super OrionPamOneClickViewModel$cardsReadyToProcess$1$3> continuation) {
        super(2, continuation);
        this.$cards = list;
        this.this$0 = orionPamOneClickViewModel;
        this.$content = orionPamOneClickPaymentScreenContent;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamOneClickViewModel$cardsReadyToProcess$1$3(this.$cards, this.this$0, this.$content, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:48:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ce, code lost:
    
        if (r12 == r1) goto L54;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ce -> B:32:0x00d2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OrionPamOneClickViewModel orionPamOneClickViewModel;
        Iterator it;
        Iterable iterable;
        int i;
        int i2;
        Location location;
        BasicCardDetails basicCardDetails;
        OrionPamOneClickViewModel orionPamOneClickViewModel2;
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent;
        List<BasicCardDetails> list;
        Object objG;
        int i3;
        List<BasicCardDetails> list2;
        BasicCardDetails basicCardDetails2;
        int i4;
        Object objInvoke;
        OrionPamOneClickViewModel orionPamOneClickViewModel3;
        String str;
        Object objG2;
        String str2;
        Location location2;
        PlanningOrderDomainModel planningOrderDomainModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        String str3 = "";
        boolean z = true;
        int i6 = 0;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            List<BasicCardDetails> list3 = this.$cards;
            OrionPamOneClickViewModel orionPamOneClickViewModel4 = this.this$0;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                orionPamOneClickViewModel = orionPamOneClickViewModel4;
                it = list3.iterator();
                iterable = list3;
                i = 0;
                if (!it.hasNext()) {
                    Object next = it.next();
                    BasicCardDetails basicCardDetails3 = (BasicCardDetails) next;
                    OrionPamPaymentIsOntarioAddressUseCase orionPamPaymentIsOntarioAddressUseCase = orionPamOneClickViewModel.isOntarioAddress;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                    this.L$1 = orionPamOneClickViewModel;
                    this.L$2 = it;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(basicCardDetails3);
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 1;
                    objInvoke = orionPamPaymentIsOntarioAddressUseCase.invoke(basicCardDetails3, this);
                } else {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            i2 = 0;
            OrionPamOneClickViewModel orionPamOneClickViewModel5 = this.this$0;
            if (i2 != 0) {
                location = Location.ONTARIO;
            } else {
                location = Location.OTHER;
            }
            orionPamOneClickViewModel5.location = location;
            basicCardDetails = (BasicCardDetails) CollectionsKt.firstOrNull(this.$cards);
            if (basicCardDetails != null) {
                orionPamOneClickViewModel2 = this.this$0;
                orionPamOneClickPaymentScreenContent = this.$content;
                list = this.$cards;
                l0 l0VarB = g1.b();
                OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1(orionPamOneClickViewModel2, null);
                this.L$0 = orionPamOneClickViewModel2;
                this.L$1 = orionPamOneClickPaymentScreenContent;
                this.L$2 = list;
                this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails);
                this.L$4 = null;
                this.I$0 = i2;
                this.I$1 = 0;
                this.label = 2;
                objG = kotlinx.coroutines.i.g(l0VarB, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1, this);
                if (objG != coroutine_suspended) {
                    i3 = i2;
                    list2 = list;
                    basicCardDetails2 = basicCardDetails;
                    i4 = 0;
                    str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                    if (str == null) {
                        str = "";
                    }
                    l0 l0VarB2 = g1.b();
                    OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(orionPamOneClickViewModel2, null);
                    this.L$0 = orionPamOneClickViewModel2;
                    this.L$1 = orionPamOneClickPaymentScreenContent;
                    this.L$2 = list2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails2);
                    this.L$4 = str;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.label = 3;
                    objG2 = kotlinx.coroutines.i.g(l0VarB2, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1, this);
                    if (objG2 != coroutine_suspended) {
                        str2 = str;
                        orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                int i7 = this.I$1;
                int i8 = this.I$0;
                BasicCardDetails basicCardDetails4 = (BasicCardDetails) this.L$3;
                List<BasicCardDetails> list4 = (List) this.L$2;
                orionPamOneClickPaymentScreenContent = (OrionPamOneClickPaymentScreenContent) this.L$1;
                OrionPamOneClickViewModel orionPamOneClickViewModel6 = (OrionPamOneClickViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    basicCardDetails2 = basicCardDetails4;
                    i4 = i7;
                    list2 = list4;
                    orionPamOneClickViewModel2 = orionPamOneClickViewModel6;
                    i3 = i8;
                    objG = obj;
                    str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                    if (str == null) {
                        str = "";
                    }
                    l0 l0VarB3 = g1.b();
                    OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$2 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(orionPamOneClickViewModel2, null);
                    this.L$0 = orionPamOneClickViewModel2;
                    this.L$1 = orionPamOneClickPaymentScreenContent;
                    this.L$2 = list2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails2);
                    this.L$4 = str;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.label = 3;
                    objG2 = kotlinx.coroutines.i.g(l0VarB3, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$2, this);
                    if (objG2 != coroutine_suspended) {
                        str2 = str;
                        orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    orionPamOneClickViewModel3 = orionPamOneClickViewModel6;
                    e.toString();
                    orionPamOneClickViewModel3.emitGeneralError();
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) this.L$4;
                list2 = (List) this.L$2;
                OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent2 = (OrionPamOneClickPaymentScreenContent) this.L$1;
                orionPamOneClickViewModel3 = (OrionPamOneClickViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objG2 = obj;
                    orionPamOneClickPaymentScreenContent = orionPamOneClickPaymentScreenContent2;
                } catch (Exception e2) {
                    e = e2;
                    e.toString();
                    orionPamOneClickViewModel3.emitGeneralError();
                }
            }
            e.toString();
            orionPamOneClickViewModel3.emitGeneralError();
            return Unit.INSTANCE;
        }
        i = this.I$0;
        it = (Iterator) this.L$2;
        orionPamOneClickViewModel = (OrionPamOneClickViewModel) this.L$1;
        iterable = (Iterable) this.L$0;
        ResultKt.throwOnFailure(obj);
        objInvoke = obj;
        Boolean bool = (Boolean) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull((Result) objInvoke, orionPamOneClickViewModel.crashHelper);
        if (bool != null ? bool.booleanValue() : false) {
            i2 = 1;
            OrionPamOneClickViewModel orionPamOneClickViewModel7 = this.this$0;
            if (i2 != 0) {
                location = Location.ONTARIO;
            } else {
                location = Location.OTHER;
            }
            orionPamOneClickViewModel7.location = location;
            basicCardDetails = (BasicCardDetails) CollectionsKt.firstOrNull(this.$cards);
            if (basicCardDetails != null) {
                orionPamOneClickViewModel2 = this.this$0;
                orionPamOneClickPaymentScreenContent = this.$content;
                list = this.$cards;
                try {
                    l0 l0VarB4 = g1.b();
                    OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$2 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1(orionPamOneClickViewModel2, null);
                    this.L$0 = orionPamOneClickViewModel2;
                    this.L$1 = orionPamOneClickPaymentScreenContent;
                    this.L$2 = list;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails);
                    this.L$4 = null;
                    this.I$0 = i2;
                    this.I$1 = 0;
                    this.label = 2;
                    objG = kotlinx.coroutines.i.g(l0VarB4, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$2, this);
                    if (objG != coroutine_suspended) {
                        i3 = i2;
                        list2 = list;
                        basicCardDetails2 = basicCardDetails;
                        i4 = 0;
                        str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                        if (str == null) {
                            str = "";
                        }
                        l0 l0VarB5 = g1.b();
                        OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$3 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(orionPamOneClickViewModel2, null);
                        this.L$0 = orionPamOneClickViewModel2;
                        this.L$1 = orionPamOneClickPaymentScreenContent;
                        this.L$2 = list2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails2);
                        this.L$4 = str;
                        this.I$0 = i3;
                        this.I$1 = i4;
                        this.label = 3;
                        objG2 = kotlinx.coroutines.i.g(l0VarB5, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$3, this);
                        if (objG2 != coroutine_suspended) {
                            str2 = str;
                            orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                    e.toString();
                    orionPamOneClickViewModel3.emitGeneralError();
                }
            }
            return Unit.INSTANCE;
        }
        if (!it.hasNext()) {
            i2 = 0;
            OrionPamOneClickViewModel orionPamOneClickViewModel8 = this.this$0;
            if (i2 != 0) {
                location = Location.ONTARIO;
            } else {
                location = Location.OTHER;
            }
            orionPamOneClickViewModel8.location = location;
            basicCardDetails = (BasicCardDetails) CollectionsKt.firstOrNull(this.$cards);
            if (basicCardDetails != null) {
                orionPamOneClickViewModel2 = this.this$0;
                orionPamOneClickPaymentScreenContent = this.$content;
                list = this.$cards;
                l0 l0VarB6 = g1.b();
                OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$3 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$1(orionPamOneClickViewModel2, null);
                this.L$0 = orionPamOneClickViewModel2;
                this.L$1 = orionPamOneClickPaymentScreenContent;
                this.L$2 = list;
                this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails);
                this.L$4 = null;
                this.I$0 = i2;
                this.I$1 = 0;
                this.label = 2;
                objG = kotlinx.coroutines.i.g(l0VarB6, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$email$3, this);
                if (objG != coroutine_suspended) {
                    i3 = i2;
                    list2 = list;
                    basicCardDetails2 = basicCardDetails;
                    i4 = 0;
                    str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
                    if (str == null) {
                        str = "";
                    }
                    l0 l0VarB7 = g1.b();
                    OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$4 = new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(orionPamOneClickViewModel2, null);
                    this.L$0 = orionPamOneClickViewModel2;
                    this.L$1 = orionPamOneClickPaymentScreenContent;
                    this.L$2 = list2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(basicCardDetails2);
                    this.L$4 = str;
                    this.I$0 = i3;
                    this.I$1 = i4;
                    this.label = 3;
                    objG2 = kotlinx.coroutines.i.g(l0VarB7, orionPamOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$4, this);
                    if (objG2 != coroutine_suspended) {
                        str2 = str;
                        orionPamOneClickViewModel3 = orionPamOneClickViewModel2;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        Object next2 = it.next();
        BasicCardDetails basicCardDetails5 = (BasicCardDetails) next2;
        OrionPamPaymentIsOntarioAddressUseCase orionPamPaymentIsOntarioAddressUseCase2 = orionPamOneClickViewModel.isOntarioAddress;
        this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
        this.L$1 = orionPamOneClickViewModel;
        this.L$2 = it;
        this.L$3 = SpillingKt.nullOutSpilledVariable(next2);
        this.L$4 = SpillingKt.nullOutSpilledVariable(basicCardDetails5);
        this.I$0 = i;
        this.I$1 = 0;
        this.label = 1;
        objInvoke = orionPamPaymentIsOntarioAddressUseCase2.invoke(basicCardDetails5, this);
        return coroutine_suspended;
        List<BasicCardDetails> list5 = list2;
        String str4 = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG2);
        if (str4 != null) {
            str3 = str4;
        }
        if (str2.length() != 0) {
            z = false;
        }
        if (z) {
            orionPamOneClickViewModel3.emitGeneralError();
            return Unit.INSTANCE;
        }
        OrionPamOneClickScreenStateFactoryProvider orionPamOneClickScreenStateFactoryProvider = orionPamOneClickViewModel3.screenStateFactoryProvider;
        Location location3 = orionPamOneClickViewModel3.location;
        if (location3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
            location2 = null;
        } else {
            location2 = location3;
        }
        OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation guestContactInformation = new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation(str2, str3);
        PlanningOrderDomainModel planningOrderDomainModel2 = orionPamOneClickViewModel3.orderInformation;
        if (planningOrderDomainModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("orderInformation");
            planningOrderDomainModel = null;
        } else {
            planningOrderDomainModel = planningOrderDomainModel2;
        }
        OrionPamOneClickViewModel.ScreenState screenStateCreateScreenState = orionPamOneClickScreenStateFactoryProvider.provide(new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig(location2, orionPamOneClickPaymentScreenContent, guestContactInformation, planningOrderDomainModel, list5, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.u
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$2(orionPamOneClickViewModel3))).createScreenState();
        if (screenStateCreateScreenState instanceof OrionPamOneClickViewModel.ScreenState.LoadedState) {
            List<CardOnFile> cardSection = ((OrionPamOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(cardSection, 10));
            for (Object obj2 : cardSection) {
                int i9 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CardOnFile cardOnFile = (CardOnFile) obj2;
                arrayList.add(new PaymentCardInformation(cardOnFile.getCardOnFile().getIcon(), cardOnFile.getCardOnFile().getText().getAccessibilityText(), cardOnFile.getCardIssuer(), "$" + list5.get(i6).getAppliedAmount()));
                i6 = i9;
            }
            orionPamOneClickViewModel3.cardInformation = CollectionsKt.toList(arrayList);
            orionPamOneClickViewModel3.guestInformation = new GuestContactInformation(((OrionPamOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getEmail().getText(), ((OrionPamOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getPhone().getText());
        }
        screenStateCreateScreenState.getClass();
        orionPamOneClickViewModel3.emitInViewModelScope(orionPamOneClickViewModel3._screenState, screenStateCreateScreenState);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
