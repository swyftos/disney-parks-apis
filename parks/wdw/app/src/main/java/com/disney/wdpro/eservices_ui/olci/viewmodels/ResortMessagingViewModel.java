package com.disney.wdpro.eservices_ui.olci.viewmodels;

import android.util.Patterns;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ResortMessagingData;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingErrors;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.FieldErrorType;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ResortMessagingScreenState;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import fb.m;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001>B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J3\u0010*\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\bJ\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u00104\u001a\b\u0012\u0004\u0012\u000200038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "resortMessagingRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;)V", "", "loadScreenData", "()V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FieldErrorType;", "field", "", "getErrorString", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FieldErrorType;)Ljava/lang/String;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "onSaveData", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isClickEnabled", "changeSaveClickEnabled", "(Z)V", "newValue", "onEmailChange", "(Ljava/lang/String;)V", "onNumberChange", "validateEmail", "(Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FieldErrorType;", "number", "validateNumber", "", "index", "onOptionSelected", "(I)V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;", "screenData", "getOptionPreselected", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ResortMessagingData;)I", "optionSelected", CallDialogFragment.PHONE_NUMBER_ARGS, "Lkotlin/Function0;", "onSaveSuccess", "validateActiveFields", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "onRemoveEmailError", "onRemovePhoneNumberError", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortMessagingRepository;", "Lpo0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ResortMessagingScreenState;", "_uiState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;", "staticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingDetailCopies;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortMessagingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,272:1\n230#2,5:273\n230#2,3:278\n233#2,2:287\n230#2,5:291\n230#2,5:296\n230#2,5:301\n230#2,5:306\n230#2,5:311\n230#2,5:316\n434#3:281\n507#3,5:282\n1069#3,2:289\n*S KotlinDebug\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel\n*L\n61#1:273,5\n69#1:278,3\n69#1:287,2\n173#1:291,5\n186#1:296,5\n199#1:301,5\n222#1:306,5\n231#1:311,5\n255#1:316,5\n71#1:281\n71#1:282,5\n97#1:289,2\n*E\n"})
public final class ResortMessagingViewModel extends r1 {
    public static final int BOOTH_ITEM = 2;
    public static final int EMAIL_ITEM = 1;
    public static final int EMAIL_MAX_LENGTH = 100;
    private static final int ERROR_INDEX = -1;
    public static final int TEXT_MESSAGE_ITEM = 0;
    public static final int US_PHONE_NUMBER_SIZE = 10;
    public static final int US_PHONE_NUMBER_SIZE_FIXED = 14;

    @NotNull
    private final d0<ResortMessagingScreenState> _uiState;

    @Nullable
    private f2 job;

    @NotNull
    private final ResortMessagingRepository resortMessagingRepository;

    @Nullable
    private ResortMessagingDetailCopies staticContent;

    @NotNull
    private final StateFlow<ResortMessagingScreenState> uiState;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$1", f = "ResortMessagingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortMessagingViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ResortMessagingViewModel.this.loadScreenData();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$loadScreenData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$loadScreenData$1", f = "ResortMessagingViewModel.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nResortMessagingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel$loadScreenData$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,272:1\n230#2,5:273\n230#2,5:278\n*S KotlinDebug\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel$loadScreenData$1\n*L\n41#1:273,5\n51#1:278,5\n*E\n"})
    static final class C02261 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C02261(Continuation<? super C02261> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortMessagingViewModel.this.new C02261(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objFetchScreenInfo;
            Object value;
            Object value2;
            ResortMessagingScreenState resortMessagingScreenState;
            int optionPreselected;
            String str;
            String mobile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ResortMessagingRepository resortMessagingRepository = ResortMessagingViewModel.this.resortMessagingRepository;
                this.label = 1;
                objFetchScreenInfo = resortMessagingRepository.fetchScreenInfo(this);
                if (objFetchScreenInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objFetchScreenInfo = obj;
            }
            ResortMessagingData resortMessagingData = (ResortMessagingData) objFetchScreenInfo;
            if (resortMessagingData != null) {
                ResortMessagingViewModel.this.staticContent = resortMessagingData.getCopies();
                d0 d0Var = ResortMessagingViewModel.this._uiState;
                ResortMessagingViewModel resortMessagingViewModel = ResortMessagingViewModel.this;
                do {
                    value2 = d0Var.getValue();
                    resortMessagingScreenState = (ResortMessagingScreenState) value2;
                    optionPreselected = resortMessagingViewModel.getOptionPreselected(resortMessagingData);
                    String email = resortMessagingData.getEmail();
                    str = email == null ? "" : email;
                    mobile = resortMessagingData.getMobile();
                } while (!d0Var.c(value2, ResortMessagingScreenState.copy$default(resortMessagingScreenState, false, null, resortMessagingData, false, optionPreselected, str, mobile == null ? "" : mobile, false, false, null, null, 1930, null)));
            } else {
                d0 d0Var2 = ResortMessagingViewModel.this._uiState;
                do {
                    value = d0Var2.getValue();
                } while (!d0Var2.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, false, 0, null, null, false, false, null, null, 2046, null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$onOptionSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel$onOptionSelected$1", f = "ResortMessagingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nResortMessagingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel$onOptionSelected$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n230#2,3:273\n233#2,2:277\n230#2,5:279\n230#2,5:284\n1#3:276\n*S KotlinDebug\n*F\n+ 1 ResortMessagingViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortMessagingViewModel$onOptionSelected$1\n*L\n110#1:273,3\n110#1:277,2\n120#1:279,5\n131#1:284,5\n*E\n"})
    static final class C02271 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02271(int i, Continuation<? super C02271> continuation) {
            super(2, continuation);
            this.$index = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortMessagingViewModel.this.new C02271(this.$index, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:30:0x0067 A[PHI: r8
  0x0067: PHI (r8v20 java.lang.String) = (r8v19 java.lang.String), (r8v30 java.lang.String) binds: [B:24:0x0059, B:28:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:47:0x0091  */
        /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:81:0x00f8 A[PHI: r8
  0x00f8: PHI (r8v9 java.lang.String) = (r8v8 java.lang.String), (r8v12 java.lang.String) binds: [B:75:0x00ea, B:79:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object invokeSuspend(Object obj) {
            Object value;
            ResortMessagingScreenState resortMessagingScreenState;
            String mobile;
            Object value2;
            ResortMessagingScreenState resortMessagingScreenState2;
            boolean z;
            String str;
            Object value3;
            ResortMessagingScreenState resortMessagingScreenState3;
            String str2;
            String mobile2;
            boolean z2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ResortMessagingData staticData = ((ResortMessagingScreenState) ResortMessagingViewModel.this.getUiState().getValue()).getStaticData();
            int i = this.$index;
            if (i == 0) {
                d0 d0Var = ResortMessagingViewModel.this._uiState;
                int i2 = this.$index;
                do {
                    value = d0Var.getValue();
                    resortMessagingScreenState = (ResortMessagingScreenState) value;
                    mobile = staticData != null ? staticData.getMobile() : null;
                    String email = staticData != null ? staticData.getEmail() : null;
                    if (!(email == null || email.length() == 0)) {
                        mobile = null;
                    }
                } while (!d0Var.c(value, ResortMessagingScreenState.copy$default(resortMessagingScreenState, false, null, null, false, i2, null, mobile == null ? "" : mobile, false, false, null, null, 1711, null)));
            } else if (i == 1) {
                d0 d0Var2 = ResortMessagingViewModel.this._uiState;
                int i3 = this.$index;
                do {
                    value2 = d0Var2.getValue();
                    resortMessagingScreenState2 = (ResortMessagingScreenState) value2;
                    String email2 = staticData != null ? staticData.getEmail() : null;
                    if (m.b(email2)) {
                        String mobile3 = staticData != null ? staticData.getMobile() : null;
                        if (mobile3 == null || mobile3.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        email2 = null;
                    }
                    if (email2 != null) {
                        str = email2;
                    } else {
                        email2 = staticData != null ? staticData.getMdxEmail() : null;
                        if (email2 == null) {
                            str = "";
                        } else {
                            str = email2;
                        }
                    }
                } while (!d0Var2.c(value2, ResortMessagingScreenState.copy$default(resortMessagingScreenState2, false, null, null, false, i3, str, null, false, false, null, null, 1871, null)));
            } else if (i == 2) {
                d0 d0Var3 = ResortMessagingViewModel.this._uiState;
                int i4 = this.$index;
                do {
                    value3 = d0Var3.getValue();
                    resortMessagingScreenState3 = (ResortMessagingScreenState) value3;
                    String email3 = staticData != null ? staticData.getEmail() : null;
                    if (m.b(email3)) {
                        if (!m.b(staticData != null ? staticData.getMobile() : null)) {
                            email3 = null;
                        }
                    } else {
                        email3 = null;
                    }
                    if (email3 != null) {
                        str2 = email3;
                    } else {
                        email3 = staticData != null ? staticData.getMdxEmail() : null;
                        if (email3 == null) {
                            str2 = "";
                        } else {
                            str2 = email3;
                        }
                    }
                    mobile2 = staticData != null ? staticData.getMobile() : null;
                    if (mobile2 == null) {
                        mobile2 = "";
                    }
                    if (m.b(staticData != null ? staticData.getEmail() : null)) {
                        if (m.b(staticData != null ? staticData.getMobile() : null)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        mobile2 = null;
                    }
                } while (!d0Var3.c(value3, ResortMessagingScreenState.copy$default(resortMessagingScreenState3, false, null, null, false, i4, str2, mobile2 == null ? "" : mobile2, false, false, null, null, 1551, null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ResortMessagingViewModel(@NotNull ResortMessagingRepository resortMessagingRepository) {
        Intrinsics.checkNotNullParameter(resortMessagingRepository, "resortMessagingRepository");
        this.resortMessagingRepository = resortMessagingRepository;
        d0<ResortMessagingScreenState> d0VarA = s0.a(new ResortMessagingScreenState(false, null, null, false, 0, null, null, false, false, null, null, 2047, null));
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        this.job = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void changeSaveClickEnabled(boolean isClickEnabled) {
        Object value;
        d0<ResortMessagingScreenState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, isClickEnabled, 0, null, null, false, false, null, null, 2039, null)));
    }

    private final String getErrorString(FieldErrorType field) {
        if (field instanceof FieldErrorType.ErrorEmpty) {
            return ((FieldErrorType.ErrorEmpty) field).getMessage();
        }
        return field instanceof FieldErrorType.ErrorInvalid ? ((FieldErrorType.ErrorInvalid) field).getMessage() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadScreenData() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02261(null), 3, (Object) null);
    }

    private final void onSaveData(String email, String phone) {
        this.resortMessagingRepository.saveInfo(email, phone);
    }

    static /* synthetic */ void onSaveData$default(ResortMessagingViewModel resortMessagingViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        resortMessagingViewModel.onSaveData(str, str2);
    }

    public final int getOptionPreselected(@NotNull ResortMessagingData screenData) {
        String mobile;
        String mobile2;
        String mobile3;
        Intrinsics.checkNotNullParameter(screenData, "screenData");
        if (!screenData.isOlciEdition() && !this.resortMessagingRepository.isAlreadySaved()) {
            return 0;
        }
        String email = screenData.getEmail();
        if ((email == null || email.length() == 0) && (mobile = screenData.getMobile()) != null && mobile.length() != 0) {
            return 0;
        }
        String email2 = screenData.getEmail();
        if (email2 != null && email2.length() != 0 && ((mobile3 = screenData.getMobile()) == null || mobile3.length() == 0)) {
            return 1;
        }
        String email3 = screenData.getEmail();
        return (email3 == null || email3.length() == 0 || (mobile2 = screenData.getMobile()) == null || mobile2.length() == 0) ? 0 : 2;
    }

    @NotNull
    public final StateFlow<ResortMessagingScreenState> getUiState() {
        return this.uiState;
    }

    public final void onEmailChange(@NotNull String newValue) {
        String str = newValue;
        Intrinsics.checkNotNullParameter(str, "newValue");
        d0<ResortMessagingScreenState> d0Var = this._uiState;
        while (true) {
            Object value = d0Var.getValue();
            if (d0Var.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, false, 0, str, null, false, false, null, null, 2015, null))) {
                return;
            } else {
                str = newValue;
            }
        }
    }

    public final void onNumberChange(@NotNull String newValue) throws IOException {
        Object value;
        ResortMessagingScreenState resortMessagingScreenState;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        d0<ResortMessagingScreenState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
            resortMessagingScreenState = (ResortMessagingScreenState) value;
            sb = new StringBuilder();
            int length = newValue.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = newValue.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
        } while (!d0Var.c(value, ResortMessagingScreenState.copy$default(resortMessagingScreenState, false, null, null, false, 0, null, StringsKt.take(sb.toString(), 10), false, false, null, null, 1983, null)));
    }

    public final void onOptionSelected(int index) {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02271(index, null), 3, (Object) null);
    }

    public final void onRemoveEmailError() {
        Object value;
        d0<ResortMessagingScreenState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, false, 0, null, null, false, false, "", null, 1407, null)));
    }

    public final void onRemovePhoneNumberError() {
        Object value;
        d0<ResortMessagingScreenState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, false, 0, null, null, false, false, null, "", 767, null)));
    }

    public final void validateActiveFields(int optionSelected, @NotNull String phoneNumber, @NotNull String email, @NotNull Function0<Unit> onSaveSuccess) {
        Object value;
        boolean z;
        Object value2;
        boolean z2;
        Object value3;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(phoneNumber, CallDialogFragment.PHONE_NUMBER_ARGS);
        Intrinsics.checkNotNullParameter(email, OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE);
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        FieldErrorType fieldErrorTypeValidateNumber = validateNumber(phoneNumber);
        FieldErrorType fieldErrorTypeValidateEmail = validateEmail(email);
        if (((ResortMessagingScreenState) this.uiState.getValue()).isClickEnabled()) {
            changeSaveClickEnabled(false);
            if (optionSelected == 0) {
                d0<ResortMessagingScreenState> d0Var = this._uiState;
                do {
                    value = d0Var.getValue();
                    z = fieldErrorTypeValidateNumber instanceof FieldErrorType.Valid;
                } while (!d0Var.c(value, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value, false, null, null, !z, 0, null, null, false, !z, null, getErrorString(fieldErrorTypeValidateNumber), 759, null)));
                if (z) {
                    onSaveData$default(this, null, phoneNumber, 1, null);
                    onSaveSuccess.invoke();
                    return;
                }
                return;
            }
            if (optionSelected == 1) {
                d0<ResortMessagingScreenState> d0Var2 = this._uiState;
                do {
                    value2 = d0Var2.getValue();
                    z2 = fieldErrorTypeValidateEmail instanceof FieldErrorType.Valid;
                } while (!d0Var2.c(value2, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value2, false, null, null, !z2, 0, null, null, !z2, false, getErrorString(fieldErrorTypeValidateEmail), null, 1399, null)));
                if (z2) {
                    onSaveData$default(this, email, null, 2, null);
                    onSaveSuccess.invoke();
                    return;
                }
                return;
            }
            if (optionSelected != 2) {
                return;
            }
            d0<ResortMessagingScreenState> d0Var3 = this._uiState;
            do {
                value3 = d0Var3.getValue();
                z3 = fieldErrorTypeValidateNumber instanceof FieldErrorType.Valid;
                z4 = fieldErrorTypeValidateEmail instanceof FieldErrorType.Valid;
            } while (!d0Var3.c(value3, ResortMessagingScreenState.copy$default((ResortMessagingScreenState) value3, false, null, null, (z3 && z4) ? false : true, 0, null, null, !z4, !z3, getErrorString(fieldErrorTypeValidateEmail), getErrorString(fieldErrorTypeValidateNumber), 119, null)));
            if (z3 && z4) {
                onSaveData(email, phoneNumber);
                onSaveSuccess.invoke();
            }
        }
    }

    @NotNull
    public final FieldErrorType validateEmail(@NotNull String email) {
        ResortMessagingErrors errors;
        ResortMessagingErrors errors2;
        Intrinsics.checkNotNullParameter(email, OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE);
        String invalidEmailText = null;
        if (StringsKt.isBlank(email)) {
            ResortMessagingDetailCopies resortMessagingDetailCopies = this.staticContent;
            if (resortMessagingDetailCopies != null && (errors2 = resortMessagingDetailCopies.getErrors()) != null) {
                invalidEmailText = errors2.getInvalidEmailText();
            }
            return new FieldErrorType.ErrorEmpty(invalidEmailText != null ? invalidEmailText : "");
        }
        if (email.length() <= 100 && Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return FieldErrorType.Valid.INSTANCE;
        }
        ResortMessagingDetailCopies resortMessagingDetailCopies2 = this.staticContent;
        if (resortMessagingDetailCopies2 != null && (errors = resortMessagingDetailCopies2.getErrors()) != null) {
            invalidEmailText = errors.getInvalidEmailText();
        }
        return new FieldErrorType.ErrorInvalid(invalidEmailText != null ? invalidEmailText : "");
    }

    @NotNull
    public final FieldErrorType validateNumber(@NotNull String number) {
        ResortMessagingErrors errors;
        ResortMessagingErrors errors2;
        Intrinsics.checkNotNullParameter(number, "number");
        String invalidPhoneText = null;
        if (StringsKt.isBlank(number)) {
            ResortMessagingDetailCopies resortMessagingDetailCopies = this.staticContent;
            if (resortMessagingDetailCopies != null && (errors2 = resortMessagingDetailCopies.getErrors()) != null) {
                invalidPhoneText = errors2.getInvalidPhoneText();
            }
            return new FieldErrorType.ErrorEmpty(invalidPhoneText != null ? invalidPhoneText : "");
        }
        if (number.length() == 10) {
            for (int i = 0; i < number.length(); i++) {
                if (Character.isDigit(number.charAt(i))) {
                }
            }
            return FieldErrorType.Valid.INSTANCE;
        }
        ResortMessagingDetailCopies resortMessagingDetailCopies2 = this.staticContent;
        if (resortMessagingDetailCopies2 != null && (errors = resortMessagingDetailCopies2.getErrors()) != null) {
            invalidPhoneText = errors.getInvalidPhoneText();
        }
        return new FieldErrorType.ErrorInvalid(invalidPhoneText != null ? invalidPhoneText : "");
    }
}
