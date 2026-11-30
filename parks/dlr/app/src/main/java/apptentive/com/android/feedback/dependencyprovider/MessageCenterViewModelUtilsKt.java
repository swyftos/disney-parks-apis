package apptentive.com.android.feedback.dependencyprovider;

import apptentive.com.android.core.l;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.messagecenter.utils.ExtensionsKt;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import eb.a;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"createMessageCenterViewModel", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "apptentive-message-center_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModelUtilsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public static final MessageCenterViewModel createMessageCenterViewModel(@NotNull EngagementContext engagementContext, @NotNull MessageManager messageManager) throws Exception {
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        try {
            s sVar = (s) l.a.b().get(MessageCenterModelFactory.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return new MessageCenterViewModel(((MessageCenterModelFactory) obj).messageCenterModel(), engagementContext.getExecutors(), engagementContext, messageManager);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.dependencyprovider.MessageCenterModelFactory");
            }
            throw new p("Provider is not registered: " + MessageCenterModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            d.n(g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), MessageCenterInteraction.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageCenterInteraction");
                }
                MessageCenterInteraction messageCenterInteraction = (MessageCenterInteraction) objA;
                Intrinsics.checkNotNull(messageCenterInteraction, "null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageCenterInteraction");
                return new MessageCenterViewModel(ExtensionsKt.convertToMessageCenterModel(messageCenterInteraction), engagementContext.getExecutors(), engagementContext, messageManager);
            } catch (Exception e) {
                d.e(g.a.m(), "Error creating ViewModel. Backup failed.", e);
                throw e;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public static /* synthetic */ MessageCenterViewModel createMessageCenterViewModel$default(EngagementContext engagementContext, MessageManager messageManager, int i, Object obj) throws p {
        if ((i & 1) != 0) {
            engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        }
        if ((i & 2) != 0) {
            messageManager = ApptentiveKitSDKState.INSTANCE.getMessageManager();
        }
        return createMessageCenterViewModel(engagementContext, messageManager);
    }
}
