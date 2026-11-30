package com.disney.dpep_profile;

import com.couchbase.lite.internal.core.C4Constants;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J$\u0010\u0002\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J$\u0010\b\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J$\u0010\n\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J$\u0010\u000b\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J$\u0010\f\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\r\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u000f\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u0010\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\"\u0010\u0011\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_profile/DxProfileHostApi;", C4Constants.LogDomain.DEFAULT, "getAvatarUrl", C4Constants.LogDomain.DEFAULT, "callback", "Lkotlin/Function1;", "Lkotlin/Result;", C4Constants.LogDomain.DEFAULT, "getGuest", "Lcom/disney/dpep_profile/GuestMessage;", "getSwid", "getToken", "getTrustLevel", "isLoggedIn", C4Constants.LogDomain.DEFAULT, "launchIdentityFlow", "launchReauth", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "Companion", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DxProfileHostApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/dpep_profile/DxProfileHostApi$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "setUp", C4Constants.LogDomain.DEFAULT, "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lcom/disney/dpep_profile/DxProfileHostApi;", "messageChannelSuffix", C4Constants.LogDomain.DEFAULT, "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX INFO: renamed from: codec$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<DxProfileApiPigeonCodec> codec = LazyKt.lazy(new Function0() { // from class: com.disney.dpep_profile.a0
            public final Object invoke() {
                return DxProfileHostApi.Companion.codec_delegate$lambda$0();
            }
        });

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DxProfileApiPigeonCodec codec_delegate$lambda$0() {
            return new DxProfileApiPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, DxProfileHostApi dxProfileHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            companion.setUp(binaryMessenger, dxProfileHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.getAvatarUrl(new Function1() { // from class: com.disney.dpep_profile.c0
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$0$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.getGuest(new Function1() { // from class: com.disney.dpep_profile.q
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$1$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((GuestMessage) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.getSwid(new Function1() { // from class: com.disney.dpep_profile.v
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$2$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.getToken(new Function1() { // from class: com.disney.dpep_profile.z
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$3$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.getTrustLevel(new Function1() { // from class: com.disney.dpep_profile.x
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$4$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.isLoggedIn(new Function1() { // from class: com.disney.dpep_profile.b0
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$5$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.launchIdentityFlow(new Function1() { // from class: com.disney.dpep_profile.y
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$6$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$6$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.launchReauth(new Function1() { // from class: com.disney.dpep_profile.w
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$7$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(DxProfileHostApi dxProfileHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            dxProfileHostApi.logout(new Function1() { // from class: com.disney.dpep_profile.u
                public final Object invoke(Object obj2) {
                    return DxProfileHostApi.Companion.setUp$lambda$8$0$0(reply, (Result) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$8$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable th = Result.exceptionOrNull-impl(result.unbox-impl());
            if (th != null) {
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapError(th));
            } else {
                Object obj = result.unbox-impl();
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                reply.reply(DxProfileApiPigeonUtils.INSTANCE.wrapResult((Boolean) obj));
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec.getValue();
        }

        @JvmOverloads
        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable DxProfileHostApi dxProfileHostApi) {
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, dxProfileHostApi, null, 4, null);
        }

        @JvmOverloads
        public final void setUp(@NotNull BinaryMessenger binaryMessenger, @Nullable final DxProfileHostApi api, @NotNull String messageChannelSuffix) {
            String str;
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            if (messageChannelSuffix.length() > 0) {
                str = "." + messageChannelSuffix;
            } else {
                str = C4Constants.LogDomain.DEFAULT;
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.getAvatarUrl" + str, getCodec());
            if (api != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.d0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$0$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.getGuest" + str, getCodec());
            if (api != null) {
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.e0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$1$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.getSwid" + str, getCodec());
            if (api != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.f0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$2$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.getToken" + str, getCodec());
            if (api != null) {
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.g0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$3$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.getTrustLevel" + str, getCodec());
            if (api != null) {
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.h0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$4$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.isLoggedIn" + str, getCodec());
            if (api != null) {
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.i0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$5$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.launchIdentityFlow" + str, getCodec());
            if (api != null) {
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.j0
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$6$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.launchReauth" + str, getCodec());
            if (api != null) {
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.s
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$7$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.dx_profile.DxProfileHostApi.logout" + str, getCodec());
            if (api != null) {
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: com.disney.dpep_profile.t
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        DxProfileHostApi.Companion.setUp$lambda$8$0(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }
    }

    void getAvatarUrl(@NotNull Function1<? super Result<String>, Unit> callback);

    void getGuest(@NotNull Function1<? super Result<GuestMessage>, Unit> callback);

    void getSwid(@NotNull Function1<? super Result<String>, Unit> callback);

    void getToken(@NotNull Function1<? super Result<String>, Unit> callback);

    void getTrustLevel(@NotNull Function1<? super Result<String>, Unit> callback);

    void isLoggedIn(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void launchIdentityFlow(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void launchReauth(@NotNull Function1<? super Result<Boolean>, Unit> callback);

    void logout(@NotNull Function1<? super Result<Boolean>, Unit> callback);
}
