package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import com.google.protobuf.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yc0.a;
import yc0.c;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt;", StringUtils.EMPTY, "<init>", "()V", "animation", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeanimation", "Dsl", "AnimationKt", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayAnimationByIdDirectivePayloadKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayAnimationByIdDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public final class PlayAnimationByIdDirectivePayloadKt {

    @NotNull
    public static final PlayAnimationByIdDirectivePayloadKt INSTANCE = new PlayAnimationByIdDirectivePayloadKt();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnimationKt {

        @NotNull
        public static final AnimationKt INSTANCE = new AnimationKt();

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010'\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R$\u0010\u001c\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R$\u0010 \u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R$\u0010$\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", StringUtils.EMPTY, "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$AnimationType;)V", "clearType", StringUtils.EMPTY, StringUtils.EMPTY, "id", "getId", "()I", "setId", "(I)V", "clearId", "offsetInMilliseconds", "getOffsetInMilliseconds", "setOffsetInMilliseconds", "clearOffsetInMilliseconds", "layer", "getLayer", "setLayer", "clearLayer", "loop", "getLoop", "setLoop", "clearLoop", "afterglowTimeoutMs", "getAfterglowTimeoutMs", "setAfterglowTimeoutMs", "clearAfterglowTimeoutMs", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private final Messages.PlayAnimationByIdDirectivePayload.Animation.Builder _builder;

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @PublishedApi
                public final /* synthetic */ Dsl _create(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            @PublishedApi
            public final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload.Animation _build() throws v2 {
                Messages.PlayAnimationByIdDirectivePayload.Animation animationM1858build = this._builder.m1858build();
                Intrinsics.checkNotNullExpressionValue(animationM1858build, "build(...)");
                return animationM1858build;
            }

            public final void clearAfterglowTimeoutMs() {
                this._builder.clearAfterglowTimeoutMs();
            }

            public final void clearId() {
                this._builder.clearId();
            }

            public final void clearLayer() {
                this._builder.clearLayer();
            }

            public final void clearLoop() {
                this._builder.clearLoop();
            }

            public final void clearOffsetInMilliseconds() {
                this._builder.clearOffsetInMilliseconds();
            }

            public final void clearType() {
                this._builder.clearType();
            }

            @JvmName(name = "getAfterglowTimeoutMs")
            public final int getAfterglowTimeoutMs() {
                return this._builder.getAfterglowTimeoutMs();
            }

            @JvmName(name = "getId")
            public final int getId() {
                return this._builder.getId();
            }

            @JvmName(name = "getLayer")
            public final int getLayer() {
                return this._builder.getLayer();
            }

            @JvmName(name = "getLoop")
            public final int getLoop() {
                return this._builder.getLoop();
            }

            @JvmName(name = "getOffsetInMilliseconds")
            public final int getOffsetInMilliseconds() {
                return this._builder.getOffsetInMilliseconds();
            }

            @JvmName(name = "getType")
            @NotNull
            public final Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType getType() {
                Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType type = this._builder.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return type;
            }

            @JvmName(name = "setAfterglowTimeoutMs")
            public final void setAfterglowTimeoutMs(int i) {
                this._builder.setAfterglowTimeoutMs(i);
            }

            @JvmName(name = "setId")
            public final void setId(int i) {
                this._builder.setId(i);
            }

            @JvmName(name = "setLayer")
            public final void setLayer(int i) {
                this._builder.setLayer(i);
            }

            @JvmName(name = "setLoop")
            public final void setLoop(int i) {
                this._builder.setLoop(i);
            }

            @JvmName(name = "setOffsetInMilliseconds")
            public final void setOffsetInMilliseconds(int i) {
                this._builder.setOffsetInMilliseconds(i);
            }

            @JvmName(name = "setType")
            public final void setType(@NotNull Messages.PlayAnimationByIdDirectivePayload.Animation.AnimationType animationType) {
                Intrinsics.checkNotNullParameter(animationType, "value");
                this._builder.setType(animationType);
            }

            private Dsl(Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builder) {
                this._builder = builder;
            }
        }

        private AnimationKt() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$AnimationSequenceProxy;", "value", StringUtils.EMPTY, "addAnimationSequence", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;)V", "add", "plusAssignAnimationSequence", "plusAssign", StringUtils.EMPTY, "values", "addAllAnimationSequence", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllAnimationSequence", StringUtils.EMPTY, "index", "setAnimationSequence", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;)V", "set", "clearAnimationSequence", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;", "getAnimationSequence", "()Lyc0/a;", "animationSequence", "Companion", "AnimationSequenceProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final Messages.PlayAnimationByIdDirectivePayload.Builder _builder;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$AnimationSequenceProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AnimationSequenceProxy extends c {
            private AnimationSequenceProxy() {
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(Messages.PlayAnimationByIdDirectivePayload.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Messages.PlayAnimationByIdDirectivePayload.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload _build() throws v2 {
            Messages.PlayAnimationByIdDirectivePayload playAnimationByIdDirectivePayloadM1894build = this._builder.m1894build();
            Intrinsics.checkNotNullExpressionValue(playAnimationByIdDirectivePayloadM1894build, "build(...)");
            return playAnimationByIdDirectivePayloadM1894build;
        }

        @JvmName(name = "addAllAnimationSequence")
        public final /* synthetic */ void addAllAnimationSequence(a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllAnimationSequence(iterable);
        }

        @JvmName(name = "addAnimationSequence")
        public final /* synthetic */ void addAnimationSequence(a aVar, Messages.PlayAnimationByIdDirectivePayload.Animation animation) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(animation, "value");
            this._builder.addAnimationSequence(animation);
        }

        @JvmName(name = "clearAnimationSequence")
        public final /* synthetic */ void clearAnimationSequence(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearAnimationSequence();
        }

        public final /* synthetic */ a getAnimationSequence() {
            List<Messages.PlayAnimationByIdDirectivePayload.Animation> animationSequenceList = this._builder.getAnimationSequenceList();
            Intrinsics.checkNotNullExpressionValue(animationSequenceList, "getAnimationSequenceList(...)");
            return new a(animationSequenceList);
        }

        @JvmName(name = "plusAssignAllAnimationSequence")
        public final /* synthetic */ void plusAssignAllAnimationSequence(a<Messages.PlayAnimationByIdDirectivePayload.Animation, AnimationSequenceProxy> aVar, Iterable<Messages.PlayAnimationByIdDirectivePayload.Animation> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllAnimationSequence(aVar, iterable);
        }

        @JvmName(name = "plusAssignAnimationSequence")
        public final /* synthetic */ void plusAssignAnimationSequence(a<Messages.PlayAnimationByIdDirectivePayload.Animation, AnimationSequenceProxy> aVar, Messages.PlayAnimationByIdDirectivePayload.Animation animation) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(animation, "value");
            addAnimationSequence(aVar, animation);
        }

        @JvmName(name = "setAnimationSequence")
        public final /* synthetic */ void setAnimationSequence(a aVar, int i, Messages.PlayAnimationByIdDirectivePayload.Animation animation) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(animation, "value");
            this._builder.setAnimationSequence(i, animation);
        }

        private Dsl(Messages.PlayAnimationByIdDirectivePayload.Builder builder) {
            this._builder = builder;
        }
    }

    private PlayAnimationByIdDirectivePayloadKt() {
    }

    @JvmName(name = "-initializeanimation")
    @NotNull
    /* JADX INFO: renamed from: -initializeanimation, reason: not valid java name */
    public final Messages.PlayAnimationByIdDirectivePayload.Animation m2685initializeanimation(@NotNull Function1<? super AnimationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AnimationKt.Dsl.Companion companion = AnimationKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builderNewBuilder = Messages.PlayAnimationByIdDirectivePayload.Animation.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        AnimationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
