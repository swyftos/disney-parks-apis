package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.badging.u;
import h80.p;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/dpep_badge_counter/DpepBadgeCounterPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "handler", "Lcom/disney/dpep_badge_counter/BadgeCountEventStreamHandler;", "onAttachedToEngine", C4Constants.LogDomain.DEFAULT, "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "binding", "Companion", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepBadgeCounterPlugin implements FlutterPlugin {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "DpepBadgeCounterPlugin";

    @Nullable
    private BadgeCountEventStreamHandler handler;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/dpep_badge_counter/DpepBadgeCounterPlugin$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "registerBadgeStream", C4Constants.LogDomain.DEFAULT, "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "provider", "Lcom/disney/dpep_badge_counter/BadgeCountProviding;", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerBadgeStream(@NotNull BinaryMessenger messenger, @NotNull BadgeCountProviding provider) {
            Intrinsics.checkNotNullParameter(messenger, "messenger");
            Intrinsics.checkNotNullParameter(provider, "provider");
            StreamBadgeCountsStreamHandler.Companion.register$default(StreamBadgeCountsStreamHandler.INSTANCE, messenger, new BadgeCountEventStreamHandler(provider), null, 4, null);
        }

        private Companion() {
        }
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        p applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        try {
            p pVar = applicationContext instanceof p ? applicationContext : null;
            if (pVar == null) {
                throw new IllegalStateException("Application context must implement SupportComponentProvider");
            }
            u uVarB = pVar.w().b();
            Intrinsics.checkNotNull(uVarB);
            this.handler = new BadgeCountEventStreamHandler(new BadgeCounterViewModelAdapter(uVarB));
            StreamBadgeCountsStreamHandler.Companion companion = StreamBadgeCountsStreamHandler.INSTANCE;
            BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
            Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
            BadgeCountEventStreamHandler badgeCountEventStreamHandler = this.handler;
            Intrinsics.checkNotNull(badgeCountEventStreamHandler);
            StreamBadgeCountsStreamHandler.Companion.register$default(companion, binaryMessenger, badgeCountEventStreamHandler, null, 4, null);
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to attach DpepBadgeCounterPlugin: ");
            sb.append(message);
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.handler = null;
    }
}
