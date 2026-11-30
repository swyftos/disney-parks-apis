package com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/BookingStatusGroupHeadlineComposableConfig;", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BookingStatusGroupHeadlineComposableConfig {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility title;

    public BookingStatusGroupHeadlineComposableConfig(@NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
        this.title = textWithAccessibility;
    }

    public static /* synthetic */ BookingStatusGroupHeadlineComposableConfig copy$default(BookingStatusGroupHeadlineComposableConfig bookingStatusGroupHeadlineComposableConfig, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = bookingStatusGroupHeadlineComposableConfig.title;
        }
        return bookingStatusGroupHeadlineComposableConfig.copy(textWithAccessibility);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    public final BookingStatusGroupHeadlineComposableConfig copy(@NotNull TextWithAccessibility title) {
        Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
        return new BookingStatusGroupHeadlineComposableConfig(title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BookingStatusGroupHeadlineComposableConfig) && Intrinsics.areEqual(this.title, ((BookingStatusGroupHeadlineComposableConfig) other).title);
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingStatusGroupHeadlineComposableConfig(title=" + this.title + ")";
    }
}
