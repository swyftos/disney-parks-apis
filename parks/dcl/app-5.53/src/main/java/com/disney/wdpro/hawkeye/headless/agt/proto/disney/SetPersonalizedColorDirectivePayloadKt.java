package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetPersonalizedColorDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SetPersonalizedColorDirectivePayloadKt {
    public static final SetPersonalizedColorDirectivePayloadKt INSTANCE = new SetPersonalizedColorDirectivePayloadKt();

    /* JADX INFO: compiled from: SetPersonalizedColorDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010$\u001a\u00020%H\u0001J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020'J\u0006\u0010)\u001a\u00020'J\u0006\u0010*\u001a\u00020'J\u0006\u0010+\u001a\u00020'J\u0006\u0010,\u001a\u00020'J\u0006\u0010-\u001a\u00020'J\u0006\u0010.\u001a\u00020'J\u0006\u0010/\u001a\u00020'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR$\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR$\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR$\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000b¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;)V", "value", "", "blue0", "getBlue0", "()I", "setBlue0", "(I)V", "blue1", "getBlue1", "setBlue1", "blue2", "getBlue2", "setBlue2", "green0", "getGreen0", "setGreen0", "green1", "getGreen1", "setGreen1", "green2", "getGreen2", "setGreen2", "red0", "getRed0", "setRed0", "red1", "getRed1", "setRed1", "red2", "getRed2", "setRed2", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload;", "clearBlue0", "", "clearBlue1", "clearBlue2", "clearGreen0", "clearGreen1", "clearGreen2", "clearRed0", "clearRed1", "clearRed2", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.SetPersonalizedColorDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.SetPersonalizedColorDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.SetPersonalizedColorDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: SetPersonalizedColorDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/SetPersonalizedColorDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$SetPersonalizedColorDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.SetPersonalizedColorDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.SetPersonalizedColorDirectivePayload _build() throws UninitializedMessageException {
            Messages.SetPersonalizedColorDirectivePayload setPersonalizedColorDirectivePayloadM2524build = this._builder.m2524build();
            Intrinsics.checkNotNullExpressionValue(setPersonalizedColorDirectivePayloadM2524build, "_builder.build()");
            return setPersonalizedColorDirectivePayloadM2524build;
        }

        @JvmName(name = "getRed0")
        public final int getRed0() {
            return this._builder.getRed0();
        }

        @JvmName(name = "setRed0")
        public final void setRed0(int i) {
            this._builder.setRed0(i);
        }

        public final void clearRed0() {
            this._builder.clearRed0();
        }

        @JvmName(name = "getGreen0")
        public final int getGreen0() {
            return this._builder.getGreen0();
        }

        @JvmName(name = "setGreen0")
        public final void setGreen0(int i) {
            this._builder.setGreen0(i);
        }

        public final void clearGreen0() {
            this._builder.clearGreen0();
        }

        @JvmName(name = "getBlue0")
        public final int getBlue0() {
            return this._builder.getBlue0();
        }

        @JvmName(name = "setBlue0")
        public final void setBlue0(int i) {
            this._builder.setBlue0(i);
        }

        public final void clearBlue0() {
            this._builder.clearBlue0();
        }

        @JvmName(name = "getRed1")
        public final int getRed1() {
            return this._builder.getRed1();
        }

        @JvmName(name = "setRed1")
        public final void setRed1(int i) {
            this._builder.setRed1(i);
        }

        public final void clearRed1() {
            this._builder.clearRed1();
        }

        @JvmName(name = "getGreen1")
        public final int getGreen1() {
            return this._builder.getGreen1();
        }

        @JvmName(name = "setGreen1")
        public final void setGreen1(int i) {
            this._builder.setGreen1(i);
        }

        public final void clearGreen1() {
            this._builder.clearGreen1();
        }

        @JvmName(name = "getBlue1")
        public final int getBlue1() {
            return this._builder.getBlue1();
        }

        @JvmName(name = "setBlue1")
        public final void setBlue1(int i) {
            this._builder.setBlue1(i);
        }

        public final void clearBlue1() {
            this._builder.clearBlue1();
        }

        @JvmName(name = "getRed2")
        public final int getRed2() {
            return this._builder.getRed2();
        }

        @JvmName(name = "setRed2")
        public final void setRed2(int i) {
            this._builder.setRed2(i);
        }

        public final void clearRed2() {
            this._builder.clearRed2();
        }

        @JvmName(name = "getGreen2")
        public final int getGreen2() {
            return this._builder.getGreen2();
        }

        @JvmName(name = "setGreen2")
        public final void setGreen2(int i) {
            this._builder.setGreen2(i);
        }

        public final void clearGreen2() {
            this._builder.clearGreen2();
        }

        @JvmName(name = "getBlue2")
        public final int getBlue2() {
            return this._builder.getBlue2();
        }

        @JvmName(name = "setBlue2")
        public final void setBlue2(int i) {
            this._builder.setBlue2(i);
        }

        public final void clearBlue2() {
            this._builder.clearBlue2();
        }
    }

    private SetPersonalizedColorDirectivePayloadKt() {
    }
}
