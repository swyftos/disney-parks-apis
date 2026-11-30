package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NumberKt {

    @NotNull
    public static final NumberKt INSTANCE = new NumberKt();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "value", StringUtils.EMPTY, "intVal", "getIntVal", "()J", "setIntVal", "(J)V", "clearIntVal", StringUtils.EMPTY, "hasIntVal", StringUtils.EMPTY, StringUtils.EMPTY, "doubleVal", "getDoubleVal", "()D", "setDoubleVal", "(D)V", "clearDoubleVal", "hasDoubleVal", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$TypeCase;", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final NumberOuterClass.Number.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(NumberOuterClass.Number.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(NumberOuterClass.Number.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ NumberOuterClass.Number _build() throws v2 {
            NumberOuterClass.Number numberM8827build = this._builder.m8827build();
            Intrinsics.checkNotNullExpressionValue(numberM8827build, "build(...)");
            return numberM8827build;
        }

        public final void clearDoubleVal() {
            this._builder.clearDoubleVal();
        }

        public final void clearIntVal() {
            this._builder.clearIntVal();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getDoubleVal")
        public final double getDoubleVal() {
            return this._builder.getDoubleVal();
        }

        @JvmName(name = "getIntVal")
        public final long getIntVal() {
            return this._builder.getIntVal();
        }

        @JvmName(name = "getTypeCase")
        @NotNull
        public final NumberOuterClass.Number.TypeCase getTypeCase() {
            NumberOuterClass.Number.TypeCase typeCase = this._builder.getTypeCase();
            Intrinsics.checkNotNullExpressionValue(typeCase, "getTypeCase(...)");
            return typeCase;
        }

        public final boolean hasDoubleVal() {
            return this._builder.hasDoubleVal();
        }

        public final boolean hasIntVal() {
            return this._builder.hasIntVal();
        }

        @JvmName(name = "setDoubleVal")
        public final void setDoubleVal(double d) {
            this._builder.setDoubleVal(d);
        }

        @JvmName(name = "setIntVal")
        public final void setIntVal(long j) {
            this._builder.setIntVal(j);
        }

        private Dsl(NumberOuterClass.Number.Builder builder) {
            this._builder = builder;
        }
    }

    private NumberKt() {
    }
}
