package apptentive.com.android.feedback.payload;

import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.model.payloads.Payload;
import fb.d;
import fb.g;
import fb.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0016J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0016J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R&\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u0016\u0010+\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0011\u00102\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lapptentive/com/android/feedback/payload/SerialPayloadSender;", "Lapptentive/com/android/feedback/payload/PayloadSender;", "Lapptentive/com/android/feedback/payload/PayloadQueue;", "payloadQueue", "Lkotlin/Function1;", "Lfb/l;", "Lapptentive/com/android/feedback/payload/PayloadData;", "", "callback", "<init>", "(Lapptentive/com/android/feedback/payload/PayloadQueue;Lkotlin/jvm/functions/Function1;)V", "payload", "handleSentPayload", "(Lapptentive/com/android/feedback/payload/PayloadData;)V", "", "error", "handleFailedPayload", "(Lapptentive/com/android/feedback/payload/PayloadData;Ljava/lang/Throwable;)V", "", "shouldDeletePayload", "(Ljava/lang/Throwable;)Z", "sendNextUnsentPayload", "()V", "Lapptentive/com/android/feedback/model/payloads/Payload;", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "credentialProvider", "getPayloadData", "(Lapptentive/com/android/feedback/model/payloads/Payload;Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;)Lapptentive/com/android/feedback/payload/PayloadData;", "notifySuccess", "notifyFailure", "(Ljava/lang/Throwable;Lapptentive/com/android/feedback/payload/PayloadData;)V", "enqueuePayload", "(Lapptentive/com/android/feedback/model/payloads/Payload;Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;)V", "pauseSending", "resumeSending", "updateCredential", "(Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;)V", "Lapptentive/com/android/feedback/payload/PayloadService;", "service", "setPayloadService", "(Lapptentive/com/android/feedback/payload/PayloadService;)V", "Lapptentive/com/android/feedback/payload/PayloadQueue;", "Lkotlin/jvm/functions/Function1;", "active", "Z", "busySending", "payloadService", "Lapptentive/com/android/feedback/payload/PayloadService;", "getHasPayloadService", "()Z", "hasPayloadService", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialPayloadSender implements PayloadSender {
    private boolean active;
    private boolean busySending;

    @NotNull
    private final Function1<l<PayloadData>, Unit> callback;

    @NotNull
    private final PayloadQueue payloadQueue;

    @Nullable
    private PayloadService payloadService;

    /* JADX WARN: Multi-variable type inference failed */
    public SerialPayloadSender(@NotNull PayloadQueue payloadQueue, @NotNull Function1<? super l<PayloadData>, Unit> function1) {
        Intrinsics.checkNotNullParameter(payloadQueue, "payloadQueue");
        Intrinsics.checkNotNullParameter(function1, "callback");
        this.payloadQueue = payloadQueue;
        this.callback = function1;
        this.active = true;
    }

    private final PayloadData getPayloadData(Payload payload, ConversationCredentialProvider credentialProvider) {
        try {
            return payload.toPayloadData(credentialProvider);
        } catch (Exception e) {
            d.e(g.a.s(), "Exception while creating payload data: " + payload, e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailedPayload(PayloadData payload, Throwable error) {
        if (shouldDeletePayload(error)) {
            this.payloadQueue.deletePayloadAndAssociatedFiles(payload);
            notifyFailure(error, payload);
            sendNextUnsentPayload();
        } else {
            notifyFailure(error, payload);
        }
        if (error instanceof AuthenticationFailureException) {
            this.payloadQueue.invalidateCredential(payload.getTag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSentPayload(PayloadData payload) {
        this.payloadQueue.deletePayloadAndAssociatedFiles(payload);
        notifySuccess(payload);
        sendNextUnsentPayload();
    }

    private final void notifyFailure(Throwable error, PayloadData payload) {
        try {
            if (error instanceof PayloadSendException) {
                this.callback.invoke(new l.Error(payload, error));
            } else {
                this.callback.invoke(new l.Error(payload, new PayloadSendException(payload, null, error, 2, null)));
            }
        } catch (Exception e) {
            d.e(g.a.s(), "Payload NOT sent with exception", e);
        }
    }

    private final void notifySuccess(PayloadData payload) {
        try {
            this.callback.invoke(new l.Success(payload, null, 2, null));
        } catch (Exception e) {
            d.e(g.a.s(), "Payload sent successfully. Callback exception", e);
        }
    }

    private final void sendNextUnsentPayload() {
        PayloadService payloadService = this.payloadService;
        if (payloadService == null) {
            d.n(g.a.s(), "Unable to send payload: " + PayloadService.class.getSimpleName() + " is null");
            return;
        }
        if (!this.active) {
            d.n(g.a.s(), "Unable to send payload: payload sender is not active");
            return;
        }
        if (this.busySending) {
            d.b(g.a.s(), "Unable to send payload: another payload being sent");
            return;
        }
        final PayloadData payloadDataNextUnsentPayload = this.payloadQueue.nextUnsentPayload();
        if (payloadDataNextUnsentPayload == null) {
            d.b(g.a.s(), "Unable to send payload: payload queue is empty");
            return;
        }
        this.busySending = true;
        d.l(g.a.s(), "Start sending payload: " + payloadDataNextUnsentPayload);
        payloadService.sendPayload(payloadDataNextUnsentPayload, new Function1<l<? extends PayloadData>, Unit>() { // from class: apptentive.com.android.feedback.payload.SerialPayloadSender.sendNextUnsentPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<PayloadData>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull l<PayloadData> lVar) {
                Intrinsics.checkNotNullParameter(lVar, "it");
                SerialPayloadSender.this.busySending = false;
                d.l(g.a.s(), "Payload send finished");
                if (lVar instanceof l.Success) {
                    SerialPayloadSender.this.handleSentPayload(payloadDataNextUnsentPayload);
                } else if (lVar instanceof l.Error) {
                    SerialPayloadSender.this.handleFailedPayload(payloadDataNextUnsentPayload, ((l.Error) lVar).getError());
                }
            }
        });
    }

    private final boolean shouldDeletePayload(Throwable error) {
        if (error instanceof AuthenticationFailureException) {
            d.b(g.a.s(), "Payload failed with auth error... saving");
            return false;
        }
        if (error instanceof PayloadSendException) {
            d.b(g.a.s(), "Payload failed to send... deleting");
            return true;
        }
        d.n(g.a.s(), "Unknown payload exception: " + error);
        return false;
    }

    @Override // apptentive.com.android.feedback.payload.PayloadSender
    public void enqueuePayload(@NotNull Payload payload, @NotNull ConversationCredentialProvider credentialProvider) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        d.l(g.a.s(), "Adding Payload to queue: " + payload);
        PayloadData payloadData = getPayloadData(payload, credentialProvider);
        if (payloadData != null) {
            this.payloadQueue.enqueuePayload(payloadData);
        }
        sendNextUnsentPayload();
    }

    public final boolean getHasPayloadService() {
        return this.payloadService != null;
    }

    public final void pauseSending() {
        this.active = false;
    }

    public final void resumeSending() {
        boolean z = this.active;
        this.active = true;
        if (z) {
            return;
        }
        sendNextUnsentPayload();
    }

    public final void setPayloadService(@NotNull PayloadService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.payloadService = service;
        sendNextUnsentPayload();
    }

    @Override // apptentive.com.android.feedback.payload.PayloadSender
    public void updateCredential(@NotNull ConversationCredentialProvider credentialProvider) {
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        this.payloadQueue.updateCredential(credentialProvider);
        sendNextUnsentPayload();
    }
}
