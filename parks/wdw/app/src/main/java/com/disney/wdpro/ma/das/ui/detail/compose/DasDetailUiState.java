package com.disney.wdpro.ma.das.ui.detail.compose;

import com.disney.wdpro.ma.das.ui.detail.compose.items.DasDetailItem;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "Content", "Error", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Error;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Loading;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasDetailUiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Content;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "items", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/detail/compose/items/DasDetailItem;", "screenTitle", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getScreenTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Content extends DasDetailUiState {
        public static final int $stable = 8;

        @NotNull
        private final List<DasDetailItem> items;

        @NotNull
        private final String screenTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Content(@NotNull List<? extends DasDetailItem> list, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            this.items = list;
            this.screenTitle = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Content copy$default(Content content, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = content.items;
            }
            if ((i & 2) != 0) {
                str = content.screenTitle;
            }
            return content.copy(list, str);
        }

        @NotNull
        public final List<DasDetailItem> component1() {
            return this.items;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        public final Content copy(@NotNull List<? extends DasDetailItem> items, @NotNull String screenTitle) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            return new Content(items, screenTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.areEqual(this.items, content.items) && Intrinsics.areEqual(this.screenTitle, content.screenTitle);
        }

        @NotNull
        public final List<DasDetailItem> getItems() {
            return this.items;
        }

        @NotNull
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + this.screenTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(items=" + this.items + ", screenTitle=" + this.screenTitle + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Loading;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends DasDetailUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    public /* synthetic */ DasDetailUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasDetailUiState() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState$Error;", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "error", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "throwable", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;Ljava/lang/Throwable;)V", "getError", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error extends DasDetailUiState {
        public static final int $stable = 8;

        @NotNull
        private final DasErrors error;

        @Nullable
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull DasErrors dasErrors, @Nullable Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(dasErrors, "error");
            this.error = dasErrors;
            this.throwable = th;
        }

        public static /* synthetic */ Error copy$default(Error error, DasErrors dasErrors, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                dasErrors = error.error;
            }
            if ((i & 2) != 0) {
                th = error.throwable;
            }
            return error.copy(dasErrors, th);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasErrors getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        public final Error copy(@NotNull DasErrors error, @Nullable Throwable throwable) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error, throwable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.error, error.error) && Intrinsics.areEqual(this.throwable, error.throwable);
        }

        @NotNull
        public final DasErrors getError() {
            return this.error;
        }

        @Nullable
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int iHashCode = this.error.hashCode() * 31;
            Throwable th = this.throwable;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        @NotNull
        public String toString() {
            return "Error(error=" + this.error + ", throwable=" + this.throwable + ")";
        }

        public /* synthetic */ Error(DasErrors dasErrors, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(dasErrors, (i & 2) != 0 ? null : th);
        }
    }
}
