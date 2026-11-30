package com.disney.wdpro.family_and_friends_ui.flutter;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ(\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ*\u0010\u000f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ>\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ7\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\u0010\u0018J4\u0010\u0019\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ2\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fJ2\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r\u0012\u0004\u0012\u00020\t0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedFlutterApi;", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "messageChannelSuffix", "", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;Ljava/lang/String;)V", "launchMyParty", "", "tripIdArg", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "launchEditParty", "launchGuestConnectionMethodsInvite", "launchGuestConnectionMethodsInviteById", "guidArg", "guestIdArg", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestId;", "launchResolution", "linkIdArg", "omnibusTripFeatureOverrideArg", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)V", "launchQrScan", "launchQrScanResult", "launchResendInvite", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileEmbedFlutterApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<ProfileEmbedApiPigeonCodec> codec$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.a
        public final Object invoke() {
            return ProfileEmbedFlutterApi.codec_delegate$lambda$0();
        }
    });

    @NotNull
    private final BinaryMessenger binaryMessenger;

    @NotNull
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedFlutterApi$Companion;", "", "<init>", "()V", "codec", "Lio/flutter/plugin/common/MessageCodec;", "getCodec", "()Lio/flutter/plugin/common/MessageCodec;", "codec$delegate", "Lkotlin/Lazy;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) ProfileEmbedFlutterApi.codec$delegate.getValue();
        }

        private Companion() {
        }
    }

    public ProfileEmbedFlutterApi(@NotNull BinaryMessenger binaryMessenger, @NotNull String str) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        Intrinsics.checkNotNullParameter(str, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProfileEmbedApiPigeonCodec codec_delegate$lambda$0() {
        return new ProfileEmbedApiPigeonCodec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchEditParty$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchGuestConnectionMethodsInvite$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchGuestConnectionMethodsInviteById$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchMyParty$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchQrScan$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchQrScanResult$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchResendInvite$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchResolution$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(ProfileEmbedApiPigeonUtils.INSTANCE.createConnectionError(str)))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.Companion;
            function1.invoke(Result.box-impl(Result.constructor-impl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.Companion;
        Object obj2 = list.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new ProfileEmbedPigeonError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    public final void launchEditParty(@NotNull String tripIdArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(tripIdArg, "tripIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchEditParty" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(tripIdArg), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.d
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchEditParty$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchGuestConnectionMethodsInvite(@Nullable String tripIdArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchGuestConnectionMethodsInvite" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(tripIdArg), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.g
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchGuestConnectionMethodsInvite$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchGuestConnectionMethodsInviteById(@Nullable String guidArg, @Nullable ProfileEmbedGuestId guestIdArg, @Nullable String tripIdArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchGuestConnectionMethodsInviteById" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(new Object[]{guidArg, guestIdArg, tripIdArg}), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.c
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchGuestConnectionMethodsInviteById$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchMyParty(@NotNull String tripIdArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(tripIdArg, "tripIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchMyParty" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(tripIdArg), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.h
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchMyParty$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchQrScan(@Nullable String tripIdArg, @Nullable String guidArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchQrScan" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(new String[]{tripIdArg, guidArg}), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.i
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchQrScan$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchQrScanResult(@NotNull String linkIdArg, @Nullable String guidArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(linkIdArg, "linkIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchQrScanResult" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(new String[]{linkIdArg, guidArg}), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.b
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchQrScanResult$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchResendInvite(@NotNull String guidArg, @Nullable String tripIdArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(guidArg, "guidArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchResendInvite" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(new String[]{guidArg, tripIdArg}), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.e
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchResendInvite$lambda$0(callback, str2, obj);
            }
        });
    }

    public final void launchResolution(@NotNull String linkIdArg, @Nullable Boolean omnibusTripFeatureOverrideArg, @NotNull final Function1<? super Result<Unit>, Unit> callback) {
        String str;
        Intrinsics.checkNotNullParameter(linkIdArg, "linkIdArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.messageChannelSuffix.length() > 0) {
            str = "." + this.messageChannelSuffix;
        } else {
            str = "";
        }
        final String str2 = "dev.flutter.pigeon.park_apps_module.ProfileEmbedFlutterApi.launchResolution" + str;
        new BasicMessageChannel(this.binaryMessenger, str2, INSTANCE.getCodec()).send(CollectionsKt.listOf(new Object[]{linkIdArg, omnibusTripFeatureOverrideArg}), new BasicMessageChannel.Reply() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.f
            public final void reply(Object obj) {
                ProfileEmbedFlutterApi.launchResolution$lambda$0(callback, str2, obj);
            }
        });
    }

    public /* synthetic */ ProfileEmbedFlutterApi(BinaryMessenger binaryMessenger, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(binaryMessenger, (i & 2) != 0 ? "" : str);
    }
}
