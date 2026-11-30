package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"playAnimationByIdDirectivePayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeplayAnimationByIdDirectivePayload", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayAnimationByIdDirectivePayloadKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayAnimationByIdDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
public final class PlayAnimationByIdDirectivePayloadKtKt {
    @JvmName(name = "-initializeplayAnimationByIdDirectivePayload")
    @NotNull
    /* JADX INFO: renamed from: -initializeplayAnimationByIdDirectivePayload, reason: not valid java name */
    public static final Messages.PlayAnimationByIdDirectivePayload m2686initializeplayAnimationByIdDirectivePayload(@NotNull Function1<? super PlayAnimationByIdDirectivePayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        PlayAnimationByIdDirectivePayloadKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Builder builderNewBuilder = Messages.PlayAnimationByIdDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        PlayAnimationByIdDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload copy(Messages.PlayAnimationByIdDirectivePayload playAnimationByIdDirectivePayload, Function1<? super PlayAnimationByIdDirectivePayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(playAnimationByIdDirectivePayload, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        PlayAnimationByIdDirectivePayloadKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Builder builderM1848toBuilder = playAnimationByIdDirectivePayload.m1848toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM1848toBuilder, "toBuilder(...)");
        PlayAnimationByIdDirectivePayloadKt.Dsl dsl_create = companion._create(builderM1848toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload.Animation copy(Messages.PlayAnimationByIdDirectivePayload.Animation animation, Function1<? super PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(animation, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builderM1854toBuilder = animation.m1854toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM1854toBuilder, "toBuilder(...)");
        PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl dsl_create = companion._create(builderM1854toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
