package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BadgeCounterViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0012¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0012¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "badgeCounterRepository", "Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/support/badging/BadgeCounterRepository;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lcom/disney/wdpro/support/badging/BadgeCounterEntity;", "badgeCounterEntity", "", "showBadge", "(Lcom/disney/wdpro/support/badging/BadgeCounterEntity;)Z", "", "messages", "(Lcom/disney/wdpro/support/badging/BadgeCounterEntity;)I", "", "messageString", "(Lcom/disney/wdpro/support/badging/BadgeCounterEntity;)Ljava/lang/String;", "Landroidx/lifecycle/LiveData;", "getBadgeInBottomBar", "()Landroidx/lifecycle/LiveData;", "subscriber", "getMessages", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/badging/BadgeCounterRepository;", "Lkotlinx/coroutines/CoroutineDispatcher;", "badgeInBottomBar", "Landroidx/lifecycle/LiveData;", "badgeForAsyncMessages", "badgeForAsyncMessagesLivePerson", "badgeForVPW", "badgeStringForVPWFeatureMenu", "badgeForNotificationCenter", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class BadgeCounterViewModel extends ViewModel {
    private final BadgeCounterRepository badgeCounterRepository;
    private LiveData<Integer> badgeForAsyncMessages;
    private LiveData<Integer> badgeForAsyncMessagesLivePerson;
    private LiveData<Integer> badgeForNotificationCenter;
    private LiveData<Integer> badgeForVPW;
    private LiveData<Boolean> badgeInBottomBar;
    private LiveData<String> badgeStringForVPWFeatureMenu;
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.support.badging.BadgeCounterViewModel$getMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BadgeCounterViewModel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.support.badging.BadgeCounterViewModel", f = "BadgeCounterViewModel.kt", i = {}, l = {111}, m = "getMessages$suspendImpl", n = {}, s = {})
    static final class C03381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03381(Continuation<? super C03381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BadgeCounterViewModel.getMessages$suspendImpl(BadgeCounterViewModel.this, null, this);
        }
    }

    public Object getMessages(String str, Continuation<? super Integer> continuation) {
        return getMessages$suspendImpl(this, str, continuation);
    }

    @Inject
    public BadgeCounterViewModel(BadgeCounterRepository badgeCounterRepository, @Named("ioDispatcher") CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(badgeCounterRepository, "badgeCounterRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "ioDispatcher");
        this.badgeCounterRepository = badgeCounterRepository;
        this.ioDispatcher = coroutineDispatcher;
        this.badgeInBottomBar = new MutableLiveData();
        this.badgeForAsyncMessages = new MutableLiveData();
        this.badgeForAsyncMessagesLivePerson = new MutableLiveData();
        this.badgeForVPW = new MutableLiveData();
        this.badgeStringForVPWFeatureMenu = new MutableLiveData();
        this.badgeForNotificationCenter = new MutableLiveData();
        this.badgeInBottomBar = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_BOTTOM_BAR"), new Function1<BadgeCounterEntity, Boolean>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.1
            {
                super(1);
            }

            public final Boolean invoke(BadgeCounterEntity badgeCounterEntity) {
                return Boolean.valueOf(BadgeCounterViewModel.this.showBadge(badgeCounterEntity));
            }
        });
        this.badgeForAsyncMessages = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_ASYNC_MESSAGES"), new Function1<BadgeCounterEntity, Integer>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.2
            {
                super(1);
            }

            public final Integer invoke(BadgeCounterEntity badgeCounterEntity) {
                return Integer.valueOf(BadgeCounterViewModel.this.messages(badgeCounterEntity));
            }
        });
        this.badgeForAsyncMessagesLivePerson = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_LIVE_CHAT"), new Function1<BadgeCounterEntity, Integer>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.3
            {
                super(1);
            }

            public final Integer invoke(BadgeCounterEntity badgeCounterEntity) {
                return Integer.valueOf(BadgeCounterViewModel.this.messages(badgeCounterEntity));
            }
        });
        this.badgeForVPW = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_VPW"), new Function1<BadgeCounterEntity, Integer>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.4
            {
                super(1);
            }

            public final Integer invoke(BadgeCounterEntity badgeCounterEntity) {
                return Integer.valueOf(BadgeCounterViewModel.this.messages(badgeCounterEntity));
            }
        });
        this.badgeStringForVPWFeatureMenu = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_VPW"), new Function1<BadgeCounterEntity, String>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.5
            {
                super(1);
            }

            public final String invoke(BadgeCounterEntity badgeCounterEntity) {
                return BadgeCounterViewModel.this.messageString(badgeCounterEntity);
            }
        });
        this.badgeForNotificationCenter = Transformations.map(badgeCounterRepository.getBadgeCounterById("BADGE_IN_NOTIFICATION_CENTER"), new Function1<BadgeCounterEntity, Integer>() { // from class: com.disney.wdpro.support.badging.BadgeCounterViewModel.6
            {
                super(1);
            }

            public final Integer invoke(BadgeCounterEntity badgeCounterEntity) {
                return Integer.valueOf(BadgeCounterViewModel.this.messages(badgeCounterEntity));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showBadge(BadgeCounterEntity badgeCounterEntity) {
        return badgeCounterEntity != null && badgeCounterEntity.getMessages() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int messages(BadgeCounterEntity badgeCounterEntity) {
        if (badgeCounterEntity != null) {
            return badgeCounterEntity.getMessages();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String messageString(BadgeCounterEntity badgeCounterEntity) {
        String badgeMessageString;
        return (badgeCounterEntity == null || (badgeMessageString = badgeCounterEntity.getBadgeMessageString()) == null) ? "" : badgeMessageString;
    }

    public LiveData<Boolean> getBadgeInBottomBar() {
        return this.badgeInBottomBar;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.badging.BadgeCounterViewModel$getMessages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BadgeCounterViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.support.badging.BadgeCounterViewModel$getMessages$2", f = "BadgeCounterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ String $subscriber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03392(String str, Continuation<? super C03392> continuation) {
            super(2, continuation);
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BadgeCounterViewModel.this.new C03392(this.$subscriber, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BadgeCounterViewModel.this.badgeCounterRepository.getBadgeCounterMessages(this.$subscriber).get();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object getMessages$suspendImpl(BadgeCounterViewModel badgeCounterViewModel, String str, Continuation<? super Integer> continuation) {
        C03381 c03381;
        if (continuation instanceof C03381) {
            c03381 = (C03381) continuation;
            int i = c03381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03381.label = i - Integer.MIN_VALUE;
            } else {
                c03381 = badgeCounterViewModel.new C03381(continuation);
            }
        } else {
            c03381 = badgeCounterViewModel.new C03381(continuation);
        }
        Object objWithContext = c03381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = badgeCounterViewModel.ioDispatcher;
            C03392 c03392 = badgeCounterViewModel.new C03392(str, null);
            c03381.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, c03392, c03381);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "suspend fun getMessages(…er).get()\n        }\n    }");
        return objWithContext;
    }
}
