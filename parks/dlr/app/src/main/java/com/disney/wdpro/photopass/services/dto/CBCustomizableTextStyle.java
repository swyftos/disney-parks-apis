package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0013\b\u0003\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCustomizableTextStyle;", "", "style", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStyle", "()Ljava/lang/String;", "PLAIN", "BOLD", "ITALIC", "BOLD_ITALIC", "Companion", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public enum CBCustomizableTextStyle {
    PLAIN("plain"),
    BOLD("bold"),
    ITALIC("italic"),
    BOLD_ITALIC("boldItalic");


    @NotNull
    private final String style;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCustomizableTextStyle$Companion;", "", "<init>", "()V", "getStyle", "", "style", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getStyle(@Nullable String style) {
            if (Intrinsics.areEqual(style, CBCustomizableTextStyle.PLAIN.getStyle())) {
                return 0;
            }
            if (Intrinsics.areEqual(style, CBCustomizableTextStyle.BOLD.getStyle())) {
                return 1;
            }
            if (Intrinsics.areEqual(style, CBCustomizableTextStyle.ITALIC.getStyle())) {
                return 2;
            }
            return Intrinsics.areEqual(style, CBCustomizableTextStyle.BOLD_ITALIC.getStyle()) ? 3 : 0;
        }

        private Companion() {
        }
    }

    @JsonCreator
    CBCustomizableTextStyle(String str) {
        this.style = str;
    }

    @NotNull
    public static EnumEntries<CBCustomizableTextStyle> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getStyle() {
        return this.style;
    }
}
