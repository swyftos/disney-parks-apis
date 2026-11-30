package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.r2;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\b\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a0\u0010\t\u001a\u00020\u0005*\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "block", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;", "-initializeproperty", "(Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;", "property", "copy", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$PropertyOrBuilder;", "Lcom/google/protobuf/r2;", "getTimeOfSampleOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$PropertyOrBuilder;)Lcom/google/protobuf/r2;", "timeOfSampleOrNull", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPropertyKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PropertyKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class PropertyKtKt {
    @JvmName(name = "-initializeproperty")
    @NotNull
    /* JADX INFO: renamed from: -initializeproperty, reason: not valid java name */
    public static final PropertyOuterClass.Property m8860initializeproperty(@NotNull Function1<? super PropertyKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        PropertyKt.Dsl.Companion companion = PropertyKt.Dsl.INSTANCE;
        PropertyOuterClass.Property.Builder builderNewBuilder = PropertyOuterClass.Property.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        PropertyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ PropertyOuterClass.Property copy(PropertyOuterClass.Property property, Function1<? super PropertyKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(property, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        PropertyKt.Dsl.Companion companion = PropertyKt.Dsl.INSTANCE;
        PropertyOuterClass.Property.Builder builderM8866toBuilder = property.m8866toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8866toBuilder, "toBuilder(...)");
        PropertyKt.Dsl dsl_create = companion._create(builderM8866toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final r2 getTimeOfSampleOrNull(@NotNull PropertyOuterClass.PropertyOrBuilder propertyOrBuilder) {
        Intrinsics.checkNotNullParameter(propertyOrBuilder, "<this>");
        if (propertyOrBuilder.hasTimeOfSample()) {
            return propertyOrBuilder.getTimeOfSample();
        }
        return null;
    }
}
