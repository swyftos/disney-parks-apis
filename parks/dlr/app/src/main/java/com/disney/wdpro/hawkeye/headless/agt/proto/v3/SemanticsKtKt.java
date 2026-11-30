package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u0011*\u00020\u00112\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u0013*\u00020\u00132\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u0016*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019\"\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0013*\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"semantics", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializesemantics", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$ActionMappingsKt$DirectiveKt$Dsl;", "directiveOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappingsOrBuilder;", "getDirectiveOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappingsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$ActionMappings$Directive;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKt$StateMappingsKt$RangeKt$Dsl;", "minimumValueOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$RangeOrBuilder;", "getMinimumValueOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$RangeOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/NumberOuterClass$Number;", "maximumValueOrNull", "getMaximumValueOrNull", "rangeOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappingsOrBuilder;", "getRangeOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappingsOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics$StateMappings$Range;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n1#2:581\n*E\n"})
public final class SemanticsKtKt {
    @JvmName(name = "-initializesemantics")
    @NotNull
    /* JADX INFO: renamed from: -initializesemantics, reason: not valid java name */
    public static final SemanticsOuterClass.Semantics m9162initializesemantics(@NotNull Function1<? super SemanticsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.Dsl.Companion companion = SemanticsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.Builder builderNewBuilder = SemanticsOuterClass.Semantics.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        SemanticsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SemanticsOuterClass.Semantics copy(SemanticsOuterClass.Semantics semantics, Function1<? super SemanticsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(semantics, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.Dsl.Companion companion = SemanticsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.Builder builderM9168toBuilder = semantics.m9168toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9168toBuilder, "toBuilder(...)");
        SemanticsKt.Dsl dsl_create = companion._create(builderM9168toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final SemanticsOuterClass.Semantics.ActionMappings.Directive getDirectiveOrNull(@NotNull SemanticsOuterClass.Semantics.ActionMappingsOrBuilder actionMappingsOrBuilder) {
        Intrinsics.checkNotNullParameter(actionMappingsOrBuilder, "<this>");
        if (actionMappingsOrBuilder.hasDirective()) {
            return actionMappingsOrBuilder.getDirective();
        }
        return null;
    }

    @Nullable
    public static final NumberOuterClass.Number getMaximumValueOrNull(@NotNull SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder rangeOrBuilder) {
        Intrinsics.checkNotNullParameter(rangeOrBuilder, "<this>");
        if (rangeOrBuilder.hasMaximumValue()) {
            return rangeOrBuilder.getMaximumValue();
        }
        return null;
    }

    @Nullable
    public static final NumberOuterClass.Number getMinimumValueOrNull(@NotNull SemanticsOuterClass.Semantics.StateMappings.RangeOrBuilder rangeOrBuilder) {
        Intrinsics.checkNotNullParameter(rangeOrBuilder, "<this>");
        if (rangeOrBuilder.hasMinimumValue()) {
            return rangeOrBuilder.getMinimumValue();
        }
        return null;
    }

    @Nullable
    public static final SemanticsOuterClass.Semantics.StateMappings.Range getRangeOrNull(@NotNull SemanticsOuterClass.Semantics.StateMappingsOrBuilder stateMappingsOrBuilder) {
        Intrinsics.checkNotNullParameter(stateMappingsOrBuilder, "<this>");
        if (stateMappingsOrBuilder.hasRange()) {
            return stateMappingsOrBuilder.getRange();
        }
        return null;
    }

    public static final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings copy(SemanticsOuterClass.Semantics.ActionMappings actionMappings, Function1<? super SemanticsKt.ActionMappingsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(actionMappings, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.ActionMappingsKt.Dsl.Companion companion = SemanticsKt.ActionMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.ActionMappings.Builder builderM9174toBuilder = actionMappings.m9174toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9174toBuilder, "toBuilder(...)");
        SemanticsKt.ActionMappingsKt.Dsl dsl_create = companion._create(builderM9174toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SemanticsOuterClass.Semantics.ActionMappings.Directive copy(SemanticsOuterClass.Semantics.ActionMappings.Directive directive, Function1<? super SemanticsKt.ActionMappingsKt.DirectiveKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(directive, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.ActionMappingsKt.DirectiveKt.Dsl.Companion companion = SemanticsKt.ActionMappingsKt.DirectiveKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.ActionMappings.Directive.Builder builderM9216toBuilder = directive.m9216toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9216toBuilder, "toBuilder(...)");
        SemanticsKt.ActionMappingsKt.DirectiveKt.Dsl dsl_create = companion._create(builderM9216toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings copy(SemanticsOuterClass.Semantics.StateMappings stateMappings, Function1<? super SemanticsKt.StateMappingsKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(stateMappings, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.StateMappingsKt.Dsl.Companion companion = SemanticsKt.StateMappingsKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.StateMappings.Builder builderM9294toBuilder = stateMappings.m9294toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9294toBuilder, "toBuilder(...)");
        SemanticsKt.StateMappingsKt.Dsl dsl_create = companion._create(builderM9294toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ SemanticsOuterClass.Semantics.StateMappings.Range copy(SemanticsOuterClass.Semantics.StateMappings.Range range, Function1<? super SemanticsKt.StateMappingsKt.RangeKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(range, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        SemanticsKt.StateMappingsKt.RangeKt.Dsl.Companion companion = SemanticsKt.StateMappingsKt.RangeKt.Dsl.INSTANCE;
        SemanticsOuterClass.Semantics.StateMappings.Range.Builder builderM9336toBuilder = range.m9336toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9336toBuilder, "toBuilder(...)");
        SemanticsKt.StateMappingsKt.RangeKt.Dsl dsl_create = companion._create(builderM9336toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
