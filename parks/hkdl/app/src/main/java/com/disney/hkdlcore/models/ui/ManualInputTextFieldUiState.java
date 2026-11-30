package com.disney.hkdlcore.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import j70.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "indicatorColorId", C4Constants.LogDomain.DEFAULT, "getIndicatorColorId", "()I", "isVisibleAlert", C4Constants.LogDomain.DEFAULT, "()Z", "NormalState", "ErrorState", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState$ErrorState;", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState$NormalState;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ManualInputTextFieldUiState {
    public static final int $stable = 0;
    private final int indicatorColorId;
    private final boolean isVisibleAlert;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState$ErrorState;", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;", "isVisibleAlert", C4Constants.LogDomain.DEFAULT, "indicatorColorId", C4Constants.LogDomain.DEFAULT, "<init>", "(ZI)V", "()Z", "getIndicatorColorId", "()I", "component1", "component2", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ErrorState extends ManualInputTextFieldUiState {
        public static final int $stable = 0;
        private final int indicatorColorId;
        private final boolean isVisibleAlert;

        /* JADX WARN: Multi-variable type inference failed */
        public ErrorState() {
            this(false, 0 == true ? 1 : 0, 3, null);
        }

        public static /* synthetic */ ErrorState copy$default(ErrorState errorState, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = errorState.isVisibleAlert;
            }
            if ((i2 & 2) != 0) {
                i = errorState.indicatorColorId;
            }
            return errorState.copy(z, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsVisibleAlert() {
            return this.isVisibleAlert;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndicatorColorId() {
            return this.indicatorColorId;
        }

        public final ErrorState copy(boolean isVisibleAlert, int indicatorColorId) {
            return new ErrorState(isVisibleAlert, indicatorColorId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorState)) {
                return false;
            }
            ErrorState errorState = (ErrorState) other;
            return this.isVisibleAlert == errorState.isVisibleAlert && this.indicatorColorId == errorState.indicatorColorId;
        }

        @Override // com.disney.hkdlcore.models.ui.ManualInputTextFieldUiState
        public int getIndicatorColorId() {
            return this.indicatorColorId;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isVisibleAlert) * 31) + Integer.hashCode(this.indicatorColorId);
        }

        @Override // com.disney.hkdlcore.models.ui.ManualInputTextFieldUiState
        /* JADX INFO: renamed from: isVisibleAlert */
        public boolean getIsVisibleAlert() {
            return this.isVisibleAlert;
        }

        public String toString() {
            return "ErrorState(isVisibleAlert=" + this.isVisibleAlert + ", indicatorColorId=" + this.indicatorColorId + ")";
        }

        public ErrorState(boolean z, int i) {
            super(null);
            this.isVisibleAlert = z;
            this.indicatorColorId = i;
        }

        public /* synthetic */ ErrorState(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? c.hyperion_orange_700 : i);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState$NormalState;", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;", "indicatorColorId", C4Constants.LogDomain.DEFAULT, "validatedText", C4Constants.LogDomain.DEFAULT, "<init>", "(ILjava/lang/String;)V", "getIndicatorColorId", "()I", "getValidatedText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class NormalState extends ManualInputTextFieldUiState {
        public static final int $stable = 0;
        private final int indicatorColorId;
        private final String validatedText;

        /* JADX WARN: Illegal instructions before constructor call */
        public NormalState() {
            String str = null;
            this(0, str, 3, str);
        }

        public static /* synthetic */ NormalState copy$default(NormalState normalState, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = normalState.indicatorColorId;
            }
            if ((i2 & 2) != 0) {
                str = normalState.validatedText;
            }
            return normalState.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndicatorColorId() {
            return this.indicatorColorId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValidatedText() {
            return this.validatedText;
        }

        public final NormalState copy(int indicatorColorId, String validatedText) {
            Intrinsics.checkNotNullParameter(validatedText, "validatedText");
            return new NormalState(indicatorColorId, validatedText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalState)) {
                return false;
            }
            NormalState normalState = (NormalState) other;
            return this.indicatorColorId == normalState.indicatorColorId && Intrinsics.areEqual(this.validatedText, normalState.validatedText);
        }

        @Override // com.disney.hkdlcore.models.ui.ManualInputTextFieldUiState
        public int getIndicatorColorId() {
            return this.indicatorColorId;
        }

        public final String getValidatedText() {
            return this.validatedText;
        }

        public int hashCode() {
            return (Integer.hashCode(this.indicatorColorId) * 31) + this.validatedText.hashCode();
        }

        public String toString() {
            return "NormalState(indicatorColorId=" + this.indicatorColorId + ", validatedText=" + this.validatedText + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NormalState(int i, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "validatedText");
            this.indicatorColorId = i;
            this.validatedText = str;
        }

        public /* synthetic */ NormalState(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? c.hyperion_blue_800 : i, (i2 & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str);
        }
    }

    public /* synthetic */ ManualInputTextFieldUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public int getIndicatorColorId() {
        return this.indicatorColorId;
    }

    /* JADX INFO: renamed from: isVisibleAlert, reason: from getter */
    public boolean getIsVisibleAlert() {
        return this.isVisibleAlert;
    }

    private ManualInputTextFieldUiState() {
    }
}
