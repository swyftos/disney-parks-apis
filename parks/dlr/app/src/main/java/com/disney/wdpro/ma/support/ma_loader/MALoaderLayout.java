package com.disney.wdpro.ma.support.ma_loader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import com.disney.wdpro.support.widget.ProgressWheel;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0005)*+,-B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J(\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J0\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010$\u001a\u00020\u0013*\u00020%2\u0006\u0010#\u001a\u00020\u001aH\u0002J\u001e\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "layoutTypes", "", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "elapsedTimeMessage", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;", "isLoaderInflated", "", "setConfiguration", "", "config", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "onAttachedToWindow", "onDetachedFromWindow", "configureLoaderDescription", "loaderGravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "descriptionTextConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "configureLoaderPosition", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "gravity", "updateVerticalBiasForGravity", "Landroidx/constraintlayout/helper/widget/Flow;", "configureLoader", "loaderType", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "ElapsedTimeMessage", "Config", "LoaderType", "LoaderGravity", "DescriptionPosition", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"Recycle"})
@Deprecated(message = "Legacy MA loader. Use VistaRadialLoader from disney-support-library instead (EXOPT-1188).", replaceWith = @ReplaceWith(expression = "VistaRadialLoader", imports = {"com.disney.wdpro.support.radial_spinner.VistaRadialLoader"}))
@SourceDebugExtension({"SMAP\nMALoaderLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MALoaderLayout.kt\ncom/disney/wdpro/ma/support/ma_loader/MALoaderLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,335:1\n1#2:336\n1563#3:337\n1634#3,3:338\n*S KotlinDebug\n*F\n+ 1 MALoaderLayout.kt\ncom/disney/wdpro/ma/support/ma_loader/MALoaderLayout\n*L\n237#1:337\n237#1:338,3\n*E\n"})
public final class MALoaderLayout extends FrameLayout implements MAViewExtensions {

    @Nullable
    private ElapsedTimeMessage elapsedTimeMessage;
    private boolean isLoaderInflated;

    @NotNull
    private final Map<MALoaderType, Integer> layoutTypes;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$DescriptionPosition;", "", "<init>", "(Ljava/lang/String;I)V", "BELOW_LOADER", "ABOVE_LOADER", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderLayout on VistaRadialLoaderModel instead (EXOPT-1188).")
    public enum DescriptionPosition {
        BELOW_LOADER,
        ABOVE_LOADER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DescriptionPosition> getEntries() {
            return $ENTRIES;
        }
    }

    @Deprecated(message = "Legacy MA loader. VistaRadialLoader has no elapsed-message slot: render the message in a sibling TextView so swapping the text does not restart the spinner (EXOPT-1188).")
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;", "", "elapsedTimeInSeconds", "", "elapsedTextMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(JLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getElapsedTimeInSeconds", "()J", "getElapsedTextMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ElapsedTimeMessage {

        @NotNull
        private final TextWithAccessibility elapsedTextMessage;
        private final long elapsedTimeInSeconds;

        public ElapsedTimeMessage(long j, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "elapsedTextMessage");
            this.elapsedTimeInSeconds = j;
            this.elapsedTextMessage = textWithAccessibility;
        }

        public static /* synthetic */ ElapsedTimeMessage copy$default(ElapsedTimeMessage elapsedTimeMessage, long j, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                j = elapsedTimeMessage.elapsedTimeInSeconds;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = elapsedTimeMessage.elapsedTextMessage;
            }
            return elapsedTimeMessage.copy(j, textWithAccessibility);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getElapsedTimeInSeconds() {
            return this.elapsedTimeInSeconds;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getElapsedTextMessage() {
            return this.elapsedTextMessage;
        }

        @NotNull
        public final ElapsedTimeMessage copy(long elapsedTimeInSeconds, @NotNull TextWithAccessibility elapsedTextMessage) {
            Intrinsics.checkNotNullParameter(elapsedTextMessage, "elapsedTextMessage");
            return new ElapsedTimeMessage(elapsedTimeInSeconds, elapsedTextMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ElapsedTimeMessage)) {
                return false;
            }
            ElapsedTimeMessage elapsedTimeMessage = (ElapsedTimeMessage) other;
            return this.elapsedTimeInSeconds == elapsedTimeMessage.elapsedTimeInSeconds && Intrinsics.areEqual(this.elapsedTextMessage, elapsedTimeMessage.elapsedTextMessage);
        }

        @NotNull
        public final TextWithAccessibility getElapsedTextMessage() {
            return this.elapsedTextMessage;
        }

        public final long getElapsedTimeInSeconds() {
            return this.elapsedTimeInSeconds;
        }

        public int hashCode() {
            return (Long.hashCode(this.elapsedTimeInSeconds) * 31) + this.elapsedTextMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "ElapsedTimeMessage(elapsedTimeInSeconds=" + this.elapsedTimeInSeconds + ", elapsedTextMessage=" + this.elapsedTextMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "CENTER", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "Legacy MA loader. Position the full-bleed overlay that wraps VistaRadialLoader instead of the loader itself (EXOPT-1188).")
    public enum LoaderGravity {
        TOP,
        CENTER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LoaderGravity> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB3\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0003\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "", "value", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "loaderSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "gravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "loaderAspectRatio", "", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "getValue", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderType;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getLoaderAspectRatio", "()Ljava/lang/String;", "Classic", "Lottie", "MALoaderAsset", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Classic;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Lottie;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$MALoaderAsset;", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "Legacy MA loader. VistaRadialLoader selects its asset via VistaRadialLoaderAnimationType and its dimensions via VistaRadialLoaderSize (EXOPT-1188).")
    public static abstract class LoaderType {

        @NotNull
        private final LoaderGravity gravity;

        @Nullable
        private final String loaderAspectRatio;

        @NotNull
        private final MASize loaderSize;

        @NotNull
        private final MAPadding padding;

        @NotNull
        private final MALoaderType value;

        public /* synthetic */ LoaderType(MALoaderType mALoaderType, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(mALoaderType, mASize, loaderGravity, mAPadding, str);
        }

        @NotNull
        public LoaderGravity getGravity() {
            return this.gravity;
        }

        @Nullable
        public String getLoaderAspectRatio() {
            return this.loaderAspectRatio;
        }

        @NotNull
        public MASize getLoaderSize() {
            return this.loaderSize;
        }

        @NotNull
        public MAPadding getPadding() {
            return this.padding;
        }

        @NotNull
        public final MALoaderType getValue() {
            return this.value;
        }

        private LoaderType(MALoaderType mALoaderType, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str) {
            this.value = mALoaderType;
            this.loaderSize = mASize;
            this.gravity = loaderGravity;
            this.padding = mAPadding;
            this.loaderAspectRatio = str;
        }

        @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderAnimationType with a VistaRadialLoaderSize on VistaRadialLoaderModel instead (EXOPT-1188).")
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Classic;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "loaderSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "gravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "loaderAspectRatio", "", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getLoaderAspectRatio", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Classic extends LoaderType {

            @NotNull
            private final LoaderGravity gravity;

            @Nullable
            private final String loaderAspectRatio;

            @NotNull
            private final MASize loaderSize;

            @NotNull
            private final MAPadding padding;

            public /* synthetic */ Classic(MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mASize, (i & 2) != 0 ? LoaderGravity.CENTER : loaderGravity, (i & 4) != 0 ? new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null) : mAPadding, (i & 8) != 0 ? null : str);
            }

            public static /* synthetic */ Classic copy$default(Classic classic, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    mASize = classic.loaderSize;
                }
                if ((i & 2) != 0) {
                    loaderGravity = classic.gravity;
                }
                if ((i & 4) != 0) {
                    mAPadding = classic.padding;
                }
                if ((i & 8) != 0) {
                    str = classic.loaderAspectRatio;
                }
                return classic.copy(mASize, loaderGravity, mAPadding, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MASize getLoaderSize() {
                return this.loaderSize;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LoaderGravity getGravity() {
                return this.gravity;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MAPadding getPadding() {
                return this.padding;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @NotNull
            public final Classic copy(@NotNull MASize loaderSize, @NotNull LoaderGravity gravity, @NotNull MAPadding padding, @Nullable String loaderAspectRatio) {
                Intrinsics.checkNotNullParameter(loaderSize, "loaderSize");
                Intrinsics.checkNotNullParameter(gravity, "gravity");
                Intrinsics.checkNotNullParameter(padding, "padding");
                return new Classic(loaderSize, gravity, padding, loaderAspectRatio);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Classic)) {
                    return false;
                }
                Classic classic = (Classic) other;
                return Intrinsics.areEqual(this.loaderSize, classic.loaderSize) && this.gravity == classic.gravity && Intrinsics.areEqual(this.padding, classic.padding) && Intrinsics.areEqual(this.loaderAspectRatio, classic.loaderAspectRatio);
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public LoaderGravity getGravity() {
                return this.gravity;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @Nullable
            public String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MASize getLoaderSize() {
                return this.loaderSize;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MAPadding getPadding() {
                return this.padding;
            }

            public int hashCode() {
                int iHashCode = ((((this.loaderSize.hashCode() * 31) + this.gravity.hashCode()) * 31) + this.padding.hashCode()) * 31;
                String str = this.loaderAspectRatio;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "Classic(loaderSize=" + this.loaderSize + ", gravity=" + this.gravity + ", padding=" + this.padding + ", loaderAspectRatio=" + this.loaderAspectRatio + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Classic(@NotNull MASize mASize, @NotNull LoaderGravity loaderGravity, @NotNull MAPadding mAPadding, @Nullable String str) {
                super(MALoaderType.CLASSIC, mASize, loaderGravity, mAPadding, str, null);
                Intrinsics.checkNotNullParameter(mASize, "loaderSize");
                Intrinsics.checkNotNullParameter(loaderGravity, "gravity");
                Intrinsics.checkNotNullParameter(mAPadding, "padding");
                this.loaderSize = mASize;
                this.gravity = loaderGravity;
                this.padding = mAPadding;
                this.loaderAspectRatio = str;
            }
        }

        @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderAnimationType.LOTTIE on VistaRadialLoaderModel instead (EXOPT-1188).")
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$Lottie;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "lottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "loaderSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "gravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "loaderAspectRatio", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "getLottieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getLoaderAspectRatio", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Lottie extends LoaderType {

            @NotNull
            private final LoaderGravity gravity;

            @Nullable
            private final String loaderAspectRatio;

            @NotNull
            private final MASize loaderSize;

            @NotNull
            private final MAAssetType.MALottieAsset lottieAsset;

            @NotNull
            private final MAPadding padding;

            @NotNull
            private final MAAssetTypeRendererFactory rendererFactory;

            public /* synthetic */ Lottie(MAAssetType.MALottieAsset mALottieAsset, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mALottieAsset, mAAssetTypeRendererFactory, mASize, (i & 8) != 0 ? LoaderGravity.CENTER : loaderGravity, (i & 16) != 0 ? new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null) : mAPadding, (i & 32) != 0 ? null : str);
            }

            public static /* synthetic */ Lottie copy$default(Lottie lottie, MAAssetType.MALottieAsset mALottieAsset, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    mALottieAsset = lottie.lottieAsset;
                }
                if ((i & 2) != 0) {
                    mAAssetTypeRendererFactory = lottie.rendererFactory;
                }
                if ((i & 4) != 0) {
                    mASize = lottie.loaderSize;
                }
                if ((i & 8) != 0) {
                    loaderGravity = lottie.gravity;
                }
                if ((i & 16) != 0) {
                    mAPadding = lottie.padding;
                }
                if ((i & 32) != 0) {
                    str = lottie.loaderAspectRatio;
                }
                MAPadding mAPadding2 = mAPadding;
                String str2 = str;
                return lottie.copy(mALottieAsset, mAAssetTypeRendererFactory, mASize, loaderGravity, mAPadding2, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAAssetType.MALottieAsset getLottieAsset() {
                return this.lottieAsset;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MASize getLoaderSize() {
                return this.loaderSize;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final LoaderGravity getGravity() {
                return this.gravity;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final MAPadding getPadding() {
                return this.padding;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @NotNull
            public final Lottie copy(@NotNull MAAssetType.MALottieAsset lottieAsset, @NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull MASize loaderSize, @NotNull LoaderGravity gravity, @NotNull MAPadding padding, @Nullable String loaderAspectRatio) {
                Intrinsics.checkNotNullParameter(lottieAsset, "lottieAsset");
                Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(loaderSize, "loaderSize");
                Intrinsics.checkNotNullParameter(gravity, "gravity");
                Intrinsics.checkNotNullParameter(padding, "padding");
                return new Lottie(lottieAsset, rendererFactory, loaderSize, gravity, padding, loaderAspectRatio);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Lottie)) {
                    return false;
                }
                Lottie lottie = (Lottie) other;
                return Intrinsics.areEqual(this.lottieAsset, lottie.lottieAsset) && Intrinsics.areEqual(this.rendererFactory, lottie.rendererFactory) && Intrinsics.areEqual(this.loaderSize, lottie.loaderSize) && this.gravity == lottie.gravity && Intrinsics.areEqual(this.padding, lottie.padding) && Intrinsics.areEqual(this.loaderAspectRatio, lottie.loaderAspectRatio);
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public LoaderGravity getGravity() {
                return this.gravity;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @Nullable
            public String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MASize getLoaderSize() {
                return this.loaderSize;
            }

            @NotNull
            public final MAAssetType.MALottieAsset getLottieAsset() {
                return this.lottieAsset;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MAPadding getPadding() {
                return this.padding;
            }

            @NotNull
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.lottieAsset.hashCode() * 31) + this.rendererFactory.hashCode()) * 31) + this.loaderSize.hashCode()) * 31) + this.gravity.hashCode()) * 31) + this.padding.hashCode()) * 31;
                String str = this.loaderAspectRatio;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "Lottie(lottieAsset=" + this.lottieAsset + ", rendererFactory=" + this.rendererFactory + ", loaderSize=" + this.loaderSize + ", gravity=" + this.gravity + ", padding=" + this.padding + ", loaderAspectRatio=" + this.loaderAspectRatio + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Lottie(@NotNull MAAssetType.MALottieAsset mALottieAsset, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MASize mASize, @NotNull LoaderGravity loaderGravity, @NotNull MAPadding mAPadding, @Nullable String str) {
                super(MALoaderType.LOTTIE, mASize, loaderGravity, mAPadding, str, null);
                Intrinsics.checkNotNullParameter(mALottieAsset, "lottieAsset");
                Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(mASize, "loaderSize");
                Intrinsics.checkNotNullParameter(loaderGravity, "gravity");
                Intrinsics.checkNotNullParameter(mAPadding, "padding");
                this.lottieAsset = mALottieAsset;
                this.rendererFactory = mAAssetTypeRendererFactory;
                this.loaderSize = mASize;
                this.gravity = loaderGravity;
                this.padding = mAPadding;
                this.loaderAspectRatio = str;
            }
        }

        @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderAnimationType with a VistaRadialLoaderSize on VistaRadialLoaderModel instead (EXOPT-1188).")
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType$MALoaderAsset;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "loaderSize", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "gravity", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "loaderAspectRatio", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getLoaderSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getGravity", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderGravity;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getLoaderAspectRatio", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MALoaderAsset extends LoaderType {

            @NotNull
            private final MAAssetType asset;

            @NotNull
            private final LoaderGravity gravity;

            @Nullable
            private final String loaderAspectRatio;

            @NotNull
            private final MASize loaderSize;

            @NotNull
            private final MAPadding padding;

            @NotNull
            private final MAAssetTypeRendererFactory rendererFactory;

            public /* synthetic */ MALoaderAsset(MAAssetType mAAssetType, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mAAssetType, mAAssetTypeRendererFactory, mASize, (i & 8) != 0 ? LoaderGravity.CENTER : loaderGravity, (i & 16) != 0 ? new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null) : mAPadding, (i & 32) != 0 ? null : str);
            }

            public static /* synthetic */ MALoaderAsset copy$default(MALoaderAsset mALoaderAsset, MAAssetType mAAssetType, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MASize mASize, LoaderGravity loaderGravity, MAPadding mAPadding, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAAssetType = mALoaderAsset.asset;
                }
                if ((i & 2) != 0) {
                    mAAssetTypeRendererFactory = mALoaderAsset.rendererFactory;
                }
                if ((i & 4) != 0) {
                    mASize = mALoaderAsset.loaderSize;
                }
                if ((i & 8) != 0) {
                    loaderGravity = mALoaderAsset.gravity;
                }
                if ((i & 16) != 0) {
                    mAPadding = mALoaderAsset.padding;
                }
                if ((i & 32) != 0) {
                    str = mALoaderAsset.loaderAspectRatio;
                }
                MAPadding mAPadding2 = mAPadding;
                String str2 = str;
                return mALoaderAsset.copy(mAAssetType, mAAssetTypeRendererFactory, mASize, loaderGravity, mAPadding2, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MASize getLoaderSize() {
                return this.loaderSize;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final LoaderGravity getGravity() {
                return this.gravity;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final MAPadding getPadding() {
                return this.padding;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @NotNull
            public final MALoaderAsset copy(@NotNull MAAssetType asset, @NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull MASize loaderSize, @NotNull LoaderGravity gravity, @NotNull MAPadding padding, @Nullable String loaderAspectRatio) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(loaderSize, "loaderSize");
                Intrinsics.checkNotNullParameter(gravity, "gravity");
                Intrinsics.checkNotNullParameter(padding, "padding");
                return new MALoaderAsset(asset, rendererFactory, loaderSize, gravity, padding, loaderAspectRatio);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MALoaderAsset)) {
                    return false;
                }
                MALoaderAsset mALoaderAsset = (MALoaderAsset) other;
                return Intrinsics.areEqual(this.asset, mALoaderAsset.asset) && Intrinsics.areEqual(this.rendererFactory, mALoaderAsset.rendererFactory) && Intrinsics.areEqual(this.loaderSize, mALoaderAsset.loaderSize) && this.gravity == mALoaderAsset.gravity && Intrinsics.areEqual(this.padding, mALoaderAsset.padding) && Intrinsics.areEqual(this.loaderAspectRatio, mALoaderAsset.loaderAspectRatio);
            }

            @NotNull
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public LoaderGravity getGravity() {
                return this.gravity;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @Nullable
            public String getLoaderAspectRatio() {
                return this.loaderAspectRatio;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MASize getLoaderSize() {
                return this.loaderSize;
            }

            @Override // com.disney.wdpro.ma.support.ma_loader.MALoaderLayout.LoaderType
            @NotNull
            public MAPadding getPadding() {
                return this.padding;
            }

            @NotNull
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            public int hashCode() {
                int iHashCode = ((((((((this.asset.hashCode() * 31) + this.rendererFactory.hashCode()) * 31) + this.loaderSize.hashCode()) * 31) + this.gravity.hashCode()) * 31) + this.padding.hashCode()) * 31;
                String str = this.loaderAspectRatio;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "MALoaderAsset(asset=" + this.asset + ", rendererFactory=" + this.rendererFactory + ", loaderSize=" + this.loaderSize + ", gravity=" + this.gravity + ", padding=" + this.padding + ", loaderAspectRatio=" + this.loaderAspectRatio + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MALoaderAsset(@NotNull MAAssetType mAAssetType, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MASize mASize, @NotNull LoaderGravity loaderGravity, @NotNull MAPadding mAPadding, @Nullable String str) {
                super(MALoaderType.MA_ASSET, mASize, loaderGravity, mAPadding, str, null);
                Intrinsics.checkNotNullParameter(mAAssetType, "asset");
                Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(mASize, "loaderSize");
                Intrinsics.checkNotNullParameter(loaderGravity, "gravity");
                Intrinsics.checkNotNullParameter(mAPadding, "padding");
                this.asset = mAAssetType;
                this.rendererFactory = mAAssetTypeRendererFactory;
                this.loaderSize = mASize;
                this.gravity = loaderGravity;
                this.padding = mAPadding;
                this.loaderAspectRatio = str;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DescriptionPosition.values().length];
            try {
                iArr[DescriptionPosition.BELOW_LOADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DescriptionPosition.ABOVE_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LoaderGravity.values().length];
            try {
                iArr2[LoaderGravity.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LoaderGravity.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MALoaderLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void configureLoader(LoaderType loaderType, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) throws NoWhenBranchMatchedException {
        ConstraintLayout.b bVar;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int px = ((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, loaderType.getLoaderSize().getWidth())).getPx();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int px2 = ((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context2, loaderType.getLoaderSize().getHeight())).getPx();
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.loaderContainer);
        if (constraintLayoutFindViewById != null) {
            loaderType.getPadding().applyPadding(dimensionTransformer, constraintLayoutFindViewById);
        }
        if (loaderType instanceof LoaderType.Classic) {
            ProgressWheel progressWheelFindViewById = findViewById(R.id.loaderView);
            if (progressWheelFindViewById != null) {
                progressWheelFindViewById.getLayoutParams().width = px;
                progressWheelFindViewById.getLayoutParams().height = px2;
                String loaderAspectRatio = ((LoaderType.Classic) loaderType).getLoaderAspectRatio();
                if (loaderAspectRatio != null) {
                    ViewGroup.LayoutParams layoutParams = progressWheelFindViewById.getLayoutParams();
                    bVar = layoutParams instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams : null;
                    if (bVar != null) {
                        bVar.I = loaderAspectRatio;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (loaderType instanceof LoaderType.Lottie) {
            MAAssetView mAAssetViewFindViewById = findViewById(R.id.loaderView);
            if (mAAssetViewFindViewById != null) {
                mAAssetViewFindViewById.getLayoutParams().width = px;
                mAAssetViewFindViewById.getLayoutParams().height = px2;
                LoaderType.Lottie lottie = (LoaderType.Lottie) loaderType;
                String loaderAspectRatio2 = lottie.getLoaderAspectRatio();
                if (loaderAspectRatio2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = mAAssetViewFindViewById.getLayoutParams();
                    bVar = layoutParams2 instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams2 : null;
                    if (bVar != null) {
                        bVar.I = loaderAspectRatio2;
                    }
                }
                mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(lottie.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                mAAssetViewFindViewById.drawAsset(lottie.getLottieAsset());
                return;
            }
            return;
        }
        if (!(loaderType instanceof LoaderType.MALoaderAsset)) {
            throw new NoWhenBranchMatchedException();
        }
        MAAssetView mAAssetViewFindViewById2 = findViewById(R.id.loaderView);
        if (mAAssetViewFindViewById2 != null) {
            mAAssetViewFindViewById2.getLayoutParams().width = px;
            mAAssetViewFindViewById2.getLayoutParams().height = px2;
            LoaderType.MALoaderAsset mALoaderAsset = (LoaderType.MALoaderAsset) loaderType;
            String loaderAspectRatio3 = mALoaderAsset.getLoaderAspectRatio();
            if (loaderAspectRatio3 != null) {
                ViewGroup.LayoutParams layoutParams3 = mAAssetViewFindViewById2.getLayoutParams();
                bVar = layoutParams3 instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams3 : null;
                if (bVar != null) {
                    bVar.I = loaderAspectRatio3;
                }
            }
            mAAssetViewFindViewById2.configure(new MAAssetView.MAAssetViewConfig(mALoaderAsset.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            mAAssetViewFindViewById2.drawAsset(mALoaderAsset.getAsset());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void configureLoaderDescription(LoaderGravity loaderGravity, Config.DescriptionConfig descriptionTextConfig, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) throws NoWhenBranchMatchedException {
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.loaderContainer);
        TextSwitcher textSwitcher = (TextSwitcher) findViewById(R.id.loaderTextSwitcher);
        if (descriptionTextConfig == null) {
            textSwitcher.setVisibility(8);
            return;
        }
        textSwitcher.setVisibility(0);
        IntRange intRange = new IntRange(0, textSwitcher.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            View childAt = textSwitcher.getChildAt(it.nextInt());
            TextView textView = null;
            TextView textView2 = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView2 != null) {
                MATextStyleConfigKt.applyTextConfig(textView2, descriptionTextConfig.getTextStyle());
                textView = textView2;
            }
            arrayList.add(textView);
        }
        textSwitcher.setText(descriptionTextConfig.getTextStyle().getTextWithAccessibility().getText());
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(textSwitcher.getContext(), android.R.anim.fade_in);
        animationLoadAnimation.setStartOffset(500L);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(textSwitcher.getContext(), android.R.anim.fade_out);
        animationLoadAnimation2.setDuration(500L);
        textSwitcher.setInAnimation(animationLoadAnimation);
        textSwitcher.setOutAnimation(animationLoadAnimation2);
        configureLoaderPosition(constraintLayout, loaderGravity, descriptionTextConfig, dimensionTransformer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void configureLoaderPosition(ConstraintLayout constraintLayout, LoaderGravity gravity, Config.DescriptionConfig descriptionTextConfig, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) throws NoWhenBranchMatchedException {
        c cVar = new c();
        cVar.p(constraintLayout);
        Flow flowFindViewById = constraintLayout != null ? constraintLayout.findViewById(R.id.loaderFlow) : null;
        MADimensionSpec separation = descriptionTextConfig.getSeparation();
        if (separation != null && flowFindViewById != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            flowFindViewById.setVerticalGap(((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, separation)).getPx());
        }
        if (flowFindViewById != null) {
            updateVerticalBiasForGravity(flowFindViewById, gravity);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[descriptionTextConfig.getLoaderPosition().ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (flowFindViewById != null) {
                flowFindViewById.setReferencedIds(new int[]{R.id.loaderTextSwitcher, R.id.loaderView});
            }
        } else if (flowFindViewById != null) {
            flowFindViewById.setReferencedIds(new int[]{R.id.loaderView, R.id.loaderTextSwitcher});
        }
        cVar.i(constraintLayout);
        if (constraintLayout != null) {
            constraintLayout.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0$0$0(TextSwitcher textSwitcher, ElapsedTimeMessage elapsedTimeMessage) {
        textSwitcher.setText(elapsedTimeMessage.getElapsedTextMessage().getText());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateVerticalBiasForGravity(Flow flow, LoaderGravity loaderGravity) throws NoWhenBranchMatchedException {
        float f;
        int i = WhenMappings.$EnumSwitchMapping$1[loaderGravity.ordinal()];
        if (i == 1) {
            f = 0.0f;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = 0.5f;
        }
        flow.setVerticalBias(f);
    }

    public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions*/.applyContainerConfig(viewGroup, mAContainerConfig);
    }

    @Nullable
    public /* bridge */ Typeface getTypeface(@NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
        return super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.getTypeface(typedArray, context, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        final TextSwitcher textSwitcher;
        super.onAttachedToWindow();
        final ElapsedTimeMessage elapsedTimeMessage = this.elapsedTimeMessage;
        if (elapsedTimeMessage == null || (textSwitcher = (TextSwitcher) findViewById(R.id.loaderTextSwitcher)) == null) {
            return;
        }
        getHandler().postDelayed(new Runnable() { // from class: com.disney.wdpro.ma.support.ma_loader.a
            @Override // java.lang.Runnable
            public final void run() {
                MALoaderLayout.onAttachedToWindow$lambda$0$0$0(textSwitcher, elapsedTimeMessage);
            }
        }, Duration.ofSeconds(elapsedTimeMessage.getElapsedTimeInSeconds()).toMillis());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getHandler().removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    public /* bridge */ void runWithSafeRecycle(@NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.runWithSafeRecycle(typedArray, function1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Legacy MA loader. Call VistaRadialLoader.configure(VistaRadialLoaderModel, LoaderReportModel) followed by start(), and stop() before reconfiguring (EXOPT-1188).")
    public final void setConfiguration(@NotNull Config config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.isLoaderInflated) {
            this.isLoaderInflated = true;
            Integer num = this.layoutTypes.get(config.getLoaderType().getValue());
            if (num != null) {
                LayoutInflater.from(getContext()).inflate(num.intValue(), (ViewGroup) this, true);
            }
        }
        configureLoader(config.getLoaderType(), config.getDimensionTransformer());
        configureLoaderDescription(config.getLoaderType().getGravity(), config.getDescriptionTextConfig(), config.getDimensionTransformer());
        Config.DescriptionConfig descriptionTextConfig = config.getDescriptionTextConfig();
        this.elapsedTimeMessage = descriptionTextConfig != null ? descriptionTextConfig.getElapsedMessage() : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MALoaderLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MALoaderLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.layoutTypes = MapsKt.mapOf(new Pair[]{TuplesKt.to(MALoaderType.CLASSIC, Integer.valueOf(R.layout.ma_layout_loader_view_classic)), TuplesKt.to(MALoaderType.LOTTIE, Integer.valueOf(R.layout.ma_layout_loader_view_ma_asset)), TuplesKt.to(MALoaderType.MA_ASSET, Integer.valueOf(R.layout.ma_layout_loader_view_ma_asset))});
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "loaderType", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "descriptionTextConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;)V", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getLoaderType", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$LoaderType;", "getDescriptionTextConfig", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DescriptionConfig", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "Legacy MA loader. Configure VistaRadialLoader with a VistaRadialLoaderModel and a LoaderReportModel instead (EXOPT-1188).")
    public static final /* data */ class Config {

        @Nullable
        private final DescriptionConfig descriptionTextConfig;

        @NotNull
        private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

        @NotNull
        private final LoaderType loaderType;

        public Config(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull LoaderType loaderType, @Nullable DescriptionConfig descriptionConfig) {
            Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(loaderType, "loaderType");
            this.dimensionTransformer = mADimensionSpecTransformer;
            this.loaderType = loaderType;
            this.descriptionTextConfig = descriptionConfig;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, MADimensionSpecTransformer mADimensionSpecTransformer, LoaderType loaderType, DescriptionConfig descriptionConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mADimensionSpecTransformer = config.dimensionTransformer;
            }
            if ((i & 2) != 0) {
                loaderType = config.loaderType;
            }
            if ((i & 4) != 0) {
                descriptionConfig = config.descriptionTextConfig;
            }
            return config.copy(mADimensionSpecTransformer, loaderType, descriptionConfig);
        }

        @NotNull
        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> component1() {
            return this.dimensionTransformer;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LoaderType getLoaderType() {
            return this.loaderType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DescriptionConfig getDescriptionTextConfig() {
            return this.descriptionTextConfig;
        }

        @NotNull
        public final Config copy(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, @NotNull LoaderType loaderType, @Nullable DescriptionConfig descriptionTextConfig) {
            Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(loaderType, "loaderType");
            return new Config(dimensionTransformer, loaderType, descriptionTextConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.dimensionTransformer, config.dimensionTransformer) && Intrinsics.areEqual(this.loaderType, config.loaderType) && Intrinsics.areEqual(this.descriptionTextConfig, config.descriptionTextConfig);
        }

        @Nullable
        public final DescriptionConfig getDescriptionTextConfig() {
            return this.descriptionTextConfig;
        }

        @NotNull
        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
            return this.dimensionTransformer;
        }

        @NotNull
        public final LoaderType getLoaderType() {
            return this.loaderType;
        }

        public int hashCode() {
            int iHashCode = ((this.dimensionTransformer.hashCode() * 31) + this.loaderType.hashCode()) * 31;
            DescriptionConfig descriptionConfig = this.descriptionTextConfig;
            return iHashCode + (descriptionConfig == null ? 0 : descriptionConfig.hashCode());
        }

        @NotNull
        public String toString() {
            return "Config(dimensionTransformer=" + this.dimensionTransformer + ", loaderType=" + this.loaderType + ", descriptionTextConfig=" + this.descriptionTextConfig + ")";
        }

        @Deprecated(message = "Legacy MA loader. Use VistaRadialLoaderTextModel on VistaRadialLoaderModel, or a sibling TextView when the text changes over time (EXOPT-1188).")
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config$DescriptionConfig;", "", "textStyle", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "separation", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "loaderPosition", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$DescriptionPosition;", "elapsedMessage", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$DescriptionPosition;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;)V", "getTextStyle", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getSeparation", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getLoaderPosition", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$DescriptionPosition;", "getElapsedMessage", "()Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$ElapsedTimeMessage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DescriptionConfig {

            @Nullable
            private final ElapsedTimeMessage elapsedMessage;

            @NotNull
            private final DescriptionPosition loaderPosition;

            @Nullable
            private final MADimensionSpec separation;

            @NotNull
            private final MATextStyleConfig textStyle;

            public DescriptionConfig(@NotNull MATextStyleConfig mATextStyleConfig, @Nullable MADimensionSpec mADimensionSpec, @NotNull DescriptionPosition descriptionPosition, @Nullable ElapsedTimeMessage elapsedTimeMessage) {
                Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyle");
                Intrinsics.checkNotNullParameter(descriptionPosition, "loaderPosition");
                this.textStyle = mATextStyleConfig;
                this.separation = mADimensionSpec;
                this.loaderPosition = descriptionPosition;
                this.elapsedMessage = elapsedTimeMessage;
            }

            public static /* synthetic */ DescriptionConfig copy$default(DescriptionConfig descriptionConfig, MATextStyleConfig mATextStyleConfig, MADimensionSpec mADimensionSpec, DescriptionPosition descriptionPosition, ElapsedTimeMessage elapsedTimeMessage, int i, Object obj) {
                if ((i & 1) != 0) {
                    mATextStyleConfig = descriptionConfig.textStyle;
                }
                if ((i & 2) != 0) {
                    mADimensionSpec = descriptionConfig.separation;
                }
                if ((i & 4) != 0) {
                    descriptionPosition = descriptionConfig.loaderPosition;
                }
                if ((i & 8) != 0) {
                    elapsedTimeMessage = descriptionConfig.elapsedMessage;
                }
                return descriptionConfig.copy(mATextStyleConfig, mADimensionSpec, descriptionPosition, elapsedTimeMessage);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MATextStyleConfig getTextStyle() {
                return this.textStyle;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MADimensionSpec getSeparation() {
                return this.separation;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final DescriptionPosition getLoaderPosition() {
                return this.loaderPosition;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final ElapsedTimeMessage getElapsedMessage() {
                return this.elapsedMessage;
            }

            @NotNull
            public final DescriptionConfig copy(@NotNull MATextStyleConfig textStyle, @Nullable MADimensionSpec separation, @NotNull DescriptionPosition loaderPosition, @Nullable ElapsedTimeMessage elapsedMessage) {
                Intrinsics.checkNotNullParameter(textStyle, "textStyle");
                Intrinsics.checkNotNullParameter(loaderPosition, "loaderPosition");
                return new DescriptionConfig(textStyle, separation, loaderPosition, elapsedMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DescriptionConfig)) {
                    return false;
                }
                DescriptionConfig descriptionConfig = (DescriptionConfig) other;
                return Intrinsics.areEqual(this.textStyle, descriptionConfig.textStyle) && Intrinsics.areEqual(this.separation, descriptionConfig.separation) && this.loaderPosition == descriptionConfig.loaderPosition && Intrinsics.areEqual(this.elapsedMessage, descriptionConfig.elapsedMessage);
            }

            @Nullable
            public final ElapsedTimeMessage getElapsedMessage() {
                return this.elapsedMessage;
            }

            @NotNull
            public final DescriptionPosition getLoaderPosition() {
                return this.loaderPosition;
            }

            @Nullable
            public final MADimensionSpec getSeparation() {
                return this.separation;
            }

            @NotNull
            public final MATextStyleConfig getTextStyle() {
                return this.textStyle;
            }

            public int hashCode() {
                int iHashCode = this.textStyle.hashCode() * 31;
                MADimensionSpec mADimensionSpec = this.separation;
                int iHashCode2 = (((iHashCode + (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode())) * 31) + this.loaderPosition.hashCode()) * 31;
                ElapsedTimeMessage elapsedTimeMessage = this.elapsedMessage;
                return iHashCode2 + (elapsedTimeMessage != null ? elapsedTimeMessage.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "DescriptionConfig(textStyle=" + this.textStyle + ", separation=" + this.separation + ", loaderPosition=" + this.loaderPosition + ", elapsedMessage=" + this.elapsedMessage + ")";
            }

            public /* synthetic */ DescriptionConfig(MATextStyleConfig mATextStyleConfig, MADimensionSpec mADimensionSpec, DescriptionPosition descriptionPosition, ElapsedTimeMessage elapsedTimeMessage, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mATextStyleConfig, mADimensionSpec, (i & 4) != 0 ? DescriptionPosition.BELOW_LOADER : descriptionPosition, (i & 8) != 0 ? null : elapsedTimeMessage);
            }
        }

        public /* synthetic */ Config(MADimensionSpecTransformer mADimensionSpecTransformer, LoaderType loaderType, DescriptionConfig descriptionConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mADimensionSpecTransformer, loaderType, (i & 4) != 0 ? null : descriptionConfig);
        }
    }

    public /* synthetic */ MALoaderLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
