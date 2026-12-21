package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LabelKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0010\u001a)\u0010\u0011\u001a\u00020\n*\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\u001a)\u0010\u0011\u001a\u00020\u0006*\u00020\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0086\bø\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"assetOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Asset;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;", "getAssetOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Asset;", "textOrNull", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Text;", "getTextOrNull", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$LabelOrBuilder;)Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label$Text;", "label", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/Resources$Label;", "block", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializelabel", "copy", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$AssetKt$Dsl;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/LabelKt$TextKt$Dsl;", "hawkeye-headless-agt_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class LabelKtKt {
    @JvmName(name = "-initializelabel")
    /* JADX INFO: renamed from: -initializelabel, reason: not valid java name */
    public static final Resources.Label m9133initializelabel(Function1<? super LabelKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LabelKt.Dsl.Companion companion = LabelKt.Dsl.INSTANCE;
        Resources.Label.Builder builderNewBuilder = Resources.Label.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        LabelKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Resources.Label copy(Resources.Label label, Function1<? super LabelKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(label, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LabelKt.Dsl.Companion companion = LabelKt.Dsl.INSTANCE;
        Resources.Label.Builder builderM9230toBuilder = label.m9230toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9230toBuilder, "this.toBuilder()");
        LabelKt.Dsl dsl_create = companion._create(builderM9230toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Resources.Label.Text copy(Resources.Label.Text text, Function1<? super LabelKt.TextKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(text, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LabelKt.TextKt.Dsl.Companion companion = LabelKt.TextKt.Dsl.INSTANCE;
        Resources.Label.Text.Builder builderM9318toBuilder = text.m9318toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9318toBuilder, "this.toBuilder()");
        LabelKt.TextKt.Dsl dsl_create = companion._create(builderM9318toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Resources.Label.Asset copy(Resources.Label.Asset asset, Function1<? super LabelKt.AssetKt.Dsl, Unit> block) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LabelKt.AssetKt.Dsl.Companion companion = LabelKt.AssetKt.Dsl.INSTANCE;
        Resources.Label.Asset.Builder builderM9238toBuilder = asset.m9238toBuilder();
        Intrinsics.checkNotNullExpressionValue(builderM9238toBuilder, "this.toBuilder()");
        LabelKt.AssetKt.Dsl dsl_create = companion._create(builderM9238toBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Resources.Label.Text getTextOrNull(Resources.LabelOrBuilder labelOrBuilder) {
        Intrinsics.checkNotNullParameter(labelOrBuilder, "<this>");
        if (labelOrBuilder.hasText()) {
            return labelOrBuilder.getText();
        }
        return null;
    }

    public static final Resources.Label.Asset getAssetOrNull(Resources.LabelOrBuilder labelOrBuilder) {
        Intrinsics.checkNotNullParameter(labelOrBuilder, "<this>");
        if (labelOrBuilder.hasAsset()) {
            return labelOrBuilder.getAsset();
        }
        return null;
    }
}
