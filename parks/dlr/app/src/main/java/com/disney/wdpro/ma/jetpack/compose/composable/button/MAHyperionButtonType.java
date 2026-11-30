package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "", "contentColorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "backgroundColorStates", "strokeColorStates", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;)V", "getContentColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getBackgroundColorStates", "getStrokeColorStates", "PRIMARY", "SECONDARY", "TERTIARY", "TRANSACTIONAL", "OUTLINED", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$OUTLINED;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$PRIMARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$SECONDARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$TERTIARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$TRANSACTIONAL;", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class MAHyperionButtonType {
    public static final int $stable = 0;

    @NotNull
    private final MAHyperionColorSelectionStates backgroundColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates contentColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates strokeColorStates;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$OUTLINED;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "contentColorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "backgroundColorStates", "strokeColorStates", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;)V", "getContentColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getBackgroundColorStates", "getStrokeColorStates", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* data */ class OUTLINED extends MAHyperionButtonType {
        public static final int $stable = 0;

        @NotNull
        private final MAHyperionColorSelectionStates backgroundColorStates;

        @NotNull
        private final MAHyperionColorSelectionStates contentColorStates;

        @NotNull
        private final MAHyperionColorSelectionStates strokeColorStates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OUTLINED(@NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates3) {
            super(mAHyperionColorSelectionStates, mAHyperionColorSelectionStates2, mAHyperionColorSelectionStates3, null);
            Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates, "contentColorStates");
            Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates2, "backgroundColorStates");
            Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates3, "strokeColorStates");
            this.contentColorStates = mAHyperionColorSelectionStates;
            this.backgroundColorStates = mAHyperionColorSelectionStates2;
            this.strokeColorStates = mAHyperionColorSelectionStates3;
        }

        public static /* synthetic */ OUTLINED copy$default(OUTLINED outlined, MAHyperionColorSelectionStates mAHyperionColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, MAHyperionColorSelectionStates mAHyperionColorSelectionStates3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAHyperionColorSelectionStates = outlined.contentColorStates;
            }
            if ((i & 2) != 0) {
                mAHyperionColorSelectionStates2 = outlined.backgroundColorStates;
            }
            if ((i & 4) != 0) {
                mAHyperionColorSelectionStates3 = outlined.strokeColorStates;
            }
            return outlined.copy(mAHyperionColorSelectionStates, mAHyperionColorSelectionStates2, mAHyperionColorSelectionStates3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAHyperionColorSelectionStates getContentColorStates() {
            return this.contentColorStates;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAHyperionColorSelectionStates getBackgroundColorStates() {
            return this.backgroundColorStates;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAHyperionColorSelectionStates getStrokeColorStates() {
            return this.strokeColorStates;
        }

        @NotNull
        public final OUTLINED copy(@NotNull MAHyperionColorSelectionStates contentColorStates, @NotNull MAHyperionColorSelectionStates backgroundColorStates, @NotNull MAHyperionColorSelectionStates strokeColorStates) {
            Intrinsics.checkNotNullParameter(contentColorStates, "contentColorStates");
            Intrinsics.checkNotNullParameter(backgroundColorStates, "backgroundColorStates");
            Intrinsics.checkNotNullParameter(strokeColorStates, "strokeColorStates");
            return new OUTLINED(contentColorStates, backgroundColorStates, strokeColorStates);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OUTLINED)) {
                return false;
            }
            OUTLINED outlined = (OUTLINED) other;
            return Intrinsics.areEqual(this.contentColorStates, outlined.contentColorStates) && Intrinsics.areEqual(this.backgroundColorStates, outlined.backgroundColorStates) && Intrinsics.areEqual(this.strokeColorStates, outlined.strokeColorStates);
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType
        @NotNull
        public MAHyperionColorSelectionStates getBackgroundColorStates() {
            return this.backgroundColorStates;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType
        @NotNull
        public MAHyperionColorSelectionStates getContentColorStates() {
            return this.contentColorStates;
        }

        @Override // com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType
        @NotNull
        public MAHyperionColorSelectionStates getStrokeColorStates() {
            return this.strokeColorStates;
        }

        public int hashCode() {
            return (((this.contentColorStates.hashCode() * 31) + this.backgroundColorStates.hashCode()) * 31) + this.strokeColorStates.hashCode();
        }

        @NotNull
        public String toString() {
            return "OUTLINED(contentColorStates=" + this.contentColorStates + ", backgroundColorStates=" + this.backgroundColorStates + ", strokeColorStates=" + this.strokeColorStates + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$PRIMARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "<init>", "()V", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class PRIMARY extends MAHyperionButtonType {
        public static final int $stable = 0;

        @NotNull
        public static final PRIMARY INSTANCE = new PRIMARY();

        private PRIMARY() {
            MAHyperionColorSelectionStates mAHyperionColorSelectionStates = new MAHyperionColorSelectionStates(i0.b.k(), 0L, 0L, 6, null);
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            super(mAHyperionColorSelectionStates, new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700(), mAHyperionColors.getBlue().getColor900(), mAHyperionColors.getBlue().getColor300(), null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700(), mAHyperionColors.getBlue().getColor900(), mAHyperionColors.getBlue().getColor300(), null), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$SECONDARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "<init>", "()V", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class SECONDARY extends MAHyperionButtonType {
        public static final int $stable = 0;

        @NotNull
        public static final SECONDARY INSTANCE = new SECONDARY();

        /* JADX WARN: Illegal instructions before constructor call */
        private SECONDARY() {
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            long color700 = mAHyperionColors.getBlue().getColor700();
            i0.a aVar = i0.b;
            super(new MAHyperionColorSelectionStates(color700, aVar.k(), mAHyperionColors.getBlue().getColor300(), null), new MAHyperionColorSelectionStates(aVar.k(), mAHyperionColors.getBlue().getColor900(), aVar.k(), null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700(), mAHyperionColors.getBlue().getColor900(), mAHyperionColors.getBlue().getColor300(), null), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$TERTIARY;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "<init>", "()V", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class TERTIARY extends MAHyperionButtonType {
        public static final int $stable = 0;

        @NotNull
        public static final TERTIARY INSTANCE = new TERTIARY();

        /* JADX WARN: Illegal instructions before constructor call */
        private TERTIARY() {
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            super(new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor800(), i0.b.k(), mAHyperionColors.getBlue().getColor300(), null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor100(), mAHyperionColors.getBlue().getColor900(), mAHyperionColors.getBlue().getColor100(), null), new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700(), mAHyperionColors.getBlue().getColor900(), mAHyperionColors.getBlue().getColor100(), null), null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType$TRANSACTIONAL;", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonType;", "<init>", "()V", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class TRANSACTIONAL extends MAHyperionButtonType {
        public static final int $stable = 0;

        @NotNull
        public static final TRANSACTIONAL INSTANCE = new TRANSACTIONAL();

        private TRANSACTIONAL() {
            MAHyperionColorSelectionStates mAHyperionColorSelectionStates = new MAHyperionColorSelectionStates(i0.b.k(), 0L, 0L, 6, null);
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            super(mAHyperionColorSelectionStates, new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor700(), mAHyperionColors.getGreen().getColor900(), mAHyperionColors.getGreen().getColor200(), null), new MAHyperionColorSelectionStates(mAHyperionColors.getGreen().getColor700(), mAHyperionColors.getGreen().getColor900(), mAHyperionColors.getGreen().getColor200(), null), null);
        }
    }

    public /* synthetic */ MAHyperionButtonType(MAHyperionColorSelectionStates mAHyperionColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, MAHyperionColorSelectionStates mAHyperionColorSelectionStates3, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAHyperionColorSelectionStates, mAHyperionColorSelectionStates2, mAHyperionColorSelectionStates3);
    }

    @NotNull
    public MAHyperionColorSelectionStates getBackgroundColorStates() {
        return this.backgroundColorStates;
    }

    @NotNull
    public MAHyperionColorSelectionStates getContentColorStates() {
        return this.contentColorStates;
    }

    @NotNull
    public MAHyperionColorSelectionStates getStrokeColorStates() {
        return this.strokeColorStates;
    }

    private MAHyperionButtonType(MAHyperionColorSelectionStates mAHyperionColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, MAHyperionColorSelectionStates mAHyperionColorSelectionStates3) {
        this.contentColorStates = mAHyperionColorSelectionStates;
        this.backgroundColorStates = mAHyperionColorSelectionStates2;
        this.strokeColorStates = mAHyperionColorSelectionStates3;
    }
}
