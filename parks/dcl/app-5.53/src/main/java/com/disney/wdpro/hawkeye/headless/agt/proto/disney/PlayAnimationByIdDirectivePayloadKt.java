package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0002\b\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt;", "", "()V", "animation", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeanimation", "AnimationKt", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PlayAnimationByIdDirectivePayloadKt {
    public static final PlayAnimationByIdDirectivePayloadKt INSTANCE = new PlayAnimationByIdDirectivePayloadKt();

    /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0001J%\u0010\r\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0010J+\u0010\u0011\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0007¢\u0006\u0002\b\u0014J\u001d\u0010\u0015\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u0016J&\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b\u0018J,\u0010\u0017\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0087\n¢\u0006\u0002\b\u0019J.\u0010\u001a\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;)V", "animationSequence", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$AnimationSequenceProxy;", "getAnimationSequence", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload;", "add", "", "value", "addAnimationSequence", "addAll", "values", "", "addAllAnimationSequence", "clear", "clearAnimationSequence", "plusAssign", "plusAssignAnimationSequence", "plusAssignAllAnimationSequence", "set", "index", "", "setAnimationSequence", "AnimationSequenceProxy", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Messages.PlayAnimationByIdDirectivePayload.Builder _builder;

        public /* synthetic */ Dsl(Messages.PlayAnimationByIdDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(Messages.PlayAnimationByIdDirectivePayload.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.PlayAnimationByIdDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload _build() throws UninitializedMessageException {
            Messages.PlayAnimationByIdDirectivePayload playAnimationByIdDirectivePayloadM1859build = this._builder.m1859build();
            Intrinsics.checkNotNullExpressionValue(playAnimationByIdDirectivePayloadM1859build, "_builder.build()");
            return playAnimationByIdDirectivePayloadM1859build;
        }

        /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$AnimationSequenceProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AnimationSequenceProxy extends DslProxy {
            private AnimationSequenceProxy() {
            }
        }

        public final /* synthetic */ DslList getAnimationSequence() {
            List<Messages.PlayAnimationByIdDirectivePayload.Animation> animationSequenceList = this._builder.getAnimationSequenceList();
            Intrinsics.checkNotNullExpressionValue(animationSequenceList, "_builder.getAnimationSequenceList()");
            return new DslList(animationSequenceList);
        }

        @JvmName(name = "addAnimationSequence")
        public final /* synthetic */ void addAnimationSequence(DslList dslList, Messages.PlayAnimationByIdDirectivePayload.Animation value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addAnimationSequence(value);
        }

        @JvmName(name = "plusAssignAnimationSequence")
        public final /* synthetic */ void plusAssignAnimationSequence(DslList<Messages.PlayAnimationByIdDirectivePayload.Animation, AnimationSequenceProxy> dslList, Messages.PlayAnimationByIdDirectivePayload.Animation value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addAnimationSequence(dslList, value);
        }

        @JvmName(name = "addAllAnimationSequence")
        public final /* synthetic */ void addAllAnimationSequence(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllAnimationSequence(values);
        }

        @JvmName(name = "plusAssignAllAnimationSequence")
        public final /* synthetic */ void plusAssignAllAnimationSequence(DslList<Messages.PlayAnimationByIdDirectivePayload.Animation, AnimationSequenceProxy> dslList, Iterable<Messages.PlayAnimationByIdDirectivePayload.Animation> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllAnimationSequence(dslList, values);
        }

        @JvmName(name = "setAnimationSequence")
        public final /* synthetic */ void setAnimationSequence(DslList dslList, int i, Messages.PlayAnimationByIdDirectivePayload.Animation value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAnimationSequence(i, value);
        }

        @JvmName(name = "clearAnimationSequence")
        public final /* synthetic */ void clearAnimationSequence(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearAnimationSequence();
        }
    }

    private PlayAnimationByIdDirectivePayloadKt() {
    }

    /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AnimationKt {
        public static final AnimationKt INSTANCE = new AnimationKt();

        /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0001J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u0006\u0010&\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;)V", "value", "", "afterglowTimeoutMs", "getAfterglowTimeoutMs", "()I", "setAfterglowTimeoutMs", "(I)V", "id", "getId", "setId", "layer", "getLayer", "setLayer", "loop", "getLoop", "setLoop", "offsetInMilliseconds", "getOffsetInMilliseconds", "setOffsetInMilliseconds", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "clearAfterglowTimeoutMs", "", "clearId", "clearLayer", "clearLoop", "clearOffsetInMilliseconds", "clearType", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Messages.PlayAnimationByIdDirectivePayload.Animation.Builder _builder;

            public /* synthetic */ Dsl(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            private Dsl(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder) {
                this._builder = builder;
            }

            /* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            @PublishedApi
            public final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload.Animation _build() throws UninitializedMessageException {
                Messages.PlayAnimationByIdDirectivePayload.Animation animationM1823build = this._builder.m1823build();
                Intrinsics.checkNotNullExpressionValue(animationM1823build, "_builder.build()");
                return animationM1823build;
            }

            @JvmName(name = "getType")
            public final Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType getType() {
                Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType type = this._builder.getType();
                Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
                return type;
            }

            @JvmName(name = "setType")
            public final void setType(Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this._builder.setType(value);
            }

            public final void clearType() {
                this._builder.clearType();
            }

            @JvmName(name = "getId")
            public final int getId() {
                return this._builder.getId();
            }

            @JvmName(name = "setId")
            public final void setId(int i) {
                this._builder.setId(i);
            }

            public final void clearId() {
                this._builder.clearId();
            }

            @JvmName(name = "getOffsetInMilliseconds")
            public final int getOffsetInMilliseconds() {
                return this._builder.getOffsetInMilliseconds();
            }

            @JvmName(name = "setOffsetInMilliseconds")
            public final void setOffsetInMilliseconds(int i) {
                this._builder.setOffsetInMilliseconds(i);
            }

            public final void clearOffsetInMilliseconds() {
                this._builder.clearOffsetInMilliseconds();
            }

            @JvmName(name = "getLayer")
            public final int getLayer() {
                return this._builder.getLayer();
            }

            @JvmName(name = "setLayer")
            public final void setLayer(int i) {
                this._builder.setLayer(i);
            }

            public final void clearLayer() {
                this._builder.clearLayer();
            }

            @JvmName(name = "getLoop")
            public final int getLoop() {
                return this._builder.getLoop();
            }

            @JvmName(name = "setLoop")
            public final void setLoop(int i) {
                this._builder.setLoop(i);
            }

            public final void clearLoop() {
                this._builder.clearLoop();
            }

            @JvmName(name = "getAfterglowTimeoutMs")
            public final int getAfterglowTimeoutMs() {
                return this._builder.getAfterglowTimeoutMs();
            }

            @JvmName(name = "setAfterglowTimeoutMs")
            public final void setAfterglowTimeoutMs(int i) {
                this._builder.setAfterglowTimeoutMs(i);
            }

            public final void clearAfterglowTimeoutMs() {
                this._builder.clearAfterglowTimeoutMs();
            }
        }

        private AnimationKt() {
        }
    }

    @JvmName(name = "-initializeanimation")
    /* JADX INFO: renamed from: -initializeanimation, reason: not valid java name */
    public final Messages.PlayAnimationByIdDirectivePayload.Animation m2693initializeanimation(Function1<? super AnimationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AnimationKt.Dsl.Companion companion = AnimationKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builderNewBuilder = Messages.PlayAnimationByIdDirectivePayload.Animation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        AnimationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
