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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SetPersonalizedColorDirectivePayloadKt {

    @NotNull
    public static final SetPersonalizedColorDirectivePayloadKt INSTANCE = new SetPersonalizedColorDirectivePayloadKt();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\"\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0010J\u0006\u00100\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR$\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR$\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR$\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR$\u0010)\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u000eR$\u0010-\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000e¨\u00062"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload;", "value", StringUtils.EMPTY, "red0", "getRed0", "()I", "setRed0", "(I)V", "clearRed0", StringUtils.EMPTY, "green0", "getGreen0", "setGreen0", "clearGreen0", "blue0", "getBlue0", "setBlue0", "clearBlue0", "red1", "getRed1", "setRed1", "clearRed1", "green1", "getGreen1", "setGreen1", "clearGreen1", "blue1", "getBlue1", "setBlue1", "clearBlue1", "red2", "getRed2", "setRed2", "clearRed2", "green2", "getGreen2", "setGreen2", "clearGreen2", "blue2", "getBlue2", "setBlue2", "clearBlue2", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.SetPersonalizedColorDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.SetPersonalizedColorDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.SetPersonalizedColorDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.SetPersonalizedColorDirectivePayload _build() throws v2 {
            Messages.SetPersonalizedColorDirectivePayload setPersonalizedColorDirectivePayloadM2524build = this._builder.m2524build();
            Intrinsics.checkNotNullExpressionValue(setPersonalizedColorDirectivePayloadM2524build, "build(...)");
            return setPersonalizedColorDirectivePayloadM2524build;
        }

        public final void clearBlue0() {
            this._builder.clearBlue0();
        }

        public final void clearBlue1() {
            this._builder.clearBlue1();
        }

        public final void clearBlue2() {
            this._builder.clearBlue2();
        }

        public final void clearGreen0() {
            this._builder.clearGreen0();
        }

        public final void clearGreen1() {
            this._builder.clearGreen1();
        }

        public final void clearGreen2() {
            this._builder.clearGreen2();
        }

        public final void clearRed0() {
            this._builder.clearRed0();
        }

        public final void clearRed1() {
            this._builder.clearRed1();
        }

        public final void clearRed2() {
            this._builder.clearRed2();
        }

        @JvmName(name = "getBlue0")
        public final int getBlue0() {
            return this._builder.getBlue0();
        }

        @JvmName(name = "getBlue1")
        public final int getBlue1() {
            return this._builder.getBlue1();
        }

        @JvmName(name = "getBlue2")
        public final int getBlue2() {
            return this._builder.getBlue2();
        }

        @JvmName(name = "getGreen0")
        public final int getGreen0() {
            return this._builder.getGreen0();
        }

        @JvmName(name = "getGreen1")
        public final int getGreen1() {
            return this._builder.getGreen1();
        }

        @JvmName(name = "getGreen2")
        public final int getGreen2() {
            return this._builder.getGreen2();
        }

        @JvmName(name = "getRed0")
        public final int getRed0() {
            return this._builder.getRed0();
        }

        @JvmName(name = "getRed1")
        public final int getRed1() {
            return this._builder.getRed1();
        }

        @JvmName(name = "getRed2")
        public final int getRed2() {
            return this._builder.getRed2();
        }

        @JvmName(name = "setBlue0")
        public final void setBlue0(int i) {
            this._builder.setBlue0(i);
        }

        @JvmName(name = "setBlue1")
        public final void setBlue1(int i) {
            this._builder.setBlue1(i);
        }

        @JvmName(name = "setBlue2")
        public final void setBlue2(int i) {
            this._builder.setBlue2(i);
        }

        @JvmName(name = "setGreen0")
        public final void setGreen0(int i) {
            this._builder.setGreen0(i);
        }

        @JvmName(name = "setGreen1")
        public final void setGreen1(int i) {
            this._builder.setGreen1(i);
        }

        @JvmName(name = "setGreen2")
        public final void setGreen2(int i) {
            this._builder.setGreen2(i);
        }

        @JvmName(name = "setRed0")
        public final void setRed0(int i) {
            this._builder.setRed0(i);
        }

        @JvmName(name = "setRed1")
        public final void setRed1(int i) {
            this._builder.setRed1(i);
        }

        @JvmName(name = "setRed2")
        public final void setRed2(int i) {
            this._builder.setRed2(i);
        }

        private Dsl(Messages.SetPersonalizedColorDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private SetPersonalizedColorDirectivePayloadKt() {
    }
}
