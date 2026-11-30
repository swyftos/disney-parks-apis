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
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"playCustomAnimationDirectivePayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PlayCustomAnimationDirectivePayload;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializeplayCustomAnimationDirectivePayload", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayCustomAnimationDirectivePayloadKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayCustomAnimationDirectivePayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/PlayCustomAnimationDirectivePayloadKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class PlayCustomAnimationDirectivePayloadKtKt {
    @JvmName(name = "-initializeplayCustomAnimationDirectivePayload")
    @NotNull
    /* JADX INFO: renamed from: -initializeplayCustomAnimationDirectivePayload, reason: not valid java name */
    public static final Messages.PlayCustomAnimationDirectivePayload m2687initializeplayCustomAnimationDirectivePayload(@NotNull Function1<? super PlayCustomAnimationDirectivePayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        PlayCustomAnimationDirectivePayloadKt.Dsl.Companion companion = PlayCustomAnimationDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayCustomAnimationDirectivePayload.Builder builderNewBuilder = Messages.PlayCustomAnimationDirectivePayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        PlayCustomAnimationDirectivePayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.PlayCustomAnimationDirectivePayload copy(Messages.PlayCustomAnimationDirectivePayload playCustomAnimationDirectivePayload, Function1<? super PlayCustomAnimationDirectivePayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(playCustomAnimationDirectivePayload, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        PlayCustomAnimationDirectivePayloadKt.Dsl.Companion companion = PlayCustomAnimationDirectivePayloadKt.Dsl.INSTANCE;
        Messages.PlayCustomAnimationDirectivePayload.Builder builderM1932toBuilder = playCustomAnimationDirectivePayload.m1932toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM1932toBuilder, "toBuilder(...)");
        PlayCustomAnimationDirectivePayloadKt.Dsl dsl_create = companion._create(builderM1932toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
