package dl;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Ldl/l;", C4Constants.LogDomain.DEFAULT, "Ldl/a;", "bundle", C4Constants.LogDomain.DEFAULT, "a", "(Ldl/a;)V", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: dl.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ldl/l$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Ldl/l;", "api", C4Constants.LogDomain.DEFAULT, "messageChannelSuffix", C4Constants.LogDomain.DEFAULT, "e", "(Lio/flutter/plugin/common/BinaryMessenger;Ldl/l;Ljava/lang/String;)V", "Lio/flutter/plugin/common/MessageCodec;", "b", "Lkotlin/Lazy;", "d", "()Lio/flutter/plugin/common/MessageCodec;", "codec", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private static final Lazy<f> codec = LazyKt.lazy(new Function0() { // from class: dl.j
            public final Object invoke() {
                return l.Companion.c();
            }
        });

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f c() {
            return new f();
        }

        public static /* synthetic */ void f(Companion companion, BinaryMessenger binaryMessenger, l lVar, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            companion.e(binaryMessenger, lVar, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(l lVar, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listB;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.vista_theme_engine.bridge.ComponentThemeBundle");
            try {
                lVar.a((ComponentThemeBundle) obj2);
                listB = CollectionsKt.listOf((Object) null);
            } catch (Throwable th) {
                listB = g.a.b(th);
            }
            reply.reply(listB);
        }

        @NotNull
        public final MessageCodec<Object> d() {
            return (MessageCodec) codec.getValue();
        }

        @JvmOverloads
        public final void e(@NotNull BinaryMessenger binaryMessenger, @Nullable final l api, @NotNull String messageChannelSuffix) {
            String str;
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            Intrinsics.checkNotNullParameter(messageChannelSuffix, "messageChannelSuffix");
            if (messageChannelSuffix.length() > 0) {
                str = "." + messageChannelSuffix;
            } else {
                str = C4Constants.LogDomain.DEFAULT;
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.chassis_native_theme_bridge.ThemeHostApi.onComponentThemesUpdated" + str, d());
            if (api != null) {
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: dl.k
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        l.Companion.g(api, obj, reply);
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler((BasicMessageChannel.MessageHandler) null);
            }
        }
    }

    void a(@NotNull ComponentThemeBundle bundle);
}
