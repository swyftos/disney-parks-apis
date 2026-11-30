package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SessionLifecycleActionDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SessionLifecycleActionDirectivePayloadKt {

    @NotNull
    public static final SessionLifecycleActionDirectivePayloadKt INSTANCE = new SessionLifecycleActionDirectivePayloadKt();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SessionLifecycleActionDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionType;", "sessionType", "getSessionType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionType;", "setSessionType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionType;)V", "clearSessionType", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionAction;", "action", "getAction", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionAction;", "setAction", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$SessionAction;)V", "clearAction", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.SessionLifecycleActionDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SessionLifecycleActionDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SessionLifecycleActionDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SessionLifecycleActionDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.SessionLifecycleActionDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.SessionLifecycleActionDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.SessionLifecycleActionDirectivePayload _build() throws v2 {
            Messages.SessionLifecycleActionDirectivePayload sessionLifecycleActionDirectivePayloadM2062build = this._builder.m2062build();
            Intrinsics.checkNotNullExpressionValue(sessionLifecycleActionDirectivePayloadM2062build, "build(...)");
            return sessionLifecycleActionDirectivePayloadM2062build;
        }

        public final void clearAction() {
            this._builder.clearAction();
        }

        public final void clearSessionType() {
            this._builder.clearSessionType();
        }

        @JvmName(name = "getAction")
        @NotNull
        public final Messages.SessionLifecycleActionDirectivePayload.SessionAction getAction() {
            Messages.SessionLifecycleActionDirectivePayload.SessionAction action = this._builder.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            return action;
        }

        @JvmName(name = "getSessionType")
        @NotNull
        public final Messages.SessionLifecycleActionDirectivePayload.SessionType getSessionType() {
            Messages.SessionLifecycleActionDirectivePayload.SessionType sessionType = this._builder.getSessionType();
            Intrinsics.checkNotNullExpressionValue(sessionType, "getSessionType(...)");
            return sessionType;
        }

        @JvmName(name = "setAction")
        public final void setAction(@NotNull Messages.SessionLifecycleActionDirectivePayload.SessionAction sessionAction) {
            Intrinsics.checkNotNullParameter(sessionAction, "value");
            this._builder.setAction(sessionAction);
        }

        @JvmName(name = "setSessionType")
        public final void setSessionType(@NotNull Messages.SessionLifecycleActionDirectivePayload.SessionType sessionType) {
            Intrinsics.checkNotNullParameter(sessionType, "value");
            this._builder.setSessionType(sessionType);
        }

        private Dsl(Messages.SessionLifecycleActionDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private SessionLifecycleActionDirectivePayloadKt() {
    }
}
