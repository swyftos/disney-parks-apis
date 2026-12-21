package com.urbanairship.contacts;

import com.urbanairship.PrivacyManager;
import com.urbanairship.audience.AudienceOverrides;
import com.urbanairship.audience.AudienceOverridesProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006*\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"isContactsAudienceEnabled", "", "Lcom/urbanairship/PrivacyManager;", "(Lcom/urbanairship/PrivacyManager;)Z", "isContactsEnabled", "stableContactIdUpdates", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/urbanairship/contacts/ContactManager;", "getStableContactIdUpdates", "(Lcom/urbanairship/contacts/ContactManager;)Lkotlinx/coroutines/flow/Flow;", "contactUpdates", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "urbanairship-core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContact.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Contact.kt\ncom/urbanairship/contacts/ContactKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,627:1\n60#2:628\n63#2:632\n50#3:629\n55#3:631\n106#4:630\n*S KotlinDebug\n*F\n+ 1 Contact.kt\ncom/urbanairship/contacts/ContactKt\n*L\n618#1:628\n618#1:632\n618#1:629\n618#1:631\n618#1:630\n*E\n"})
public final class ContactKt {
    public static final boolean isContactsEnabled(@NotNull PrivacyManager privacyManager) {
        Intrinsics.checkNotNullParameter(privacyManager, "<this>");
        return privacyManager.isEnabled(new PrivacyManager.Feature[]{PrivacyManager.Feature.CONTACTS});
    }

    public static final boolean isContactsAudienceEnabled(@NotNull PrivacyManager privacyManager) {
        Intrinsics.checkNotNullParameter(privacyManager, "<this>");
        return privacyManager.isEnabled(new PrivacyManager.Feature[]{PrivacyManager.Feature.CONTACTS, PrivacyManager.Feature.TAGS_AND_ATTRIBUTES});
    }

    @NotNull
    public static final Flow<String> getStableContactIdUpdates(@NotNull ContactManager contactManager) {
        Intrinsics.checkNotNullParameter(contactManager, "<this>");
        final StateFlow<ContactIdUpdate> contactIdUpdates = contactManager.getContactIdUpdates();
        return new Flow<String>() { // from class: com.urbanairship.contacts.ContactKt$special$$inlined$mapNotNull$1
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = contactIdUpdates.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.urbanairship.contacts.ContactKt$special$$inlined$mapNotNull$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Contact.kt\ncom/urbanairship/contacts/ContactKt\n*L\n1#1,222:1\n61#2:223\n62#2:225\n619#3:224\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.urbanairship.contacts.ContactKt$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.urbanairship.contacts.ContactKt$special$$inlined$mapNotNull$1$2", f = "Contact.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= IntCompanionObject.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ContactIdUpdate contactIdUpdate = (ContactIdUpdate) obj;
                        String contactId = (contactIdUpdate == null || !contactIdUpdate.isStable()) ? null : contactIdUpdate.getContactId();
                        if (contactId != null) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(contactId, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactKt$contactUpdates$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AudienceOverridesProvider $this_contactUpdates;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AudienceOverridesProvider audienceOverridesProvider, Continuation continuation) {
            super(3, continuation);
            this.$this_contactUpdates = audienceOverridesProvider;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m136invokeOsBMiQA((String) obj, ((UInt) obj2).getData(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-OsBMiQA, reason: not valid java name */
        public final Object m136invokeOsBMiQA(String str, int i, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_contactUpdates, continuation);
            anonymousClass1.L$0 = str;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                AudienceOverridesProvider audienceOverridesProvider = this.$this_contactUpdates;
                this.label = 1;
                obj = audienceOverridesProvider.contactOverrides$urbanairship_core_release(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @NotNull
    public static final Flow<AudienceOverrides.Contact> contactUpdates(@NotNull AudienceOverridesProvider audienceOverridesProvider, @NotNull Flow<String> stableContactIdUpdates) {
        Intrinsics.checkNotNullParameter(audienceOverridesProvider, "<this>");
        Intrinsics.checkNotNullParameter(stableContactIdUpdates, "stableContactIdUpdates");
        return FlowKt.combine(stableContactIdUpdates, audienceOverridesProvider.getUpdates$urbanairship_core_release(), new AnonymousClass1(audienceOverridesProvider, null));
    }
}
