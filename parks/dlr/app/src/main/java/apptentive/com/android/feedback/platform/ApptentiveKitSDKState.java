package apptentive.com.android.feedback.platform;

import android.content.Context;
import apptentive.com.android.core.c;
import apptentive.com.android.core.e;
import apptentive.com.android.core.f;
import apptentive.com.android.core.l;
import apptentive.com.android.core.m;
import apptentive.com.android.core.o;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveConfiguration;
import apptentive.com.android.feedback.BuildConfig;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.conversation.ConversationRepository;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.message.MessageManagerFactory;
import apptentive.com.android.feedback.message.MessageRepository;
import cb.a;
import cb.b;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020!¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0'H\u0007¢\u0006\u0004\b1\u0010+J\r\u00103\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00042\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u000205¢\u0006\u0004\b9\u0010:R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010<¨\u0006="}, d2 = {"Lapptentive/com/android/feedback/platform/ApptentiveKitSDKState;", "", "<init>", "()V", "", "rebootSDK", "Landroid/content/Context;", "applicationContext", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "configuration", "initialize", "(Landroid/content/Context;Lapptentive/com/android/feedback/ApptentiveConfiguration;)V", "Lapptentive/com/android/core/f;", "getApplicationInfo", "()Lapptentive/com/android/core/f;", "Lapptentive/com/android/core/c;", "getExecutorFactoryProvider", "()Lapptentive/com/android/core/c;", "Lapptentive/com/android/feedback/platform/FileSystem;", "getFileSystemProvider$apptentive_feedback_release", "()Lapptentive/com/android/feedback/platform/FileSystem;", "getFileSystemProvider", "Lcb/a;", "getSharedPrefDataStore", "()Lcb/a;", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationRepository", "addConversationRepository$apptentive_feedback_release", "(Lapptentive/com/android/feedback/conversation/ConversationRepository;)V", "addConversationRepository", "getConversationRepository$apptentive_feedback_release", "()Lapptentive/com/android/feedback/conversation/ConversationRepository;", "getConversationRepository", "Lapptentive/com/android/feedback/message/MessageRepository;", "messageRepository", "addMessageRepository", "(Lapptentive/com/android/feedback/message/MessageRepository;)V", "getMessageRepository", "()Lapptentive/com/android/feedback/message/MessageRepository;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/message/MessageManagerFactory;", "messageManager", "addMessageManager", "(Lapptentive/com/android/core/s;)V", "Lapptentive/com/android/feedback/message/MessageManager;", "getMessageManager", "()Lapptentive/com/android/feedback/message/MessageManager;", "Lapptentive/com/android/feedback/engagement/EngagementContextFactory;", "engagementContextProvider", "addEngagementContextFactory", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "getEngagementContext", "()Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "conversationCredentialProvider", "addConversationCredentialProvider", "(Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;)V", "getConversationCredentialProvider", "()Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "Landroid/content/Context;", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentiveKitSDKState {

    @NotNull
    public static final ApptentiveKitSDKState INSTANCE = new ApptentiveKitSDKState();
    private static Context applicationContext;
    private static ApptentiveConfiguration configuration;

    private ApptentiveKitSDKState() {
    }

    private final void rebootSDK() {
        Context context = applicationContext;
        if (context == null || configuration == null) {
            d.d(g.a.k(), "Cannot recover SDK providers. Please reboot the SDK");
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            return;
        }
        ApptentiveConfiguration apptentiveConfiguration = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            context = null;
        }
        ApptentiveConfiguration apptentiveConfiguration2 = configuration;
        if (apptentiveConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
        } else {
            apptentiveConfiguration = apptentiveConfiguration2;
        }
        initialize(context, apptentiveConfiguration);
    }

    public final void addConversationCredentialProvider(@NotNull final ConversationCredentialProvider conversationCredentialProvider) {
        Intrinsics.checkNotNullParameter(conversationCredentialProvider, "conversationCredentialProvider");
        l.a.b().put(ConversationCredentialProvider.class, new s<ConversationCredentialProvider>() { // from class: apptentive.com.android.feedback.platform.ApptentiveKitSDKState$addConversationCredentialProvider$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.ConversationCredentialProvider, java.lang.Object] */
            public ConversationCredentialProvider get() {
                return conversationCredentialProvider;
            }
        });
    }

    public final void addConversationRepository$apptentive_feedback_release(@NotNull final ConversationRepository conversationRepository) {
        Intrinsics.checkNotNullParameter(conversationRepository, "conversationRepository");
        l.a.b().put(ConversationRepository.class, new s<ConversationRepository>() { // from class: apptentive.com.android.feedback.platform.ApptentiveKitSDKState$addConversationRepository$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.ConversationRepository, java.lang.Object] */
            public ConversationRepository get() {
                return conversationRepository;
            }
        });
    }

    public final void addEngagementContextFactory(@NotNull s<EngagementContextFactory> engagementContextProvider) {
        Intrinsics.checkNotNullParameter(engagementContextProvider, "engagementContextProvider");
        l.a.b().put(EngagementContextFactory.class, engagementContextProvider);
    }

    public final void addMessageManager(@NotNull s<MessageManagerFactory> messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        l.a.b().put(MessageManagerFactory.class, messageManager);
    }

    public final void addMessageRepository(@NotNull final MessageRepository messageRepository) {
        Intrinsics.checkNotNullParameter(messageRepository, "messageRepository");
        l.a.b().put(MessageRepository.class, new s<MessageRepository>() { // from class: apptentive.com.android.feedback.platform.ApptentiveKitSDKState$addMessageRepository$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.message.MessageRepository, java.lang.Object] */
            public MessageRepository get() {
                return messageRepository;
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final f getApplicationInfo() throws p {
        try {
            s sVar = (s) l.a.b().get(f.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (f) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ApplicationInfo");
            }
            throw new p("Provider is not registered: " + f.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            d.d(g.a.k(), "Failed to get application info from DependencyProvider. Rebooting SDK");
            rebootSDK();
            s sVar2 = (s) l.a.b().get(f.class);
            if (sVar2 != null) {
                Object obj2 = sVar2.get();
                if (obj2 != null) {
                    return (f) obj2;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ApplicationInfo");
            }
            throw new p("Provider is not registered: " + f.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final ConversationCredentialProvider getConversationCredentialProvider() throws p {
        try {
            s sVar = (s) l.a.b().get(ConversationCredentialProvider.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (ConversationCredentialProvider) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
            }
            throw new p("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            throw new p("Provider is not registered, SDK is rebooted: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final ConversationRepository getConversationRepository$apptentive_feedback_release() throws p {
        try {
            s sVar = (s) l.a.b().get(ConversationRepository.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (ConversationRepository) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationRepository");
            }
            throw new p("Provider is not registered: " + ConversationRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            throw new p("Provider is not registered, SDK is rebooted: " + ConversationRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final EngagementContext getEngagementContext() throws p {
        try {
            s sVar = (s) l.a.b().get(EngagementContextFactory.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return ((EngagementContextFactory) obj).engagementContext();
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            throw new p("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            throw new p("Provider is not registered, SDK is rebooted: " + EngagementContext.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final c getExecutorFactoryProvider() throws p {
        try {
            s sVar = (s) l.a.b().get(c.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (c) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.AndroidExecutorFactoryProvider");
            }
            throw new p("Provider is not registered: " + c.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            d.d(g.a.k(), "Failed to get executor factory provider from DependencyProvider. Rebooting SDK");
            rebootSDK();
            s sVar2 = (s) l.a.b().get(c.class);
            if (sVar2 != null) {
                Object obj2 = sVar2.get();
                if (obj2 != null) {
                    return (c) obj2;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.AndroidExecutorFactoryProvider");
            }
            throw new p("Provider is not registered: " + c.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final FileSystem getFileSystemProvider$apptentive_feedback_release() throws p {
        try {
            s sVar = (s) l.a.b().get(AndroidFileSystemProvider.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return ((AndroidFileSystemProvider) obj).m135get();
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.platform.AndroidFileSystemProvider");
            }
            throw new p("Provider is not registered: " + AndroidFileSystemProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            d.d(g.a.k(), "Failed to get file system provider from DependencyProvider. Rebooting SDK");
            rebootSDK();
            s sVar2 = (s) l.a.b().get(FileSystem.class);
            if (sVar2 != null) {
                Object obj2 = sVar2.get();
                if (obj2 != null) {
                    return (FileSystem) obj2;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.platform.FileSystem");
            }
            throw new p("Provider is not registered: " + FileSystem.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final MessageManager getMessageManager() throws p {
        try {
            s sVar = (s) l.a.b().get(MessageManagerFactory.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return ((MessageManagerFactory) obj).messageManager();
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageManagerFactory");
            }
            throw new p("Provider is not registered: " + MessageManagerFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            throw new p("Provider is not registered, SDK is rebooted: " + MessageManager.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final MessageRepository getMessageRepository() throws p {
        try {
            s sVar = (s) l.a.b().get(MessageRepository.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (MessageRepository) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageRepository");
            }
            throw new p("Provider is not registered: " + MessageRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            Apptentive.INSTANCE.getRebootSDKSubject$apptentive_feedback_release().setValue(Boolean.TRUE);
            throw new p("Provider is not registered, SDK is rebooted: " + MessageRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final a getSharedPrefDataStore() throws p {
        try {
            s sVar = (s) l.a.b().get(a.class);
            if (sVar != null) {
                Object obj = sVar.get();
                if (obj != null) {
                    return (a) obj;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        } catch (Exception unused) {
            d.d(g.a.k(), "Failed to get shared pref data store from DependencyProvider. Rebooting SDK");
            rebootSDK();
            s sVar2 = (s) l.a.b().get(a.class);
            if (sVar2 != null) {
                Object obj2 = sVar2.get();
                if (obj2 != null) {
                    return (a) obj2;
                }
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }

    public final void initialize(@NotNull Context applicationContext2, @NotNull ApptentiveConfiguration configuration2) {
        Intrinsics.checkNotNullParameter(applicationContext2, "applicationContext");
        Intrinsics.checkNotNullParameter(configuration2, "configuration");
        applicationContext = applicationContext2;
        configuration = configuration2;
        l lVar = l.a;
        lVar.b().put(o.class, new e("Apptentive"));
        final apptentive.com.android.core.a aVar = new apptentive.com.android.core.a(applicationContext2);
        lVar.b().put(f.class, new s<f>() { // from class: apptentive.com.android.feedback.platform.ApptentiveKitSDKState$initialize$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.core.f, java.lang.Object] */
            public f get() {
                return aVar;
            }
        });
        lVar.b().put(m.class, new c());
        lVar.b().put(FileSystem.class, new AndroidFileSystemProvider(applicationContext2, BuildConfig.LIBRARY_PACKAGE_NAME));
        final b bVar = new b(applicationContext2);
        lVar.b().put(a.class, new s<a>() { // from class: apptentive.com.android.feedback.platform.ApptentiveKitSDKState$initialize$$inlined$register$2
            /* JADX WARN: Type inference failed for: r0v1, types: [cb.a, java.lang.Object] */
            public a get() {
                return bVar;
            }
        });
    }
}
