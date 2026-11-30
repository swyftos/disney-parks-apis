package com.disney.wdpro.profile_ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/QRCodeLinkingConfig;", "", "isAdultLinkingEnabled", "", "isChildLinkingEnabled", "<init>", "(ZZ)V", "()Z", "isQRCodeLinkingEnabled", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QRCodeLinkingConfig {
    private final boolean isAdultLinkingEnabled;
    private final boolean isChildLinkingEnabled;
    private final boolean isQRCodeLinkingEnabled;

    /* JADX WARN: Illegal instructions before constructor call */
    public QRCodeLinkingConfig() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ QRCodeLinkingConfig copy$default(QRCodeLinkingConfig qRCodeLinkingConfig, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = qRCodeLinkingConfig.isAdultLinkingEnabled;
        }
        if ((i & 2) != 0) {
            z2 = qRCodeLinkingConfig.isChildLinkingEnabled;
        }
        return qRCodeLinkingConfig.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAdultLinkingEnabled() {
        return this.isAdultLinkingEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsChildLinkingEnabled() {
        return this.isChildLinkingEnabled;
    }

    @NotNull
    public final QRCodeLinkingConfig copy(boolean isAdultLinkingEnabled, boolean isChildLinkingEnabled) {
        return new QRCodeLinkingConfig(isAdultLinkingEnabled, isChildLinkingEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeLinkingConfig)) {
            return false;
        }
        QRCodeLinkingConfig qRCodeLinkingConfig = (QRCodeLinkingConfig) other;
        return this.isAdultLinkingEnabled == qRCodeLinkingConfig.isAdultLinkingEnabled && this.isChildLinkingEnabled == qRCodeLinkingConfig.isChildLinkingEnabled;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isAdultLinkingEnabled) * 31) + Boolean.hashCode(this.isChildLinkingEnabled);
    }

    public final boolean isAdultLinkingEnabled() {
        return this.isAdultLinkingEnabled;
    }

    public final boolean isChildLinkingEnabled() {
        return this.isChildLinkingEnabled;
    }

    /* JADX INFO: renamed from: isQRCodeLinkingEnabled, reason: from getter */
    public final boolean getIsQRCodeLinkingEnabled() {
        return this.isQRCodeLinkingEnabled;
    }

    @NotNull
    public String toString() {
        return "QRCodeLinkingConfig(isAdultLinkingEnabled=" + this.isAdultLinkingEnabled + ", isChildLinkingEnabled=" + this.isChildLinkingEnabled + ")";
    }

    public QRCodeLinkingConfig(boolean z, boolean z2) {
        this.isAdultLinkingEnabled = z;
        this.isChildLinkingEnabled = z2;
        this.isQRCodeLinkingEnabled = z || z2;
    }

    public /* synthetic */ QRCodeLinkingConfig(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}
