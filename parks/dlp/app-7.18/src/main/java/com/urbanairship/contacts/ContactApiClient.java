package com.urbanairship.contacts;

import android.net.Uri;
import com.urbanairship.UALog;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.deferred.DeferredApiClient;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.ResponseParser;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.matchers.ExactValueMatcher;
import com.urbanairship.util.Attributes;
import com.urbanairship.util.Clock;
import com.urbanairship.util.DateUtils;
import com.urbanairship.util.PlatformUtils;
import com.urbanairship.util.UAHttpStatusUtil;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@OpenForTesting
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 S2\u00020\u0001:\u0002STB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0090@¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0090@¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0090@¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\n2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010#J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0092@¢\u0006\u0002\u0010'J$\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\n2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020&H\u0092@¢\u0006\u0002\u0010'J\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\n2\u0006\u0010%\u001a\u00020&H\u0092@¢\u0006\u0002\u0010,J6\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u000fH\u0092@¢\u0006\u0002\u00100J4\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u00106J4\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00102\u001a\u0002092\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u0010:J4\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u00102\u001a\u00020<2\u0006\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u0010=J&\u0010>\u001a\b\u0012\u0004\u0012\u00020+0\n2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0090@¢\u0006\u0004\b?\u0010@J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020+0\n2\u0006\u0010\u0017\u001a\u00020\u000bH\u0090@¢\u0006\u0004\bB\u0010CJ&\u0010D\u001a\b\u0012\u0004\u0012\u00020+0\n2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0090@¢\u0006\u0004\bE\u0010FJ&\u0010G\u001a\b\u0012\u0004\u0012\u00020 0\n2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010FJ0\u0010H\u001a\b\u0012\u0004\u0012\u00020 0\n2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010IJL\u0010J\u001a\b\u0012\u0004\u0012\u00020+0\n2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010L2\u000e\u0010N\u001a\n\u0012\u0004\u0012\u00020O\u0018\u00010L2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010LH\u0096@¢\u0006\u0002\u0010RR\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/urbanairship/contacts/ContactApiClient;", "", "runtimeConfig", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "session", "Lcom/urbanairship/http/SuspendingRequestSession;", "clock", "Lcom/urbanairship/util/Clock;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;Lcom/urbanairship/util/Clock;)V", "associatedChannel", "Lcom/urbanairship/http/RequestResult;", "", "contactId", "channelId", "channelType", "Lcom/urbanairship/contacts/ChannelType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disassociateChannel", "optOut", "", "disassociateChannel$urbanairship_core_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disassociateEmail", "emailAddress", "disassociateEmail$urbanairship_core_release", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disassociateSms", "msisdn", "senderId", "disassociateSms$urbanairship_core_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "identify", "Lcom/urbanairship/contacts/ContactApiClient$IdentityResult;", "namedUserId", "possiblyOrphanedContactId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performDisassociate", "payload", "Lcom/urbanairship/json/JsonSerializable;", "(Ljava/lang/String;Lcom/urbanairship/json/JsonSerializable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performIdentify", "requestAction", "performResend", "", "(Lcom/urbanairship/json/JsonSerializable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerAndAssociate", "url", "Landroid/net/Uri;", "(Ljava/lang/String;Landroid/net/Uri;Lcom/urbanairship/json/JsonSerializable;Lcom/urbanairship/contacts/ChannelType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerEmail", "options", "Lcom/urbanairship/contacts/EmailRegistrationOptions;", "locale", "Ljava/util/Locale;", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/EmailRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerOpen", "address", "Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSms", "Lcom/urbanairship/contacts/SmsRegistrationOptions;", "(Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/contacts/SmsRegistrationOptions;Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resendChannelOptIn", "resendChannelOptIn$urbanairship_core_release", "(Ljava/lang/String;Lcom/urbanairship/contacts/ChannelType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resendEmailOptIn", "resendEmailOptIn$urbanairship_core_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resendSmsOptIn", "resendSmsOptIn$urbanairship_core_release", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "resolve", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "tagGroupMutations", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "attributeMutations", "Lcom/urbanairship/channel/AttributeMutation;", "subscriptionListMutations", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentityResult", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactApiClient.kt\ncom/urbanairship/contacts/ContactApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,563:1\n1#2:564\n44#3,15:565\n*S KotlinDebug\n*F\n+ 1 ContactApiClient.kt\ncom/urbanairship/contacts/ContactApiClient\n*L\n437#1:565,15\n*E\n"})
public class ContactApiClient {
    private static final Companion Companion = new Companion(null);
    private final Clock clock;
    private final AirshipRuntimeConfig runtimeConfig;
    private final SuspendingRequestSession session;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChannelType.values().length];
            try {
                iArr[ChannelType.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChannelType.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChannelType.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$associatedChannel$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.associatedChannel$suspendImpl(ContactApiClient.this, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$performDisassociate$1, reason: invalid class name and case insensitive filesystem */
    static final class C06271 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06271(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.this.performDisassociate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$performIdentify$1, reason: invalid class name and case insensitive filesystem */
    static final class C06291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06291(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.this.performIdentify(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$performResend$1, reason: invalid class name and case insensitive filesystem */
    static final class C06311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06311(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.this.performResend(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$registerAndAssociate$1, reason: invalid class name and case insensitive filesystem */
    static final class C06331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06331(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.this.registerAndAssociate(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.contacts.ContactApiClient$update$1, reason: invalid class name and case insensitive filesystem */
    static final class C06351 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06351(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ContactApiClient.update$suspendImpl(ContactApiClient.this, null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String associatedChannel$lambda$3(String channelId, int i, Map map, String str) {
        Intrinsics.checkNotNullParameter(channelId, "$channelId");
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (i == 200) {
            return channelId;
        }
        return null;
    }

    @Nullable
    public Object associatedChannel(@NotNull String str, @NotNull String str2, @NotNull ChannelType channelType, @NotNull Continuation<? super RequestResult<String>> continuation) throws RequestException {
        return associatedChannel$suspendImpl(this, str, str2, channelType, continuation);
    }

    @Nullable
    public Object disassociateChannel$urbanairship_core_release(@NotNull String str, @NotNull String str2, @NotNull ChannelType channelType, boolean z, @NotNull Continuation<? super RequestResult<String>> continuation) {
        return disassociateChannel$suspendImpl(this, str, str2, channelType, z, continuation);
    }

    @Nullable
    public Object disassociateEmail$urbanairship_core_release(@NotNull String str, @NotNull String str2, boolean z, @NotNull Continuation<? super RequestResult<String>> continuation) {
        return disassociateEmail$suspendImpl(this, str, str2, z, continuation);
    }

    @Nullable
    public Object disassociateSms$urbanairship_core_release(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull Continuation<? super RequestResult<String>> continuation) {
        return disassociateSms$suspendImpl(this, str, str2, str3, z, continuation);
    }

    @Nullable
    public Object identify(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @NotNull Continuation<? super RequestResult<IdentityResult>> continuation) throws RequestException {
        return identify$suspendImpl(this, str, str2, str3, str4, continuation);
    }

    @Nullable
    public Object registerEmail(@NotNull String str, @NotNull String str2, @NotNull EmailRegistrationOptions emailRegistrationOptions, @NotNull Locale locale, @NotNull Continuation<? super RequestResult<String>> continuation) {
        return registerEmail$suspendImpl(this, str, str2, emailRegistrationOptions, locale, continuation);
    }

    @Nullable
    public Object registerOpen(@NotNull String str, @NotNull String str2, @NotNull OpenChannelRegistrationOptions openChannelRegistrationOptions, @NotNull Locale locale, @NotNull Continuation<? super RequestResult<String>> continuation) throws RequestException {
        return registerOpen$suspendImpl(this, str, str2, openChannelRegistrationOptions, locale, continuation);
    }

    @Nullable
    public Object registerSms(@NotNull String str, @NotNull String str2, @NotNull SmsRegistrationOptions smsRegistrationOptions, @NotNull Locale locale, @NotNull Continuation<? super RequestResult<String>> continuation) throws RequestException {
        return registerSms$suspendImpl(this, str, str2, smsRegistrationOptions, locale, continuation);
    }

    @Nullable
    public Object resendChannelOptIn$urbanairship_core_release(@NotNull String str, @NotNull ChannelType channelType, @NotNull Continuation<? super RequestResult<Unit>> continuation) {
        return resendChannelOptIn$suspendImpl(this, str, channelType, continuation);
    }

    @Nullable
    public Object resendEmailOptIn$urbanairship_core_release(@NotNull String str, @NotNull Continuation<? super RequestResult<Unit>> continuation) {
        return resendEmailOptIn$suspendImpl(this, str, continuation);
    }

    @Nullable
    public Object resendSmsOptIn$urbanairship_core_release(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super RequestResult<Unit>> continuation) {
        return resendSmsOptIn$suspendImpl(this, str, str2, continuation);
    }

    @Nullable
    public Object reset(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super RequestResult<IdentityResult>> continuation) throws RequestException {
        return reset$suspendImpl(this, str, str2, continuation);
    }

    @Nullable
    public Object resolve(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super RequestResult<IdentityResult>> continuation) throws RequestException {
        return resolve$suspendImpl(this, str, str2, str3, continuation);
    }

    @Nullable
    public Object update(@NotNull String str, @Nullable List<? extends TagGroupsMutation> list, @Nullable List<? extends AttributeMutation> list2, @Nullable List<? extends ScopedSubscriptionListMutation> list3, @NotNull Continuation<? super RequestResult<Unit>> continuation) throws RequestException {
        return update$suspendImpl(this, str, list, list2, list3, continuation);
    }

    public ContactApiClient(@NotNull AirshipRuntimeConfig runtimeConfig, @NotNull SuspendingRequestSession session, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter(runtimeConfig, "runtimeConfig");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.runtimeConfig = runtimeConfig;
        this.session = session;
        this.clock = clock;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ContactApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, Clock DEFAULT_CLOCK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        suspendingRequestSession = (i & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession;
        if ((i & 4) != 0) {
            DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        }
        this(airshipRuntimeConfig, suspendingRequestSession, DEFAULT_CLOCK);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B-\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0002\u0010\u000fJ\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J\t\u0010\u0019\u001a\u00020\fHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\fHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006\""}, d2 = {"Lcom/urbanairship/contacts/ContactApiClient$IdentityResult;", "", "jsonMap", "Lcom/urbanairship/json/JsonMap;", "clock", "Lcom/urbanairship/util/Clock;", "(Lcom/urbanairship/json/JsonMap;Lcom/urbanairship/util/Clock;)V", "contactId", "", "isAnonymous", "", "channelAssociatedDateMs", "", "token", "tokenExpiryDateMs", "(Ljava/lang/String;ZJLjava/lang/String;J)V", "getChannelAssociatedDateMs", "()J", "getContactId", "()Ljava/lang/String;", "()Z", "getToken", "getTokenExpiryDateMs", "component1", "component2", "component3", "component4", "component5", "copy", ExactValueMatcher.EQUALS_VALUE_KEY, "other", "hashCode", "", "toString", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContactApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactApiClient.kt\ncom/urbanairship/contacts/ContactApiClient$IdentityResult\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,563:1\n44#2,15:564\n44#2,15:579\n44#2,15:594\n44#2,15:609\n44#2,15:624\n44#2,15:639\n*S KotlinDebug\n*F\n+ 1 ContactApiClient.kt\ncom/urbanairship/contacts/ContactApiClient$IdentityResult\n*L\n524#1:564,15\n525#1:579,15\n527#1:594,15\n528#1:609,15\n530#1:624,15\n531#1:639,15\n*E\n"})
    public static final /* data */ class IdentityResult {
        private final long channelAssociatedDateMs;
        private final String contactId;
        private final boolean isAnonymous;
        private final String token;
        private final long tokenExpiryDateMs;

        public static /* synthetic */ IdentityResult copy$default(IdentityResult identityResult, String str, boolean z, long j, String str2, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = identityResult.contactId;
            }
            if ((i & 2) != 0) {
                z = identityResult.isAnonymous;
            }
            boolean z2 = z;
            if ((i & 4) != 0) {
                j = identityResult.channelAssociatedDateMs;
            }
            long j3 = j;
            if ((i & 8) != 0) {
                str2 = identityResult.token;
            }
            String str3 = str2;
            if ((i & 16) != 0) {
                j2 = identityResult.tokenExpiryDateMs;
            }
            return identityResult.copy(str, z2, j3, str3, j2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContactId() {
            return this.contactId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsAnonymous() {
            return this.isAnonymous;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getChannelAssociatedDateMs() {
            return this.channelAssociatedDateMs;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTokenExpiryDateMs() {
            return this.tokenExpiryDateMs;
        }

        @NotNull
        public final IdentityResult copy(@NotNull String contactId, boolean isAnonymous, long channelAssociatedDateMs, @NotNull String token, long tokenExpiryDateMs) {
            Intrinsics.checkNotNullParameter(contactId, "contactId");
            Intrinsics.checkNotNullParameter(token, "token");
            return new IdentityResult(contactId, isAnonymous, channelAssociatedDateMs, token, tokenExpiryDateMs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityResult)) {
                return false;
            }
            IdentityResult identityResult = (IdentityResult) other;
            return Intrinsics.areEqual(this.contactId, identityResult.contactId) && this.isAnonymous == identityResult.isAnonymous && this.channelAssociatedDateMs == identityResult.channelAssociatedDateMs && Intrinsics.areEqual(this.token, identityResult.token) && this.tokenExpiryDateMs == identityResult.tokenExpiryDateMs;
        }

        public int hashCode() {
            return (((((((this.contactId.hashCode() * 31) + Boolean.hashCode(this.isAnonymous)) * 31) + Long.hashCode(this.channelAssociatedDateMs)) * 31) + this.token.hashCode()) * 31) + Long.hashCode(this.tokenExpiryDateMs);
        }

        @NotNull
        public String toString() {
            return "IdentityResult(contactId=" + this.contactId + ", isAnonymous=" + this.isAnonymous + ", channelAssociatedDateMs=" + this.channelAssociatedDateMs + ", token=" + this.token + ", tokenExpiryDateMs=" + this.tokenExpiryDateMs + ')';
        }

        /* JADX WARN: Code duplicated, block: B:117:0x02a8  */
        /* JADX WARN: Code duplicated, block: B:119:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:121:0x02bf  */
        /* JADX WARN: Code duplicated, block: B:122:0x02c3  */
        /* JADX WARN: Code duplicated, block: B:124:0x02c9  */
        /* JADX WARN: Code duplicated, block: B:126:0x02d3  */
        /* JADX WARN: Code duplicated, block: B:128:0x02d9  */
        /* JADX WARN: Code duplicated, block: B:129:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:131:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:133:0x02ef  */
        /* JADX WARN: Code duplicated, block: B:134:0x02fc  */
        /* JADX WARN: Code duplicated, block: B:136:0x0308  */
        /* JADX WARN: Code duplicated, block: B:137:0x0316  */
        /* JADX WARN: Code duplicated, block: B:139:0x0321  */
        /* JADX WARN: Code duplicated, block: B:140:0x0333  */
        /* JADX WARN: Code duplicated, block: B:142:0x033f  */
        /* JADX WARN: Code duplicated, block: B:143:0x034d  */
        /* JADX WARN: Code duplicated, block: B:145:0x0359  */
        /* JADX WARN: Code duplicated, block: B:146:0x0366  */
        /* JADX WARN: Code duplicated, block: B:148:0x0370  */
        /* JADX WARN: Code duplicated, block: B:149:0x037c  */
        /* JADX WARN: Code duplicated, block: B:151:0x0387  */
        /* JADX WARN: Code duplicated, block: B:152:0x0396  */
        /* JADX WARN: Code duplicated, block: B:154:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:156:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:157:0x03a9  */
        /* JADX WARN: Code duplicated, block: B:159:0x03af  */
        /* JADX WARN: Code duplicated, block: B:161:0x03b9  */
        /* JADX WARN: Code duplicated, block: B:164:0x03c0  */
        /* JADX WARN: Code duplicated, block: B:166:0x03c6  */
        /* JADX WARN: Code duplicated, block: B:168:0x03d0  */
        /* JADX WARN: Code duplicated, block: B:170:0x03d6  */
        /* JADX WARN: Code duplicated, block: B:173:0x03e0  */
        /* JADX WARN: Code duplicated, block: B:175:0x03f7  */
        /* JADX WARN: Code duplicated, block: B:177:0x03fd  */
        /* JADX WARN: Code duplicated, block: B:180:0x0403  */
        /* JADX WARN: Code duplicated, block: B:182:0x0409  */
        /* JADX WARN: Code duplicated, block: B:184:0x0413  */
        /* JADX WARN: Code duplicated, block: B:186:0x0419  */
        /* JADX WARN: Code duplicated, block: B:187:0x041c  */
        /* JADX WARN: Code duplicated, block: B:189:0x0422  */
        /* JADX WARN: Code duplicated, block: B:191:0x042e  */
        /* JADX WARN: Code duplicated, block: B:192:0x0438  */
        /* JADX WARN: Code duplicated, block: B:194:0x0444  */
        /* JADX WARN: Code duplicated, block: B:195:0x0453  */
        /* JADX WARN: Code duplicated, block: B:197:0x0460  */
        /* JADX WARN: Code duplicated, block: B:198:0x0472  */
        /* JADX WARN: Code duplicated, block: B:200:0x047e  */
        /* JADX WARN: Code duplicated, block: B:201:0x048c  */
        /* JADX WARN: Code duplicated, block: B:203:0x0498  */
        /* JADX WARN: Code duplicated, block: B:204:0x04a5  */
        /* JADX WARN: Code duplicated, block: B:206:0x04af  */
        /* JADX WARN: Code duplicated, block: B:207:0x04bb  */
        /* JADX WARN: Code duplicated, block: B:209:0x04c6  */
        /* JADX WARN: Code duplicated, block: B:210:0x04d5  */
        /* JADX WARN: Code duplicated, block: B:212:0x04df  */
        /* JADX WARN: Code duplicated, block: B:214:0x04e5  */
        /* JADX WARN: Code duplicated, block: B:215:0x04e8  */
        /* JADX WARN: Code duplicated, block: B:217:0x04ee  */
        /* JADX WARN: Code duplicated, block: B:219:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:221:0x04fe  */
        /* JADX WARN: Code duplicated, block: B:222:0x0501  */
        /* JADX WARN: Code duplicated, block: B:224:0x0507  */
        /* JADX WARN: Code duplicated, block: B:226:0x0511  */
        /* JADX WARN: Code duplicated, block: B:228:0x0517  */
        /* JADX WARN: Code duplicated, block: B:231:0x0523  */
        /* JADX WARN: Code duplicated, block: B:233:0x0534  */
        /* JADX WARN: Code duplicated, block: B:235:0x053a  */
        /* JADX WARN: Code duplicated, block: B:236:0x053e  */
        /* JADX WARN: Code duplicated, block: B:238:0x0544  */
        /* JADX WARN: Code duplicated, block: B:240:0x054e  */
        /* JADX WARN: Code duplicated, block: B:242:0x0554  */
        /* JADX WARN: Code duplicated, block: B:243:0x0558  */
        /* JADX WARN: Code duplicated, block: B:245:0x055e  */
        /* JADX WARN: Code duplicated, block: B:247:0x056a  */
        /* JADX WARN: Code duplicated, block: B:248:0x0577  */
        /* JADX WARN: Code duplicated, block: B:250:0x0583  */
        /* JADX WARN: Code duplicated, block: B:251:0x0591  */
        /* JADX WARN: Code duplicated, block: B:253:0x059d  */
        /* JADX WARN: Code duplicated, block: B:254:0x05ad  */
        /* JADX WARN: Code duplicated, block: B:256:0x05b9  */
        /* JADX WARN: Code duplicated, block: B:257:0x05c7  */
        /* JADX WARN: Code duplicated, block: B:259:0x05d3  */
        /* JADX WARN: Code duplicated, block: B:260:0x05e0  */
        /* JADX WARN: Code duplicated, block: B:262:0x05ea  */
        /* JADX WARN: Code duplicated, block: B:263:0x05f6  */
        /* JADX WARN: Code duplicated, block: B:265:0x0601  */
        /* JADX WARN: Code duplicated, block: B:266:0x0610  */
        /* JADX WARN: Code duplicated, block: B:268:0x061a  */
        /* JADX WARN: Code duplicated, block: B:270:0x0620  */
        /* JADX WARN: Code duplicated, block: B:271:0x0623  */
        /* JADX WARN: Code duplicated, block: B:273:0x0629  */
        /* JADX WARN: Code duplicated, block: B:275:0x0633  */
        /* JADX WARN: Code duplicated, block: B:278:0x063a  */
        /* JADX WARN: Code duplicated, block: B:280:0x0640  */
        /* JADX WARN: Code duplicated, block: B:282:0x064a  */
        /* JADX WARN: Code duplicated, block: B:284:0x0650  */
        /* JADX WARN: Code duplicated, block: B:287:0x065a  */
        /* JADX WARN: Code duplicated, block: B:289:0x066b  */
        /* JADX WARN: Code duplicated, block: B:292:0x0673  */
        /* JADX WARN: Code duplicated, block: B:294:0x0679  */
        /* JADX WARN: Code duplicated, block: B:296:0x0683  */
        /* JADX WARN: Code duplicated, block: B:299:0x068b  */
        /* JADX WARN: Code duplicated, block: B:301:0x0691  */
        /* JADX WARN: Code duplicated, block: B:303:0x069d  */
        /* JADX WARN: Code duplicated, block: B:304:0x06aa  */
        /* JADX WARN: Code duplicated, block: B:306:0x06b6  */
        /* JADX WARN: Code duplicated, block: B:307:0x06c4  */
        /* JADX WARN: Code duplicated, block: B:309:0x06d0  */
        /* JADX WARN: Code duplicated, block: B:310:0x06e0  */
        /* JADX WARN: Code duplicated, block: B:312:0x06ec  */
        /* JADX WARN: Code duplicated, block: B:313:0x06fa  */
        /* JADX WARN: Code duplicated, block: B:315:0x0706  */
        /* JADX WARN: Code duplicated, block: B:316:0x0713  */
        /* JADX WARN: Code duplicated, block: B:318:0x071d  */
        /* JADX WARN: Code duplicated, block: B:319:0x0729  */
        /* JADX WARN: Code duplicated, block: B:321:0x0734  */
        /* JADX WARN: Code duplicated, block: B:322:0x0743  */
        /* JADX WARN: Code duplicated, block: B:324:0x074d  */
        /* JADX WARN: Code duplicated, block: B:326:0x0753  */
        /* JADX WARN: Code duplicated, block: B:327:0x0756  */
        /* JADX WARN: Code duplicated, block: B:329:0x075c  */
        /* JADX WARN: Code duplicated, block: B:331:0x0766  */
        /* JADX WARN: Code duplicated, block: B:333:0x076c  */
        /* JADX WARN: Code duplicated, block: B:334:0x076f  */
        /* JADX WARN: Code duplicated, block: B:336:0x0775  */
        /* JADX WARN: Code duplicated, block: B:338:0x077f  */
        /* JADX WARN: Code duplicated, block: B:340:0x0785  */
        /* JADX WARN: Code duplicated, block: B:343:0x0793  */
        /* JADX WARN: Code duplicated, block: B:345:0x07a4  */
        /* JADX WARN: Code duplicated, block: B:348:0x07ae  */
        /* JADX WARN: Code duplicated, block: B:350:0x07b4  */
        /* JADX WARN: Code duplicated, block: B:352:0x07be  */
        /* JADX WARN: Code duplicated, block: B:355:0x07c5  */
        /* JADX WARN: Code duplicated, block: B:357:0x07cb  */
        /* JADX WARN: Code duplicated, block: B:359:0x07d7  */
        /* JADX WARN: Code duplicated, block: B:360:0x07e3  */
        /* JADX WARN: Code duplicated, block: B:362:0x07ef  */
        /* JADX WARN: Code duplicated, block: B:363:0x07fc  */
        /* JADX WARN: Code duplicated, block: B:365:0x0808  */
        /* JADX WARN: Code duplicated, block: B:366:0x0817  */
        /* JADX WARN: Code duplicated, block: B:368:0x0823  */
        /* JADX WARN: Code duplicated, block: B:369:0x0831  */
        /* JADX WARN: Code duplicated, block: B:371:0x083d  */
        /* JADX WARN: Code duplicated, block: B:372:0x084a  */
        /* JADX WARN: Code duplicated, block: B:374:0x0854  */
        /* JADX WARN: Code duplicated, block: B:375:0x0861  */
        /* JADX WARN: Code duplicated, block: B:377:0x086c  */
        /* JADX WARN: Code duplicated, block: B:378:0x087c  */
        /* JADX WARN: Code duplicated, block: B:380:0x0886  */
        /* JADX WARN: Code duplicated, block: B:382:0x088c  */
        /* JADX WARN: Code duplicated, block: B:383:0x0890  */
        /* JADX WARN: Code duplicated, block: B:385:0x0896  */
        /* JADX WARN: Code duplicated, block: B:387:0x08a0  */
        /* JADX WARN: Code duplicated, block: B:389:0x08a6  */
        /* JADX WARN: Code duplicated, block: B:390:0x08aa  */
        /* JADX WARN: Code duplicated, block: B:392:0x08b0  */
        /* JADX WARN: Code duplicated, block: B:394:0x08ba  */
        /* JADX WARN: Code duplicated, block: B:396:0x08c0  */
        /* JADX WARN: Code duplicated, block: B:399:0x08d0  */
        /* JADX WARN: Code duplicated, block: B:401:0x08e5  */
        /* JADX WARN: Code duplicated, block: B:403:0x08eb  */
        /* JADX WARN: Code duplicated, block: B:404:0x08ef  */
        /* JADX WARN: Code duplicated, block: B:406:0x08f5  */
        /* JADX WARN: Code duplicated, block: B:408:0x08ff  */
        /* JADX WARN: Code duplicated, block: B:410:0x0905  */
        /* JADX WARN: Code duplicated, block: B:411:0x0909  */
        /* JADX WARN: Code duplicated, block: B:413:0x090f  */
        /* JADX WARN: Code duplicated, block: B:415:0x091b  */
        /* JADX WARN: Code duplicated, block: B:416:0x0928  */
        /* JADX WARN: Code duplicated, block: B:418:0x0934  */
        /* JADX WARN: Code duplicated, block: B:419:0x0940  */
        /* JADX WARN: Code duplicated, block: B:421:0x094c  */
        /* JADX WARN: Code duplicated, block: B:422:0x095c  */
        /* JADX WARN: Code duplicated, block: B:424:0x0968  */
        /* JADX WARN: Code duplicated, block: B:425:0x0976  */
        /* JADX WARN: Code duplicated, block: B:427:0x0982  */
        /* JADX WARN: Code duplicated, block: B:428:0x098f  */
        /* JADX WARN: Code duplicated, block: B:430:0x0999  */
        /* JADX WARN: Code duplicated, block: B:431:0x09a5  */
        /* JADX WARN: Code duplicated, block: B:433:0x09b0  */
        /* JADX WARN: Code duplicated, block: B:434:0x09bf  */
        /* JADX WARN: Code duplicated, block: B:436:0x09c9  */
        /* JADX WARN: Code duplicated, block: B:438:0x09cf  */
        /* JADX WARN: Code duplicated, block: B:439:0x09d2  */
        /* JADX WARN: Code duplicated, block: B:441:0x09d8  */
        /* JADX WARN: Code duplicated, block: B:443:0x09e2  */
        /* JADX WARN: Code duplicated, block: B:445:0x09e8  */
        /* JADX WARN: Code duplicated, block: B:446:0x09eb  */
        /* JADX WARN: Code duplicated, block: B:448:0x09f1  */
        /* JADX WARN: Code duplicated, block: B:450:0x09fb  */
        /* JADX WARN: Code duplicated, block: B:452:0x0a01  */
        /* JADX WARN: Code duplicated, block: B:455:0x0a0f  */
        /* JADX WARN: Code duplicated, block: B:457:0x0a15  */
        /* JADX WARN: Code duplicated, block: B:459:0x0a3d  */
        /* JADX WARN: Code duplicated, block: B:461:0x0a57  */
        /* JADX WARN: Code duplicated, block: B:463:0x0a5d  */
        /* JADX WARN: Code duplicated, block: B:465:0x0a83  */
        /* JADX WARN: Code duplicated, block: B:467:0x0a9d  */
        /* JADX WARN: Code duplicated, block: B:469:0x0aa3  */
        /* JADX WARN: Code duplicated, block: B:471:0x0ac9  */
        /* JADX WARN: Code duplicated, block: B:473:0x0ae3  */
        /* JADX WARN: Code duplicated, block: B:475:0x0ae9  */
        /* JADX WARN: Code duplicated, block: B:477:0x0b0f  */
        /* JADX WARN: Code duplicated, block: B:479:0x0b29  */
        /* JADX WARN: Code duplicated, block: B:481:0x0b2f  */
        /* JADX WARN: Code duplicated, block: B:483:0x0b57  */
        /* JADX WARN: Code duplicated, block: B:485:0x0b72  */
        /* JADX WARN: Code duplicated, block: B:487:0x0b78  */
        /* JADX WARN: Code duplicated, block: B:489:0x0b9f  */
        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Instruction removed from duplicated block: B:457:0x0a15, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:459:0x0a3d, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:463:0x0a5d, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:465:0x0a83, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:469:0x0aa3, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:471:0x0ac9, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:475:0x0ae9, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:477:0x0b0f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:481:0x0b2f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:483:0x0b57, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:487:0x0b78, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:489:0x0b9f, please report this as an issue */
        public IdentityResult(@NotNull JsonMap jsonMap, @NotNull Clock clock) throws ParseException, JsonException {
            JsonMap jsonMapOptMap;
            String str;
            String str2;
            String str3;
            String strOptString;
            JsonValue jsonValue;
            KClass orCreateKotlinClass;
            JsonSerializable jsonValue2;
            JsonMap jsonMapOptMap2;
            JsonSerializable jsonSerializableOptList;
            Object objOptString;
            JsonValue jsonValue3;
            KClass orCreateKotlinClass2;
            String str4;
            Object jsonValue4;
            Boolean boolValueOf;
            Object objOptMap;
            Object objOptList;
            Object objOptString2;
            Boolean bool;
            boolean zBooleanValue;
            JsonValue jsonValue5;
            KClass orCreateKotlinClass3;
            JsonSerializable jsonValue6;
            JsonMap jsonMapOptMap3;
            JsonSerializable jsonSerializableOptList2;
            Object objOptString3;
            JsonValue jsonValue7;
            KClass orCreateKotlinClass4;
            Object jsonValue8;
            String strOptString2;
            Object objOptMap2;
            Object objOptList2;
            long iso8601;
            JsonValue jsonValue9;
            KClass orCreateKotlinClass5;
            Object jsonValue10;
            String strOptString3;
            Object objOptMap3;
            Object objOptList3;
            String str5;
            long jCurrentTimeMillis;
            JsonValue jsonValue11;
            KClass orCreateKotlinClass6;
            Object jsonValue12;
            Long lValueOf;
            Object objOptMap4;
            Object objOptList4;
            Object objOptString4;
            Object objOptString5;
            Object objOptString6;
            Object objOptString7;
            Object objOptString8;
            Intrinsics.checkNotNullParameter(jsonMap, "jsonMap");
            Intrinsics.checkNotNullParameter(clock, "clock");
            JsonValue jsonValue13 = jsonMap.get("contact");
            if (jsonValue13 == null) {
                throw new JsonException("Missing required field: 'contact'");
            }
            Intrinsics.checkNotNull(jsonValue13);
            KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(JsonMap.class);
            if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(String.class))) {
                Object objOptString9 = jsonValue13.optString();
                if (objOptString9 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap = (JsonMap) objOptString9;
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                Object objOptString10 = jsonValue13.optString();
                if (objOptString10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap = (JsonMap) objOptString10;
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonMapOptMap = (JsonMap) Boolean.valueOf(jsonValue13.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonMapOptMap = (JsonMap) Long.valueOf(jsonValue13.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonMapOptMap = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue13.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonMapOptMap = (JsonMap) Double.valueOf(jsonValue13.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonMapOptMap = (JsonMap) Float.valueOf(jsonValue13.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Integer.class))) {
                jsonMapOptMap = (JsonMap) Integer.valueOf(jsonValue13.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonMapOptMap = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue13.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                JsonSerializable jsonSerializableOptList3 = jsonValue13.optList();
                if (jsonSerializableOptList3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap = (JsonMap) jsonSerializableOptList3;
            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonMapOptMap = jsonValue13.optMap();
                if (jsonMapOptMap == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + "' for field 'contact'");
                }
                JsonSerializable jsonValue14 = jsonValue13.getJsonValue();
                if (jsonValue14 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap = (JsonMap) jsonValue14;
            }
            JsonValue jsonValue15 = jsonMapOptMap.get(DeferredApiClient.KEY_CONTACT_ID);
            if (jsonValue15 == null) {
                throw new JsonException("Missing required field: '" + DeferredApiClient.KEY_CONTACT_ID + '\'');
            }
            Intrinsics.checkNotNull(jsonValue15);
            KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(String.class))) {
                strOptString = jsonValue15.optString();
                if (strOptString == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString = (String) Boolean.valueOf(jsonValue15.getBoolean(false));
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str = "' for field '";
                            str2 = (String) Long.valueOf(jsonValue15.getLong(0L));
                        } else {
                            str = "' for field '";
                            if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                str2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue15.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                str2 = (String) Double.valueOf(jsonValue15.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                str2 = (String) Float.valueOf(jsonValue15.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                str2 = (String) Integer.valueOf(jsonValue15.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                str2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue15.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                Object objOptList5 = jsonValue15.optList();
                                if (objOptList5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                str2 = (String) objOptList5;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                Object objOptMap5 = jsonValue15.optMap();
                                if (objOptMap5 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                str2 = (String) objOptMap5;
                            } else {
                                if (!Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str + DeferredApiClient.KEY_CONTACT_ID + '\'');
                                }
                                Object jsonValue16 = jsonValue15.getJsonValue();
                                if (jsonValue16 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                                str2 = (String) jsonValue16;
                            }
                        }
                        str3 = str2;
                    }
                    jsonValue = jsonMap.get("contact");
                    if (jsonValue != null) {
                        throw new JsonException("Missing required field: 'contact'");
                    }
                    Intrinsics.checkNotNull(jsonValue);
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                        objOptString8 = jsonValue.optString();
                        if (objOptString8 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) objOptString8;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        objOptString = jsonValue.optString();
                        if (objOptString != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) objOptString;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonMapOptMap2 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonMapOptMap2 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonSerializableOptList = jsonValue.optList();
                        if (jsonSerializableOptList != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) jsonSerializableOptList;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap2 = jsonValue.optMap();
                        if (jsonMapOptMap2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "contact'");
                        }
                        jsonValue2 = jsonValue.getJsonValue();
                        if (jsonValue2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap2 = (JsonMap) jsonValue2;
                    }
                    jsonValue3 = jsonMapOptMap2.get("is_anonymous");
                    if (jsonValue3 != null) {
                        throw new JsonException("Missing required field: 'is_anonymous'");
                    }
                    Intrinsics.checkNotNull(jsonValue3);
                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            objOptString2 = jsonValue3.optString();
                            if (objOptString2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            bool = (Boolean) objOptString2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            boolValueOf = Boolean.valueOf(jsonValue3.getBoolean(false));
                            str4 = str;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            str4 = str;
                            boolValueOf = (Boolean) Long.valueOf(jsonValue3.getLong(0L));
                        } else {
                            str4 = str;
                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                                boolValueOf = (Boolean) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue3.getLong(0L)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                boolValueOf = (Boolean) Double.valueOf(jsonValue3.getDouble(0.0d));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                boolValueOf = (Boolean) Float.valueOf(jsonValue3.getFloat(0.0f));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                                boolValueOf = (Boolean) Integer.valueOf(jsonValue3.getInt(0));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                                boolValueOf = (Boolean) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue3.getInt(0)));
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                                objOptList = jsonValue3.optList();
                                if (objOptList != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                                boolValueOf = (Boolean) objOptList;
                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                                objOptMap = jsonValue3.optMap();
                                if (objOptMap != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                                boolValueOf = (Boolean) objOptMap;
                            } else {
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                    throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + str4 + "is_anonymous'");
                                }
                                jsonValue4 = jsonValue3.getJsonValue();
                                if (jsonValue4 != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                                boolValueOf = (Boolean) jsonValue4;
                            }
                        }
                        zBooleanValue = boolValueOf.booleanValue();
                        jsonValue5 = jsonMap.get("contact");
                        if (jsonValue5 != null) {
                            throw new JsonException("Missing required field: 'contact'");
                        }
                        Intrinsics.checkNotNull(jsonValue5);
                        orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                            objOptString6 = jsonValue5.optString();
                            if (objOptString6 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap3 = (JsonMap) objOptString6;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            objOptString3 = jsonValue5.optString();
                            if (objOptString3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap3 = (JsonMap) objOptString3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            jsonMapOptMap3 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue5.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            jsonMapOptMap3 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue5.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            jsonSerializableOptList2 = jsonValue5.optList();
                            if (jsonSerializableOptList2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap3 = (JsonMap) jsonSerializableOptList2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            jsonMapOptMap3 = jsonValue5.optMap();
                            if (jsonMapOptMap3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + "contact'");
                            }
                            jsonValue6 = jsonValue5.getJsonValue();
                            if (jsonValue6 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                            }
                            jsonMapOptMap3 = (JsonMap) jsonValue6;
                        }
                        jsonValue7 = jsonMapOptMap3.get("channel_association_timestamp");
                        if (jsonValue7 != null) {
                            throw new JsonException("Missing required field: 'channel_association_timestamp'");
                        }
                        Intrinsics.checkNotNull(jsonValue7);
                        orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString2 = jsonValue7.optString();
                            if (strOptString2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString2 = jsonValue7.optString();
                            if (strOptString2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString2 = (String) Boolean.valueOf(jsonValue7.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            strOptString2 = (String) Long.valueOf(jsonValue7.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue7.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            strOptString2 = (String) Double.valueOf(jsonValue7.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            strOptString2 = (String) Float.valueOf(jsonValue7.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            strOptString2 = (String) Integer.valueOf(jsonValue7.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue7.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            objOptList2 = jsonValue7.optList();
                            if (objOptList2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = (String) objOptList2;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            objOptMap2 = jsonValue7.optMap();
                            if (objOptMap2 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = (String) objOptMap2;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "channel_association_timestamp'");
                            }
                            jsonValue8 = jsonValue7.getJsonValue();
                            if (jsonValue8 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString2 = (String) jsonValue8;
                        }
                        iso8601 = DateUtils.parseIso8601(strOptString2);
                        jsonValue9 = jsonMap.get("token");
                        if (jsonValue9 != null) {
                            throw new JsonException("Missing required field: 'token'");
                        }
                        Intrinsics.checkNotNull(jsonValue9);
                        orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                            strOptString3 = jsonValue9.optString();
                            if (strOptString3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            strOptString3 = jsonValue9.optString();
                            if (strOptString3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            strOptString3 = (String) Boolean.valueOf(jsonValue9.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            strOptString3 = (String) Long.valueOf(jsonValue9.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            strOptString3 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue9.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            strOptString3 = (String) Double.valueOf(jsonValue9.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            strOptString3 = (String) Float.valueOf(jsonValue9.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            strOptString3 = (String) Integer.valueOf(jsonValue9.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            strOptString3 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue9.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            objOptList3 = jsonValue9.optList();
                            if (objOptList3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = (String) objOptList3;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            objOptMap3 = jsonValue9.optMap();
                            if (objOptMap3 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = (String) objOptMap3;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "token'");
                            }
                            jsonValue10 = jsonValue9.getJsonValue();
                            if (jsonValue10 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            strOptString3 = (String) jsonValue10;
                        }
                        str5 = strOptString3;
                        jCurrentTimeMillis = clock.currentTimeMillis();
                        jsonValue11 = jsonMap.get("token_expires_in");
                        if (jsonValue11 != null) {
                            throw new JsonException("Missing required field: 'token_expires_in'");
                        }
                        Intrinsics.checkNotNull(jsonValue11);
                        orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Long.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                            objOptString5 = jsonValue11.optString();
                            if (objOptString5 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            lValueOf = (Long) objOptString5;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                            objOptString4 = jsonValue11.optString();
                            if (objOptString4 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            lValueOf = (Long) objOptString4;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            lValueOf = (Long) Boolean.valueOf(jsonValue11.getBoolean(false));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                            lValueOf = Long.valueOf(jsonValue11.getLong(0L));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                            lValueOf = (Long) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue11.getLong(0L)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                            lValueOf = (Long) Double.valueOf(jsonValue11.getDouble(0.0d));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                            lValueOf = (Long) Float.valueOf(jsonValue11.getFloat(0.0f));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class))) {
                            lValueOf = (Long) Integer.valueOf(jsonValue11.getInt(0));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                            lValueOf = (Long) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue11.getInt(0)));
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                            objOptList4 = jsonValue11.optList();
                            if (objOptList4 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            lValueOf = (Long) objOptList4;
                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                            objOptMap4 = jsonValue11.optMap();
                            if (objOptMap4 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            lValueOf = (Long) objOptMap4;
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                                throw new JsonException("Invalid type '" + Long.class.getSimpleName() + str4 + "token_expires_in'");
                            }
                            jsonValue12 = jsonValue11.getJsonValue();
                            if (jsonValue12 != null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            lValueOf = (Long) jsonValue12;
                        }
                        this(str3, zBooleanValue, iso8601, str5, jCurrentTimeMillis + lValueOf.longValue());
                    }
                    objOptString7 = jsonValue3.optString();
                    if (objOptString7 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    bool = (Boolean) objOptString7;
                    boolValueOf = bool;
                    str4 = str;
                    zBooleanValue = boolValueOf.booleanValue();
                    jsonValue5 = jsonMap.get("contact");
                    if (jsonValue5 != null) {
                        throw new JsonException("Missing required field: 'contact'");
                    }
                    Intrinsics.checkNotNull(jsonValue5);
                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                        objOptString6 = jsonValue5.optString();
                        if (objOptString6 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap3 = (JsonMap) objOptString6;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        objOptString3 = jsonValue5.optString();
                        if (objOptString3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap3 = (JsonMap) objOptString3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonMapOptMap3 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue5.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonMapOptMap3 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue5.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonSerializableOptList2 = jsonValue5.optList();
                        if (jsonSerializableOptList2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap3 = (JsonMap) jsonSerializableOptList2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonMapOptMap3 = jsonValue5.optMap();
                        if (jsonMapOptMap3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + "contact'");
                        }
                        jsonValue6 = jsonValue5.getJsonValue();
                        if (jsonValue6 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                        }
                        jsonMapOptMap3 = (JsonMap) jsonValue6;
                    }
                    jsonValue7 = jsonMapOptMap3.get("channel_association_timestamp");
                    if (jsonValue7 != null) {
                        throw new JsonException("Missing required field: 'channel_association_timestamp'");
                    }
                    Intrinsics.checkNotNull(jsonValue7);
                    orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString2 = jsonValue7.optString();
                        if (strOptString2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString2 = jsonValue7.optString();
                        if (strOptString2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString2 = (String) Boolean.valueOf(jsonValue7.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString2 = (String) Long.valueOf(jsonValue7.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue7.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString2 = (String) Double.valueOf(jsonValue7.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString2 = (String) Float.valueOf(jsonValue7.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString2 = (String) Integer.valueOf(jsonValue7.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue7.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        objOptList2 = jsonValue7.optList();
                        if (objOptList2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString2 = (String) objOptList2;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        objOptMap2 = jsonValue7.optMap();
                        if (objOptMap2 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString2 = (String) objOptMap2;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "channel_association_timestamp'");
                        }
                        jsonValue8 = jsonValue7.getJsonValue();
                        if (jsonValue8 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString2 = (String) jsonValue8;
                    }
                    iso8601 = DateUtils.parseIso8601(strOptString2);
                    jsonValue9 = jsonMap.get("token");
                    if (jsonValue9 != null) {
                        throw new JsonException("Missing required field: 'token'");
                    }
                    Intrinsics.checkNotNull(jsonValue9);
                    orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                        strOptString3 = jsonValue9.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        strOptString3 = jsonValue9.optString();
                        if (strOptString3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        strOptString3 = (String) Boolean.valueOf(jsonValue9.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        strOptString3 = (String) Long.valueOf(jsonValue9.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        strOptString3 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue9.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        strOptString3 = (String) Double.valueOf(jsonValue9.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        strOptString3 = (String) Float.valueOf(jsonValue9.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        strOptString3 = (String) Integer.valueOf(jsonValue9.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        strOptString3 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue9.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        objOptList3 = jsonValue9.optList();
                        if (objOptList3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString3 = (String) objOptList3;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        objOptMap3 = jsonValue9.optMap();
                        if (objOptMap3 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString3 = (String) objOptMap3;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "token'");
                        }
                        jsonValue10 = jsonValue9.getJsonValue();
                        if (jsonValue10 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        strOptString3 = (String) jsonValue10;
                    }
                    str5 = strOptString3;
                    jCurrentTimeMillis = clock.currentTimeMillis();
                    jsonValue11 = jsonMap.get("token_expires_in");
                    if (jsonValue11 != null) {
                        throw new JsonException("Missing required field: 'token_expires_in'");
                    }
                    Intrinsics.checkNotNull(jsonValue11);
                    orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Long.class);
                    if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                        objOptString5 = jsonValue11.optString();
                        if (objOptString5 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf = (Long) objOptString5;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        objOptString4 = jsonValue11.optString();
                        if (objOptString4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf = (Long) objOptString4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        lValueOf = (Long) Boolean.valueOf(jsonValue11.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        lValueOf = Long.valueOf(jsonValue11.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        lValueOf = (Long) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue11.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        lValueOf = (Long) Double.valueOf(jsonValue11.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        lValueOf = (Long) Float.valueOf(jsonValue11.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        lValueOf = (Long) Integer.valueOf(jsonValue11.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        lValueOf = (Long) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue11.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        objOptList4 = jsonValue11.optList();
                        if (objOptList4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf = (Long) objOptList4;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        objOptMap4 = jsonValue11.optMap();
                        if (objOptMap4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf = (Long) objOptMap4;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + Long.class.getSimpleName() + str4 + "token_expires_in'");
                        }
                        jsonValue12 = jsonValue11.getJsonValue();
                        if (jsonValue12 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf = (Long) jsonValue12;
                    }
                    this(str3, zBooleanValue, iso8601, str5, jCurrentTimeMillis + lValueOf.longValue());
                }
                strOptString = jsonValue15.optString();
                if (strOptString == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            }
            str3 = strOptString;
            str = "' for field '";
            jsonValue = jsonMap.get("contact");
            if (jsonValue != null) {
                throw new JsonException("Missing required field: 'contact'");
            }
            Intrinsics.checkNotNull(jsonValue);
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(JsonMap.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                objOptString8 = jsonValue.optString();
                if (objOptString8 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) objOptString8;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                objOptString = jsonValue.optString();
                if (objOptString != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) objOptString;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Long.valueOf(jsonValue.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonMapOptMap2 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonMapOptMap2 = (JsonMap) Float.valueOf(jsonValue.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                jsonMapOptMap2 = (JsonMap) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonMapOptMap2 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonSerializableOptList = jsonValue.optList();
                if (jsonSerializableOptList != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) jsonSerializableOptList;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonMapOptMap2 = jsonValue.optMap();
                if (jsonMapOptMap2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str + "contact'");
                }
                jsonValue2 = jsonValue.getJsonValue();
                if (jsonValue2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap2 = (JsonMap) jsonValue2;
            }
            jsonValue3 = jsonMapOptMap2.get("is_anonymous");
            if (jsonValue3 != null) {
                throw new JsonException("Missing required field: 'is_anonymous'");
            }
            Intrinsics.checkNotNull(jsonValue3);
            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString2 = jsonValue3.optString();
                    if (objOptString2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    bool = (Boolean) objOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf = Boolean.valueOf(jsonValue3.getBoolean(false));
                    str4 = str;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str4 = str;
                    boolValueOf = (Boolean) Long.valueOf(jsonValue3.getLong(0L));
                } else {
                    str4 = str;
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        boolValueOf = (Boolean) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue3.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        boolValueOf = (Boolean) Double.valueOf(jsonValue3.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        boolValueOf = (Boolean) Float.valueOf(jsonValue3.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        boolValueOf = (Boolean) Integer.valueOf(jsonValue3.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        boolValueOf = (Boolean) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue3.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        objOptList = jsonValue3.optList();
                        if (objOptList != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        boolValueOf = (Boolean) objOptList;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        objOptMap = jsonValue3.optMap();
                        if (objOptMap != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        boolValueOf = (Boolean) objOptMap;
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + str4 + "is_anonymous'");
                        }
                        jsonValue4 = jsonValue3.getJsonValue();
                        if (jsonValue4 != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        boolValueOf = (Boolean) jsonValue4;
                    }
                }
                zBooleanValue = boolValueOf.booleanValue();
                jsonValue5 = jsonMap.get("contact");
                if (jsonValue5 != null) {
                    throw new JsonException("Missing required field: 'contact'");
                }
                Intrinsics.checkNotNull(jsonValue5);
                orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString6 = jsonValue5.optString();
                    if (objOptString6 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap3 = (JsonMap) objOptString6;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString3 = jsonValue5.optString();
                    if (objOptString3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap3 = (JsonMap) objOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    jsonMapOptMap3 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue5.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    jsonMapOptMap3 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue5.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonSerializableOptList2 = jsonValue5.optList();
                    if (jsonSerializableOptList2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap3 = (JsonMap) jsonSerializableOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap3 = jsonValue5.optMap();
                    if (jsonMapOptMap3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + "contact'");
                    }
                    jsonValue6 = jsonValue5.getJsonValue();
                    if (jsonValue6 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                    }
                    jsonMapOptMap3 = (JsonMap) jsonValue6;
                }
                jsonValue7 = jsonMapOptMap3.get("channel_association_timestamp");
                if (jsonValue7 != null) {
                    throw new JsonException("Missing required field: 'channel_association_timestamp'");
                }
                Intrinsics.checkNotNull(jsonValue7);
                orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString2 = jsonValue7.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString2 = jsonValue7.optString();
                    if (strOptString2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString2 = (String) Boolean.valueOf(jsonValue7.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString2 = (String) Long.valueOf(jsonValue7.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue7.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString2 = (String) Double.valueOf(jsonValue7.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString2 = (String) Float.valueOf(jsonValue7.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString2 = (String) Integer.valueOf(jsonValue7.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue7.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    objOptList2 = jsonValue7.optList();
                    if (objOptList2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) objOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    objOptMap2 = jsonValue7.optMap();
                    if (objOptMap2 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) objOptMap2;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "channel_association_timestamp'");
                    }
                    jsonValue8 = jsonValue7.getJsonValue();
                    if (jsonValue8 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString2 = (String) jsonValue8;
                }
                iso8601 = DateUtils.parseIso8601(strOptString2);
                jsonValue9 = jsonMap.get("token");
                if (jsonValue9 != null) {
                    throw new JsonException("Missing required field: 'token'");
                }
                Intrinsics.checkNotNull(jsonValue9);
                orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                    strOptString3 = jsonValue9.optString();
                    if (strOptString3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    strOptString3 = jsonValue9.optString();
                    if (strOptString3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strOptString3 = (String) Boolean.valueOf(jsonValue9.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    strOptString3 = (String) Long.valueOf(jsonValue9.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    strOptString3 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue9.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strOptString3 = (String) Double.valueOf(jsonValue9.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strOptString3 = (String) Float.valueOf(jsonValue9.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    strOptString3 = (String) Integer.valueOf(jsonValue9.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    strOptString3 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue9.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    objOptList3 = jsonValue9.optList();
                    if (objOptList3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString3 = (String) objOptList3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    objOptMap3 = jsonValue9.optMap();
                    if (objOptMap3 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString3 = (String) objOptMap3;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "token'");
                    }
                    jsonValue10 = jsonValue9.getJsonValue();
                    if (jsonValue10 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    strOptString3 = (String) jsonValue10;
                }
                str5 = strOptString3;
                jCurrentTimeMillis = clock.currentTimeMillis();
                jsonValue11 = jsonMap.get("token_expires_in");
                if (jsonValue11 != null) {
                    throw new JsonException("Missing required field: 'token_expires_in'");
                }
                Intrinsics.checkNotNull(jsonValue11);
                orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Long.class);
                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString5 = jsonValue11.optString();
                    if (objOptString5 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) objOptString5;
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString4 = jsonValue11.optString();
                    if (objOptString4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) objOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    lValueOf = (Long) Boolean.valueOf(jsonValue11.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    lValueOf = Long.valueOf(jsonValue11.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    lValueOf = (Long) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue11.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    lValueOf = (Long) Double.valueOf(jsonValue11.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    lValueOf = (Long) Float.valueOf(jsonValue11.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    lValueOf = (Long) Integer.valueOf(jsonValue11.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    lValueOf = (Long) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue11.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    objOptList4 = jsonValue11.optList();
                    if (objOptList4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) objOptList4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    objOptMap4 = jsonValue11.optMap();
                    if (objOptMap4 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) objOptMap4;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Long.class.getSimpleName() + str4 + "token_expires_in'");
                    }
                    jsonValue12 = jsonValue11.getJsonValue();
                    if (jsonValue12 != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) jsonValue12;
                }
                this(str3, zBooleanValue, iso8601, str5, jCurrentTimeMillis + lValueOf.longValue());
            }
            objOptString7 = jsonValue3.optString();
            if (objOptString7 != null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            bool = (Boolean) objOptString7;
            boolValueOf = bool;
            str4 = str;
            zBooleanValue = boolValueOf.booleanValue();
            jsonValue5 = jsonMap.get("contact");
            if (jsonValue5 != null) {
                throw new JsonException("Missing required field: 'contact'");
            }
            Intrinsics.checkNotNull(jsonValue5);
            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(JsonMap.class);
            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                objOptString6 = jsonValue5.optString();
                if (objOptString6 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap3 = (JsonMap) objOptString6;
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                objOptString3 = jsonValue5.optString();
                if (objOptString3 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap3 = (JsonMap) objOptString3;
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonMapOptMap3 = (JsonMap) Boolean.valueOf(jsonValue5.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonMapOptMap3 = (JsonMap) Long.valueOf(jsonValue5.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonMapOptMap3 = (JsonMap) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue5.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonMapOptMap3 = (JsonMap) Double.valueOf(jsonValue5.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonMapOptMap3 = (JsonMap) Float.valueOf(jsonValue5.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                jsonMapOptMap3 = (JsonMap) Integer.valueOf(jsonValue5.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonMapOptMap3 = (JsonMap) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue5.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonSerializableOptList2 = jsonValue5.optList();
                if (jsonSerializableOptList2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap3 = (JsonMap) jsonSerializableOptList2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonMapOptMap3 = jsonValue5.optMap();
                if (jsonMapOptMap3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + JsonMap.class.getSimpleName() + str4 + "contact'");
                }
                jsonValue6 = jsonValue5.getJsonValue();
                if (jsonValue6 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonMap");
                }
                jsonMapOptMap3 = (JsonMap) jsonValue6;
            }
            jsonValue7 = jsonMapOptMap3.get("channel_association_timestamp");
            if (jsonValue7 != null) {
                throw new JsonException("Missing required field: 'channel_association_timestamp'");
            }
            Intrinsics.checkNotNull(jsonValue7);
            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                strOptString2 = jsonValue7.optString();
                if (strOptString2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                strOptString2 = jsonValue7.optString();
                if (strOptString2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                strOptString2 = (String) Boolean.valueOf(jsonValue7.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                strOptString2 = (String) Long.valueOf(jsonValue7.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                strOptString2 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue7.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                strOptString2 = (String) Double.valueOf(jsonValue7.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                strOptString2 = (String) Float.valueOf(jsonValue7.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                strOptString2 = (String) Integer.valueOf(jsonValue7.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                strOptString2 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue7.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                objOptList2 = jsonValue7.optList();
                if (objOptList2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString2 = (String) objOptList2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                objOptMap2 = jsonValue7.optMap();
                if (objOptMap2 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString2 = (String) objOptMap2;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "channel_association_timestamp'");
                }
                jsonValue8 = jsonValue7.getJsonValue();
                if (jsonValue8 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString2 = (String) jsonValue8;
            }
            iso8601 = DateUtils.parseIso8601(strOptString2);
            jsonValue9 = jsonMap.get("token");
            if (jsonValue9 != null) {
                throw new JsonException("Missing required field: 'token'");
            }
            Intrinsics.checkNotNull(jsonValue9);
            orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                strOptString3 = jsonValue9.optString();
                if (strOptString3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                strOptString3 = jsonValue9.optString();
                if (strOptString3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                strOptString3 = (String) Boolean.valueOf(jsonValue9.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                strOptString3 = (String) Long.valueOf(jsonValue9.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                strOptString3 = (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue9.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                strOptString3 = (String) Double.valueOf(jsonValue9.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                strOptString3 = (String) Float.valueOf(jsonValue9.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                strOptString3 = (String) Integer.valueOf(jsonValue9.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                strOptString3 = (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue9.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                objOptList3 = jsonValue9.optList();
                if (objOptList3 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString3 = (String) objOptList3;
            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                objOptMap3 = jsonValue9.optMap();
                if (objOptMap3 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString3 = (String) objOptMap3;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + str4 + "token'");
                }
                jsonValue10 = jsonValue9.getJsonValue();
                if (jsonValue10 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                strOptString3 = (String) jsonValue10;
            }
            str5 = strOptString3;
            jCurrentTimeMillis = clock.currentTimeMillis();
            jsonValue11 = jsonMap.get("token_expires_in");
            if (jsonValue11 != null) {
                throw new JsonException("Missing required field: 'token_expires_in'");
            }
            Intrinsics.checkNotNull(jsonValue11);
            orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Long.class);
            if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                objOptString5 = jsonValue11.optString();
                if (objOptString5 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString5;
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                objOptString4 = jsonValue11.optString();
                if (objOptString4 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptString4;
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                lValueOf = (Long) Boolean.valueOf(jsonValue11.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                lValueOf = Long.valueOf(jsonValue11.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                lValueOf = (Long) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue11.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                lValueOf = (Long) Double.valueOf(jsonValue11.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                lValueOf = (Long) Float.valueOf(jsonValue11.getFloat(0.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class))) {
                lValueOf = (Long) Integer.valueOf(jsonValue11.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                lValueOf = (Long) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue11.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                objOptList4 = jsonValue11.optList();
                if (objOptList4 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptList4;
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                objOptMap4 = jsonValue11.optMap();
                if (objOptMap4 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) objOptMap4;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + Long.class.getSimpleName() + str4 + "token_expires_in'");
                }
                jsonValue12 = jsonValue11.getJsonValue();
                if (jsonValue12 != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                lValueOf = (Long) jsonValue12;
            }
            this(str3, zBooleanValue, iso8601, str5, jCurrentTimeMillis + lValueOf.longValue());
        }

        public IdentityResult(@NotNull String contactId, boolean z, long j, @NotNull String token, long j2) {
            Intrinsics.checkNotNullParameter(contactId, "contactId");
            Intrinsics.checkNotNullParameter(token, "token");
            this.contactId = contactId;
            this.isAnonymous = z;
            this.channelAssociatedDateMs = j;
            this.token = token;
            this.tokenExpiryDateMs = j2;
        }

        @NotNull
        public final String getContactId() {
            return this.contactId;
        }

        public final boolean isAnonymous() {
            return this.isAnonymous;
        }

        public final long getChannelAssociatedDateMs() {
            return this.channelAssociatedDateMs;
        }

        @NotNull
        public final String getToken() {
            return this.token;
        }

        public final long getTokenExpiryDateMs() {
            return this.tokenExpiryDateMs;
        }
    }

    static /* synthetic */ Object resolve$suspendImpl(ContactApiClient contactApiClient, String str, String str2, String str3, Continuation continuation) {
        return contactApiClient.performIdentify(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to(DeferredApiClient.KEY_CONTACT_ID, str2), TuplesKt.to(ThomasState.TYPE, "resolve"), TuplesKt.to("possibly_orphaned_contact_id", str3)), continuation);
    }

    static /* synthetic */ Object identify$suspendImpl(ContactApiClient contactApiClient, String str, String str2, String str3, String str4, Continuation continuation) {
        return contactApiClient.performIdentify(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to("named_user_id", str3), TuplesKt.to(ThomasState.TYPE, "identify"), TuplesKt.to(DeferredApiClient.KEY_CONTACT_ID, str2), TuplesKt.to("possibly_orphaned_contact_id", str4)), continuation);
    }

    static /* synthetic */ Object reset$suspendImpl(ContactApiClient contactApiClient, String str, String str2, Continuation continuation) {
        return contactApiClient.performIdentify(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to(ThomasState.TYPE, "reset"), TuplesKt.to("possibly_orphaned_contact_id", str2)), continuation);
    }

    static /* synthetic */ Object registerEmail$suspendImpl(ContactApiClient contactApiClient, String str, String str2, EmailRegistrationOptions emailRegistrationOptions, Locale locale, Continuation continuation) {
        String str3;
        Uri uriBuild = contactApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/channels/restricted/email/").build();
        Pair pair = TuplesKt.to(ThomasState.TYPE, Attributes.EMAIL);
        Pair pair2 = TuplesKt.to("address", str2);
        Pair pair3 = TuplesKt.to("timezone", TimeZone.getDefault().getID());
        Pair pair4 = TuplesKt.to("locale_language", locale.getLanguage());
        Pair pair5 = TuplesKt.to("locale_country", locale.getCountry());
        long commercialOptedIn = emailRegistrationOptions.getCommercialOptedIn();
        Pair pair6 = TuplesKt.to("commercial_opted_in", commercialOptedIn > 0 ? DateUtils.createIso8601TimeStamp(commercialOptedIn) : null);
        long transactionalOptedIn = emailRegistrationOptions.getTransactionalOptedIn();
        Pair pair7 = TuplesKt.to("channel", JsonExtensionsKt.jsonMapOf(pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("transactional_opted_in", transactionalOptedIn > 0 ? DateUtils.createIso8601TimeStamp(transactionalOptedIn) : null)));
        emailRegistrationOptions.getIsDoubleOptIn();
        if (emailRegistrationOptions.getIsDoubleOptIn()) {
            str3 = "double";
        } else {
            str3 = "classic";
        }
        return contactApiClient.registerAndAssociate(str, uriBuild, JsonExtensionsKt.jsonMapOf(pair7, TuplesKt.to("opt_in_mode", str3), TuplesKt.to("properties", emailRegistrationOptions.getProperties())), ChannelType.EMAIL, continuation);
    }

    static /* synthetic */ Object registerSms$suspendImpl(ContactApiClient contactApiClient, String str, String str2, SmsRegistrationOptions smsRegistrationOptions, Locale locale, Continuation continuation) {
        return contactApiClient.registerAndAssociate(str, contactApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/channels/restricted/sms/").build(), JsonExtensionsKt.jsonMapOf(TuplesKt.to("msisdn", str2), TuplesKt.to("sender", smsRegistrationOptions.getSenderId()), TuplesKt.to("timezone", TimeZone.getDefault().getID()), TuplesKt.to("locale_language", locale.getLanguage()), TuplesKt.to("locale_country", locale.getCountry())), ChannelType.SMS, continuation);
    }

    static /* synthetic */ Object registerOpen$suspendImpl(ContactApiClient contactApiClient, String str, String str2, OpenChannelRegistrationOptions openChannelRegistrationOptions, Locale locale, Continuation continuation) {
        return contactApiClient.registerAndAssociate(str, contactApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/channels/restricted/open/").build(), JsonExtensionsKt.jsonMapOf(TuplesKt.to("channel", JsonExtensionsKt.jsonMapOf(TuplesKt.to(ThomasState.TYPE, "open"), TuplesKt.to("opt_in", Boxing.boxBoolean(true)), TuplesKt.to("address", str2), TuplesKt.to("timezone", TimeZone.getDefault().getID()), TuplesKt.to("locale_language", locale.getLanguage()), TuplesKt.to("locale_country", locale.getCountry()), TuplesKt.to("open", JsonExtensionsKt.jsonMapOf(TuplesKt.to("open_platform_name", openChannelRegistrationOptions.getPlatformName()), TuplesKt.to("identifiers", openChannelRegistrationOptions.getIdentifiers())))))), ChannelType.OPEN, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    static /* synthetic */ Object associatedChannel$suspendImpl(ContactApiClient contactApiClient, String str, final String str2, final ChannelType channelType, Continuation continuation) throws JsonException {
        AnonymousClass1 anonymousClass1;
        final String str3;
        final ChannelType channelType2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = contactApiClient.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = contactApiClient.new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            Uri uriBuild = contactApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/contacts/" + str).build();
            String lowerCase = channelType.toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final Request request = new Request(uriBuild, "POST", new RequestAuth.ContactTokenAuth(str), new RequestBody.Json(JsonExtensionsKt.jsonMapOf(TuplesKt.to("associate", CollectionsKt.listOf(JsonExtensionsKt.jsonMapOf(TuplesKt.to("device_type", lowerCase), TuplesKt.to(DeferredApiClient.KEY_CHANNEL_ID, str2)))))), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Appkey", contactApiClient.runtimeConfig.getConfigOptions().appKey)}), false, 32, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.associatedChannel.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Associating channel " + str2 + " type " + channelType + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = contactApiClient.session;
            ResponseParser responseParser = new ResponseParser() { // from class: com.urbanairship.contacts.ContactApiClient$$ExternalSyntheticLambda0
                @Override // com.urbanairship.http.ResponseParser
                public final Object parseResponse(int i3, Map map, String str4) {
                    return ContactApiClient.associatedChannel$lambda$3(str2, i3, map, str4);
                }
            };
            anonymousClass1.L$0 = str2;
            anonymousClass1.L$1 = channelType;
            anonymousClass1.label = 1;
            objExecute = suspendingRequestSession.execute(request, responseParser, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            channelType2 = channelType;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelType2 = (ChannelType) anonymousClass1.L$1;
            str3 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$associatedChannel$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Association channel " + str3 + " type " + channelType2 + " result: " + requestResult;
            }
        });
        return objExecute;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    static /* synthetic */ Object update$suspendImpl(ContactApiClient contactApiClient, final String str, List list, List list2, List list3, Continuation continuation) throws JsonException {
        C06351 c06351;
        final String str2;
        if (continuation instanceof C06351) {
            c06351 = (C06351) continuation;
            int i = c06351.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06351.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06351 = contactApiClient.new C06351(continuation);
            }
        } else {
            c06351 = contactApiClient.new C06351(continuation);
        }
        Object objExecute = c06351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06351.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            final Request request = new Request(contactApiClient.runtimeConfig.getDeviceUrl().appendEncodedPath("api/contacts/" + str).build(), "POST", new RequestAuth.ContactTokenAuth(str), new RequestBody.Json(JsonExtensionsKt.jsonMapOf(TuplesKt.to("tags", list != null ? ContactApiClientKt.tagsPayload(list) : null), TuplesKt.to("attributes", (list2 == null || list2.isEmpty()) ? null : list2), TuplesKt.to("subscription_lists", (list3 == null || list3.isEmpty()) ? null : list3))), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Appkey", contactApiClient.runtimeConfig.getConfigOptions().appKey)}), false, 32, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.update.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Updating contact " + str + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = contactApiClient.session;
            c06351.L$0 = str;
            c06351.label = 1;
            objExecute = suspendingRequestSession.execute(request, c06351);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c06351.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$update$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Updating contact " + str2 + " result: " + requestResult;
            }
        });
        return objExecute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object registerAndAssociate(String str, Uri uri, JsonSerializable jsonSerializable, ChannelType channelType, Continuation continuation) throws RequestException {
        C06331 c06331;
        String str2;
        ContactApiClient contactApiClient = this;
        final ChannelType channelType2 = channelType;
        if (continuation instanceof C06331) {
            c06331 = (C06331) continuation;
            int i = c06331.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06331.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06331 = contactApiClient.new C06331(continuation);
            }
        } else {
            c06331 = contactApiClient.new C06331(continuation);
        }
        Object objExecute = c06331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06331.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ChannelType channelType3 = (ChannelType) c06331.L$2;
                String str3 = (String) c06331.L$1;
                ContactApiClient contactApiClient2 = (ContactApiClient) c06331.L$0;
                ResultKt.throwOnFailure(objExecute);
                str2 = str3;
                channelType2 = channelType3;
                contactApiClient = contactApiClient2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
        }
        ResultKt.throwOnFailure(objExecute);
        final Request request = new Request(uri, "POST", RequestAuth.GeneratedAppToken.INSTANCE, new RequestBody.Json(jsonSerializable), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("X-UA-Appkey", contactApiClient.runtimeConfig.getConfigOptions().appKey)}), false, 32, null);
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.registerAndAssociate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Registering channel " + channelType2 + " request: " + request;
            }
        }, 1, (Object) null);
        SuspendingRequestSession suspendingRequestSession = contactApiClient.session;
        ResponseParser responseParser = new ResponseParser() { // from class: com.urbanairship.contacts.ContactApiClient$$ExternalSyntheticLambda3
            @Override // com.urbanairship.http.ResponseParser
            public final Object parseResponse(int i3, Map map, String str4) {
                return ContactApiClient.registerAndAssociate$lambda$8(i3, map, str4);
            }
        };
        c06331.L$0 = contactApiClient;
        str2 = str;
        c06331.L$1 = str2;
        c06331.L$2 = channelType2;
        c06331.label = 1;
        objExecute = suspendingRequestSession.execute(request, responseParser, c06331);
        if (objExecute == coroutine_suspended) {
            return coroutine_suspended;
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$registerAndAssociate$result$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Registering channel " + channelType2 + " result: " + requestResult;
            }
        });
        String str4 = (String) requestResult.getValue();
        if (str4 == null) {
            return requestResult.map(new Function1() { // from class: com.urbanairship.contacts.ContactApiClient$registerAndAssociate$channelId$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(String str5) {
                    return null;
                }
            });
        }
        c06331.L$0 = null;
        c06331.L$1 = null;
        c06331.L$2 = null;
        c06331.label = 2;
        objExecute = contactApiClient.associatedChannel(str2, str4, channelType2, c06331);
        return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerAndAssociate$lambda$8(int i, Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (UAHttpStatusUtil.inSuccessRange(i)) {
            return JsonValue.parseString(str).optMap().opt(DeferredApiClient.KEY_CHANNEL_ID).requireString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object performIdentify(final String str, JsonSerializable jsonSerializable, Continuation continuation) throws JsonException {
        C06291 c06291;
        final String str2;
        if (continuation instanceof C06291) {
            c06291 = (C06291) continuation;
            int i = c06291.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06291.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06291 = new C06291(continuation);
            }
        } else {
            c06291 = new C06291(continuation);
        }
        Object objExecute = c06291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            Uri uriBuild = this.runtimeConfig.getDeviceUrl().appendEncodedPath("api/contacts/identify/v2").build();
            JsonMap jsonMapJsonMapOf = JsonExtensionsKt.jsonMapOf(TuplesKt.to("device_info", JsonExtensionsKt.jsonMapOf(TuplesKt.to("device_type", PlatformUtils.getDeviceType(this.runtimeConfig.getPlatform())))), TuplesKt.to("action", jsonSerializable));
            final Request request = new Request(uriBuild, "POST", new RequestAuth.GeneratedChannelToken(str), new RequestBody.Json(jsonMapJsonMapOf), MapsKt.mapOf(TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;")), false, 32, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.performIdentify.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Identifying contact for channel " + str + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = this.session;
            ResponseParser responseParser = new ResponseParser() { // from class: com.urbanairship.contacts.ContactApiClient$$ExternalSyntheticLambda1
                @Override // com.urbanairship.http.ResponseParser
                public final Object parseResponse(int i3, Map map, String str3) {
                    return ContactApiClient.performIdentify$lambda$10(this.f$0, i3, map, str3);
                }
            };
            c06291.L$0 = str;
            c06291.label = 1;
            objExecute = suspendingRequestSession.execute(request, responseParser, c06291);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c06291.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$performIdentify$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Identifying contact for channel " + str2 + " result: " + requestResult;
            }
        });
        return objExecute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdentityResult performIdentify$lambda$10(ContactApiClient this$0, int i, Map map, String str) throws JsonException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (!UAHttpStatusUtil.inSuccessRange(i)) {
            return null;
        }
        JsonMap jsonMapRequireMap = JsonValue.parseString(str).requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
        return new IdentityResult(jsonMapRequireMap, this$0.clock);
    }

    static /* synthetic */ Object resendChannelOptIn$suspendImpl(ContactApiClient contactApiClient, String str, ChannelType channelType, Continuation continuation) {
        String str2;
        Pair pair = TuplesKt.to(DeferredApiClient.KEY_CHANNEL_ID, str);
        int i = WhenMappings.$EnumSwitchMapping$0[channelType.ordinal()];
        if (i == 1) {
            str2 = Attributes.EMAIL;
        } else if (i == 2) {
            str2 = "sms";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "open";
        }
        return contactApiClient.performResend(JsonExtensionsKt.jsonMapOf(pair, TuplesKt.to("channel_type", str2)), continuation);
    }

    static /* synthetic */ Object resendEmailOptIn$suspendImpl(ContactApiClient contactApiClient, String str, Continuation continuation) {
        return contactApiClient.performResend(JsonExtensionsKt.jsonMapOf(TuplesKt.to("email_address", str), TuplesKt.to("channel_type", ChannelType.EMAIL)), continuation);
    }

    static /* synthetic */ Object resendSmsOptIn$suspendImpl(ContactApiClient contactApiClient, String str, String str2, Continuation continuation) {
        return contactApiClient.performResend(JsonExtensionsKt.jsonMapOf(TuplesKt.to("msisdn", str), TuplesKt.to("sender", str2), TuplesKt.to("channel_type", ChannelType.SMS)), continuation);
    }

    static /* synthetic */ Object disassociateChannel$suspendImpl(ContactApiClient contactApiClient, String str, String str2, ChannelType channelType, boolean z, Continuation continuation) {
        return contactApiClient.performDisassociate(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to(DeferredApiClient.KEY_CHANNEL_ID, str2), TuplesKt.to("channel_type", channelType), TuplesKt.to("opt_out", Boxing.boxBoolean(z))), continuation);
    }

    static /* synthetic */ Object disassociateEmail$suspendImpl(ContactApiClient contactApiClient, String str, String str2, boolean z, Continuation continuation) {
        return contactApiClient.performDisassociate(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to("email_address", str2), TuplesKt.to("channel_type", ChannelType.EMAIL), TuplesKt.to("opt_out", Boxing.boxBoolean(z))), continuation);
    }

    static /* synthetic */ Object disassociateSms$suspendImpl(ContactApiClient contactApiClient, String str, String str2, String str3, boolean z, Continuation continuation) {
        return contactApiClient.performDisassociate(str, JsonExtensionsKt.jsonMapOf(TuplesKt.to("channel_type", ChannelType.SMS), TuplesKt.to("msisdn", str2), TuplesKt.to("sender", str3), TuplesKt.to("opt_out", Boxing.boxBoolean(z))), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object performDisassociate(String str, final JsonSerializable jsonSerializable, Continuation continuation) {
        C06271 c06271;
        final JsonSerializable jsonSerializable2;
        if (continuation instanceof C06271) {
            c06271 = (C06271) continuation;
            int i = c06271.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06271.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06271 = new C06271(continuation);
            }
        } else {
            c06271 = new C06271(continuation);
        }
        Object objExecute = c06271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06271.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            final Request request = new Request(this.runtimeConfig.getDeviceUrl().appendEncodedPath("api/contacts/disassociate/" + str).build(), "POST", new RequestAuth.ContactTokenAuth(str), new RequestBody.Json(jsonSerializable), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("Content-Type", "application/json")}), false, 32, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.performDisassociate.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Disassociating contact channel with payload " + jsonSerializable + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = this.session;
            ResponseParser responseParser = new ResponseParser() { // from class: com.urbanairship.contacts.ContactApiClient$$ExternalSyntheticLambda2
                @Override // com.urbanairship.http.ResponseParser
                public final Object parseResponse(int i3, Map map, String str2) {
                    return ContactApiClient.performDisassociate$lambda$12(i3, map, str2);
                }
            };
            c06271.L$0 = jsonSerializable;
            c06271.label = 1;
            objExecute = suspendingRequestSession.execute(request, responseParser, c06271);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonSerializable2 = jsonSerializable;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jsonSerializable2 = (JsonSerializable) c06271.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$performDisassociate$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Disassociating contact channel with payload " + jsonSerializable2 + " result: " + requestResult;
            }
        });
        return objExecute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String performDisassociate$lambda$12(int i, Map map, String str) throws JsonException {
        Intrinsics.checkNotNullParameter(map, "<anonymous parameter 1>");
        if (!UAHttpStatusUtil.inSuccessRange(i)) {
            return null;
        }
        JsonMap jsonMapRequireMap = JsonValue.parseString(str).requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
        JsonValue jsonValue = jsonMapRequireMap.get(DeferredApiClient.KEY_CHANNEL_ID);
        if (jsonValue == null) {
            throw new JsonException("Missing required field: '" + DeferredApiClient.KEY_CHANNEL_ID + '\'');
        }
        Intrinsics.checkNotNull(jsonValue);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            String strOptString = jsonValue.optString();
            if (strOptString != null) {
                return strOptString;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            String strOptString2 = jsonValue.optString();
            if (strOptString2 != null) {
                return strOptString2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jsonValue.getBoolean(false));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            return (String) Long.valueOf(jsonValue.getLong(0L));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
            return (String) ULong.m396boximpl(ULong.m397constructorimpl(jsonValue.getLong(0L)));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            return (String) Double.valueOf(jsonValue.getDouble(0.0d));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            return (String) Float.valueOf(jsonValue.getFloat(0.0f));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
            return (String) Integer.valueOf(jsonValue.getInt(0));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
            return (String) UInt.m371boximpl(UInt.m372constructorimpl(jsonValue.getInt(0)));
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            Object objOptList = jsonValue.optList();
            if (objOptList != null) {
                return (String) objOptList;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            Object objOptMap = jsonValue.optMap();
            if (objOptMap != null) {
                return (String) objOptMap;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
            Object jsonValue2 = jsonValue.getJsonValue();
            if (jsonValue2 != null) {
                return (String) jsonValue2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field '" + DeferredApiClient.KEY_CHANNEL_ID + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object performResend(final JsonSerializable jsonSerializable, Continuation continuation) {
        C06311 c06311;
        if (continuation instanceof C06311) {
            c06311 = (C06311) continuation;
            int i = c06311.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06311.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06311 = new C06311(continuation);
            }
        } else {
            c06311 = new C06311(continuation);
        }
        Object objExecute = c06311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            final Request request = new Request(this.runtimeConfig.getDeviceUrl().appendEncodedPath("api/channels/resend").build(), "POST", RequestAuth.GeneratedAppToken.INSTANCE, new RequestBody.Json(jsonSerializable), MapsKt.mapOf(new Pair[]{TuplesKt.to("Accept", "application/vnd.urbanairship+json; version=3;"), TuplesKt.to("Content-Type", "application/json")}), false, 32, null);
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient.performResend.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Resending opt-in for contact channel with payload " + jsonSerializable + " request: " + request;
                }
            }, 1, (Object) null);
            SuspendingRequestSession suspendingRequestSession = this.session;
            c06311.L$0 = jsonSerializable;
            c06311.label = 1;
            objExecute = suspendingRequestSession.execute(request, c06311);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jsonSerializable = (JsonSerializable) c06311.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        final RequestResult requestResult = (RequestResult) objExecute;
        SuspendingRequestSessionKt.log(requestResult, new Function0() { // from class: com.urbanairship.contacts.ContactApiClient$performResend$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Resending opt-in for contact channel with payload " + jsonSerializable + " result: " + requestResult;
            }
        });
        return objExecute;
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
