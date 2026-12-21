package apptentive.com.android.feedback.dependencyprovider;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.message.MessageManagerFactory;
import apptentive.com.android.feedback.messagecenter.utils.ExtensionsKt;
import apptentive.com.android.feedback.messagecenter.viewmodel.MessageCenterViewModel;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageCenterViewModelUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"createMessageCenterViewModel", "Lapptentive/com/android/feedback/messagecenter/viewmodel/MessageCenterViewModel;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "apptentive-message-center_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MessageCenterViewModelUtilsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static /* synthetic */ MessageCenterViewModel createMessageCenterViewModel$default(EngagementContext engagementContext, MessageManager messageManager, int i, Object obj) throws MissingProviderException {
        if ((i & 1) != 0) {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj2 = provider.get();
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            engagementContext = ((EngagementContextFactory) obj2).engagementContext();
        }
        if ((i & 2) != 0) {
            Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(MessageManagerFactory.class);
            if (provider2 == null) {
                throw new MissingProviderException("Provider is not registered: " + MessageManagerFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj3 = provider2.get();
            if (obj3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageManagerFactory");
            }
            messageManager = ((MessageManagerFactory) obj3).messageManager();
        }
        return createMessageCenterViewModel(engagementContext, messageManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static final MessageCenterViewModel createMessageCenterViewModel(EngagementContext engagementContext, MessageManager messageManager) throws Exception {
        Intrinsics.checkNotNullParameter(engagementContext, "context");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(MessageCenterModelFactory.class);
            if (provider != null) {
                Object obj = provider.get();
                if (obj != null) {
                    return new MessageCenterViewModel(((MessageCenterModelFactory) obj).messageCenterModel(), engagementContext.getExecutors(), engagementContext, messageManager);
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.dependencyprovider.MessageCenterModelFactory");
            }
            throw new MissingProviderException("Provider is not registered: " + MessageCenterModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Log.w(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Attempting backup.");
            try {
                Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
                if (provider2 == null) {
                    throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj2 = provider2.get();
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                }
                Object objFromJson = JsonConverter.INSTANCE.fromJson(((AndroidSharedPrefDataStore) obj2).getString("APPTENTIVE", "interaction_backup", ""), MessageCenterInteraction.class);
                if (objFromJson == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageCenterInteraction");
                }
                MessageCenterInteraction messageCenterInteraction = (MessageCenterInteraction) objFromJson;
                Intrinsics.checkNotNull(messageCenterInteraction, "null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageCenterInteraction");
                return new MessageCenterViewModel(ExtensionsKt.convertToMessageCenterModel(messageCenterInteraction), engagementContext.getExecutors(), engagementContext, messageManager);
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Backup failed.", e);
                throw e;
            }
        }
    }
}
