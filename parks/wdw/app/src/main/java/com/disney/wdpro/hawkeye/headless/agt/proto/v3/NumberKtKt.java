package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {CBDineDetailConstants.NUMBER, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializenumber", "copy", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNumberKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NumberKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class NumberKtKt {
    @JvmName(name = "-initializenumber")
    @NotNull
    /* JADX INFO: renamed from: -initializenumber, reason: not valid java name */
    public static final NumberOuterClass.Number m9334initializenumber(@NotNull Function1<? super NumberKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        NumberKt.Dsl.Companion companion = NumberKt.Dsl.INSTANCE;
        NumberOuterClass.Number.Builder builderNewBuilder = NumberOuterClass.Number.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        NumberKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ NumberOuterClass.Number copy(NumberOuterClass.Number number, Function1<? super NumberKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        NumberKt.Dsl.Companion companion = NumberKt.Dsl.INSTANCE;
        NumberOuterClass.Number.Builder builderM9340toBuilder = number.m9340toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9340toBuilder, "toBuilder(...)");
        NumberKt.Dsl dsl_create = companion._create(builderM9340toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
