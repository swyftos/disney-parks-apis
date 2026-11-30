package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: compiled from: TempoDirectivePayloadProtoKt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"tempoDirectivePayloadProto", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto;", BlockContactsIQ.ELEMENT, "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializetempoDirectivePayloadProto", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaGadgetMusicData$TempoDirectivePayloadProto$TempoData;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/TempoDirectivePayloadProtoKt$TempoDataKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TempoDirectivePayloadProtoKtKt {
    @JvmName(name = "-initializetempoDirectivePayloadProto")
    /* JADX INFO: renamed from: -initializetempoDirectivePayloadProto, reason: not valid java name */
    public static final AlexaGadgetMusicData.TempoDirectivePayloadProto m3614initializetempoDirectivePayloadProto(Function1<? super TempoDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TempoDirectivePayloadProtoKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builderNewBuilder = AlexaGadgetMusicData.TempoDirectivePayloadProto.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        TempoDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto copy(AlexaGadgetMusicData.TempoDirectivePayloadProto tempoDirectivePayloadProto, Function1<? super TempoDirectivePayloadProtoKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(tempoDirectivePayloadProto, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TempoDirectivePayloadProtoKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.Builder builder = tempoDirectivePayloadProto.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        TempoDirectivePayloadProtoKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData copy(AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData tempoData, Function1<? super TempoDirectivePayloadProtoKt.TempoDataKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(tempoData, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TempoDirectivePayloadProtoKt.TempoDataKt.Dsl.Companion companion = TempoDirectivePayloadProtoKt.TempoDataKt.Dsl.INSTANCE;
        AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoData.Builder builder = tempoData.toBuilder();
        Intrinsics.checkNotNullExpressionValue(builder, "this.toBuilder()");
        TempoDirectivePayloadProtoKt.TempoDataKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
