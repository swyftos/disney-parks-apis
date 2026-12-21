package com.disney.wdpro.ma.support.ma_loader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MALoaderLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003'()B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001f\u0010\u001eR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "loaderGravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "descriptionTextConfig", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "", "configureLoaderDescription", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "loaderType", "configureLoader", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "config", "setConfiguration", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "layoutTypes", "Ljava/util/Map;", "", "isLoaderInflated", "Z", "Config", "LoaderGravity", "LoaderType", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"Recycle"})
@SourceDebugExtension({"SMAP\nMALoaderLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALoaderLayout.kt\ncom/disney/wdpro/ma/support/ma_loader/MALoaderLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,282:1\n1#2:283\n1549#3:284\n1620#3,3:285\n*S KotlinDebug\n*F\n+ 1 MALoaderLayout.kt\ncom/disney/wdpro/ma/support/ma_loader/MALoaderLayout\n*L\n184#1:284\n184#1:285,3\n*E\n"})
public final class MALoaderLayout extends FrameLayout implements MAViewExtensions {
    private boolean isLoaderInflated;
    private final Map<MALoaderType, Integer> layoutTypes;

    /* JADX INFO: compiled from: MALoaderLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "", "(Ljava/lang/String;I)V", "TOP", "CENTER", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum LoaderGravity {
        TOP,
        CENTER
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MALoaderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions
    public Typeface getTypeface(TypedArray typedArray, Context context, int i, int i2) {
        return MAViewExtensions.DefaultImpls.getTypeface(this, typedArray, context, i, i2);
    }

    public /* synthetic */ MALoaderLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MALoaderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.layoutTypes = MapsKt.mapOf(TuplesKt.to(MALoaderType.CLASSIC, Integer.valueOf(R$layout.ma_layout_loader_view_classic)), TuplesKt.to(MALoaderType.LOTTIE, Integer.valueOf(R$layout.ma_layout_loader_view_ma_asset)), TuplesKt.to(MALoaderType.MA_ASSET, Integer.valueOf(R$layout.ma_layout_loader_view_ma_asset)));
    }

    /* JADX INFO: compiled from: MALoaderLayout.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "loaderType", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "descriptionTextConfig", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "getLoaderType", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "getDescriptionTextConfig", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "DescriptionConfig", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Config {
        private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
        private final LoaderType loaderType;

        /* JADX INFO: compiled from: MALoaderLayout.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class DescriptionConfig {
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.dimensionTransformer, config.dimensionTransformer) && Intrinsics.areEqual(this.loaderType, config.loaderType) && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public final DescriptionConfig getDescriptionTextConfig() {
            return null;
        }

        public int hashCode() {
            return ((this.dimensionTransformer.hashCode() * 31) + this.loaderType.hashCode()) * 31;
        }

        public String toString() {
            return "Config(dimensionTransformer=" + this.dimensionTransformer + ", loaderType=" + this.loaderType + ", descriptionTextConfig=" + ((Object) null) + ")";
        }

        public Config(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, LoaderType loaderType, DescriptionConfig descriptionConfig) {
            Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(loaderType, "loaderType");
            this.dimensionTransformer = dimensionTransformer;
            this.loaderType = loaderType;
        }

        public /* synthetic */ Config(MADimensionSpecTransformer mADimensionSpecTransformer, LoaderType loaderType, DescriptionConfig descriptionConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mADimensionSpecTransformer, loaderType, (i & 4) != 0 ? null : descriptionConfig);
        }

        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
            return this.dimensionTransformer;
        }

        public final LoaderType getLoaderType() {
            return this.loaderType;
        }
    }

    /* JADX INFO: compiled from: MALoaderLayout.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB3\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0001\u0002\u001f ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "value", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "loaderSize", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "gravity", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "padding", "", "loaderAspectRatio", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "getValue", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "Ljava/lang/String;", "getLoaderAspectRatio", "()Ljava/lang/String;", "Lottie", "MALoaderAsset", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Lottie;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$MALoaderAsset;", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class LoaderType {
        private final LoaderGravity gravity;
        private final String loaderAspectRatio;
        private final MASize loaderSize;
        private final MAPadding padding;
        private final MALoaderType value;

        public /* synthetic */ LoaderType(MALoaderType mALoaderType, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(mALoaderType, mASize, loaderGravity, mAPadding, str);
        }

        public abstract LoaderGravity getGravity();

        public abstract String getLoaderAspectRatio();

        public abstract MASize getLoaderSize();

        public abstract MAPadding getPadding();

        private LoaderType(MALoaderType mALoaderType, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str) {
            this.value = mALoaderType;
            this.loaderSize = mASize;
            this.gravity = loaderGravity;
            this.padding = mAPadding;
            this.loaderAspectRatio = str;
        }

        public final MALoaderType getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: MALoaderLayout.kt */
        @Deprecated(message = "Use MALoaderAsset instead of Lottie for more flexibility. This will be removed at some point in the future once we have migrated.", replaceWith = @ReplaceWith(expression = "MALoaderAsset", imports = {"com.disney.ma.support.ma_loader.LoaderType.MALoaderAsset"}))
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0004¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Lottie;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "lottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getLottieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "loaderSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "gravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "loaderAspectRatio", "Ljava/lang/String;", "getLoaderAspectRatio", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Lottie extends LoaderType {
            private final LoaderGravity gravity;
            private final String loaderAspectRatio;
            private final MASize loaderSize;
            private final MAAssetType.MALottieAsset lottieAsset;
            private final MAPadding padding;
            private final MAAssetTypeRendererFactory rendererFactory;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Lottie)) {
                    return false;
                }
                Lottie lottie = (Lottie) other;
                return Intrinsics.areEqual(this.lottieAsset, lottie.lottieAsset) && Intrinsics.areEqual(this.rendererFactory, lottie.rendererFactory) && Intrinsics.areEqual(this.loaderSize, lottie.loaderSize) && this.gravity == lottie.gravity && Intrinsics.areEqual(this.padding, lottie.padding) && Intrinsics.areEqual(this.loaderAspectRatio, lottie.loaderAspectRatio);
            }

            public int hashCode() {
                int iHashCode = ((((((((this.lottieAsset.hashCode() * 31) + this.rendererFactory.hashCode()) * 31) + this.loaderSize.hashCode()) * 31) + this.gravity.hashCode()) * 31) + this.padding.hashCode()) * 31;
                String str = this.loaderAspectRatio;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Lottie(lottieAsset=" + this.lottieAsset + ", rendererFactory=" + this.rendererFactory + ", loaderSize=" + this.loaderSize + ", gravity=" + this.gravity + ", padding=" + this.padding + ", loaderAspectRatio=" + this.loaderAspectRatio + ")";
            }

            public final MAAssetType.MALottieAsset getLottieAsset() {
                return this.lottieAsset;
            }

            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public MASize getLoaderSize() {
                return this.loaderSize;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public LoaderGravity getGravity() {
                return this.gravity;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public MAPadding getPadding() {
                return this.padding;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }
        }

        /* JADX INFO: compiled from: MALoaderLayout.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010\u0011¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$MALoaderAsset;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "loaderSize", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "gravity", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "padding", "", "loaderAspectRatio", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "Ljava/lang/String;", "getLoaderAspectRatio", "ma-loader_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class MALoaderAsset extends LoaderType {
            private final MAAssetType asset;
            private final LoaderGravity gravity;
            private final String loaderAspectRatio;
            private final MASize loaderSize;
            private final MAPadding padding;
            private final MAAssetTypeRendererFactory rendererFactory;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MALoaderAsset)) {
                    return false;
                }
                MALoaderAsset mALoaderAsset = (MALoaderAsset) other;
                return Intrinsics.areEqual(this.asset, mALoaderAsset.asset) && Intrinsics.areEqual(this.rendererFactory, mALoaderAsset.rendererFactory) && Intrinsics.areEqual(this.loaderSize, mALoaderAsset.loaderSize) && this.gravity == mALoaderAsset.gravity && Intrinsics.areEqual(this.padding, mALoaderAsset.padding) && Intrinsics.areEqual(this.loaderAspectRatio, mALoaderAsset.loaderAspectRatio);
            }

            public int hashCode() {
                int iHashCode = ((((((((this.asset.hashCode() * 31) + this.rendererFactory.hashCode()) * 31) + this.loaderSize.hashCode()) * 31) + this.gravity.hashCode()) * 31) + this.padding.hashCode()) * 31;
                String str = this.loaderAspectRatio;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "MALoaderAsset(asset=" + this.asset + ", rendererFactory=" + this.rendererFactory + ", loaderSize=" + this.loaderSize + ", gravity=" + this.gravity + ", padding=" + this.padding + ", loaderAspectRatio=" + this.loaderAspectRatio + ")";
            }

            public final MAAssetType getAsset() {
                return this.asset;
            }

            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public MASize getLoaderSize() {
                return this.loaderSize;
            }

            public /* synthetic */ MALoaderAsset(MAAssetType mAAssetType, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mAAssetType, mAAssetTypeRendererFactory, mASize, (i & 8) != 0 ? LoaderGravity.CENTER : loaderGravity, (i & 16) != 0 ? new MAPadding(null, null, null, null, 15, null) : mAPadding, (i & 32) != 0 ? null : str);
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public LoaderGravity getGravity() {
                return this.gravity;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public MAPadding getPadding() {
                return this.padding;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            public String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MALoaderAsset(MAAssetType asset, MAAssetTypeRendererFactory rendererFactory, MASize loaderSize, LoaderGravity gravity, MAPadding padding, String str) {
                super(MALoaderType.MA_ASSET, loaderSize, gravity, padding, str, null);
                Intrinsics.checkNotNullParameter(asset, "asset");
                Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(loaderSize, "loaderSize");
                Intrinsics.checkNotNullParameter(gravity, "gravity");
                Intrinsics.checkNotNullParameter(padding, "padding");
                this.asset = asset;
                this.rendererFactory = rendererFactory;
                this.loaderSize = loaderSize;
                this.gravity = gravity;
                this.padding = padding;
                this.loaderAspectRatio = str;
            }
        }
    }

    public final void setConfiguration(Config config) throws MAAssetView.MARendererFactoryNotSetException {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.isLoaderInflated) {
            this.isLoaderInflated = true;
            Integer num = this.layoutTypes.get(config.getLoaderType().getValue());
            if (num != null) {
                LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) this, true);
            }
        }
        configureLoader(config.getLoaderType(), config.getDimensionTransformer());
        LoaderGravity gravity = config.getLoaderType().getGravity();
        config.getDescriptionTextConfig();
        configureLoaderDescription(gravity, null, config.getDimensionTransformer());
        config.getDescriptionTextConfig();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getHandler().removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    private final void configureLoaderDescription(LoaderGravity loaderGravity, Config.DescriptionConfig descriptionTextConfig, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) {
        findViewById(R$id.loaderContainer);
        ((TextSwitcher) findViewById(R$id.loaderTextSwitcher)).setVisibility(8);
    }

    private final void configureLoader(LoaderType loaderType, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) throws MAAssetView.MARendererFactoryNotSetException {
        MAAssetView mAAssetView;
        ConstraintLayout.LayoutParams layoutParams;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int px = dimensionTransformer.transform(context, loaderType.getLoaderSize().getWidth()).getPx();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        int px2 = dimensionTransformer.transform(context2, loaderType.getLoaderSize().getHeight()).getPx();
        ConstraintLayout constraintLayoutFindViewById = findViewById(R$id.loaderContainer);
        if (constraintLayoutFindViewById != null) {
            loaderType.getPadding().applyPadding(dimensionTransformer, constraintLayoutFindViewById);
        }
        if (loaderType instanceof LoaderType.Lottie) {
            MAAssetView mAAssetView2 = (MAAssetView) findViewById(R$id.loaderView);
            if (mAAssetView2 != null) {
                mAAssetView2.getLayoutParams().width = px;
                mAAssetView2.getLayoutParams().height = px2;
                String loaderAspectRatio = loaderType.getLoaderAspectRatio();
                if (loaderAspectRatio != null) {
                    ViewGroup.LayoutParams layoutParams2 = mAAssetView2.getLayoutParams();
                    layoutParams = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
                    if (layoutParams != null) {
                        layoutParams.dimensionRatio = loaderAspectRatio;
                    }
                }
                LoaderType.Lottie lottie = (LoaderType.Lottie) loaderType;
                mAAssetView2.configure(new MAAssetView.MAAssetViewConfig(lottie.getRendererFactory(), null, null, 6, null));
                mAAssetView2.drawAsset(lottie.getLottieAsset());
                return;
            }
            return;
        }
        if (!(loaderType instanceof LoaderType.MALoaderAsset) || (mAAssetView = (MAAssetView) findViewById(R$id.loaderView)) == null) {
            return;
        }
        mAAssetView.getLayoutParams().width = px;
        mAAssetView.getLayoutParams().height = px2;
        String loaderAspectRatio2 = loaderType.getLoaderAspectRatio();
        if (loaderAspectRatio2 != null) {
            ViewGroup.LayoutParams layoutParams3 = mAAssetView.getLayoutParams();
            layoutParams = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.dimensionRatio = loaderAspectRatio2;
            }
        }
        LoaderType.MALoaderAsset mALoaderAsset = (LoaderType.MALoaderAsset) loaderType;
        mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mALoaderAsset.getRendererFactory(), null, null, 6, null));
        mAAssetView.drawAsset(mALoaderAsset.getAsset());
    }
}
