package com.disney.wdpro.hawkeye.headless.agt.proto.disney;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayAnimationByIdDirectivePayloadKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"playAnimationByIdDirectivePayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeplayAnimationByIdDirectivePayload", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayAnimationByIdDirectivePayload$Animation;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayAnimationByIdDirectivePayloadKt$AnimationKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PlayAnimationByIdDirectivePayloadKtKt {
    @JvmName(name = "-initializeplayAnimationByIdDirectivePayload")
    /* JADX INFO: renamed from: -initializeplayAnimationByIdDirectivePayload, reason: not valid java name */
    public static final Messages.PlayAnimationByIdDirectivePayload m2694initializeplayAnimationByIdDirectivePayload(Function1<? super PlayAnimationByIdDirectivePayloadKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        PlayAnimationByIdDirectivePayloadKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Builder builderNewBuilder = Messages.PlayAnimationByIdDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        PlayAnimationByIdDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload copy(Messages.PlayAnimationByIdDirectivePayload playAnimationByIdDirectivePayload, Function1<? super PlayAnimationByIdDirectivePayloadKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(playAnimationByIdDirectivePayload, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        PlayAnimationByIdDirectivePayloadKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Builder builderM1809toBuilder = playAnimationByIdDirectivePayload.m1809toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM1809toBuilder, "this.toBuilder()");
        PlayAnimationByIdDirectivePayloadKt.Dsl dsl_create = companion._create(builderM1809toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.PlayAnimationByIdDirectivePayload.Animation copy(Messages.PlayAnimationByIdDirectivePayload.Animation animation, Function1<? super PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(animation, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.Companion companion = PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl.INSTANCE;
        Messages.PlayAnimationByIdDirectivePayload.Animation.Builder builderM1817toBuilder = animation.m1817toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM1817toBuilder, "this.toBuilder()");
        PlayAnimationByIdDirectivePayloadKt.AnimationKt.Dsl dsl_create = companion._create(builderM1817toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
