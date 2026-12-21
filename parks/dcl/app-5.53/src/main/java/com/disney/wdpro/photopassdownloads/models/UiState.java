package com.disney.wdpro.photopassdownloads.models;

import com.disney.wdpro.photopassdownloads.R$plurals;
import com.disney.wdpro.photopassdownloads.R$string;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UiState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u001d\u001e\u001f !\"B{\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001a\u0082\u0001\u0006#$%&'(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState;", "", "superTitle", "", "superSubtitle", "title", "subtitle", "primaryBtnText", "secondaryBtnText", "tertiaryBtnText", "errorIconVisible", "", "progressBarVisible", "progressTextVisible", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZZZ)V", "getSuperTitle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSuperSubtitle", "getTitle", "getSubtitle", "getPrimaryBtnText", "getSecondaryBtnText", "getTertiaryBtnText", "getErrorIconVisible", "()Z", "getProgressBarVisible", "getProgressTextVisible", "InProgress", "InProgressRetried", "AllCompleted", "PartialFailed", "AllFailed", "LowStorage", "Lcom/disney/wdpro/photopassdownloads/models/UiState$AllCompleted;", "Lcom/disney/wdpro/photopassdownloads/models/UiState$AllFailed;", "Lcom/disney/wdpro/photopassdownloads/models/UiState$InProgress;", "Lcom/disney/wdpro/photopassdownloads/models/UiState$InProgressRetried;", "Lcom/disney/wdpro/photopassdownloads/models/UiState$LowStorage;", "Lcom/disney/wdpro/photopassdownloads/models/UiState$PartialFailed;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UiState {
    private final boolean errorIconVisible;
    private final Integer primaryBtnText;
    private final boolean progressBarVisible;
    private final boolean progressTextVisible;
    private final Integer secondaryBtnText;
    private final Integer subtitle;
    private final Integer superSubtitle;
    private final Integer superTitle;
    private final Integer tertiaryBtnText;
    private final Integer title;

    public /* synthetic */ UiState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, boolean z2, boolean z3, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, num2, num3, num4, num5, num6, num7, z, z2, z3);
    }

    private UiState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, boolean z2, boolean z3) {
        this.superTitle = num;
        this.superSubtitle = num2;
        this.title = num3;
        this.subtitle = num4;
        this.primaryBtnText = num5;
        this.secondaryBtnText = num6;
        this.tertiaryBtnText = num7;
        this.errorIconVisible = z;
        this.progressBarVisible = z2;
        this.progressTextVisible = z3;
    }

    public /* synthetic */ UiState(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) != 0 ? null : num7, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z3, null);
    }

    public final Integer getSuperTitle() {
        return this.superTitle;
    }

    public final Integer getSuperSubtitle() {
        return this.superSubtitle;
    }

    public final Integer getTitle() {
        return this.title;
    }

    public final Integer getSubtitle() {
        return this.subtitle;
    }

    public final Integer getPrimaryBtnText() {
        return this.primaryBtnText;
    }

    public final Integer getSecondaryBtnText() {
        return this.secondaryBtnText;
    }

    public final Integer getTertiaryBtnText() {
        return this.tertiaryBtnText;
    }

    public final boolean getErrorIconVisible() {
        return this.errorIconVisible;
    }

    public final boolean getProgressBarVisible() {
        return this.progressBarVisible;
    }

    public final boolean getProgressTextVisible() {
        return this.progressTextVisible;
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$InProgress;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InProgress extends UiState {
        public static final InProgress INSTANCE = new InProgress();

        /* JADX WARN: Illegal instructions before constructor call */
        private InProgress() {
            Integer num = null;
            Integer num2 = null;
            Integer num3 = null;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = true;
            super(num, num2, Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_title), Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_body), num3, Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_cta_primary), Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_cta_secondary), z, z2, z3, 147, null);
        }
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$InProgressRetried;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "retriedCount", "", "<init>", "(I)V", "getRetriedCount", "()I", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InProgressRetried extends UiState {
        private final int retriedCount;

        public final int getRetriedCount() {
            return this.retriedCount;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public InProgressRetried(int i) {
            Integer num = null;
            Integer num2 = null;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = true;
            super(Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_partially_title), Integer.valueOf(R$plurals.dpi_bulkdownload_status_downloading_partially_subtitle), Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_partially_body_title), num, num2, Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_partially_cta_primary), Integer.valueOf(R$string.dpi_bulkdownload_status_downloading_partially_cta_secondary), z, z2, z3, 152, null);
            this.retriedCount = i;
        }
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$AllCompleted;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AllCompleted extends UiState {
        public static final AllCompleted INSTANCE = new AllCompleted();

        /* JADX WARN: Illegal instructions before constructor call */
        private AllCompleted() {
            Integer num = null;
            Integer num2 = null;
            Integer num3 = null;
            Integer num4 = null;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = true;
            super(num, num2, Integer.valueOf(R$string.dpi_bulkdownload_status_complete_title), num3, Integer.valueOf(R$string.dpi_bulkdownload_status_complete_cta_primary), num4, Integer.valueOf(R$string.dpi_bulkdownload_status_complete_cta_secondary), z, z2, z3, 171, null);
        }
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$PartialFailed;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "failedCount", "", "<init>", "(I)V", "getFailedCount", "()I", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PartialFailed extends UiState {
        private final int failedCount;

        public final int getFailedCount() {
            return this.failedCount;
        }

        public PartialFailed(int i) {
            super(null, null, Integer.valueOf(R$string.dpi_bulkdownload_status_failed_partially_title), Integer.valueOf(R$plurals.dpi_bulkdownload_status_failed_partially_subtitle), null, Integer.valueOf(R$string.dpi_bulkdownload_status_failed_partially_cta_primary), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_partially_cta_secondary), true, false, false, 787, null);
            this.failedCount = i;
        }
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$AllFailed;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AllFailed extends UiState {
        public static final AllFailed INSTANCE = new AllFailed();

        /* JADX WARN: Illegal instructions before constructor call */
        private AllFailed() {
            Integer num = null;
            Integer num2 = null;
            boolean z = true;
            boolean z2 = true;
            boolean z3 = false;
            super(num, num2, Integer.valueOf(R$string.dpi_bulkdownload_status_failed_title), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_subtitle), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_primary), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_secondary), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_tertiary), z, z2, z3, 3, null);
        }
    }

    /* JADX INFO: compiled from: UiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/UiState$LowStorage;", "Lcom/disney/wdpro/photopassdownloads/models/UiState;", "<init>", "()V", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LowStorage extends UiState {
        public static final LowStorage INSTANCE = new LowStorage();

        /* JADX WARN: Illegal instructions before constructor call */
        private LowStorage() {
            Integer num = null;
            Integer num2 = null;
            boolean z = true;
            boolean z2 = true;
            boolean z3 = false;
            super(num, num2, Integer.valueOf(R$string.low_storage_dialog_title), Integer.valueOf(R$string.low_storage_ui_subtitle), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_primary), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_secondary), Integer.valueOf(R$string.dpi_bulkdownload_status_failed_cta_tertiary), z, z2, z3, 515, null);
        }
    }
}
