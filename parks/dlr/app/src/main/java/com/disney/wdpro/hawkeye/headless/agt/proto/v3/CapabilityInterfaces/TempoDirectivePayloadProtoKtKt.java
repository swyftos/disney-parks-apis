package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"tempoDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializetempoDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTempoDirectivePayloadProtoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempoDirectivePayloadProtoKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class TempoDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializetempoDirectivePayloadProto")
    @NotNull
    /* JADX INFO: renamed from: -initializetempoDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetMusicData.TempoDirectivePayloadProto m8634initializetempoDirectivePayloadProto(@NotNull Function1<? super TempoDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        TempoDirectivePayloadProtoKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetMusicData.TempoDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        TempoDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto copy(AlexaGadgetMusicData.TempoDirectivePayloadProto tempoDirectivePayloadProto, Function1<? super TempoDirectivePayloadProtoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(tempoDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        TempoDirectivePayloadProtoKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builderM7325toBuilder = tempoDirectivePayloadProto.m7325toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7325toBuilder, "toBuilder(...)");
        TempoDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderM7325toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData copy(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoData, Function1<? super TempoDirectivePayloadProtoKt.TempoDataKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(tempoData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        TempoDirectivePayloadProtoKt.TempoDataKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.TempoDataKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builderM7367toBuilder = tempoData.m7367toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM7367toBuilder, "toBuilder(...)");
        TempoDirectivePayloadProtoKt.TempoDataKt.Dsl dsl_create = companion._create(builderM7367toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
