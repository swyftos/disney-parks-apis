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
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"disabledLEDSEventPayload", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DisabledLEDSEventPayload;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/DisabledLEDSEventPayloadKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializedisabledLEDSEventPayload", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisabledLEDSEventPayloadKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisabledLEDSEventPayloadKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/disney/DisabledLEDSEventPayloadKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class DisabledLEDSEventPayloadKtKt {
    @JvmName(name = "-initializedisabledLEDSEventPayload")
    @NotNull
    /* JADX INFO: renamed from: -initializedisabledLEDSEventPayload, reason: not valid java name */
    public static final Messages.DisabledLEDSEventPayload m50initializedisabledLEDSEventPayload(@NotNull Function1<? super DisabledLEDSEventPayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        DisabledLEDSEventPayloadKt.Dsl.Companion companion = DisabledLEDSEventPayloadKt.Dsl.INSTANCE;
        Messages.DisabledLEDSEventPayload.Builder builderNewBuilder = Messages.DisabledLEDSEventPayload.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        DisabledLEDSEventPayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Messages.DisabledLEDSEventPayload copy(Messages.DisabledLEDSEventPayload disabledLEDSEventPayload, Function1<? super DisabledLEDSEventPayloadKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(disabledLEDSEventPayload, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        DisabledLEDSEventPayloadKt.Dsl.Companion companion = DisabledLEDSEventPayloadKt.Dsl.INSTANCE;
        Messages.DisabledLEDSEventPayload.Builder builderM546toBuilder = disabledLEDSEventPayload.m546toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM546toBuilder, "toBuilder(...)");
        DisabledLEDSEventPayloadKt.Dsl dsl_create = companion._create(builderM546toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
