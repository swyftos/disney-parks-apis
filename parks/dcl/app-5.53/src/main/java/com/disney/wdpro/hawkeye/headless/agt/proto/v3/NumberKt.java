package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NumberKt {
    public static final NumberKt INSTANCE = new NumberKt();

    /* JADX INFO: compiled from: NumberKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;)V", "value", "", "doubleVal", "getDoubleVal", "()D", "setDoubleVal", "(D)V", "", "intVal", "getIntVal", "()J", "setIntVal", "(J)V", "typeCase", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$TypeCase;", "getTypeCase", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$TypeCase;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "clearDoubleVal", "", "clearIntVal", "clearType", "hasDoubleVal", "", "hasIntVal", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final NumberOuterClass.Number.Builder _builder;

        public /* synthetic */ Dsl(NumberOuterClass.Number.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(NumberOuterClass.Number.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: NumberKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(NumberOuterClass.Number.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ NumberOuterClass.Number _build() throws UninitializedMessageException {
            NumberOuterClass.Number numberM9146build = this._builder.m9146build();
            Intrinsics.checkNotNullExpressionValue(numberM9146build, "_builder.build()");
            return numberM9146build;
        }

        @JvmName(name = "getIntVal")
        public final long getIntVal() {
            return this._builder.getIntVal();
        }

        @JvmName(name = "setIntVal")
        public final void setIntVal(long j) {
            this._builder.setIntVal(j);
        }

        public final void clearIntVal() {
            this._builder.clearIntVal();
        }

        public final boolean hasIntVal() {
            return this._builder.hasIntVal();
        }

        @JvmName(name = "getDoubleVal")
        public final double getDoubleVal() {
            return this._builder.getDoubleVal();
        }

        @JvmName(name = "setDoubleVal")
        public final void setDoubleVal(double d) {
            this._builder.setDoubleVal(d);
        }

        public final void clearDoubleVal() {
            this._builder.clearDoubleVal();
        }

        public final boolean hasDoubleVal() {
            return this._builder.hasDoubleVal();
        }

        @JvmName(name = "getTypeCase")
        public final NumberOuterClass.Number.TypeCase getTypeCase() {
            NumberOuterClass.Number.TypeCase typeCase = this._builder.getTypeCase();
            Intrinsics.checkNotNullExpressionValue(typeCase, "_builder.getTypeCase()");
            return typeCase;
        }

        public final void clearType() {
            this._builder.clearType();
        }
    }

    private NumberKt() {
    }
}
