package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\b\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\n\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u000b\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/dpep_profile/DpepProfileHostApi;", C4Constants.LogDomain.DEFAULT, "getProfile", C4Constants.LogDomain.DEFAULT, "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/disney/dpep_profile/ProfileMessage;", BridgeResult.LOGIN, C4Constants.LogDomain.DEFAULT, WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "isAuthenticated", "Companion", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DpepProfileHostApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/dpep_profile/DpepProfileHostApi$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", C4Constants.LogDomain.DEFAULT, "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lcom/disney/dpep_profile/DpepProfileHostApi;", "messageChannelSuffix", C4Constants.LogDomain.DEFAULT, "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: codec$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<DpepProfileApiPigeonCodec> codec = LazyKt.lazy(new Function0() { // from class: com.disney.dpep_profile.e
            public final Object invoke() {
                return DpepProfileHostApi.Companion.codec_delegate$lambda$0();
            }
        });

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DpepProfileApiPigeonCodec codec_delegate$lambda$0() {
            return new DpepProfileApiPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, DpepProfileHostApi dpepProfileHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            companion.setUp(binaryMessenger, dpepProfileHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(DpepProfileHostApi dpepProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dpepProfileHostApi.getProfile(new Function1() { // from class: com.disney.dpep_profile.m
                public final Object invoke(Object obj2) {
                    return DpepProfileHostApi.Companion.setUp$lambda$0$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapResult((ProfileMessage) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(DpepProfileHostApi dpepProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dpepProfileHostApi.login(new Function1() { // from class: com.disney.dpep_profile.k
                public final Object invoke(Object obj2) {
                    return DpepProfileHostApi.Companion.setUp$lambda$1$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(DpepProfileHostApi dpepProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dpepProfileHostApi.logout(new Function1() { // from class: com.disney.dpep_profile.j
                public final Object invoke(Object obj2) {
                    return DpepProfileHostApi.Companion.setUp$lambda$2$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(DpepProfileHostApi dpepProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dpepProfileHostApi.isAuthenticated(new Function1() { // from class: com.disney.dpep_profile.l
                public final Object invoke(Object obj2) {
                    return DpepProfileHostApi.Companion.setUp$lambda$3$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DpepProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        @JvmOverloads
        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable DpepProfileHostApi dpepProfileHostApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, dpepProfileHostApi, null, 4, null);
        }

        @JvmOverloads
        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final DpepProfileHostApi api, @NotNull String messageChannelSuffix) {
            String str;
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            if (messageChannelSuffix.length() > 0) {
                str = "." + messageChannelSuffix;
            } else {
                str = C4Constants.LogDomain.DEFAULT;
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dpep_profile.DpepProfileHostApi.getProfile" + str, getCodec());
            if (api != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.f
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DpepProfileHostApi.Companion.setUp$lambda$0$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dpep_profile.DpepProfileHostApi.login" + str, getCodec());
            if (api != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.g
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DpepProfileHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dpep_profile.DpepProfileHostApi.logout" + str, getCodec());
            if (api != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.h
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DpepProfileHostApi.Companion.setUp$lambda$2$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dpep_profile.DpepProfileHostApi.isAuthenticated" + str, getCodec());
            if (api != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.i
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DpepProfileHostApi.Companion.setUp$lambda$3$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }
    }

    void getProfile(@NotNull Function1<? super Result<ProfileMessage>, Unit> callback);

    void isAuthenticated(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void login(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void logout(@NotNull Function1<? super Result<Boolean>, Unit> callback);
}
