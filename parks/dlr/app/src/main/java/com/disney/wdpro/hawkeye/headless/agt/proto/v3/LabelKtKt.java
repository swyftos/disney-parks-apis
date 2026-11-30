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
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\t*\u00020\t2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\b\u001a\u00020\u000b*\u00020\u000b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\"\u0017\u0010\r\u001a\u0004\u0018\u00010\t*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"label", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$Dsl;", StringUtils.EMPTY, "Lkotlin/ExtensionFunctionType;", "-initializelabel", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Text;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$TextKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Asset;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$AssetKt$Dsl;", "textOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;", "getTextOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Text;", "assetOrNull", "getAssetOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Asset;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLabelKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelKt.kt\ncom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n"})
public final class LabelKtKt {
    @JvmName(name = "-initializelabel")
    @NotNull
    /* JADX INFO: renamed from: -initializelabel, reason: not valid java name */
    public static final Resources.Label m8816initializelabel(@NotNull Function1<? super LabelKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        LabelKt.Dsl.Companion companion = LabelKt.Dsl.INSTANCE;
        Resources.Label.Builder builderNewBuilder = Resources.Label.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        LabelKt.Dsl dsl_create = companion._create(builderNewBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Resources.Label copy(Resources.Label label, Function1<? super LabelKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(label, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        LabelKt.Dsl.Companion companion = LabelKt.Dsl.INSTANCE;
        Resources.Label.Builder builderM8908toBuilder = label.m8908toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8908toBuilder, "toBuilder(...)");
        LabelKt.Dsl dsl_create = companion._create(builderM8908toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    @Nullable
    public static final Resources.Label.Asset getAssetOrNull(@NotNull Resources.LabelOrBuilder labelOrBuilder) {
        Intrinsics.checkNotNullParameter(labelOrBuilder, "<this>");
        if (labelOrBuilder.hasAsset()) {
            return labelOrBuilder.getAsset();
        }
        return null;
    }

    @Nullable
    public static final Resources.Label.Text getTextOrNull(@NotNull Resources.LabelOrBuilder labelOrBuilder) {
        Intrinsics.checkNotNullParameter(labelOrBuilder, "<this>");
        if (labelOrBuilder.hasText()) {
            return labelOrBuilder.getText();
        }
        return null;
    }

    public static final /* synthetic */ Resources.Label.Text copy(Resources.Label.Text text, Function1<? super LabelKt.TextKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(text, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        LabelKt.TextKt.Dsl.Companion companion = LabelKt.TextKt.Dsl.INSTANCE;
        Resources.Label.Text.Builder builderM8992toBuilder = text.m8992toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8992toBuilder, "toBuilder(...)");
        LabelKt.TextKt.Dsl dsl_create = companion._create(builderM8992toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Resources.Label.Asset copy(Resources.Label.Asset asset, Function1<? super LabelKt.AssetKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        LabelKt.AssetKt.Dsl.Companion companion = LabelKt.AssetKt.Dsl.INSTANCE;
        Resources.Label.Asset.Builder builderM8914toBuilder = asset.m8914toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM8914toBuilder, "toBuilder(...)");
        LabelKt.AssetKt.Dsl dsl_create = companion._create(builderM8914toBuilder);
        function1.invoke(dsl_create);
        return dsl_create._build();
    }
}
