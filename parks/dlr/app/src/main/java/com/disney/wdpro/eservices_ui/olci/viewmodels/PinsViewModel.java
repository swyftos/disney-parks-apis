package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsDetailViewCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsErrors;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinCardState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsStateUI;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsValidationInput;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b\"\u0010\u001cJ\u0015\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\t¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00104\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b4\u00106\"\u0004\b7\u0010%¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "pinsRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;)V", "", "input", OlciAnalyticsUtils.CONFIRMATION_NUMBER_KEY, "", "isPinConfirmed", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "arePinEntriesValid", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "guestsDetails", "", "guestsAvatars", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinCardState;", "transformPinsContent", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsStateUI;", "getCurrentState", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsStateUI;", "", "fetchPinsContent", "()V", "toogleDialogVisibility", "Lkotlin/Function0;", "onSaveSuccess", "onSavePins", "(Lkotlin/jvm/functions/Function0;)V", "validatePinData", "isChecked", "onCheckBoxCheck", "(Z)V", "userId", "pinInput", "isConfirmationField", "onPinChanged", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "Lzm0/d0;", "_pinsState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "pinsState", "Lkotlinx/coroutines/flow/StateFlow;", "getPinsState", "()Lkotlinx/coroutines/flow/StateFlow;", "isDataComplete", "Z", "()Z", "setDataComplete", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPinsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,245:1\n230#2,5:246\n230#2,5:271\n230#2,3:276\n233#2,2:283\n230#2,3:285\n233#2,2:292\n1761#3,3:251\n774#3:254\n865#3,2:255\n1563#3:257\n1634#3,3:258\n1761#3,3:261\n774#3:264\n865#3,2:265\n1563#3:267\n1634#3,3:268\n1563#3:279\n1634#3,3:280\n1563#3:288\n1634#3,3:289\n1563#3:296\n1634#3,3:297\n1069#4,2:294\n*S KotlinDebug\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel\n*L\n60#1:246,5\n119#1:271,5\n136#1:276,3\n136#1:283,2\n157#1:285,3\n157#1:292,2\n102#1:251,3\n105#1:254\n105#1:255,2\n105#1:257\n105#1:258,3\n107#1:261,3\n110#1:264\n110#1:265,2\n110#1:267\n110#1:268,3\n139#1:279\n139#1:280,3\n159#1:288\n159#1:289,3\n225#1:296\n225#1:297,3\n207#1:294,2\n*E\n"})
public final class PinsViewModel extends r1 {

    @NotNull
    public static final String ORDERED_NUMBERS_ASC = "0123456789";

    @NotNull
    public static final String ORDERED_NUMBERS_DESC = "9876543210";
    public static final int PIN_LENGTH = 4;

    @NotNull
    private final d0<PinsStateUI> _pinsState;
    private boolean isDataComplete;

    @NotNull
    private final PinsRepository pinsRepository;

    @NotNull
    private final StateFlow<PinsStateUI> pinsState;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel$fetchPinsContent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel$fetchPinsContent$1", f = "PinsViewModel.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPinsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel$fetchPinsContent$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,245:1\n1#2:246\n230#3,5:247\n230#3,5:252\n*S KotlinDebug\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel$fetchPinsContent$1\n*L\n38#1:247,5\n49#1:252,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinsViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo180fetchPinsContentIoAF18A;
            Object value;
            PinsContent pinsContent;
            Object value2;
            PinsStateUI pinsStateUI;
            List<AccountDetailGuest> guests;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PinsRepository pinsRepository = PinsViewModel.this.pinsRepository;
                this.label = 1;
                objMo180fetchPinsContentIoAF18A = pinsRepository.mo180fetchPinsContentIoAF18A(this);
                if (objMo180fetchPinsContentIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo180fetchPinsContentIoAF18A = ((Result) obj).unbox-impl();
            }
            PinsViewModel pinsViewModel = PinsViewModel.this;
            if (Result.isSuccess-impl(objMo180fetchPinsContentIoAF18A) && (pinsContent = (PinsContent) objMo180fetchPinsContentIoAF18A) != null) {
                d0 d0Var = pinsViewModel._pinsState;
                do {
                    value2 = d0Var.getValue();
                    pinsStateUI = (PinsStateUI) value2;
                    guests = pinsContent.getGuests();
                    if (guests == null) {
                        guests = CollectionsKt.emptyList();
                    }
                } while (!d0Var.b(value2, PinsStateUI.copy$default(pinsStateUI, false, pinsViewModel.transformPinsContent(guests, pinsContent.getGuestsAvatars()), pinsContent, false, false, false, false, false, 248, null)));
            }
            PinsViewModel pinsViewModel2 = PinsViewModel.this;
            if (Result.exceptionOrNull-impl(objMo180fetchPinsContentIoAF18A) != null) {
                d0 d0Var2 = pinsViewModel2._pinsState;
                do {
                    value = d0Var2.getValue();
                } while (!d0Var2.b(value, PinsStateUI.copy$default((PinsStateUI) value, false, null, null, false, false, true, false, false, 222, null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel$onSavePins$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.PinsViewModel$onSavePins$1", f = "PinsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPinsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel$onSavePins$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,245:1\n230#2,5:246\n295#3,2:251\n774#3:253\n865#3,2:254\n1563#3:256\n1634#3,3:257\n774#3:261\n865#3,2:262\n1563#3:264\n1634#3,3:265\n1#4:260\n*S KotlinDebug\n*F\n+ 1 PinsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/PinsViewModel$onSavePins$1\n*L\n72#1:246,5\n75#1:251,2\n79#1:253\n79#1:254,2\n80#1:256\n80#1:257,3\n85#1:261\n85#1:262,2\n86#1:264\n86#1:265,3\n*E\n"})
    static final class C00301 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onSaveSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00301(Function0<Unit> function0, Continuation<? super C00301> continuation) {
            super(2, continuation);
            this.$onSaveSuccess = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinsViewModel.this.new C00301(this.$onSaveSuccess, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (PinsViewModel.this.getIsDataComplete()) {
                d0 d0Var = PinsViewModel.this._pinsState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, PinsStateUI.copy$default((PinsStateUI) value, false, null, null, false, false, false, false, false, 127, null)));
                Iterator<T> it = ((PinsStateUI) PinsViewModel.this.getPinsState().getValue()).getGuestPinCard().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((PinCardState) next).isLoggedInUser());
                PinCardState pinCardState = (PinCardState) next;
                boolean zIsOnePinForAll = ((PinsStateUI) PinsViewModel.this.getPinsState().getValue()).isOnePinForAll();
                List<PinCardState> guestPinCard = ((PinsStateUI) PinsViewModel.this._pinsState.getValue()).getGuestPinCard();
                ArrayList<PinCardState> arrayList = new ArrayList();
                for (Object obj2 : guestPinCard) {
                    if (!((PinCardState) obj2).isPinAvailable()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                for (PinCardState pinCardState2 : arrayList) {
                    arrayList2.add(new Pin(pinCardState2.getGuestId(), pinCardState2.getGuestPin()));
                }
                if (zIsOnePinForAll) {
                    arrayList2 = null;
                }
                if (arrayList2 == null) {
                    List<PinCardState> guestPinCard2 = ((PinsStateUI) PinsViewModel.this._pinsState.getValue()).getGuestPinCard();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : guestPinCard2) {
                        if (!((PinCardState) obj3).isPinAvailable()) {
                            arrayList3.add(obj3);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        String guestId = ((PinCardState) it2.next()).getGuestId();
                        String guestPin = pinCardState != null ? pinCardState.getGuestPin() : null;
                        if (guestPin == null) {
                            guestPin = "";
                        }
                        arrayList4.add(new Pin(guestId, guestPin));
                    }
                    arrayList2 = arrayList4;
                }
                PinsViewModel.this.pinsRepository.onSavePins(arrayList2);
                this.$onSaveSuccess.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PinsViewModel(@NotNull PinsRepository pinsRepository) {
        Intrinsics.checkNotNullParameter(pinsRepository, "pinsRepository");
        this.pinsRepository = pinsRepository;
        d0<PinsStateUI> d0VarA = s0.a(new PinsStateUI(false, null, null, false, false, false, false, false, 255, null));
        this._pinsState = d0VarA;
        this.pinsState = d0VarA;
        this.isDataComplete = true;
        fetchPinsContent();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0087 A[EDGE_INSN: B:43:0x0087->B:44:0x0088 BREAK  A[LOOP:1: B:38:0x0074->B:42:0x0084]] */
    private final PinsValidationInput arePinEntriesValid(String input, String confirmation) {
        PinsErrors errors;
        PinsErrors errors2;
        PinsErrors errors3;
        PinsErrors errors4;
        PinsErrors errors5;
        PinsErrors errors6;
        PinsContent data = ((PinsStateUI) this.pinsState.getValue()).getData();
        String pinsMatchedLabel = null;
        PinsDetailViewCopies copies = data != null ? data.getCopies() : null;
        boolean zIsBlank = StringsKt.isBlank(input);
        boolean zIsBlank2 = StringsKt.isBlank(confirmation);
        boolean z = true;
        boolean z2 = ((input.length() == 4 || zIsBlank) && (confirmation.length() == 4 || zIsBlank2)) ? false : true;
        boolean z3 = (!zIsBlank && (StringsKt.contains$default("0123456789", input, false, 2, (Object) null) || StringsKt.contains$default("9876543210", input, false, 2, (Object) null))) || (!zIsBlank2 && zIsBlank && (StringsKt.contains$default("0123456789", confirmation, false, 2, (Object) null) || StringsKt.contains$default("9876543210", confirmation, false, 2, (Object) null)));
        if (zIsBlank) {
            if (zIsBlank2) {
                z = false;
                break;
            }
            z = false;
            break;
        }
        int i = 0;
        while (true) {
            if (i < input.length()) {
                if (input.charAt(i) != input.charAt(0)) {
                    if (zIsBlank2 || !zIsBlank) {
                        z = false;
                        break;
                    }
                    for (int i2 = 0; i2 < confirmation.length(); i2++) {
                        if (confirmation.charAt(i2) != confirmation.charAt(0)) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(input, confirmation);
        if (z2) {
            if (copies != null && (errors6 = copies.getErrors()) != null) {
                pinsMatchedLabel = errors6.getPinInvalid();
            }
            return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (z3) {
            if (copies != null && (errors5 = copies.getErrors()) != null) {
                pinsMatchedLabel = errors5.getPinSecuentialError();
            }
            return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (z) {
            if (copies != null && (errors4 = copies.getErrors()) != null) {
                pinsMatchedLabel = errors4.getPinRepeatedError();
            }
            return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (zIsBlank) {
            if (copies != null && (errors3 = copies.getErrors()) != null) {
                pinsMatchedLabel = errors3.getPinInvalid();
            }
            return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (zIsBlank2) {
            if (copies != null && (errors2 = copies.getErrors()) != null) {
                pinsMatchedLabel = errors2.getConfirmPinRequired();
            }
            return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (zAreEqual) {
            pinsMatchedLabel = copies != null ? copies.getPinsMatchedLabel() : null;
            return new PinsValidationInput.SuccessPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
        }
        if (copies != null && (errors = copies.getErrors()) != null) {
            pinsMatchedLabel = errors.getPinMismatchError();
        }
        return new PinsValidationInput.ErrorPin(pinsMatchedLabel != null ? pinsMatchedLabel : "");
    }

    private final PinsStateUI getCurrentState() {
        return (PinsStateUI) this._pinsState.getValue();
    }

    private final boolean isPinConfirmed(String input, String confirmation) {
        if (!(StringsKt.isBlank(input) && StringsKt.isBlank(confirmation)) && input.length() > 0 && confirmation.length() > 0) {
            return Intrinsics.areEqual(input, confirmation);
        }
        return false;
    }

    public static /* synthetic */ void onPinChanged$default(PinsViewModel pinsViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        pinsViewModel.onPinChanged(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PinCardState> transformPinsContent(List<? extends AccountDetailGuest> guestsDetails, Map<String, String> guestsAvatars) {
        List<? extends AccountDetailGuest> list = guestsDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AccountDetailGuest accountDetailGuest : list) {
            ExternalReference externalReference = accountDetailGuest.getExternalReference();
            String referenceValue = externalReference != null ? externalReference.getReferenceValue() : null;
            if (referenceValue == null) {
                referenceValue = "";
            }
            String firstName = accountDetailGuest.getFirstName();
            if (firstName == null) {
                firstName = "";
            }
            String lastName = accountDetailGuest.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            String str = firstName + " " + lastName;
            ExternalReference externalReference2 = accountDetailGuest.getExternalReference();
            String referenceValue2 = externalReference2 != null ? externalReference2.getReferenceValue() : null;
            if (referenceValue2 == null) {
                referenceValue2 = "";
            }
            String str2 = guestsAvatars.get(referenceValue2);
            String str3 = str2 != null ? str2 : "";
            ExternalReference externalReference3 = accountDetailGuest.getExternalReference();
            boolean zAreEqual = Intrinsics.areEqual(externalReference3 != null ? externalReference3.getReferenceValue() : null, this.pinsRepository.getLoggedUserId());
            Boolean isPinAvailable = accountDetailGuest.getIsPinAvailable();
            arrayList.add(new PinCardState(referenceValue, str, str3, null, null, zAreEqual, false, false, isPinAvailable != null ? isPinAvailable.booleanValue() : true, null, 728, null));
        }
        return arrayList;
    }

    public final void fetchPinsContent() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final StateFlow<PinsStateUI> getPinsState() {
        return this.pinsState;
    }

    /* JADX INFO: renamed from: isDataComplete, reason: from getter */
    public final boolean getIsDataComplete() {
        return this.isDataComplete;
    }

    public final void onCheckBoxCheck(boolean isChecked) {
        Object value;
        PinsStateUI pinsStateUI;
        ArrayList arrayList;
        d0<PinsStateUI> d0Var = this._pinsState;
        do {
            value = d0Var.getValue();
            pinsStateUI = (PinsStateUI) value;
            List<PinCardState> guestPinCard = ((PinsStateUI) this.pinsState.getValue()).getGuestPinCard();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestPinCard, 10));
            for (PinCardState pinCardState : guestPinCard) {
                boolean zIsLoggedInUser = pinCardState.isLoggedInUser();
                PinsValidationInput pinsErrorLabel = !zIsLoggedInUser ? PinsValidationInput.Default.INSTANCE : pinCardState.getPinsErrorLabel();
                arrayList.add(PinCardState.copy$default(pinCardState, null, null, null, !zIsLoggedInUser ? "" : pinCardState.getGuestPin(), zIsLoggedInUser ? pinCardState.getGuestPinConfirmation() : "", false, !zIsLoggedInUser ? true : pinCardState.isPinMatch(), false, false, pinsErrorLabel, 423, null));
            }
        } while (!d0Var.b(value, PinsStateUI.copy$default(pinsStateUI, false, arrayList, null, isChecked, false, false, false, false, 245, null)));
    }

    public final void onPinChanged(@NotNull String userId, @NotNull String pinInput, boolean isConfirmationField) {
        Object obj;
        ArrayList arrayList;
        PinsValidationInput pinsValidationInputArePinEntriesValid;
        String str = userId;
        String str2 = pinInput;
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(str2, "pinInput");
        d0<PinsStateUI> d0Var = this._pinsState;
        while (true) {
            Object value = d0Var.getValue();
            PinsStateUI pinsStateUI = (PinsStateUI) value;
            List<PinCardState> guestPinCard = pinsStateUI.getGuestPinCard();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestPinCard, 10));
            for (PinCardState pinCardStateCopy$default : guestPinCard) {
                if (!Intrinsics.areEqual(str, pinCardStateCopy$default.getGuestId())) {
                    obj = value;
                    arrayList = arrayList2;
                } else if (isConfirmationField) {
                    boolean z = (arePinEntriesValid(pinCardStateCopy$default.getGuestPin(), str2) instanceof PinsValidationInput.SuccessPin) && isPinConfirmed(str2, pinCardStateCopy$default.getGuestPin());
                    pinsValidationInputArePinEntriesValid = isPinConfirmed(str2, pinCardStateCopy$default.getGuestPin()) ? arePinEntriesValid(pinCardStateCopy$default.getGuestPin(), str2) : null;
                    if (pinsValidationInputArePinEntriesValid == null) {
                        pinsValidationInputArePinEntriesValid = arePinEntriesValid(pinCardStateCopy$default.getGuestPin(), str2);
                    }
                    obj = value;
                    arrayList = arrayList2;
                    pinCardStateCopy$default = PinCardState.copy$default(pinCardStateCopy$default, null, null, null, null, pinInput, false, z, false, false, pinsValidationInputArePinEntriesValid, 431, null);
                } else {
                    obj = value;
                    arrayList = arrayList2;
                    boolean z2 = (arePinEntriesValid(str2, pinCardStateCopy$default.getGuestPinConfirmation()) instanceof PinsValidationInput.SuccessPin) && isPinConfirmed(str2, pinCardStateCopy$default.getGuestPinConfirmation());
                    pinsValidationInputArePinEntriesValid = isPinConfirmed(str2, pinCardStateCopy$default.getGuestPinConfirmation()) ? arePinEntriesValid(str2, pinCardStateCopy$default.getGuestPinConfirmation()) : null;
                    if (pinsValidationInputArePinEntriesValid == null) {
                        pinsValidationInputArePinEntriesValid = arePinEntriesValid(str2, pinCardStateCopy$default.getGuestPinConfirmation());
                    }
                    pinCardStateCopy$default = PinCardState.copy$default(pinCardStateCopy$default, null, null, null, str2, null, false, z2, false, false, pinsValidationInputArePinEntriesValid, 439, null);
                }
                arrayList.add(pinCardStateCopy$default);
                str2 = pinInput;
                arrayList2 = arrayList;
                value = obj;
                str = userId;
            }
            if (d0Var.b(value, PinsStateUI.copy$default(pinsStateUI, false, arrayList2, null, false, false, false, false, false, 253, null))) {
                return;
            }
            str = userId;
            str2 = pinInput;
        }
    }

    public final void onSavePins(@NotNull Function0<Unit> onSaveSuccess) {
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        if (((PinsStateUI) this.pinsState.getValue()).isClickEnabled()) {
            i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00301(onSaveSuccess, null), 3, (Object) null);
        }
    }

    public final void setDataComplete(boolean z) {
        this.isDataComplete = z;
    }

    public final void toogleDialogVisibility() {
        Object value;
        d0<PinsStateUI> d0Var = this._pinsState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, PinsStateUI.copy$default((PinsStateUI) value, false, null, null, false, false, false, !((PinsStateUI) this.pinsState.getValue()).getShowConfirmDialog(), true, 63, null)));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0183  */
    public final void validatePinData() {
        ArrayList arrayList;
        PinsDetailViewCopies copies;
        PinsErrors errors;
        d0<PinsStateUI> d0Var;
        Object value;
        PinsStateUI pinsStateUI;
        PinsStateUI pinsStateUICopy$default;
        boolean z = false;
        if (!((PinsStateUI) this.pinsState.getValue()).isOnePinForAll()) {
            List<PinCardState> guestPinCard = ((PinsStateUI) this.pinsState.getValue()).getGuestPinCard();
            ArrayList<PinCardState> arrayList2 = new ArrayList();
            for (Object obj : guestPinCard) {
                if (!((PinCardState) obj).isPinAvailable()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (PinCardState pinCardState : arrayList2) {
                arrayList3.add(Boolean.valueOf(arePinEntriesValid(pinCardState.getGuestPin(), pinCardState.getGuestPinConfirmation()) instanceof PinsValidationInput.ErrorPin));
            }
            if (!arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue()) {
                        z = true;
                        break;
                    }
                }
            }
            this.isDataComplete = !z;
            if (z) {
                List<PinCardState> guestPinCard2 = ((PinsStateUI) this.pinsState.getValue()).getGuestPinCard();
                ArrayList<PinCardState> arrayList4 = new ArrayList();
                for (Object obj2 : guestPinCard2) {
                    if (!((PinCardState) obj2).isPinAvailable()) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                for (PinCardState pinCardState2 : arrayList4) {
                    PinsContent data = getCurrentState().getData();
                    String pinInvalid = (data == null || (copies = data.getCopies()) == null || (errors = copies.getErrors()) == null) ? null : errors.getPinInvalid();
                    if (pinInvalid == null) {
                        pinInvalid = "";
                    }
                    arrayList5.add(PinCardState.copy$default(pinCardState2, null, null, null, null, null, false, false, false, false, new PinsValidationInput.ErrorPin(pinInvalid), 447, null));
                }
                arrayList = arrayList5;
            }
            d0Var = this._pinsState;
            do {
                value = d0Var.getValue();
                pinsStateUI = (PinsStateUI) value;
                if (arrayList != null || arrayList.isEmpty()) {
                    boolean z2 = this.isDataComplete;
                    pinsStateUICopy$default = PinsStateUI.copy$default(pinsStateUI, false, null, null, false, !z2, false, z2, false, 175, null);
                } else {
                    boolean z3 = this.isDataComplete;
                    pinsStateUICopy$default = PinsStateUI.copy$default(pinsStateUI, false, arrayList, null, false, !z3, false, z3, false, 173, null);
                }
            } while (!d0Var.b(value, pinsStateUICopy$default));
        }
        List<PinCardState> guestPinCard3 = ((PinsStateUI) this.pinsState.getValue()).getGuestPinCard();
        if (!(guestPinCard3 instanceof Collection) || !guestPinCard3.isEmpty()) {
            for (PinCardState pinCardState3 : guestPinCard3) {
                if (pinCardState3.isLoggedInUser() && !pinCardState3.isPinMatch() && !pinCardState3.isPinAvailable()) {
                    z = true;
                    break;
                }
            }
        }
        this.isDataComplete = !z;
        arrayList = null;
        d0Var = this._pinsState;
        do {
            value = d0Var.getValue();
            pinsStateUI = (PinsStateUI) value;
            if (arrayList != null) {
                boolean z4 = this.isDataComplete;
                pinsStateUICopy$default = PinsStateUI.copy$default(pinsStateUI, false, null, null, false, !z4, false, z4, false, 175, null);
            } else {
                boolean z5 = this.isDataComplete;
                pinsStateUICopy$default = PinsStateUI.copy$default(pinsStateUI, false, null, null, false, !z5, false, z5, false, 175, null);
            }
        } while (!d0Var.b(value, pinsStateUICopy$default));
    }
}
