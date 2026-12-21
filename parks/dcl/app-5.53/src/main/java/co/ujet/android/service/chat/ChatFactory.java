package co.ujet.android.service.chat;

import android.content.Context;
import co.ujet.android.UjetCustomData;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.ChatCreateRequest;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.Functor;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.modulemanager.entrypoints.chat.Constants;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.smartaction.data.VerificationType;
import co.ujet.android.smartaction.manager.VerificationManager;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/chat/ChatFactory;", "", "Callback", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatFactory {
    public final Context a;
    public final UjetContext b;
    public final ApiManager c;
    public final ChooseLanguage d;
    public final UseCaseHandler e;
    public final LocalRepository f;
    public final CustomDataDelegate g;
    public String h;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/ChatFactory$Callback;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Callback {
        void a(int i, String str);

        void a(Chat chat);

        void b(int i);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/service/chat/ChatFactory$Companion;", "", "", "EXTERNAL_CHAT_TRANSFER_KEY", "Ljava/lang/String;", "GREETING_OVERRIDE_KEY", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public ChatFactory(Context context, UjetContext ujetContext, ApiManager apiManager, ChooseLanguage chooseLanguage, UseCaseHandler useCaseHandler, LocalRepository localRepository, CustomDataDelegate customDataDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.a = context;
        this.b = ujetContext;
        this.c = apiManager;
        this.d = chooseLanguage;
        this.e = useCaseHandler;
        this.f = localRepository;
        this.g = customDataDelegate;
    }

    public final void a(final int i, final String str, final Callback callback) {
        VerificationType verificationType;
        VerificationManager verificationManager = new VerificationManager(this.a);
        if (verificationManager.a()) {
            verificationType = VerificationType.BIOMETRICS;
        } else {
            verificationType = verificationManager.b() != null ? VerificationType.KEYGUARD : VerificationType.NONE;
        }
        final boolean z = verificationType != VerificationType.NONE;
        final boolean zIsEnabled = Cobrowse.INSTANCE.isEnabled();
        final Functor functor = new Functor() { // from class: co.ujet.android.service.chat.ChatFactory$$ExternalSyntheticLambda0
            @Override // co.ujet.android.common.util.Functor
            public final Object a(Object obj) {
                return ChatFactory.a(i, z, zIsEnabled, this, str, callback, (String) obj);
            }
        };
        String str2 = this.h;
        if ((str2 != null ? (Void) functor.a(str2) : null) == null) {
            this.e.a(this.d, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.service.chat.ChatFactory$getLanguageCode$2$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                    Intrinsics.checkNotNullParameter(responseValue, "response");
                    ChatFactory chatFactory = this.a;
                    String str3 = responseValue.a;
                    chatFactory.h = str3;
                    functor.a(str3);
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    this.a.h = Locale.ENGLISH.getLanguage();
                    functor.a(this.a.h);
                }
            });
        }
    }

    public static final Void a(int i, boolean z, boolean z2, final ChatFactory chatFactory, String str, final Callback callback, String str2) {
        Map<String, Map<String, Object>> data;
        Map<String, Object> map;
        Object obj;
        Intrinsics.checkNotNullParameter(chatFactory, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(str2, "language");
        UjetContext ujetContext = chatFactory.b;
        String str3 = ujetContext.d;
        UjetCustomData ujetCustomData = ujetContext.e;
        String string = (ujetCustomData == null || (data = ujetCustomData.getData()) == null || (map = data.get("external_chat_transfer")) == null || (obj = map.get("greeting_override")) == null) ? null : obj.toString();
        UjetCustomData ujetCustomData2 = chatFactory.b.e;
        Map<String, Map<String, Object>> data2 = ujetCustomData2 != null ? ujetCustomData2.getData() : null;
        Intrinsics.checkNotNullParameter(str2, "language");
        ChatCreateRequest chatCreateRequest = new ChatCreateRequest();
        chatCreateRequest.verifiable = z;
        chatCreateRequest.cobrowsable = z2;
        ChatCreateRequest.Chat chat = new ChatCreateRequest.Chat();
        chat.a(i);
        chat.b(str2);
        chat.c(str3);
        chat.a(string);
        chat.getCustomData().a(str);
        chat.getCustomData().a(data2);
        chatCreateRequest.chat = chat;
        ApiManager apiManager = chatFactory.c;
        ApiCallback<Chat> apiCallback = new ApiCallback<Chat>() { // from class: co.ujet.android.service.chat.ChatFactory$createChat$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                callback.a(0, null);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                Chat chat2 = (Chat) apiResponse.c;
                int i2 = apiResponse.a;
                if (i2 != 200 || chat2 == null) {
                    callback.a(i2, apiResponse.d);
                    return;
                }
                Intrinsics.areEqual(chat2.getProviderType(), Constants.NEXMO_CONVERSATIONS);
                RateRepository rateRepository = chatFactory.f.getRateRepository();
                Boolean postSessionRequired = chat2.getPostSessionRequired();
                rateRepository.b(postSessionRequired != null ? postSessionRequired.booleanValue() : false);
                RateRepository rateRepository2 = chatFactory.f.getRateRepository();
                Boolean postSessionOptInRequired = chat2.getPostSessionOptInRequired();
                rateRepository2.a(postSessionOptInRequired != null ? postSessionOptInRequired.booleanValue() : false);
                chatFactory.f.setChat(chat2);
                callback.a(chat2);
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(chatCreateRequest, "chatCreateRequest");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        HttpRequest.Builder builder = new HttpRequest.Builder(apiManager.d, "chats", HttpMethod.Post);
        builder.g = apiManager.b.serialize(chatCreateRequest);
        builder.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builder.a(), Chat.class, apiCallback);
        return null;
    }
}
